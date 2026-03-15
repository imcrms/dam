package dam.exer_vl

class Library(val name: String) {
    private val books = mutableListOf<Book>()

    fun addBook(book: Book) {
        books.add(book)
    }

    fun borrowBook(title: String) {
        val book = books.find { it.title == title }

        if (book != null && book.availableCopies > 0) {
            book.availableCopies--
            println("Burrowed '$title'. Number of copies available: ${book.availableCopies}")
        } else {
            println("'$title' was not found.")
        }
    }

    fun returnBook(title: String) {
        val book = books.find { it.title == title }

        if (book != null) {
            book.availableCopies++
            println("Returned '$title'. Number of copies available: ${book.availableCopies}")
        }
    }

    fun showBooks() {
        println("\n...... Entire Library ......")
        books.forEach { println(it) }
    }

    fun searchByAuthor(author: String) {
        val results = books.filter { it.author == author }
        if (results.isNotEmpty()) {
            results.forEach { println("- ${it.title} (${it.publicationEra})") }
        } else {
            println("No books found for this author.")
        }
    }
}
