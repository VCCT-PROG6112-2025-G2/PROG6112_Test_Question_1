package PROG6112_Question1;

import java.util.Scanner;

public class cricketer_application {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //Array Declarations
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
        
        //2D Array for scored runs data
        int[][] runs = new int[3][3]; //3 rows and 3 columns
        
        //Array for total runs scored
        int[] runsTotals = new int[3];
        
        //User input section
        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("--------------------------------------------------");
        
        for (int i = 0; i < stadiums.length; i++){
            System.out.print("Enter the number runs scored by " + batsmen[0] + " at " + stadiums[i] + ": ");
            runs[i][0] = input.nextInt();
            
            System.out.println("Enter the number runs scored by " + batsmen[1] + " at " + stadiums[i] + ": ");
            runs[i][1] = input.nextInt();
            
            System.out.println("Enter the number runs scored by " + batsmen[2] + " at " + stadiums[i] + ": ");
            runs[i][2] = input.nextInt();
        }
        
        //Display report header
        System.out.println("--------------------------------------------------");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("--------------------------------------------------");
        
        //Display runs data table
        for (int i = 0; i < stadiums.length; i++){
            System.out.println(batsmen[i] + " runs scored at " + stadiums[0] + ": " + runs[0][i]);
            System.out.println(batsmen[i] + " runs scored at " + stadiums[1] + ": " + runs[1][i]);
            System.out.println(batsmen[i] + " runs scored at " + stadiums[2] + ": " + runs[2][i]);
            System.out.print("\n");
        }
        
        //Calculate and display total runs scored
        System.out.println("--------------------------------------------------");
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("--------------------------------------------------");
        
        for (int i = 0; i < stadiums.length; i++){
            runsTotals[i] = runs[0][i] + runs[i][0];
            System.out.println(stadiums[i] + "\t\t" + runsTotals[i]);
        }
        
        //Finding stadium with most runs
        int maxRuns = runsTotals[0];
        int maxIndex = 0;
        
        for (int i = 1; i < runsTotals.length; i++){
            if (runsTotals[i] > maxRuns){
                maxRuns = runsTotals[i];
                maxIndex = i;
            }
        }
        
        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + stadiums[maxIndex]);
        System.out.println("--------------------------------------------------");
        
        input.close();
    }
    
}
