package mathematical.convert;

import java.util.Scanner;

import mathematical.*;
import mathematical.convert.*;
public class pkg {
 public static void main(String[] args) {

    statics objStatics=new statics();
    objStatics.factorial();
    objStatics.cube();

    System.out.println("enter no :");
     Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    converter obConverter=new converter();
    obConverter.decimaltoBinary(num);
    obConverter.decimaltoOctal(num);
    obConverter.decimaltoHexadecimal(num);
    
 }

    
}
