import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Book[] books = { new Book("Atomic Habits", "James Clear", "Self-help"),
				new Book("It Ends With Us", "Colleen Hoover", "Romance"),
				new Book("The Alchemist", "Paulo Coelho", "Fiction"),
				new Book("Crime and Punishment", "Fyodor Dostoevsky", "Classic Literature"),
				new Book("Laws of Jartin", "Amro Abd Al-Hameed", "Arabic Fiction") };

		System.out.println("BEFORE SORTING");
		for (Book b : books)
			System.out.println(b);

		MergeSort.mergeSort(books, 0, books.length - 1);

		System.out.println("\nAFTER SORTING (A → Z)");
		for (Book b : books)
			System.out.println(b);

		Scanner sc = new Scanner(System.in);
		System.out.println("\nEnter a book title to search: ");
		String target = sc.nextLine();

		// Binary Search
		int binaryIndex = Search.binarySearch(books, target);

		// Linear Search
		int linearIndex = Search.linearSearch(books, target);

		System.out.println("\nSEARCH RESULTS AFTER SORTING");

		if (binaryIndex != -1)
			System.out.println("\nBinary Search: FOUND at index " + binaryIndex);
		else
			System.out.println("\nBinary Search: NOT FOUND");

		if (linearIndex != -1)
			System.out.println("\nLinear Search: FOUND at index " + linearIndex);
		else
			System.out.println("\nLinear Search: NOT FOUND");
	}
}
