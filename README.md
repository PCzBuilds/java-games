# NumberFool

A simple command-line number-guessing game written in Java.

## How to Play

The game picks a secret number between 1 and 100 (currently fixed at 55). Your goal is to guess it.

After each guess, the game tells you whether to go up or down:
- **"A fool in the Basement. Go upstairs!"** — your guess was too low
- **"A fool in the attic. Come downstairs!"** — your guess was too high

Keep guessing until you land on the right number. When you do, you'll see:
> Smart as a fox! You got it!

## How to Run

Make sure you have Java installed (`java -version` to check), then:

```bash
javac NumberFool.java
java NumberFool
```

Enter your guess when prompted and press Enter.

## Author

PCzBuilds

## Version

NumberFool v1.0
