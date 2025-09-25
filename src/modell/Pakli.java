/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;


public class Pakli {
    
    private Lap[] lapok;

    public Pakli() {
       lapok = new Lap[22];
       feltolt();    
    }
    
    
    
    public void feltolt() {
        int db = 1;
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Asz", "Kir", "Fel", "X", "IX", "VIII"};

        for (int i = 0; i < szinek.length-1; i++) { 
            for (int j = 0; j < ertekek.length; j++) { 
                Lap lap = new Lap(szinek[i] + "_" + ertekek[j]);
                lapok[db++] = lap;
            }
        }
        
        for (int i = 0; i < 3; i++) {
            Lap lap = new Lap(szinek[3] + "_" + ertekek[i]);
            lapok[db++] = lap;
        }
    } 
    
    private void kirak() {
        for (int i = 1; i <= 3; i++) {
            System.out.printf("%-7s".formatted(lapok[i].getLeiras()));
            if (i % 3 == 0) {
                System.out.println("\n");
            }
        }
    }
    
    public void kever(int val){
        switch (val) {
            case 1:
                for (int i = 1; i <= 7; i++) {
                    lap[i] = lap[20-(i-1)*3];
                    lap[i+7] = lap[19-(i-1)*3];
                    lap[i+14] = lap[21-(i-1)*3];
                }break;
            case 2:
                for (int i = 1; i <= 7; i++) {
                    lap[i] = lap[19-(i-1)*3];
                    lap[i+7] = lap[20-(i-1)*3];
                    lap[i+14] = lap[21-(i-1)*3];
                }break;
            case 3:
                for (int i = 1; i <= 7; i++) {
                    lap[i] = lap[20-(i-1)*3];
                    lap[i+7] = lap[21-(i-1)*3];
                    lap[i+14] = lap[19-(i-1)*3];
                }break;
        }
    }
    
    private void ezVolt(){
        System.out.println("A valasztott lap: " + lapok[11].getLeiras());
    }
    
    
}
