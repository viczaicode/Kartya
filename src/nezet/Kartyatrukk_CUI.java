
package Main;

import java.util.Scanner;

public class Kartyatrukk {

    Pakli pakli;
    Scanner sc = new Scanner(System.in);
    
    public Kartyatrukk() {
        this.indit();
        this.beker(0);
    
    }
    
    private void indit() {
        pakli = new Pakli();
    }
        
    
    
    private int beker(int oszlop) {
        boolean jo;
        do {
            System.out.print("Melyik oszlop (1-3): ");
            oszlop = sc.nextInt();
            jo = oszlop >= 1 && oszlop <=3;
        } while (!jo);
        return oszlop;
    }
    

//    static String[] pakli = new String[22];
//    static String[] ujPakli = new String[22];
//    static Scanner scn = new Scanner(System.in);
//
//    public static void main(String[] args) {
//        osszeallit();
//        kirak(pakli);
//        for (int i = 0; i < 3; i++) {
//            kever(beker());
//            kirak(ujPakli);
//        }
//        melyikVolt();
//    }
//
  
}