import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        double nota01b1 = 6;
        double nota02b1 = 6;
        
        double nota01b2 = 6;
        double nota02b2 = 6;
        
        double nota01b3 = 6;
        double nota02b3 = 6;
        
        double nota01b4 = 6;
        double nota02b4 = 6;

        double medi1b = (nota01b1+nota02b1)/2;
        double medib2 = (nota01b2+nota02b2)/2;

        double semestre1 = (medi1b + medib2)/2;
        
        double medib3 = (nota01b3+nota02b3)/2;
        double medib4 = (nota01b4+nota02b4)/2;

        double semestre2 = (medib3 + medib4)/2;

        System.out.println("1º Bimestre: " + medi1b);
        System.out.println("2º Bimestre: " + medib2);

        System.out.println("1º Semestre: " + semestre1);

        System.out.println("3º Bimestre: " + medib3);
        System.out.println("4º Bimestre: " + medib4);

        System.out.println("2º Semestre: " + semestre2);

        double anual = (semestre1 + semestre2)/2;

        System.out.println("Média Anual: " + anual);
        
    }
}