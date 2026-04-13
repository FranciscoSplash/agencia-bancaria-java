public class Conta {
 
 private static int contadorDeConta = 1;
 
    private int numeroConta;
 private Cliente pessoa;
 private Double saldo =0.0;

 Conta(Cliente pessoa){
    this.numeroConta=contadorDeConta;
    this.pessoa= pessoa;
    contadorDeConta +=1;
 }
public int getNumeroConta(){
    return numeroConta;
}
public void setNumeroConta(int numeroConta){
    this.numeroConta=numeroConta;
}
 public Cliente getPessoa(){
    return pessoa;
 }
 public void setPessoa(Cliente pessoa){
    this.pessoa=pessoa;
 }
 public Double getSaldo(){
    return saldo;
 }
 public void setSaldo(Double saldo){
    this.saldo =saldo;
 }


 public String toString(){
    return "\n Numero da Conta:"+this.getNumeroConta()
    + "\n Nome do Cliente"+this.pessoa.getNome()+
      "\n Email do Cliente"+this.pessoa.getEmail()
       + "\n Nome do Cliente"+this.pessoa.getCpf()+
    "\n Saldo:"+Utilis.doubleToString(this.getSaldo());
 }

 //metodos

 public void depositar(Double valor){
    if(valor>0){
    
    setSaldo(getSaldo()+valor);
    System.out.println("Valor depositado com sucesso");
}

 else{
    System.out.println("======Deposita um valor acima do 0=========");
 }

}
public void sacar(Double valor){
    if(this.getSaldo()< valor){
        System.out.println("Saldo insuficiente");
    }
    setSaldo(getSaldo()-valor);
    System.out.println("valor Creditado");
}
public void transferir(Conta contaParaDeposito, Double valor)
{
if(valor >0 && this.getSaldo()>=valor){
    setSaldo(getSaldo()-valor);

    contaParaDeposito.saldo =contaParaDeposito.getSaldo()+valor;
    System.out.println("tranferencia realizada com sucesso");
}
else{
    System.out.println("Tranferencia não realizada");
}
}
}
