/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Kereta {
    
    String data;
    String jenama;
    String warna;
    int tahun;
    
     public void Kereta(String d,String j,String w,int t)
     {
         data = d;
         jenama = j;
         warna = w;
         tahun = t;
     }
     //cipta method paparInfo
    public void paparInfo()
    {
        System.out.println(""+ data);
        System.out.println("Jenama: "+ jenama);
        System.out.println("Warna: "+ warna);
        System.out.println("Tahun: "+ tahun);
    }
    
    public static void main(String [] args){
           //mencipta objek pertama 
           Kereta b1 = new Kereta();
           b1.Kereta("Data Kereta ke-1","honda","biru",2020);
           b1.paparInfo();
           
           Kereta b2 = new Kereta();
           b2.Kereta("Data Kereta ke-2","suzuki","hijau",2019);
           b2.paparInfo();
           
           Kereta b3 = new Kereta();
           b3.Kereta("Data Kereta ke-3","fiat","brown",2018);
           b3.paparInfo();
           
}
}

