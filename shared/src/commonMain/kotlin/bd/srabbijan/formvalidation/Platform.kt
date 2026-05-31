package bd.srabbijan.formvalidation

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform