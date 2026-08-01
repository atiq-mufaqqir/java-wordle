package comp1721.cwk1;

import java.util.Scanner;


public class Guess {
  private int guessNumber;
  private String chosenWord;

  // Use this to get player input in readFromPlayer()
private static final Scanner INPUT = new Scanner(System.in);

  // TODO: Implement constructor with int parameter

public Guess(int num){
    if(num<1 || num>6){
      throw new GameException("Invalid range or num");
    }
    else{
      guessNumber=num;
    }
  }


  // TODO: Implement constructor with int and String parameters

public Guess(int num, String word){
    // for counting digits in the string 'word'
    int count=0;
    for (int i=0; i<word.length(); i++){
      if(Character.isDigit(word.charAt(i))){
        count++;
      }
    }
    //for validating the string 'word'
    if(word.length() != 5){
      throw  new GameException("word must be 5 character");
    }
    else if(count>1){
      throw  new GameException("word must be 5 character");
    }
    else if(num<1 || num>6){
      throw new GameException("Invalid range or num");
    }
    else{
      guessNumber=num;
      chosenWord=word.toUpperCase();
    }
  }

  // TODO: Implement getGuessNumber(), returning an int

public int getGuessNumber(){
    return guessNumber;
  }

  // TODO: Implement getChosenWord(), returning a String

public String getChosenWord(){
    return chosenWord;
  }

  // TODO: Implement readFromPlayer()

public void readFromPlayer(){
    INPUT.nextLine();

  }

  // TODO: Implement compareWith(), giving it a String parameter and String return type

public String compareWith(String target){
  
    //Array of String to store the Colored word.
    String WORD[] = new String[target.length()];

  
    // Loop and conditional statement to give Yellow and white color.
    for (int j=0; j<target.length(); j++){
       
      if(chosenWord.charAt(0) == target.charAt(j)){
        WORD[j] = "\033[30;103m "+chosenWord.charAt(j)+" \033[0m";     
        }
      else if(chosenWord.charAt(1) == target.charAt(j)){
        WORD[j] = "\033[30;103m "+chosenWord.charAt(j)+" \033[0m";     
        }
      else if(chosenWord.charAt(2) == target.charAt(j)){
        WORD[j] = "\033[30;103m "+chosenWord.charAt(j)+" \033[0m";     
        }
      else if(chosenWord.charAt(3) == target.charAt(j)){
        WORD[j] = "\033[30;103m "+chosenWord.charAt(j)+" \033[0m";     
        }
      else if(chosenWord.charAt(4) == target.charAt(j)){
        WORD[j] = "\033[30;103m "+chosenWord.charAt(j)+" \033[0m";     
        }
      else {
        WORD[j] = "\033[30;107m "+chosenWord.charAt(j)+" \033[0m";
      }
    }
 // Loop and conditional statement to give Green color.
    for (int i=0; i<target.length(); i++){
        if(target.charAt(i)== chosenWord.charAt(i)){  
           WORD[i] = "\033[30;102m "+chosenWord.charAt(i)+" \033[0m";
        }     
    }



   //String Builder to concate the elements of WORD string.

StringBuilder fWord = new StringBuilder();
   for (int i=0; i<target.length(); i++){
     fWord.append(WORD[i]);}
  
    
    return fWord.toString();
  }

  
  // TODO: Implement matches(), giving it a String parameter and boolean return type

public boolean matches(String target){
    if (target.equals(chosenWord)){
      return true;
    }
    else {
      return false;
    }
  }


}
