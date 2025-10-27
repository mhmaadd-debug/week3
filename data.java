package data;

import java.util.Scanner;

public class data{

public static void main(String[] args) {
Scanner myObj = new Scanner(System.in);
  System.out.println("Enter username, enter age, enter old");

  
  Double age;
  Double old;
  String username;

  System.out.println("username");
  System.out.println("age");
  System.out.println("old");


  username = myObj.nextLine();
  age = myObj.nextDouble();
  old = myObj.nextDouble();
  }
}