/*
Program name: Project_09 (Chapter 9 - Objects and Classes)
Author: Gregory Hall
Date created: 04-18-2025
Program description: Apply UML design on user defined classes. Write overloaded constructors of a class. Write mutators (i.e. get methods) and accessors (i.e. set methods) of a class. Write overloaded methods. Write main method to test user defined class. 
 */
import java.util.Scanner;

public class Gregory_Hall_Proj09 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double[] celsiusTemps = new double[4];
    double[] fahrenheitTemps = new double[4];
    
    //================First Temperature test================
    Temperature first = new Temperature();
    System.out.println("The first Temperature has been created using the default constructor which sets the degree to a default value of 0.0 and the scale to a default value of C.");
    System.out.printf("%s%.2f%s%c%s\n", "The first Temperature is ", first.getDegree(), " ", first.getScale(), ".");
    first.setDegree(first.getDegreeInFahrenheit());
    first.setDegree('F');
    System.out.printf("%s%.2f%s%c%s\n", "The first Temperature is ", first.getDegree(), " ", first.getScale(), ".");
    System.out.println("Set the degree (a number) and the scale (F or C) of the first Temperature.");
    System.out.print("First set the degree: ");
    double degree = input.nextDouble();
    char scale;
    do {
        System.out.print("Now set the scale: ");
        scale = input.next().charAt(0);
    } while (Character.toUpperCase(scale) != 'C' && Character.toUpperCase(scale) != 'F');
    first.setDegree(degree, scale);
    if (first.getScale() == 'C') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the first Temperature is ", first.getDegree(), " ", first.getScale(), ".");
        celsiusTemps[0] = first.getDegree();
        first.setDegree(first.getDegreeInFahrenheit());
        fahrenheitTemps[0] = first.getDegree();
        first.setDegree('F');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", first.getDegree(), " ", first.getScale(), ".");        
    } else if (first.getScale() == 'F') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the first Temperature is ", first.getDegree(), " ", first.getScale(), ".");
        fahrenheitTemps[0] = first.getDegree();
        first.setDegree(first.getDegreeInCelsius());
        celsiusTemps[0] = first.getDegree();
        first.setDegree('C');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", first.getDegree(), " ", first.getScale(), ".");         
    }
    
    //================Second Temperature test================
    Temperature second = new Temperature(32);
    System.out.println("The second Temperature has been created using the constructor with a double argument.\nWhich sets degree to this argument and the scale to a default value of C.");
    System.out.printf("%s%.2f%s%c%s\n", "The second Temperature is ", second.getDegree(), " ", second.getScale(), ".");
    second.setDegree(second.getDegreeInFahrenheit());
    second.setDegree('f');
    System.out.printf("%s%.2f%s%c%s\n", "The second Temperature is ", second.getDegree(), " ", second.getScale(), ".");
    System.out.println("Set the degree (a number) and the scale (F or C) of the second Temperature.");
    System.out.print("First set the degree: ");
    degree = input.nextDouble();
    do {
        System.out.print("Now set the scale: ");
        scale = input.next().charAt(0);
    } while (Character.toUpperCase(scale) != 'C' && Character.toUpperCase(scale) != 'F');
    second.setDegree(degree, scale);
    if (second.getScale() == 'C') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the second Temperature is ", second.getDegree(), " ", second.getScale(), ".");
        celsiusTemps[1] = second.getDegree();
        second.setDegree(second.getDegreeInFahrenheit());
        fahrenheitTemps[1] = second.getDegree();
        second.setDegree('F');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", second.getDegree(), " ", second.getScale(), ".");        
    } else if (second.getScale() == 'F') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the second Temperature is ", second.getDegree(), " ", second.getScale(), ".");
        fahrenheitTemps[1] = second.getDegree();
        second.setDegree(second.getDegreeInCelsius());
        celsiusTemps[1] = second.getDegree();
        second.setDegree('C');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", second.getDegree(), " ", second.getScale(), ".");         
    }    
    
    //================Third Temperature test================
    Temperature third = new Temperature('F');
    System.out.println("The third Temperature has been created using the constructor which sets the degree to a default value of 0.0 and the scale to the argument.");
    System.out.printf("%s%.2f%s%c%s\n", "The third Temperature is ", third.getDegree(), " ", third.getScale(), ".");
    third.setDegree(third.getDegreeInCelsius());
    third.setDegree('c');
    System.out.printf("%s%.2f%s%c%s\n", "The third Temperature is ", third.getDegree(), " ", third.getScale(), ".");
    System.out.println("Set the degree (a number) and the scale (F or C) of the third Temperature.");
    System.out.print("First set the degree: ");
    degree = input.nextDouble();
    do {
        System.out.print("Now set the scale: ");
        scale = input.next().charAt(0);
    } while (Character.toUpperCase(scale) != 'C' && Character.toUpperCase(scale) != 'F');
    third.setDegree(degree, scale);
    if (third.getScale() == 'C') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the third Temperature is ", third.getDegree(), " ", third.getScale(), ".");
        celsiusTemps[2] = third.getDegree();
        third.setDegree(third.getDegreeInFahrenheit());
        fahrenheitTemps[2] = third.getDegree();
        third.setDegree('F');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", third.getDegree(), " ", third.getScale(), ".");        
    } else if (third.getScale() == 'F') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the third Temperature is ", third.getDegree(), " ", third.getScale(), ".");
        fahrenheitTemps[2] = third.getDegree();
        third.setDegree(third.getDegreeInCelsius());
        celsiusTemps[2] = third.getDegree();
        third.setDegree('C');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", third.getDegree(), " ", third.getScale(), ".");         
    } 

    //================Fourth Temperature test================
    Temperature fourth = new Temperature(98.6, 'F');
    System.out.println("The fourth Temperature has been created using the constructor which sets the degree to a default value of 0.0 and the scale to the argument.");
    System.out.printf("%s%.2f%s%c%s\n", "The fourth Temperature is ", fourth.getDegree(), " ", fourth.getScale(), ".");
    fourth.setDegree(fourth.getDegreeInCelsius());
    fourth.setDegree('c');
    System.out.printf("%s%.2f%s%c%s\n", "The fourth Temperature is ", fourth.getDegree(), " ", fourth.getScale(), ".");
    System.out.println("Set the degree (a number) and the scale (F or C) of the fourth Temperature.");
    System.out.print("First set the degree: ");
    degree = input.nextDouble();
    do {
        System.out.print("Now set the scale: ");
        scale = input.next().charAt(0);
    } while (Character.toUpperCase(scale) != 'C' && Character.toUpperCase(scale) != 'F');
    fourth.setDegree(degree, scale);
    if (fourth.getScale() == 'C') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the fourth Temperature is ", fourth.getDegree(), " ", fourth.getScale(), ".");
        celsiusTemps[3] = fourth.getDegree();
        fourth.setDegree(fourth.getDegreeInFahrenheit());
        fahrenheitTemps[3] = fourth.getDegree();
        fourth.setDegree('F');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", fourth.getDegree(), " ", fourth.getScale(), ".");        
    } else if (fourth.getScale() == 'F') {
        System.out.printf("%s%.2f%s%c%s\n", "Now the fourth Temperature is ", fourth.getDegree(), " ", fourth.getScale(), ".");
        fahrenheitTemps[3] = fourth.getDegree();
        fourth.setDegree(fourth.getDegreeInCelsius());
        celsiusTemps[3] = fourth.getDegree();
        fourth.setDegree('C');    
        System.out.printf("%s%.2f%s%c%s\n\n", "which is ", fourth.getDegree(), " ", fourth.getScale(), ".");         
    } 
    
    System.out.print("In order of creation the Temperatures in Celsius are: " + celsiusTemps[0] + " ");
    for (int i = 1; i < celsiusTemps.length-1; i++) {
        System.out.print(celsiusTemps[i] + " ");
    }
    System.out.println(celsiusTemps[3]);

    System.out.print("In order of creation the Temperatures in Fahrenheit are: " + fahrenheitTemps[0] + " ");
    for (int i = 1; i < fahrenheitTemps.length-1; i++) {
        System.out.print(fahrenheitTemps[i] + " ");
    }
    System.out.println(fahrenheitTemps[3] + "\n");

    //compare first with second Temperature
    if (first.equals(second)) {
        System.out.println("The first Temperature is equal to the second.");
    } else {
        System.out.println("The first Temperature is not equal to the second.");
    }
    
    if (first.isLessThan(second)) {
        System.out.println("The first Temperature is less than the second.");
    } else {
        System.out.println("The first Temperature is not less than the second.");
    }

    if (first.isGreaterThan(second)) {
        System.out.println("The first Temperature is greater than the second.\n");
    } else {
        System.out.println("The first Temperature is not greater than the second.\n");
    }

    //compare first with third Temperature
    if (first.equals(third)) {
        System.out.println("The first Temperature is equal to the third.");
    } else {
        System.out.println("The first Temperature is not equal to the third.");
    }
    
    if (first.isLessThan(third)) {
        System.out.println("The first Temperature is less than the third.");
    } else {
        System.out.println("The first Temperature is not less than the third.");
    }
    
    if (first.isGreaterThan(third)) {
        System.out.println("The first Temperature is greater than the third.\n");
    } else {
        System.out.println("The first Temperature is not greater than the third.\n");
    }
    
    //compare first with fourth Temperature
    if (first.equals(fourth)) {
        System.out.println("The first Temperature is equal to the fourth.");
    } else {
        System.out.println("The first Temperature is not equal to the fourth.");
    }
    
    if (first.isLessThan(fourth)) {
        System.out.println("The first Temperature is less than the fourth.");
    } else {
        System.out.println("The first Temperature is not less than the fourth.");
    }
    
    if (first.isGreaterThan(fourth)) {
        System.out.println("The first Temperature is greater than the fourth.\n");
    } else {
        System.out.println("The first Temperature is not greater than the fourth.\n");
    }
    
    //compare second with third Temperature
    if (second.equals(third)) {
        System.out.println("The second Temperature is equal to the third.");
    } else {
        System.out.println("The second Temperature is not equal to the third.");
    }
    
    if (second.isLessThan(third)) {
        System.out.println("The second Temperature is less than the third.");
    } else {
        System.out.println("The second Temperature is not less than the third.");
    }
    
    if (second.isGreaterThan(third)) {
        System.out.println("The second Temperature is greater than the third.\n");
    } else {
        System.out.println("The second Temperature is not greater than the third.\n");
    }
    
    //compare second with fourth Temperature
    if (second.equals(fourth)) {
        System.out.println("The second Temperature is equal to the fourth.");
    } else {
        System.out.println("The second Temperature is not equal to the fourth.");
    }
    
    if (second.isLessThan(fourth)) {
        System.out.println("The second Temperature is less than the fourth.");
    } else {
        System.out.println("The second Temperature is not less than the fourth.");
    }
    
    if (second.isGreaterThan(fourth)) {
        System.out.println("The second Temperature is greater than the fourth.\n");
    } else {
        System.out.println("The second Temperature is not greater than the fourth.\n");
    }
    
    //compare third with fourth Temperature
    if (third.equals(fourth)) {
        System.out.println("The third Temperature is equal to the fourth.");
    } else {
        System.out.println("The third Temperature is not equal to the fourth.");
    }
    
    if (third.isLessThan(fourth)) {
        System.out.println("The third Temperature is less than the fourth.");
    } else {
        System.out.println("The third Temperature is not less than the fourth.");
    }
    
    if (third.isGreaterThan(fourth)) {
        System.out.println("The third Temperature is greater than the fourth.\n");
    } else {
        System.out.println("The third Temperature is not greater than the fourth.\n");
    }    
  }
}
  
  class Temperature {
      private double degree;
      private char scale;

      //default constructor
      public Temperature() {
          degree = 0;
          scale = 'C';
      }
      
      //constructor
      public Temperature(double degree) {
          this.degree = degree;
          this.scale = 'C';
      }
      

      //constructor
      public Temperature(char scale) {
          this.degree = 0;
          this.scale = Character.toUpperCase(scale);
      }
      
      //constructor
      public Temperature(double degree, char scale) {
          this.degree = degree;
          this.scale = Character.toUpperCase(scale);
      }
      
      public double getDegreeInCelsius() {
        if (Character.toUpperCase(getScale()) == 'C') {
            return degree;
        } else {
            return (degree - 32) * 5 / 9.0; 
        }
      }
      
      public double getDegreeInFahrenheit() {
          if (Character.toUpperCase(getScale()) == 'F') {
              return degree;
          } else {
              return (1.8 * degree) + 32;
          }
      }
      
      public void setDegree(double degree) {
          this.degree = degree;
      }
      
      public void setDegree(char scale) {
          this.scale = Character.toUpperCase(scale);
      }
      
      public void setDegree(double degree, char scale) {
          this.degree = degree;
          this.scale = Character.toUpperCase(scale);
      }
      
      public boolean equals(Temperature other) {
          if (this.getDegreeInFahrenheit() == other.getDegreeInFahrenheit()) {
              return true;
          } else {
              return false;
          }
      }
      
      public boolean isLessThan(Temperature other) {
          if (this.getDegreeInFahrenheit() < other.getDegreeInFahrenheit()) {
              return true;
          } else {
              return false;
          }
      }
      
      public boolean isGreaterThan(Temperature other) {
            if (this.getDegreeInFahrenheit() > other.getDegreeInFahrenheit()) {
                return true;
            } else {
                return false;
            }
      }
      
      public char getScale() {
          return scale;
      }
      
      public double getDegree() {
          return degree;
      }
}