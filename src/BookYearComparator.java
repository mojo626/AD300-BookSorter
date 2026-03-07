import java.util.Comparator;

public class BookYearComparator implements Comparator<Book> {
	
	@Override
	public int compare(Book bookA, Book bookB) {
		return Integer.compare(bookA.datePublished, bookB.datePublished);
	}

}
