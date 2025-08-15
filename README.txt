#CSCI2100 Project
Name: Lam Pak Yan		SID: 1155212423

##Requirements:
Requires **JDK 8** or higher to compile and run the source codes.
Can use **JRE 8** or higher to run the built .jar file directly.
_Optional: May use VM with Java-ready OS to compile and run in an isolated setup._


##This file contain the source codes for two items:
1. **InstructionGenerator.java**
	It generates the require list of operations and output in "**instruction.txt**"

2. **CSCI2100Project.java**
	It reads "**instruction.txt**" as input file and output the result in "**result.txt**"


##This file contain built .jar for each of the source code
1. **InstructionGenerator.jar**
2. **CSCI2100Project.jar**


##This file contain a directory named "**build**" with compiled code


##To compile and run the code on your own, follow instructions below:

1. Open cmd and input "**java --version**" to make sure you have already install **JDK 8** or above.

2. Change directory to this directory (directory contain this README file). 

3. To compile: input "**javac -d ./build *.java**" to compile all the .java file.
	You may change "./build" to store the compiled file with different directory name

4. To run: 
	4.1 Input "java InstructionGenerator.java" to run the instruction generator first.
	4.2 Output file "instruction.txt" will be build in the same directory
	4.3 Input "java CSCI2100Project.java" to run the project.
	4.4 Final result "result.txt" will output in same directory.