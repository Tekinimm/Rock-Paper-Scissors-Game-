import java.util.Scanner;
import java.util.Random;

public class rpsgame {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
    
        Random random = new Random();
        
        
        System.out.println("=================================");
        System.out.println(" Java Rock Paper Scissors Game!    ");
        System.out.println("=================================");
        
        
        System.out.println("Would you like to play against Computer? (Yes/No)");
        
        
        String userdecides = scanner.nextLine();
        
        
        while (true) {
            
            // ===== SEÇENEK 1: YES =====
            if (userdecides.equalsIgnoreCase("Yes")) {
                System.out.println("Let's Play!");
                // Bu if'ten çık ve oyunu başla
                break; 
            }
            
            // ===== SEÇENEK 2: NO =====
            else if (userdecides.equalsIgnoreCase("No")) {
                System.out.println("See you next time :(");
                // Oyunu bitir, programdan tamamen çık
                scanner.close();
                return; // main() metodundan çık, program biter
            }
            
            // ===== SEÇENEK 3: GEÇERSİZ GİRİŞ (Yes/No dışında) =====
            else {
                System.out.println("Invalid choice.");
                System.out.println("Would you like to play? (Yes/No)");

                userdecides = scanner.nextLine();
                
                
                continue;
            }
        }
        
        
        boolean gameRunning = true;
        
        while (gameRunning) {
            
            
            System.out.println("\nEnter your move (Rock/Paper/Scissors): ");
            
            
            String[] choices = {"Rock", "Paper", "Scissors"};
            
            
            String usersMove = scanner.nextLine();
            
            
            if (!usersMove.equalsIgnoreCase("Rock") && 
                !usersMove.equalsIgnoreCase("Paper") && 
                !usersMove.equalsIgnoreCase("Scissors")) {
                
                System.out.println("Invalid choice. Please enter Rock, Paper, or Scissors.");
                
                continue;
            }
            
            
            
            String gpuChoice = choices[random.nextInt(choices.length)];
            
            System.out.println("Computer choice: " + gpuChoice);
            
            
            if (usersMove.equalsIgnoreCase(gpuChoice)) {
                System.out.println("It's a tie!");
            }
            
            
            else if (usersMove.equalsIgnoreCase("Rock") && gpuChoice.equalsIgnoreCase("Scissors")) {
                System.out.println("You win! Rock beats Scissors!");
            }
            
            
            else if (usersMove.equalsIgnoreCase("Paper") && gpuChoice.equalsIgnoreCase("Rock")) {
                System.out.println("You win! Paper beats Rock!");
            }
            
            
            else if (usersMove.equalsIgnoreCase("Scissors") && gpuChoice.equalsIgnoreCase("Paper")) {
                System.out.println("You win! Scissors beats Paper!");
            }
            
            
            else {
                System.out.println("You lose! Better luck next time!");
            }
            
            
            System.out.println("\nWould you like to play again? (Yes/No)");
            String again = scanner.nextLine();
            
            
            if (again.equalsIgnoreCase("Yes")) {
                
                continue;
            } 
            else if (again.equalsIgnoreCase("No")) {
                
                System.out.println("See you next time :(");
                gameRunning = false; 
            }
            else {
                
                System.out.println("Invalid choice. Exiting game...");
                gameRunning = false;
            }
        }
        
        
        scanner.close();
        System.out.println("Game ended. Goodbye!");
    }
}