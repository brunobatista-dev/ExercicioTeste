import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
      
Scanner teclado = new Scanner(System.in);


System.out.println("Digite o primeiro número: ");

int num1 = teclado.nextInt();

System.out.println("Digite o segundo número: ");
int num2 = teclado.nextInt();

System.out.println("Digite o terceiro número: ");
int num3 = teclado.nextInt();

teclado.close();

if ((num1 > num2) && (num1 > num3)) 
    {System.out.printf(num1 + " é o maior. ");
    }
else if ((num1 == num2) || (num1 == num3) || (num2 == num3))
    {System.out.println("Ecxitem números iguais.");
        
    }

else if ((num2 > num1) && (num2 > num3)) 
    {System.out.printf(num2 + " é o maior.");
        
    }
    
else {System.out.printf(num3 + " é o maior.");

    }

    }
}
