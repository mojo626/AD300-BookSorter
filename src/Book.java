
public class Book implements Comparable<Book> {
	public String title;
	public String author;
	public int datePublished;

	public Book(String title, String author, int datePublished) {
		this.title = title;
		this.author = author;
		this.datePublished = datePublished;
	}

	@Override
	public String toString() {
		return title + " by " + author + ", published in " + datePublished;
	}

	@Override
	public int compareTo(Book otherBook) {
		return this.title.compareTo(otherBook.title);
	}

}
