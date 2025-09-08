package basicprograms;

import java.util.Arrays;

public class Sorting {
	public static void main(String[] args) {
		int a[]= {4,2,1,5,3};
		System.out.println("Arrays before sorting"+Arrays.toString(a));
		int n=a.length;
		for(int i=0;i<n-1;i++) {//num of passes
			for(int j=0;j<n-1;j++)//iterations in each pass
			{
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
				System.out.println("Arrays after sorting"+Arrays.toString(a));
			
		
		}
}
