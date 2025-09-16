package org.example;

import static java.lang.System.exit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        if (args.length != 3){
            exit (1);
        }

        String operation = args [0];

        double num1 = Double.parseDouble(args[1]);
        double num2 = Double.parseDouble(args[2]);

        if (operation.equalsIgnoreCase("add")){
            double result= num1 + num2;
            System.out.println( result );
        } else if (operation.equalsIgnoreCase("subtract")){
            double result= num1 - num2;
            System.out.println( result );
        } else if  (operation.equalsIgnoreCase("multiply")){
            double result= num1 * num2;
            System.out.println( result );
        } else  if (operation.equalsIgnoreCase("divide")){
            double result= num1 / num2;
            System.out.println( result );
        }  else {
            exit (1);
        }
    }
}