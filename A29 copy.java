import java.util.Scanner;

public class A29 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int arr1[][]=new int[2][3];
    int arr2[][]=new int[2][3];
    int add[][]=new int[2][3];

   for(int i =0;i<arr1.length;i++){
     for(int j =0;j<arr1[i].length;j++){
      System.out.print("Enter the array1 "+ (i+1)+" of "+(j+1)+" element  ");
         arr1[i][j] = sc.nextInt();
   }
   }
   for(int i =0;i<arr2.length;i++){
     for(int j =0;j<arr2[i].length;j++){
          System.out.print("Enter the array2 "+ (i+1)+" of "+(j+1)+" element  ");
           arr2[i][j] = sc.nextInt();
     }
      }
  for(int i =0;i<arr1.length;i++){
     for(int j =0;j<arr1[i].length;j++){
      add[i][j]=arr1[i][j] +arr2[i][j];
   }
   }

   System.out.println("The added matrix");
   for(int i =0;i<add.length;i++){
     for(int j =0;j<add[i].length;j++){
      System.out.print( add[i][j]+" ");  
     }   System.out.println();
      }


  }
}
