import java.util.Scanner;

public class Simulado1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
 int n200 = 0, n100 = 0, n50 = 0, n20 = 0, n10 = 0, n5 = 0, n2 = 0, n1 = 0;

 System.out.println("qual o nome do cliente?");
 String nome = sc.next();

 System.out.println("quanl o valor da compra?");
 double valor = sc.nextDouble();

 System.out.println("qual o valor pago pelo cliente?");
 double valorP = sc.nextDouble();

 if(valorP < valor ){
    System.out.println("valor insuficiente");
 } else{
   double troco = valorP - valor;
   double trocoini = troco;

   while(troco != 0){
     if(troco >= 200){
        n200++;
        troco -= 200;
     }else if(troco >= 100){
        n100++;
        troco -= 100;
     }else if(troco >= 50){
        n50++;
        troco -= 50;
     }else if(troco >= 20){
        n20++;
        troco -= 20;
     }else if(troco >= 10){
        n10++;
        troco -= 10;
     }else if(troco >= 5){
        n5++;
        troco -= 5;
     }else if(troco >= 2){
        n2++;
        troco -= 2;
     }else if(troco >= 1){
        n1++;
        troco -= 1;
     }
    
     System.out.println("Cliente: "+nome);
     System.out.println("Total da compra: "+valor);
     System.out.println("troco: " + trocoini + "\n" + n200 + "X notas de 200, " +
        n100 + "X notas de 100, "+ n50 + "X notas de 50, " + 
        n20 + "X notas de 20, " + n10 +"X notas de 10, " + n5 + "X notas de 5, " + 
        n2 + "X notas de 2, " + n1 + "moedas de 1."
     );

     

   }



 }

   sc.close();



  }    
}
