import java.util.Comparator;

public class BookChainedComparator implements Comparator<Book> {

	@Override
	public int compare(Book bookA, Book bookB) {
		if (bookA.author.equals(bookB.author)) {
			return bookA.title.compareTo(bookB.title);
		}

		return bookA.author.compareTo(bookB.author);
	}

}
