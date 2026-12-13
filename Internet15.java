import java.util.Scanner;
public class Internet15 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      double[] testResult = new double[5];
      int failedCount = 0;
      
      for(int i = 0; i < 5; i++){
        System.out.print("Test # " + (i+1) + " (Mbps): ");
        testResult[i] = sc.nextDouble();
        if (testResult[i] == 0) {
            failedCount++;
        }
      }
      System.out.println("Failed count: " + failedCount);
    
    double avarages = calculateAvarage(testResult, failedCount);

    String status = determineStatus(avarages);

    System.out.println("Avarage speed: " + avarages + "Mbps");
    System.out.println("Status " + status);
    }

    public static double calculateAvarage(double[] testResult, int  failedCount){
        double total = 0;
        int succesCount = testResult.length - failedCount;

        for (double value : testResult){
            total += value;
        }
        if (succesCount == 0) {
            return 0;
        }
        return total / succesCount;
    }
    public static String determineStatus(double calculateAvarage){
        if (calculateAvarage >= 20) {
            return "acceptable";
        }
        else{
            return "not acceptable";
        }
    }
    
    
    
}