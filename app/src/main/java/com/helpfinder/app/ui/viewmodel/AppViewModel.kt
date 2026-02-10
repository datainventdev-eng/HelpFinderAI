package com.helpfinder.app.ui.viewmodel

import android.app.Application
import android.location.Location
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.core.content.ContextCompat
import android.content.pm.PackageManager
import com.google.android.gms.maps.model.LatLng
import com.helpfinder.app.data.FakeRepository
import com.helpfinder.app.data.LocationService
import com.helpfinder.app.domain.HelpCategory
import com.helpfinder.app.domain.HelpRequest
import com.helpfinder.app.domain.Helper
import com.helpfinder.app.domain.Review
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

enum class SortOption { NEAREST, HIGHEST_RATED }
enum class ViewMode { LIST, MAP }

data class HelperResult(
    val helper: Helper,
    val distanceKm: Double?
)

data class AppUiState(
    val hasLocationPermission: Boolean = false,
    val location: LatLng? = null,
    val locationError: String? = null,
    val helpers: List<Helper> = emptyList(),
    val query: String = "",
    val selectedCategory: HelpCategory? = null,
    val sortOption: SortOption = SortOption.NEAREST,
    val viewMode: ViewMode = ViewMode.LIST,
    val results: List<HelperResult> = emptyList(),
    val requests: List<HelpRequest> = emptyList()
)

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FakeRepository()
    private val locationService = LocationService(application.applicationContext)
    private val reviews = repository.getReviews()

    private val _state = MutableStateFlow(AppUiState())
    val state: StateFlow<AppUiState> = _state

    init {
        val helpers = repository.getHelpers()
        val granted = ContextCompat.checkSelfPermission(
            application.applicationContext,
            android.Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        _state.update { it.copy(helpers = helpers, hasLocationPermission = granted) }
        if (granted) {
            refreshLocation()
        }
        rebuildResults()
    }

    fun updateQuery(query: String) {
        _state.update { it.copy(query = query) }
        rebuildResults()
    }

    fun updateCategory(category: HelpCategory?) {
        val resolved = if (category == HelpCategory.General) null else category
        _state.update { it.copy(selectedCategory = resolved) }
        rebuildResults()
    }

    fun updateSort(sortOption: SortOption) {
        _state.update { it.copy(sortOption = sortOption) }
        rebuildResults()
    }

    fun updateViewMode(viewMode: ViewMode) {
        _state.update { it.copy(viewMode = viewMode) }
    }

    fun setLocationPermission(granted: Boolean) {
        _state.update { it.copy(hasLocationPermission = granted) }
        if (granted) {
            refreshLocation()
        } else {
            _state.update { it.copy(location = null, locationError = "Location permission denied.") }
            rebuildResults()
        }
    }

    fun refreshLocation() {
        viewModelScope.launch {
            val location = locationService.getLastKnownLocation()
            if (location != null) {
                _state.update {
                    it.copy(
                        location = LatLng(location.latitude, location.longitude),
                        locationError = null
                    )
                }
            } else {
                _state.update { it.copy(locationError = "Unable to fetch location.") }
            }
            rebuildResults()
        }
    }

    fun submitRequest(category: HelpCategory, description: String, phone: String?) {
        val request = HelpRequest(
            id = UUID.randomUUID().toString(),
            category = category,
            description = description,
            phone = phone?.takeIf { it.isNotBlank() }
        )
        _state.update { it.copy(requests = it.requests + request) }
    }

    fun getHelperById(id: String): Helper? {
        return _state.value.helpers.firstOrNull { it.id == id }
    }

    fun getReviewsForHelper(helperId: String): List<Review> {
        return reviews.filter { it.helperId == helperId }
    }

    private fun rebuildResults() {
        val current = _state.value
        val filtered = current.helpers.filter { helper ->
            val matchesQuery = current.query.isBlank() || helper.name.contains(current.query, true)
            val matchesCategory = current.selectedCategory?.let { helper.category == it } ?: true
            matchesQuery && matchesCategory
        }

        val withDistance = filtered.map { helper ->
            HelperResult(
                helper = helper,
                distanceKm = current.location?.let { user ->
                    distanceKm(user.latitude, user.longitude, helper.latitude, helper.longitude)
                }
            )
        }

        val sorted = when (current.sortOption) {
            SortOption.NEAREST -> withDistance.sortedWith(compareBy(nullsLast()) { it.distanceKm })
            SortOption.HIGHEST_RATED -> withDistance.sortedByDescending { it.helper.rating }
        }

        _state.update { it.copy(results = sorted) }
    }

    private fun distanceKm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val results = FloatArray(1)
        Location.distanceBetween(lat1, lon1, lat2, lon2, results)
        return results[0] / 1000.0
    }
}
