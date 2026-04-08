package Lessons.Method;

import javax.swing.*;

public class Method10
{
    private static double a;
    private static double b;

    public static void max() // no input and no return type
    {
        if (a>b)
            System.out.println("Maximum of "+a+" and "+b+" is "+a);
        else
            System.out.println("Maximum of "+a+" and "+b+" is "+b);
    }
    public static void main (String[]args)
    {
        a = Double.parseDouble(JOptionPane.showInputDialog("Enter first number"));
        b = Double.parseDouble(JOptionPane.showInputDialog("Enter second number"));

        max();
    }
}
