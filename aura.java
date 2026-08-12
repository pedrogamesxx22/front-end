import java.util.Scanner;




public class aura {
	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean rodando = true;

        double saldo = 10;
        while (rodando) {
            System.out.println("escolha uma das opções...");
            System.out.println("1 - ver saldo");
            System.out.println("2 - sacar dinheiro");
            System.out.println("3 - depositar");
            System.out.println("4 - sair");


            String resposta = scanner.nextLine();
            if (resposta.equalsIgnoreCase("1")) {
                System.out.println("seu saldo é: " + saldo);


            } else if (resposta.equalsIgnoreCase("2")) {
                System.out.println("quanto voce quer sacar?");
                double saque = scanner.nextInt();
                scanner.nextLine();
                if (saque < saldo) {
                saldo -= saque;

                System.out.println("valor sacado: " + saque + "saldo atual: " + (saldo));
            
            }   else {
                System.err.println("valor de saque alto demais");
            }

            } else if (resposta.equalsIgnoreCase("4")) {
                
                
                System.out.println("saindo...");
                
                rodando = false;


            } else if (resposta.equalsIgnoreCase("3")) {


                System.out.println("quanto quer depositar?");

                double deposito = scanner.nextInt();

                saldo += deposito;

                System.err.println("valor depositado: " + deposito + "saldo atual: " + saldo);

            } else {
                System.err.println("escreva uma opção valida");
            }


	}
    scanner.close();
}

}