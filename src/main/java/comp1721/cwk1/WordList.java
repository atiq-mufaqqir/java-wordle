package comp1721.cwk1;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class WordList {

  private List<String> words = new LinkedList<String>();

  // TODO: Implement constructor with a String parameter
    
  public WordList(String filename) throws IOException{
    try(Scanner input = new Scanner(Paths.get(filename))){
      while(input.hasNextLine()){
        words.add(input.nextLine());
       }
    }
  }


  // TODO: Implement size() method, returning an int

  public int size(){
    return words.size();
  }


  // TODO: Implement getWord() with an int parameter, returning a String

  public String getWord(int n){
    if(n<0 || n>=size()){    // for throwing GameException when 'n' is negative or greater than the size of words.
      throw new GameException("Invalid");
    }
    else{
      return words.get(n);
    }
  }
}



