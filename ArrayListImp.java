package com.Framework.ArrayList;
import java.util.ArrayList;   //Importing ArrayList from system library
public class ArrayListImp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> num = new ArrayList<>();  // Declared array list to store integer
		ArrayList<String> str = new ArrayList<>();  // Declared array list to store string
		ArrayList<Character> ch = new ArrayList<>();  // Declared array list to store character
		
		// Adding values in ArrayList --> integer
		num.add(10);  // add function in ArrayList helps to add data into an ArrayList
		num.add(20);
		num.add(30);
		
		num.add(1, 15);  // Add function with two parameters helps to insert data in a specific index
		
		num.addFirst(5); // It inserts the data at the beginning of the list
		
		num.addLast(56); // It inserts the data at the end of the list
		
		num.add(30);
		
		System.out.println(num.contains(15));  // Boolean function to check whether the specific data is present or not
		
		System.out.println(num.get(3));  // 'Get' takes index as parameter and returns the value
		
		System.out.println(num.indexOf(30));  //Take value returns index
		
		System.out.println(num.lastIndexOf(30));  // Returns the last index of the given duplicate elements
		
		// Code to display ArrayList Integer
		System.out.println("The size of integer ArrayList is: " + num.size());
		for(int i : num) {  //for i in num
			System.out.print(i + " ");
		}
		System.out.println();
		
		// Adding values in ArrayList --> String
		str.add("C");
		str.add("CPP");
		str.add("Python");
		str.add("Java");
		
		//Code to display ArrayList String
		System.out.println("The size of string ArrayList is: " + str.size());
		for(String i : str) {  //for i in string 'str'
			System.out.print(i + " ");
		}
		System.out.println();
		
		// for ex
		ArrayList<Character> demo = new ArrayList<>();
		demo.add('Y');
		demo.add('Z');
		
		// Adding values in ArrayList --> Character
		ch.add('a');
		ch.add('e');
		ch.add('i');
		ch.add('o');
		ch.add('u');
		
		ch.addAll(demo);   // Merging of two lists
		
		ch.addAll(2, demo); // Inserting whole list in a particular index
		
		System.out.println(ch.containsAll(demo)); // Checks whether a particular list is present in that list or not
		
		System.out.println(ch.containsAll(str));
		
		ch.remove(1);   // Removes only a single data from the list
		
		ch.removeAll(demo);    // Removes the whole list if present in the current list
		
		// Code to display ArrayList Character
		System.out.println("The size of character ArrayList is: " + ch.size());
		for(char i : ch) {  //for i in ch
			System.out.print(i + " ");
		}
		System.out.println();
	}

}
