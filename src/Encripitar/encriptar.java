/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Encripitar;

/**
 *
 * @author JOHANNA
 */
public class encriptar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        a-0
        e-1
        i-2
        o-3
        u-4
         */

        encriptada("JavaScript");
    }

    public static void encriptada(String palabra) {
        String inversa = "";
        char[] caracteres = new char[palabra.length()];
        String encriptada = "";
       
        for (int i = palabra.length() - 1; i >= 0; i--) {

            inversa += palabra.charAt(i);

        }

       
        
        for(int i =0 ; i<caracteres.length;i++){
       
         caracteres[i]=inversa.charAt(i);
       
       
       }
         for(int i =0 ; i<caracteres.length;i++){
       
          switch (caracteres[i]){
          
              case 'a'->{
                  caracteres[i]='0';
              
              }
              
              case 'e'->{
               caracteres[i]='1';
              }
              
              case 'i'->{
                            caracteres[i]='2';
              }
              
              case 'o'->{
                            caracteres[i]='3';
              }
              
              case 'u'->{
                                caracteres[i]='4';
              
              }
          
          
          }
       
       
       }
       
        for (char i : caracteres ){
        encriptada+=i;
        }
         
        System.out.println(encriptada +"aca");
    }

}
