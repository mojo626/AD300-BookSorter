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


		library.add(a);
		library.add(b);
		library.add(c);
		library.add(d);


		Collections.sort(library);

		for (Book book : library) {
			System.out.println(book);
		}

    }
}
