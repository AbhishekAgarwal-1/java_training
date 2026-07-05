package assignment_3_7;


	import java.util.Scanner;

	public class Even_nums {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the size of the array: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];

	        System.out.println("Enter " + n + " elements:");

	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.println("Even numbers are:");

	        for (int i = 0; i < n; i++) {
	            if (arr[i] % 2 == 0) {
	                System.out.print(arr[i] + " ");
	            }
	        }

	        sc.close();
	    }
	}


