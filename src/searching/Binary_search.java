package searching;

public class Binary_search {
public static void main(String[] args) {
	int a[]= {12,34,56,78,91,111,200};
	binarySearch(a,78);
}
public static void binarySearch(int[] a,int v) {
	int l=0,h=a.length-1;
	while(l<h) {
		int mid=(l+h)/2;
		if(a[mid]==v) {
			System.out.println("The value found at index "+mid);
			return;
		}
		else if(a[mid]<v)
			l=mid+1;
		else
			h=mid-1;
	}
	System.out.println("The value is not found");
}
}
