package com.codegnan.Io;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class PrintWriterExample {

	public static void main(String[] args) {
		try(PrintWriter out = new PrintWriter("IoStreams.txt")){
			out.write(100);
			out.write('a');
			out.write("malli");
			out.print('a');
			out.print(120);
			out.print("mani");
			out.println("Hello this message written to this file");
			out.println("Hello Java Program");
			out.println("Java is easy to write");
			System.out.println("Data written into a file succesfully");

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
