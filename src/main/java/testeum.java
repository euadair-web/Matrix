import java.util.Scanner;

public class testeum {

    static void main(String[] args) {




        Scanner sc = new Scanner(System.in);
        String nome;
        System.out.println("digite seu nome:");
        nome = sc.nextLine();

        System.out.println("meu nome é; " + nome);

        System.out.print("Digite o valor da nota 1: ");
        double nota1 = sc.nextDouble();

        System.out.print("Digite o valor da nota 2: ");
        double nota2 = sc.nextDouble();

        System.out.print("Digite o valor da nota 3: ");
        double nota3 = sc.nextDouble();

        System.out.print("Digite o valor da nota 4: ");
        double nota4 = sc.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4.0;
        System.out.println("minha media é; " + media);

        //5.9 >= 6.0 => nao
        if (media >= 6.0)        {
            System.out.println("Aprovado!!!");
        } else if (media >5) {
            System.out.println("Recuperacao");
            
        } else {
            System.out.println("Reprovado.");
            
        }


    }



    }
