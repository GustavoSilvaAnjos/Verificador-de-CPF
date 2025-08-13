/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.util.Random;
import javax.swing.JOptionPane;

public class Funcionalidade_DAO {

    public static void gerar() {

        String cpf = "";
        String conta1 = "";
        String conta2 = "";
        Random gera = new Random();
        //vet1 é o vetor gerado e o vet2 é o digitado
        int vet1[] = new int[11];
       
        //multi1 é a 2 fileira, no caso a que multiplica
        //multi2 é a 3 fileira, a fileira que vai armazenar o resultado de vet * multi1
        int multi1[] = new int[11];
        int multi2[] = new int[11];
        int soma = 0;
        int cont = 10;
        int dividir = 11, total=0, resto=0;

       
        for (int c = 0; c < 9; c++) {
            vet1[c] = gera.nextInt(9) + 1;
            cpf = cpf + vet1[c] + " ";
            
        }
       
        for (int c = 0; c < 9; c++) {
            multi1[c] = multi1[c] + cont--;
            conta1 = conta1 + multi1[c] + " ";
        }
        
       
        
        for(int c=0 ; c < 9; c++){
        multi2[c] = vet1[c] * multi1[c];
        soma = soma + multi2[c];
        conta2 = conta2 + multi2[c] + " ";
        }
        
        
        total = soma / dividir;
        resto = soma % dividir;
        
        if (resto < 2){
        vet1[9] = 0;
        }else{
        vet1[9] = dividir - resto;
        }
        
        
    //----------//
        for(int c=0 ; c < 10; c++){
        multi1[c] = 0;
        }
        
        for(int c=0 ; c < 10; c++){
        multi1[c] = 0;
        }
        
        cont = 11;
        conta1 = "";
        for (int c = 0; c < 10; c++) {
            multi1[c] = multi1[c] + cont--;
            conta1 = conta1 + multi1[c] + " ";
        }
        
        
        conta2 = "";
        soma = 0;
        for(int c=0 ; c < 10; c++){
        multi2[c] = vet1[c] * multi1[c];
        soma = soma + multi2[c];
        conta2 = conta2 + multi2[c] + " ";
        }
        
        total = soma / dividir;
        resto = soma % dividir;
        
        if (resto < 2){
        vet1[10] = 0;
        }else{
        vet1[10] = dividir - resto;
        }
        
        
        View.Inicial_GUI.pos1.setText(Integer.toString(vet1[0]));
        View.Inicial_GUI.pos2.setText(Integer.toString(vet1[1]));
        View.Inicial_GUI.pos3.setText(Integer.toString(vet1[2]));
        View.Inicial_GUI.pos4.setText(Integer.toString(vet1[3]));
        View.Inicial_GUI.pos5.setText(Integer.toString(vet1[4]));
        View.Inicial_GUI.pos6.setText(Integer.toString(vet1[5]));
        View.Inicial_GUI.pos7.setText(Integer.toString(vet1[6]));
        View.Inicial_GUI.pos8.setText(Integer.toString(vet1[7]));
        View.Inicial_GUI.pos9.setText(Integer.toString(vet1[8]));
        View.Inicial_GUI.pos10.setText(Integer.toString(vet1[9]));
        View.Inicial_GUI.pos11.setText(Integer.toString(vet1[10]));
        
        
    }
           public static void checar(){
        String cpf = "";
        String conta1 = "";
        int cont = 10;
        int soma = 0;
        int dividir = 11, total=0, resto=0;
        int vet2[] = new int [11];
        int multi1[] = new int[11];
        int multi2[] = new int[11];
        int vet1[] = new int[11];
        
        
        
        vet2[0] = Integer.parseInt(View.Inicial_GUI.pos1.getText());
        vet2[1] = Integer.parseInt(View.Inicial_GUI.pos2.getText());
        vet2[2] = Integer.parseInt(View.Inicial_GUI.pos3.getText());
        vet2[3] = Integer.parseInt(View.Inicial_GUI.pos4.getText());
        vet2[4] = Integer.parseInt(View.Inicial_GUI.pos5.getText());
        vet2[5] = Integer.parseInt(View.Inicial_GUI.pos6.getText());
        vet2[6] = Integer.parseInt(View.Inicial_GUI.pos7.getText());
        vet2[7] = Integer.parseInt(View.Inicial_GUI.pos8.getText());
        vet2[8] = Integer.parseInt(View.Inicial_GUI.pos9.getText());
        vet2[9] = Integer.parseInt(View.Inicial_GUI.pos10.getText());
        vet2[10] = Integer.parseInt(View.Inicial_GUI.pos11.getText());
    
        for (int c = 0; c < 9; c++){
        vet1[c] = vet2[c];
        }
        
        
        for (int c = 0; c < 9; c++) {
            multi1[c] = multi1[c] + cont--;
            
        }
        
        for(int c=0 ; c < 9; c++){
        multi2[c] = vet1[c] * multi1[c];
        soma = soma + multi2[c];
        }
         total = soma / dividir;
        resto = soma % dividir;
        if (resto < 2){
        vet1[9] = 0;
        }else{
        vet1[9] = dividir - resto;
        }
    
        for(int c=0 ; c < 10; c++){
        multi1[c] = 0;
        }
        
        for(int c=0 ; c < 10; c++){
        multi1[c] = 0;
        }
        
        cont = 11;
        
        for (int c = 0; c < 10; c++) {
            multi1[c] = multi1[c] + cont--;
            
        }
        
        
        
        soma = 0;
        for(int c=0 ; c < 10; c++){
        multi2[c] = vet1[c] * multi1[c];
        soma = soma + multi2[c];
        
        }
        
        total = soma / dividir;
        resto = soma % dividir;
        
        if (resto < 2){
        vet1[10] = 0;
        }else{
        vet1[10] = dividir - resto;
        }
           
          if (vet1[9] == vet2[9] && vet1[10] == vet2[10]){
          View.Inicial_GUI.cpfvalido.setVisible(true);
          }else{
          View.Inicial_GUI.cpfinvalido.setVisible(true);
          } 
           
           
           
           }
}
