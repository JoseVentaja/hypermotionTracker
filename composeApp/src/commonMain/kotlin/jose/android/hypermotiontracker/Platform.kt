package jose.android.hypermotiontracker

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform