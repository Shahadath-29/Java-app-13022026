package com.codegnan.javaapp13022026.filehandling;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
public class FileHandling {
	public void readFile(String fileName) {
		File fileToRead = new File(fileName);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			
			int data = 0;
			do {
				data = inputStream.read();
				if(data!=-1) {
					char ch = (char) data;
					
					System.out.print(ch);
				}
			}while (data!=-1);
			
			inputStream.close();
		}catch(FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		}catch(IOException ioEx) {
			ioEx.printStackTrace();
		}
		
	}
	
	public void writeToFile(String fileNameToRead, String fileNameToWrite) {
		File fileToRead = new File(fileNameToRead);
		File fileToWrite = new File(fileNameToWrite);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			FileOutputStream outputStream = new FileOutputStream(fileToWrite);
			
			int data = 0;
			do {
				data = inputStream.read();
				if(data!=-1) {
					outputStream.write(data);
				}
		
			}while (data!=-1);
			
			System.out.println("Done");
			
			inputStream.close();
			outputStream.close();
		}catch(FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		}catch(IOException ioEx) {
			ioEx.printStackTrace();
		}
		
	}


}
