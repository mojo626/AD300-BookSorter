import java.util.Comparator;

public class BookYearComparator implements Comparator<Book> {
	
	@Override
	public int compare(Book bookA, Book bookB) {
		//Sorty year with newer books first
		return Integer.compare(bookB.datePublished, bookA.datePublished);
	}

}
