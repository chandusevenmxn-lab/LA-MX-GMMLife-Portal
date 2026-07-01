package com.example.la_mx_gmmlife_portal.core.auth

import android.content.Context
import com.example.la_mx_gmmlife_portal.BuildConfig
import com.okta.oidc.OIDCConfig
import com.okta.oidc.Okta
import com.okta.oidc.clients.web.WebAuthClient

object OktaConfig {
    private val CLIENT_ID = BuildConfig.OKTA_CLIENT_ID
    private val REDIRECT_URI = BuildConfig.OKTA_REDIRECT_URI
    private val END_SESSION_REDIRECT_URI = BuildConfig.OKTA_LOGOUT_URI
    private val DISCOVERY_URI = BuildConfig.OKTA_DISCOVERY_URI

    fun provideWebAuthClient(context: Context): WebAuthClient {
        val config = OIDCConfig.Builder()
            .clientId(CLIENT_ID)
            .redirectUri(REDIRECT_URI)
            .endSessionRedirectUri(END_SESSION_REDIRECT_URI)
            .discoveryUri(DISCOVERY_URI)
            .scopes("openid", "profile", "email", "offline_access")
            .create()

        return Okta.WebAuthBuilder()
            .withConfig(config)
            .withContext(context)
            .create()
    }
}
