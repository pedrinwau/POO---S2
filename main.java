package exercicio1;
import java.util.Scanner;
public class Exercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.println("Menu:\n" +
"1 Criar pessoa\n" +
"2 Mostrar pessoa\n" +
"3 Sair");
        
        int escolha = sc.nextInt();
       
        if(escolha == 1){
              Pessoa person = new Pessoa();
              
            System.out.println("Diga seu nome: ");        
            person.setnome(sc.nextLine());
            System.out.println(person.getnome());
            
            System.out.println("Sexualidade: M ou F");
            String sexo = sc.nextLine();
            char ch = sexo.charAt(0);
            person.setsexo(ch);
            
            
            
        
     
                    }
                    }
    }
