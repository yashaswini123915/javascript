import java.io.*;
import java.util.*;

// The interface provided by the problem description
interface AdvancedArithmetic {
    int divisor_sum(int n);
}

// Your implementation class (non-public as required)
class MyCalculator implements AdvancedArithmetic {
    @Override
    public int divisor_sum(int n) {
        int sum = 0;
        // Efficient loop running up to the square root of n
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                if (i * i != n) {
                    sum += n / i;
                }
            }
        }
        return sum;
    }
}

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            
            MyCalculator myCalculator = new MyCalculator();
            
            // Print the required interface implementation line
            System.out.print("I implemented: ");
            ImplementedInterfaceNames(myCalculator);
            
            // Print the divisor sum result
            System.out.println(myCalculator.divisor_sum(n));
        }
        sc.close();
    }
    
    /* 
     * This method dynamically reads and prints the interface names implemented by the class,
     * which matches standard platform verification checks for this specific problem.
     */
    static void ImplementedInterfaceNames(Object o) {
        Class[] theInterfaces = o.getClass().getInterfaces();
        for (int i = 0; i < theInterfaces.length; i++) {
            String interfaceName = theInterfaces[i].getName();
            System.out.println(interfaceName);
        }
    }
}
