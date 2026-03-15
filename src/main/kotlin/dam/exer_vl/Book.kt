package dam.exer_vl

abstract class Book(
    val title: String,
    val author: String,
    val publicationYear: Int,
    availableCopies: Int
) {

    var availableCopies = availableCopies
        set(value) {
            if (value >= 0) {
                field = value
                if (value == 0){
                    println("Warning: Book is now out of stock!")
                }
            }
        }

    val publicationEra: String
        get() = when {
            publicationYear < 1980 -> "Classic"
            publicationYear <= 2010 -> "Modern"
            else -> "Contemporary"
        }

    init {
        println("Book '$title' by $author has been added to the library.")
    }

    abstract fun getStorageInfo(): String

    override fun toString(): String {
        return "Title: $title, Author: $author, Era: $publicationEra, Available: $availableCopies copies"
    }
}