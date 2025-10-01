package com.sboyx.ultimate_music.ui.localization

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import java.util.*

@Composable
fun LocalizationProvider(): LocalizationProvider {
    val context = LocalContext.current
    
    return remember {
        LocalizationProvider(context)
    }
}

class LocalizationProvider(private val context: android.content.Context) {
    var currentLanguage by mutableStateOf("en")
        private set
    
    fun setLanguage(language: String) {
        currentLanguage = language
        val locale = when (language) {
            "my" -> Locale("my", "MM")
            else -> Locale.ENGLISH
        }
        
        val config = android.content.res.Configuration(context.resources.configuration)
        config.setLocale(locale)
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
    }
    
    fun getString(key: String): String {
        return when (currentLanguage) {
            "my" -> getMyanmarString(key)
            else -> getEnglishString(key)
        }
    }
    
    private fun getEnglishString(key: String): String {
        return when (key) {
            "app_name" -> "Ultimate Music"
            "welcome_back" -> "Welcome Back"
            "sign_in_to_continue" -> "Sign in to continue"
            "email" -> "Email"
            "password" -> "Password"
            "sign_in" -> "Sign In"
            "forgot_password" -> "Forgot Password?"
            "dont_have_account" -> "Don't have an account?"
            "sign_up" -> "Sign Up"
            "create_account" -> "Create Account"
            "sign_up_to_get_started" -> "Sign up to get started"
            "display_name" -> "Display Name"
            "confirm_password" -> "Confirm Password"
            "home" -> "Home"
            "recent" -> "Recent"
            "profile" -> "Profile"
            "discover_music" -> "Discover Music"
            "search_online" -> "Search Online"
            "your_music_library" -> "Your Music Library"
            "no_music_found" -> "No music found"
            "recently_played" -> "Recently Played"
            "clear_all" -> "Clear All"
            "no_recent_tracks" -> "No recent tracks"
            "settings" -> "Settings"
            "language" -> "Language"
            "app_version" -> "App Version"
            "rate_app" -> "Rate App"
            "logout" -> "Logout"
            "search_music" -> "Search Music"
            "search_for_songs" -> "Search for songs, artists, albums..."
            "search" -> "Search"
            "cancel" -> "Cancel"
            "english" -> "English"
            "myanmar" -> "မြန်မာ"
            else -> key
        }
    }
    
    private fun getMyanmarString(key: String): String {
        return when (key) {
            "app_name" -> "အာလ်တီမိတ် မြူးဇစ်"
            "welcome_back" -> "ပြန်လည်ကြိုဆိုပါတယ်"
            "sign_in_to_continue" -> "ဆက်လက်လုပ်ဆောင်ရန် အကောင့်ဝင်ပါ"
            "email" -> "အီးမေးလ်"
            "password" -> "စကားဝှက်"
            "sign_in" -> "အကောင့်ဝင်ပါ"
            "forgot_password" -> "စကားဝှက်မေ့သွားပါသလား?"
            "dont_have_account" -> "အကောင့်မရှိသေးပါသလား?"
            "sign_up" -> "အကောင့်ဖွင့်ပါ"
            "create_account" -> "အကောင့်ဖွင့်ပါ"
            "sign_up_to_get_started" -> "စတင်ရန် အကောင့်ဖွင့်ပါ"
            "display_name" -> "အမည်"
            "confirm_password" -> "စကားဝှက်အတည်ပြုပါ"
            "home" -> "ပင်မ"
            "recent" -> "လတ်တလော"
            "profile" -> "ကိုယ်ရေးကိုယ်တာ"
            "discover_music" -> "ဂီတရှာဖွေပါ"
            "search_online" -> "အွန်လိုင်းရှာဖွေပါ"
            "your_music_library" -> "သင့်ဂီတစာကြည့်တိုက်"
            "no_music_found" -> "ဂီတမတွေ့ပါ"
            "recently_played" -> "လတ်တလောဖွင့်ကြည့်ခဲ့သော"
            "clear_all" -> "အားလုံးရှင်းလင်းပါ"
            "no_recent_tracks" -> "လတ်တလောဖွင့်ကြည့်ခဲ့သော ဂီတမရှိပါ"
            "settings" -> "ဆက်တင်များ"
            "language" -> "ဘာသာစကား"
            "app_version" -> "အက်ပ်ဗားရှင်း"
            "rate_app" -> "အက်ပ်ကိုအဆင့်သတ်မှတ်ပါ"
            "logout" -> "အကောင့်ထွက်ပါ"
            "search_music" -> "ဂီတရှာဖွေပါ"
            "search_for_songs" -> "သီချင်း၊ အနုပညာရှင်၊ အယ်လ်ဘမ်များကို ရှာဖွေပါ..."
            "search" -> "ရှာဖွေပါ"
            "cancel" -> "ပယ်ဖျက်ပါ"
            "english" -> "English"
            "myanmar" -> "မြန်မာ"
            else -> key
        }
    }
}
