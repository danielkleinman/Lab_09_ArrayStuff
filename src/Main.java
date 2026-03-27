import java.util.Random;
import java.util.Scanner;

public static double getAverage(int values[]){
    double sum = 0;
    for (int i = 0; i < values.length; i++){
        sum += values[i];
    }
    double avg =  sum/values.length;
    return avg;
}

public static void main(String args[]){
    int[] dataPoints = new int[100];
    Random gen = new Random();
    int num = 0;
    for(int i = 0; i < dataPoints.length; i++){
        num =  gen.nextInt(dataPoints.length);
        dataPoints[i] = num;
    }
    System.out.println(Arrays.toString(dataPoints));

    for(int i = 0; i < dataPoints.length; i++) {
        System.out.print("| " + dataPoints[i] + " ");
        if(i == dataPoints.length - 1){
            System.out.println("|");
        }
    }

    int sum = 0;
    double avg = 0;
    for(int i = 0; i < dataPoints.length; i++){
        sum += dataPoints[i];
    }
    avg = (double) sum /dataPoints.length;

    System.out.println("The sum of the data is: " + sum);
    System.out.println("The average of the data is: " + avg);

    Scanner in = new Scanner(System.in);

    int val = SafeInput.getRangedInt(in, "Enter an integer to find in the values", 1, 100);

    int numFound = 0;
    for(int i = 0; i < dataPoints.length; i++){
        if(dataPoints[i] == val){
            System.out.println("[" + (numFound + 1) + "] Number " + dataPoints[i] + " found at index " + i + ".");
            numFound++;
        }
    }
    System.out.println("The amount of times the number was found is " + numFound + "!");

    val = SafeInput.getRangedInt(in, "Enter an integer to find in the values", 1, 100);
    numFound = 0;
    int i;
    for(i = 0; i < dataPoints.length; i++){
        if(dataPoints[i] == val){break;}
    }
    System.out.println("The value " + val + " found at array index " + i + "!");

    int maxVal = dataPoints[0];
    int minVal = dataPoints[0];
    for(i =  0; i < dataPoints.length; i++){
        if (dataPoints[i] > maxVal){maxVal = dataPoints[i];}
        if (dataPoints[i] < minVal){minVal = dataPoints[i];}
    }
    System.out.println("The maximum value is: " + maxVal);
    System.out.println("The minimum value is: " + minVal);

    System.out.println("Average of data points is: " + getAverage(dataPoints));
}