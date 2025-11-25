package javaPack;

import java.util.Scanner;

public class UseChar 
{
	Scanner allinput = new Scanner(System.in);
	
	public UseChar()
	{
		System.out.print("Enter a word: ");
		String vowelword = allinput.nextLine();
		int numvowels = CountVoweLs(vowelword);
		System.out.println("The number of vowels are: " + numvowels);
	}
	
	private static int CountVoweLs(String wordVowel) 
	{
		
	}
}
