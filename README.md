# Rock Paper Scissors Game

A simple console-based Rock Paper Scissors game built with Java. Play against the computer in this classic game with input validation and error handling.

## Features

✅ **Play Against Computer** - Challenge the AI opponent  
✅ **Input Validation** - Only accepts Rock, Paper, or Scissors  
✅ **Win/Loss Detection** - Automatic game result calculation  
✅ **Play Multiple Rounds** - Keep playing until you decide to quit  
✅ **User-Friendly Interface** - Clear menu and messages  
✅ **Error Handling** - Graceful handling of invalid inputs  

## How to Run

### Prerequisites
- Java Development Kit (JDK) installed
- Terminal or Command Prompt

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/Jäger/Rock-Paper-Scissors-Game.git
   cd Rock-Paper-Scissors-Game
   ```

2. **Compile the Java file**
   ```bash
   javac rpsgame.java
   ```

3. **Run the game**
   ```bash
   java rpsgame
   ```

## How to Play

1. When the game starts, you'll be asked if you want to play (Yes/No)
2. Enter your move: **Rock**, **Paper**, or **Scissors**
3. The computer makes a random choice
4. The winner is announced based on classic RPS rules:
   - **Rock beats Scissors**
   - **Scissors beats Paper**
   - **Paper beats Rock**
   - **Same choice = Tie**
5. Choose to play again or exit

## Game Rules

```
Rock     ✂️ beats Scissors
Scissors ✂️ beats Paper
Paper    ✂️ beats Rock
```

## Example Gameplay

```
=================================
 Java Rock Paper Scissors Game!    
=================================
Would you like to play against Computer? (Yes/No)
Yes
Let's Play!

Enter your move (Rock/Paper/Scissors): 
Rock
Computer choice: Scissors
You win! Rock beats Scissors!

Would you like to play again? (Yes/No)
No
See you next time :(
```

## Code Structure

- **`main()`** - Main game loop and user interaction
- **Input Validation** - Checks for valid moves (Rock/Paper/Scissors)
- **Game Logic** - Determines winner based on game rules
- **Replay System** - Allows multiple rounds without restarting

### Key Concepts Used

- Scanner for user input
- Random for computer choice
- While loops for game control
- If-else statements for game logic
- String comparison with `equalsIgnoreCase()`
- Break/Continue/Return statements for flow control

## Error Handling

The game handles:
- ❌ Invalid initial choice (Yes/No)
- ❌ Invalid move input (not Rock/Paper/Scissors)
- ❌ Invalid replay choice

## Learning Objectives

This project teaches:
- Java loops (while)
- Conditional statements (if-else, switch)
- User input handling (Scanner)
- String comparison and manipulation
- Random number generation
- Flow control (break, continue, return)
- Basic game logic

## Future Enhancements

Possible improvements:
- Keep track of wins/losses score
- Best of 3/5 rounds mode
- Difficulty levels
- GUI version using Swing/JavaFX
- Multiplayer mode (Player vs Player)
- Statistics and game history

## Limitations

- Console-based only (no GUI)
- Single player vs computer only
- No persistent game history

## Author

Created by **Jäger**

## License

This project is open source and available for educational purposes.

---

**Enjoy the game! 🎮**
