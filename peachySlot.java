import java.util.Scanner;
import java.util.Random;
class peachySlot {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       // declare variables

        int balance = 100;
        int bet = 0;
        int payout = 0;

        String[] row;
        String cash;
        String playAgain;
        boolean jackpot = false;

       //display welcome messages
       System.out.println("************************");
       System.out.println("Welcome to Peachy Slots!");
       System.out.println("Symbols: 🍒 🍉 🍋 🍑 ⭐️");
       System.out.println("************************");

       System.out.println("Balance: " + balance);

       // play if balance > 0
       while(balance > 0) {

        // enter bet amount
       System.out.println("Enter your bet amount here: ");
       bet = scanner.nextInt();
       scanner.nextLine();

       // verify if bet > balance
       if(bet > balance){
        System.out.println("Not enough credits.");
        continue;
       } else if (bet <= 0){
        System.out.println("Bet must be greater than 0.");
        continue;
       } else {
        // subtract bet from balance
        balance = balance - bet;
        
       }

       payout = payout + bet;
       
       // spin row
       System.out.println("Spinning......");
       row = spinRow();

       //print row
       System.out.println("|" + row[0] + "|" + row[1] + "|" + row[2] + "|");


       // Get Payout
       payout = getPayout(row, bet);
       if(payout > 0){
        System.out.println("Jackpot!");
        jackpot = true;
        System.out.println("You won $" + payout);
        balance = balance + payout;
        System.out.println("Your new balance is: $" + balance);
       }

       if(jackpot){
        //ask to play again
        System.out.println("**********************************");
       System.out.print("Would you like to cash out?(yes/no): ");
       cash = scanner.nextLine().toLowerCase();

       if(cash.equals("yes")){
        cashOut(balance, payout);
        System.out.println("**************************************");
        System.out.print("Would you like to play again? (yes/no): ");
        playAgain = scanner.nextLine().toLowerCase();
        if(playAgain.equals("no")){
            System.out.println("*******************");
            System.out.println("Thanks for playing!");
            System.out.println("*******************");
          break;  
        }
       } else if (cash.equals("no")) {
        jackpot = false;
        continue;
       }
       }
       
    };
       
       //display exit message

        scanner.close();
    }

        static String[] spinRow(){


            String[] symbols = {"🍒", "🍉", "🍋", "🍑", "⭐️"};
            String[] row = new String[3];

            Random random = new Random();
            

            for(int i = 0; i < 3; i++){
                row[i] = symbols[random.nextInt(symbols.length)];
            }


            return row;
        }
        static int getPayout(String[] row, int bet){

            if(row[0] == row[1] && row[0] == row[2]){
                return switch (row[0]) {
                    case "🍒" -> bet * 3;
                    case "🍉" -> bet * 4;
                    case "🍋" -> bet * 5;
                    case "🍑" -> bet * 10;
                    case "⭐️" -> bet * 20;
                    default -> 0;
        };
    } else if(row[1] == row[2]){
                return switch (row[0]) {
                    case "🍒" -> bet * 3;
                    case "🍉" -> bet * 4;
                    case "🍋" -> bet * 5;
                    case "🍑" -> bet * 10;
                    case "⭐️" -> bet * 20;
                    default -> 0;
                };
            }
        return 0; 
        }

        static int cashOut(int balance, int payout){
            balance = balance + payout;
            System.out.println("Congratulations! Here is your cash out: " + balance);
            return 0;
        }
    }
