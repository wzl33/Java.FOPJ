package sg.nus.iss.javaspring;

import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {
        double[] Sales =new double[12];

        for (int i = 0; i<Sales.length; i++){
        System.out.println("Enter the "+(i+1)+"th mouths record");
        Scanner sc = new Scanner(System.in);
        Sales[i] = sc.nextDouble();
        }
        double temp=0;
        int mouth=0;
        for (int i=0;i<Sales.length;i++){
            for (int j=i+1;j<Sales.length;j++){
                if(Sales[i]>Sales[j]){
                    temp=Sales[i];
                    mouth=i;
                }
                else{
                    temp=Sales[j];
                    mouth=j;
                }

            }
        }
        System.out.println("The Max sales: "+temp+" The mouth is the "+(mouth+1)+"th");
        double temp1=0;
        int mouth1=0;
        for (int i=0;i<Sales.length;i++){
            for (int j=i+1;j<Sales.length;j++){
                if(Sales[i]<Sales[j]){
                    temp1=Sales[i];
                    mouth1=i;
                }
                else{
                    temp1=Sales[j];
                    mouth1=j;
                }

            }
        }
        System.out.println("The min sales: "+temp1+" The mouth is the "+(mouth1+1)+"th");
    double sum=0;
    for (int i=0;i<Sales.length;i++){
        sum+=Sales[i];
    }
    System.out.println("the total sales is "+sum+" the average sales is "+sum/Sales.length);
    }
}
