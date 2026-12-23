import java.util.*;
public class Main{
public static void sort(int[] arr,int s, int m, int e)
{
    int cl=arr.length;
    int[] c = new int[cl];
    int i=s,j=m,k=s;
    while(i<m && j<e)
    {
        if(arr[i]<arr[j])
        {
            c[k]=arr[i];
            i++;
            k++;
        }
        else{
            c[k]=arr[j];
            j++;
            k++;
        }
    }
    while(i<m)
    {
        c[k]=arr[i];
        i++;
        k++;
    }
    while(j<e)
    {
        c[k]=arr[j];
        j++;
        k++;
    }
    for(int x=s;x<e;x++)
    {
        arr[x]=c[x];
    }
}
public static void merge(int[] arr,int s, int e)
{
    if(e-s==1)
    {
        return;
    }
    int m=(s+e)/2;
    merge(arr,s,m);
    merge(arr,m,e);
    sort(arr,s,m,e);
}
	public static void main(String[] args) {
		int[] arr = {5,10,1,2,4};
		merge(arr,0,arr.length);
		System.out.println(Arrays.toString(arr));
	}
}
