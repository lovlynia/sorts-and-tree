package assignment3;

//Stephanie Abundio 
//November 11 2025 
//Dr.Abdollahzadeh

import java.util.Random; 

public class sorts 
{

    public static void insertionSort(int [] x)
    {
        for(int i=1;i<x.length;i++)
        {

            int compare=x[i];
            int j=i-1;

            while(j>=0 && compare<x[j])
                {
                    x[j+1]=x[j];
                    j--;
                    
                }

                x[j+1]=compare;
            
        }

    }

  //** selection sort portion ************** */
    public static void selectionSort(int[] x)
    {
        int miniindex;

        for(int i=0;i<x.length;i++){
            miniindex=findminIndex(x, i);

            int temp=x[miniindex];
            x[miniindex]=x[i];
            x[i]=temp;
        }


    }

    //find the index of min value starting from index stIndex
    public static int findminIndex(int[] x, int sIndex){

        int miniindex=sIndex;

        for(int i=sIndex+1; i<x.length;i++){

            if(x[i]<x[miniindex]){
                miniindex=i;
            }
        }

        return miniindex;

    }


    //** merge sort portion *************** */
    public static void merge(int [] arr, int l,int mid, int h)
    {
        int ls=mid-l+1;
        int rs=h-mid;

        int[] left= new int[ls];
        int [] right= new int [rs];

        for(int x=0;x<ls;x++){
            left[x]=arr[l+x];
        }

        for(int y=0;y<rs;y++){
            right[y]=arr[mid+1+y];
        }

        int a=0; 
        int b=0;
        int c=l;

        while (a<ls && b<rs)
        {
            if (left[a]<=right[b]){
                arr[c]=left[a];
                a++;
            }
            else{
                arr[c]=right[b];
                b++;
            }

            c++;
        }

        while(a<ls){
            arr[c]=left[a];
            a++;
            c++;
        }

        while(b<rs){
            arr[c]=right[b];
            b++;
            c++;
        }

       
        


    }


    public static void mergesort(int[] arr,int l, int h)
    {
        if (l<h){
            int mid=(l+h)/2;
            mergesort(arr,l,mid);
            mergesort(arr,mid+1,h);
            merge(arr,l,mid,h);

        }

    }

    public static void quickSort(int[] arr, int low, int high) 
    {
        if (low < high) 
        {
            int index = partition(arr, low, high);

            quickSort(arr, low, index - 1);
            quickSort(arr, index + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) 
    {
        int pivot = arr[high]; 
        int i = low - 1;       

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) 
            {
                i++;
                
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static int[] genRandom()
    { 
        int [] arr = new int[1000];
        Random create = new Random(42);

        for (int i =0; i<arr.length;i++){
            arr[i]=create.nextInt(1000);
        }

        return arr; 

    }

     public static int[] genRandomkinndasorted()
    { 
        int [] arr = new int[1000];

        for (int i =0;i<arr.length;i++)
        {
            arr[i]=i;
        }

        Random create = new Random(42);
        int swap = 1000/20;

        for (int i =0; i<swap;i++){
            int x=create.nextInt(1000);
            int y=create.nextInt(1000);

            int temp=arr[x];
            arr[x]=arr[y];
            arr[y]=temp;

        }

        return arr; 

    }

   public static void printarray(int[] arr, int limit) {
    for (int i = 0; i < arr.length && i < limit; i++) {
        System.out.print(arr[i] + " ");
    }
    if (arr.length > limit) {
        System.out.print("...");
    }
    System.out.println();
}


    public static void main(String [] args)
    {

        sorts tester = new sorts();

        int[] rand= sorts.genRandom();
        int[] kindarand= sorts.genRandomkinndasorted();

        int[] copy1=rand.clone();
        int[] copy2=rand.clone();

        int[] copy3=rand.clone();
        int[] copy4=rand.clone();

        int[] copy5=rand.clone();
        int[] copy6=rand.clone();

        int[] copy7=rand.clone();
        int[] copy8=rand.clone();


        System.out.println("\n Random Array: ");
        printarray(rand,46);

        System.out.println("\n Random Sorted Array: ");
        printarray(kindarand,46);

        System.out.println("\n Insertion Sort");

        System.out.println("\nRandom: ");
        insertionSort(copy1);
        printarray(copy1, 25);

        System.out.println("\nKinda Sorted: ");
        insertionSort(copy2);
        printarray(copy2, 25);

        System.out.println("\n Selection Sort");

        System.out.println("\nRandom: ");
        selectionSort(copy3);
        printarray(copy3, 25);

        System.out.println("\nKinda Sorted: ");
        selectionSort(copy4);
        printarray(copy4, 25);

        System.out.println("\n Merge Sort");

        System.out.println("\nRandom: ");
        mergesort(copy5,0,copy5.length-1);
        printarray(copy5, 25);

        System.out.println("\nKinda Sorted: ");
        mergesort(copy6,0,copy6.length-1);
        printarray(copy6, 25);


        System.out.println("\n Quick Sort");

        System.out.println("\nRandom: ");
        quickSort(copy7,0,copy7.length-1);
        printarray(copy7, 25);

        System.out.println("\nKinda Sorted: ");
        quickSort(copy8,0,copy8.length-1);
        printarray(copy8, 25);

    }

    
}
