import java.util.Comparator;

public class BookAuthorComparator implements Comparator<Book> {
	
	@Override
	public int compare(Book bookA, Book bookB) {
		return bookA.author.compareTo(bookB.author);
	}

}
