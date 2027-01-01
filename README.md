# Welcome to COMP 2522

## What is this?

You can think of it as our textbook. As we examine the language we will pull examples from here.

This project contains examples of the OOP and Java concepts we will talk about. There is quite a lot that I do not
have time to cover in lecture or lab, but it is still mandatory reading that reinforces our discussions.

There are some 246 files in 38 topics plus a partial test suite. By the end of the term you
will have studied most of them. These are all things you need to know for industry.

## How should you use it?

1. During lectures I will open some files from this repository.
2. After each lecture I will assign reading from it. **Reading code is a really important skill,
   and you develop this skill by (you guessed it!) reading code.**
3. Before each lab quiz, review the topics we have covered. Each quiz covers the previous week's topics and readings. Some quizzes require you to execute or examine code in this repo.

## How do you study a Java file?

Not by skimming it. Skimming doesn't really teach you anything, but it "kinda sorta" feels like studying, which
is not an effective use of your limited time at all.

1. Read the Javadoc at the top. What is this class *for*?
2. Run it, if it has a `main` method.
3. Compare what is printed with the code that printed it. Read it line by line.
4. Read the file top to bottom and, out loud, **describe exactly what each line does** using
   the language of computing. Name the class, the instance variables, the
   constructors, the methods. In each method, name the control structures, the
   data types, the objects, and the methods being called.
5. Ask what each class, method, and block is *trying to achieve*. Don't just focus on what it
   does, you must also consider what it is for.
6. Now change something in `main`, and **predict the output before you run it**.
7. Were you right?

Step 6 is the step that really matters, to be honest. Prediction is how you apply what you are learning!

## Running things

There is no single main point of entry. Most of the files are independent and contain their own main method.

| What | How |
|---|---|
| Run a sample in IntelliJ | green arrow beside its `main` method |
| Run the test suite (command line) | `./gradlew test` |
| Check the whole repository (command line) | `./gradlew courseCheck` |

On Windows use `.\gradlew.bat` instead of `./gradlew`.

`courseCheck` runs the tests plus Checkstyle, PMD, SpotBugs and JaCoCo over
every sample and leaves reports in `build/reports/`. They are there so you can see what a clean report looks like before you
start producing messy ones.

### About the reports

The code here compiles with **zero compiler warnings** and is close to clean
under Checkstyle. The violations that remain are **deliberate**. They fall into four groups:

- Files where the flagged thing *is* something I want you to know about, i.e., `operators/OperatorPrecedence`
  is reported for magic numbers
- Files that demonstrate a bad practice on purpose, i.e.,  `exceptions/DontDoThis` and `innerClasses/ShadowingDemo`
- Methods in `innerClasses` that are "too long" (an acceptable case because they contain local class
  definitions)
- `main` methods with more than 20 statements, because I want the demonstration to be easy to understand.

## The topics

This is roughly the order in which we meet them. The week is the week of the **lecture**
whose weekly summary lists the topic as reading. Some topics are spread over more than one week:

| Topic | Week | Topic | Week |
|---|---|---|---|
| `helloWorld` | 1 | `printingAndConcatenation` | 1 |
| `dataTypes` | 1 | `controlStatements` | 1 |
| `numbers` | 1, 3 | `operators` | 1 |
| `name` | 2 | `students` | 2 |
| `books` | 2, 4 | `geometry` | 2, 3, 4 |
| `dice` | 2 | `scanner` | 2, 8 |
| `banking` | 3, 4 | `strings` | 3 |
| `javafx` | 3 | `decimalformat` | 4 |
| `numberformat` | 4 | `variableLength` | 4 |
| `randomWalker` | 4 | `arrays` | 5 |
| `arraylist` | 5, 9 | `maps` | 5, 9 |
| `dataStructures` | 5, 9, 10, 11 | `enums` | 5 |
| `staticModifier` | 5 | `interfaces` | 5, 7, 11 |
| `inheritance` | 6, 7 | `finalUsage` | 7 |
| `exceptions` | 8 | `fileIO` | 8 |
| `serializing` | 8 | `commandLineArgs` | 8 |
| `sorting` | 9, 12 | `innerClasses` | 10 |
| `iterators` | 10 | `generics` | 11, 12 |
| `streams` | 12 | `pigLatin` | any |

## The tests

`src/test/java` contains a JUnit 5 suite covering ten of the classes here. **Read
it as well and run it.** It is a worked example that demonstrates the conventions your own
labs must employ from Lab 02 onward:

- One logical assertion per test method (just like Python's pytests)
- Every test named for the partition or boundary or intersection it covers
- All branches must be covered in your submissions
- **No negative tests** (only arguments that satisfy the preconditions)
- Every **documented** exception covered, because a promise in the Javadoc
  is part of the contract. `arrays/MatrixTest` is a good example.

## What else should you know?

This is a living collection. I will update it during the term and tell you when
I do. If something here is wrong, unclear, or could be better, say so in Slack
— you will not be the only person who noticed.

Good luck, and have fun.
