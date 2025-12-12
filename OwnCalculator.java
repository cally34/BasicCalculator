/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hellojava;

/**
 *
 * @author gmlol
 */
public class OwnCalculator {
    
    
    public static void main(String[] args){
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
       while (true) { 
        System.out.println(" _____       _            _       _             \n" +
"/  __ \\     | |          | |     | |            \n" +
"| /  \\/ __ _| | ___ _   _| | __ _| |_ ___  _ __ \n" +
"| |    / _` | |/ __| | | | |/ _` | __/ _ \\| '__|\n" +
"| \\__/\\ (_| | | (__| |_| | | (_| | || (_) | |   \n" +
" \\____/\\__,_|_|\\___|\\__,_|_|\\__,_|\\__\\___/|_|   \n" +
"                                                \n" +
"                                                ");
        System.out.println("[1] Addition");
        System.out.println("[2] Subtraction");
        System.out.println("[3] Mulitplication");
        System.out.println("[4] Division");
        System.out.println("[5] Average");
        System.out.println("[6] STOP");
        System.out.println("Select a number (1 - 6): ");
        
        int choice = scanner.nextInt();
        
        if (choice == 6){
        break;
        
        
        
        }
        
        System.out.print("Enter a number: ");
        double num1 = scanner.nextDouble();
        
       System.out.print("Enter another number: ");
       double num2 =  scanner.nextDouble();
       
       switch (choice){
           case 1:
               System.out.printf("Result: %,.2f\n", (num1 + num2));
               System.out.println("==================================");
               break;
            
           case 2: 
               System.out.printf("Result: %,.2f\n ", (num1 - num2));
               System.out.println("==================================");
               break;
            
           case 3:
               System.out.printf("Result: %,.2f\n", (num1 * num2));
               System.out.println("==================================");
               break;
           case 4: 
               if (num2 == 0){
                   System.out.println("Cannot divide by zero");
                   System.out.println("==================================");
               }
               System.out.printf("Result: %,.2f\n", (num1 / num2));
               System.out.println("==================================");
               break;
           case  5:
               System.out.printf("Result: %,.2f\n ", ((num1 + num2) / 2));
               System.out.println("==================================");
               break;
               
           default: 
               System.out.println("Invalid Choice!");
               System.out.println("==================================");
         
               
              
       }
       
    }
  
    scanner.close();
    
   }
    
}
