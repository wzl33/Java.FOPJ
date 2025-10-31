package sg.nus.iss.javaspring;

import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        int []DescNum=new int[10];
        System.out.println("Enter 10 numbers:");
        Scanner sc=new Scanner(System.in);
        for(int j=0;j<10;j++){
            DescNum[j]=sc.nextInt();
        }
        for(int j=0;j<DescNum.length;j++){
            for(int i=j+1;i<DescNum.length;i++){
                if(DescNum[i]>DescNum[j]){
                    int temp=DescNum[i];
                    DescNum[i]=DescNum[j];
                    DescNum[j]=temp;
                }
            }
        }
        for (int i : DescNum) {
            System.out.print(i + " ");
        }
    }
}
