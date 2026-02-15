package com.codegnan.javaapp13022026.program;
import com.codegnan.javaapp13022026.filehandling.FileHandling;
class MainProgram{
	public static void main(String[] args) {
		FileHandling fileHandling = new FileHandling();
		
		fileHandling.readFile("C:\\Codegnan\\classroom examples\\abc.txt");
		
		fileHandling.writeToFile("","");
	}

}
