package com.example.myapplication

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest

object Supabase {
    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://dnuihpaogvbvfnczqbdg.supabase.co",
        supabaseKey = "sb_publishable_fdUEEtvS59QnAaa-_ouXxQ_RkH7EYOf"
    ) {
        install(Postgrest)
        install(Auth)
    }
}