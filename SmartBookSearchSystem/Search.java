public class Search {

	public static int binarySearch(Book[] arr, String target) {
		int left = 0, right = arr.length - 1;

		while (left <= right) {
			int mid = (left + right) / 2;
			int comparison = arr[mid].getTitle().compareToIgnoreCase(target);

			if (comparison == 0)
				return mid;

			if (comparison < 0)
				left = mid + 1;
			else
				right = mid - 1;
		}
		return -1;
	}

	public static int linearSearch(Book[] arr, String target) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].getTitle().equalsIgnoreCase(target))
				return i;
		}
		return -1;
	}
}
