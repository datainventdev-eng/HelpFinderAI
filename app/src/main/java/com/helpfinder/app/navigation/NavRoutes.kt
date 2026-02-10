package com.helpfinder.app.navigation

object NavRoutes {
    const val Splash = "splash"
    const val SignIn = "sign_in"
    const val SignUp = "sign_up"
    const val Verify = "verify"
    const val Onboarding = "onboarding"
    const val Home = "home"
    const val Results = "results"
    const val Detail = "detail"
    const val PostRequest = "post_request"
    const val Settings = "settings"

    fun detailRoute(helperId: String): String = "$Detail/$helperId"
}
