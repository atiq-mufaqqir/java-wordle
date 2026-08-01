package comp1721.cwk1;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class Game {
  private int gameNumber;
  private String target;

  // TODO: Implement constructor with String parameter

  public Game(String filename) throws IOException{
    LocalDate.of(2021, 06, 19);
    gameNumber =0;
    WordList A = new WordList(filename);
    target = A.getWord(0);
    

  }


  // TODO: Implement constructor with int and String parameters
  
  public Game(int num, String filename) throws IOException{
    gameNumber=num;
    LocalDate.now();
    WordList A = new WordList(filename);
    target = A.getWord(num);
    
  }

  // TODO: Implement play() method

  public void play(){
    System.out.printf("Enter guess (6):");
    Scanner input = new Scanner(System.in);
    String A = input.nextLine();
    Guess B = new Guess(gameNumber, target);
    compareWith C = new compareWith(target);
    System.out.println(C);





    




  }

  // TODO: Implement save() method, with a String parameter

  public void save(String filename){
    
  }
}
