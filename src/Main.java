import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Main {
    public static void main(String[] args) {
		List<Book> library = new ArrayList<>();

		Book a = new Book("A Tale of Two Cities", "Charles Dickens", 1859);
		Book b = new Book("The Little Prince", "Antoine de Saint-Exupéry", 1943);
		Book c = new Book("The Alchemist", "Paulo Coelho", 1958);
		Book d = new Book("Harry Potter and the Philosopher's Stone", "J. K. Rowling", 1997);
		Book e = new Book("Harry Potter and the Chamber of Secrets", "J. K. Rowling", 1998);


		library.add(a);
		library.add(b);
		library.add(c);
		library.add(d);
		library.add(e);


		//Sort by default compare method (title)
		Collections.sort(library);

		System.out.println("Sorted by title: ");
		for (Book book : library) {
			System.out.println(book);
		}
		System.out.println();

		//Sort by author
		BookAuthorComparator authorComparator = new BookAuthorComparator();

		Collections.sort(library, authorComparator);

		System.out.println("Sorted by author: ");
		for (Book book : library) {
			System.out.println(book);
		}
		System.out.println();

		//Sort by year
		BookYearComparator yearComparator = new BookYearComparator();

		Collections.sort(library, yearComparator);

		System.out.println("Sorted by year: ");
		for (Book book : library) {
			System.out.println(book);
		}
		System.out.println();

		//Sort by chained title and author comparator
		BookChainedComparator chainedComparator = new BookChainedComparator();

		Collections.sort(library, chainedComparator);

		System.out.println("Sorted by author and title: ");
		for (Book book : library) {
			System.out.println(book);
		}
    }
}
