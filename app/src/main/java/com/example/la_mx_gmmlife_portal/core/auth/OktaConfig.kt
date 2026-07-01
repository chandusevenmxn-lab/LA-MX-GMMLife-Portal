package com.example.la_mx_gmmlife_portal.core.auth

import android.content.Context
import com.okta.oidc.OIDCConfig
import com.okta.oidc.Okta
import com.okta.oidc.clients.web.WebAuthClient

object OktaConfig {
    private const val CLIENT_ID = "0oa7...placeholder"
    private const val REDIRECT_URI = "com.example.la.mx.gmmlife.portal:/callback"
    private const val END_SESSION_REDIRECT_URI = "com.example.la.mx.gmmlife.portal:/logout"
    private const val DISCOVERY_URI = "https://dev-123456.okta.com/oauth2/default"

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
