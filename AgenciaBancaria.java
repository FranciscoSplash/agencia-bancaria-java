import java.util.ArrayList;
import java.util.Scanner;

public class AgenciaBancaria {
  static Scanner sc=new Scanner(System.in);
  static ArrayList<Conta> contaBancaria;
  
  public static void main(String[]args){
    contaBancaria=new ArrayList<Conta>();
    operacoes();
  };
  public static void operacoes(){
    System.out.println("-------------------------------");
    System.out.println("------------Bem vindo------------");
    System.out.println("----------------------------------");
    System.out.println("-------Seleciona o menu -----------");
    System.out.println("[0] ---Cadastrar");
    System.out.println("[1] ---Depositar");
    System.out.println("[2] ---Sacar");
    System.out.println("[3] ---Transferir");
    System.out.println("[4] ---Listar");
    System.out.println("[5] ---Sair");


    int operacao= sc.nextInt();
    switch(operacao){
        //Criar conta
        case 0:
            criarConta();
        break;

         case 1:
            depositar();
        break;

         case 2:
            sacar();
        break;

         case 3:
            transferir();
        break;

         case 4:
            listarContas();
        break;

         case 5:
            System.out.println("Obrigado");
            System.exit(0);

        break;

        default:
            System.out.println("opcao invalida");
            operacoes();
            break;
    }
    
}
public static void criarConta(){
    System.out.println("Digite seu NOME");
    String nome = sc.next();
    System.out.println("Digite seu Email");
    String email = sc.next();
    System.out.println("Digite seu CPF");
    String cpf = sc.next();


    Cliente cliente = new Cliente(nome, email, cpf);
    Conta conta=new Conta(cliente);
    contaBancaria.add(conta);
    System.out.println("Sua conta foi criada com sucesso");
    
    operacoes();
}
    private static Conta encontrarConta(int numeroConta){
            Conta conta= null;
            if(contaBancaria.size()>0){
                for(Conta c:contaBancaria){
                    if(c.getNumeroConta()==numeroConta);
                    conta=c;
                }
            }
            return conta;
    }
    public static void depositar(){
        System.out.println("numero de conta");
        int numeroConta=sc.nextInt();

        Conta conta =encontrarConta(numeroConta);
        if(conta !=null){
            System.out.println("qual valor a ser depositado");
            double deposito=sc.nextDouble();
            conta.depositar(deposito);
            System.out.println("depositado");
         
        }
        else{
            System.out.println("Conta inexistente");
         
        }
        operacoes();
    }
public static void sacar(){
    System.out.println("Numero da conta");
    int numeroConta= sc.nextInt();

    Conta conta=encontrarConta(numeroConta);
    if(conta !=null){
        System.out.println("Quanto que vai sacar");
        double sacar = sc.nextDouble();
        conta.sacar(sacar);
       
    }
    else{
        System.out.println("Erro!");
    }
    operacoes();
}
public static void transferir(){
    System.out.println("Numero da conta do remetente");
    int numerodoRemetente=sc.nextInt();

    Conta remetente=encontrarConta(numerodoRemetente);

    if(remetente !=null){
        System.out.println("Numero da conta do Destinatarios");
        int numeroDestinatario=sc.nextInt();

        Conta destinatario =encontrarConta(numeroDestinatario);

        if(destinatario !=null){
            System.out.println("Valor da transferencia");
            Double transferencia =sc.nextDouble();
            remetente.transferir(destinatario, transferencia);
        }
        else{
            System.out.println("numero nao encontrado");
        }
    }
operacoes();
}
public static void listarContas(){
    if(contaBancaria.size()>0){
        for(Conta conta: contaBancaria){
            System.out.println(conta);
        }
    }
    else{
        System.out.println("Sem Listas");
    }
    operacoes();
}

}
