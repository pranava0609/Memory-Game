

public class MemoryGame
{
  public static void main(String[] args) {


    // TO DO: Create the "memory strings" - an array of at least 4 single character  
    String memorystring [] = {"A","B","C","D"};




   MemoryGameGUI game = new MemoryGameGUI();
        game.createBoard(3, true);


        // Variables to track score and rounds
        int score = 0;
        int rounds = 0;
        boolean keepPlaying = true;


        // 2. Play the game until user wants to quit
        while (keepPlaying) {
           
            // Increment the round counter
            rounds++;


            // 3. Call RandomPermutation to create a random sequence
            // Assuming the method is static and named 'next' based on standard curriculum
            String[] randomSeq = RandomPermutation.next(memorystring);


            // 4. Play one sequence with a .5 second delay
            String guess = game.playSequence(randomSeq, 0.5);


            // 5. If the guess is not null, determine a match
            if (guess != null) {


                // Cleanup the guess - replace commas and spaces
                String cleanGuess = guess.replace(",", "").replace(" ", "");


                // Flag to track if the match is perfect
                boolean matched = true;


                // 6. Iterate to determine if all elements match
                // First check: are they the same length?
                if (cleanGuess.length() != randomSeq.length) {
                    matched = false;
                } else {
                    // Loop through the array and compare with the string characters
                    for (int i = 0; i < randomSeq.length; i++) {
                        // Get the single letter from the cleaned guess string
                        String currentLetter = cleanGuess.substring(i, i + 1);
                       
                        // Compare it to the random sequence array element
                        if (!currentLetter.equals(randomSeq[i])) {
                            matched = false;
                            break; // Stop checking if we find a mistake
                        }
                    }
                }


                // Signal match or try again
                if (matched) {
                    game.matched();
                    score++; // Increase score
                } else {
                    game.tryAgain();
                }
            }


            // 7. Ask if user wants to play another round
            keepPlaying = game.playAgain();
        }


        // When done playing, show score and end the game
        game.showScore(score, rounds);
        game.quit();
    }
}
