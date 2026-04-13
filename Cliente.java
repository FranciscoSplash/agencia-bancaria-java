public class Cliente{

    private static int counter = 1;

    private String nome;
    private String email;
    private String cpf;

    // construtor
    Cliente(String nome, String email, String cpf){
        this.nome=nome;
        this.cpf=cpf;
        this.email =email;
        counter +=1;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String novoNome){
        this.nome=novoNome;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String novoEmail){
        this.email=novoEmail;
    }
    
    public String getCpf(){
        return cpf;
    }
    public void setCpf(String novoCpf){
        this.cpf=novoCpf;
    }

    public String toString(){
        return "\n Nome: "+ this.getNome()+"\n Cpf: " +this.getCpf()+"\n Email: "+this.getEmail();
    }
}