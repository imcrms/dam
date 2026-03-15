package dam.exer_vl

class PhysicalBook(
    title: String,
    author: String,
    publicationYear: Int,
    availableCopies: Int,
    val weight: Int,
    val hasHardcover: Boolean = true
) : Book(title, author, publicationYear, availableCopies) {

    override fun getStorageInfo(): String {
        val hardcover: String
        if (hasHardcover) {
            hardcover = "Yes"
        } else {
            hardcover = "No"
        }
        return "Physical book: ${weight}g, Hardcover: $hardcover"     }
}
