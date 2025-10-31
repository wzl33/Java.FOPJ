package sg.nus.iss.javaspring;

import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        //0.input marks of every student
        //extra :custom the class size
        int a,b;
        System.out.print("Enter number of students:");
        Scanner students=new Scanner(System.in);
        a=students.nextInt();
        System.out.print("Enter number of class:");
        Scanner classes=new Scanner(System.in);
        b=classes.nextInt();
        int[][] Allstudents = new int[a][b];
        for (int i=0;i<Allstudents.length;i++) {
            for (int j = 0; j < Allstudents[i].length; j++) {
                System.out.print("the "+(i+1)+"th student, "+(j+1)+"th subject:");
                Scanner sc = new Scanner(System.in);
                Allstudents[i][j] = sc.nextInt();
            }
        }
        double sum=0;
        //1.Compute the total marks obtained by each student.
        for (int i=0;i<Allstudents.length;i++) {
            for (int j = 0; j < Allstudents[i].length; j++) {
                sum+=Allstudents[i][j];
            }
            System.out.println("The sum marks of "+(i+1)+"th student is: "+sum);
            sum=0;
        }
        //2.Compute the class average (and standard deviation* - optional) of Marks for each subject.
        double average=0;
        double variance=0;
        double squaredDiffSum = 0;
        for (int j=0;j<Allstudents[0].length;j++) {
                squaredDiffSum = 0;
                sum=0;
                average=0;
            for (int i=0;i<Allstudents.length;i++) {
                sum += Allstudents[i][j];
                average=sum/Allstudents.length;
            }
            for (int i=0;i<Allstudents.length;i++) {
                squaredDiffSum += Math.pow(Allstudents[i][j] - average, 2);
            }
            variance = squaredDiffSum / (Allstudents[0].length+1);
            System.out.println("the avg of the "+(j+1)+ "th subject is:"+average);
            System.out.println("the Standard Deviation of the "+(j+1)+ "th subject is:"+Math.sqrt(variance));


        }
        //3.Compute the average marks for each student for all subjects.
        for (int i=0;i<Allstudents.length;i++) {
            sum=0;
            average=0;
            for (int j=0;j<Allstudents[0].length;j++) {
                sum += Allstudents[i][j];
                average=sum/Allstudents[0].length;
            }
            System.out.println("the avg of the "+(i+1)+ "th student is:"+average);

        }
    }
}
