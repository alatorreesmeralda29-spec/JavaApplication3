import java.util.Random; // Needed for the Random class

/**

   This class simulates rolling a pair of dice 10,000 times and counts the
   number of times doubles of are rolled for    each different pair of 
   doubles.

*/

public class DiceSimulation

{

   public static void main(String[] args)
   {
        
        final int NUMBER = 10000; // Number of dice rolls
          
        // A random number generator used in
        // simulating the rolling of dice
        
        Random generator = new Random();
          
        int die1Value;// Value of the first die
        int die2Value;// Value of the second die
        int count = 0;// Total number of dice rolls
        int snakeEyes = 0;// Number of snake eyes rolls
        int twos = 0;// Number of double two rolls
        int threes = 0;// Number of double three rolls
        int fours = 0;// Number of double four rolls
        int fives = 0;// Number of double five rolls
        int sixes = 0;// Number of double six rolls
          
        // TASK #1 Enter your code for the algorithm here
        
        //Run the while loop till count less than NUMBER
        while(count < NUMBER){
          
            // Get the value of the first die by “rolling” the first die
            die1Value = 1 + generator.nextInt(6);
            
            // Get the value of the second die by “rolling” the second die
            die2Value = 1 + generator.nextInt(6);
            
            // If the value of the first die is the same as the value of the second die
            if(die1Value == die2Value){
                
                // If value of first die is 1
                switch (die1Value) {
                    case 1:
                        // Increment the number of times snake eyes were rolled
                        ++snakeEyes;
                        break;
                    case 2:
                        // Increment the number of times twos were rolled
                        ++twos;
                        break;
                    case 3:
                        // Increment the number of times threes were rolled
                        ++threes;
                        break;
                    case 4:
                        // Increment the number of times fours were rolled
                        ++fours;
                        break;
                    case 5:
                        // Increment the number of times fives were rolled
                        ++fives;
                        break;
                    case 6:
                        // Increment the number of times sixes were rolled
                        ++sixes;
                        break;
                    default:
                        break;
                }
                
            }
            
            
            // Increment the number of times the dice were rolled
            ++count;
        }
        
        
        
        // Display the results
        System.out.println ("You rolled snake eyes " + snakeEyes + " out of " + count + " rolls.");
        
        System.out.println ("You rolled double twos " + twos + " out of " + count +" rolls.");
          
        System.out.println ("You rolled double threes " + threes + " out of " + count + " rolls.");
          
        System.out.println ("You rolled double fours " + fours + " out of " + count + " rolls.");
          
        System.out.println ("You rolled double fives " + fives + " out of " + count + " rolls.");
          
        System.out.println ("You rolled double sixes " + sixes + " out of " + count + " rolls.");
        
   }

}
