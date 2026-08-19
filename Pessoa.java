package exercicio1;

public class Pessoa {
    
    private String CPF;
    private String nome;
    public char sexo;
    private int idade;
    
    public void setCPF(String cpf){
        this.CPF = cpf;
    }
    
    public void setnome(String name){
        this.nome = name;
    }
    
    public void setsexo(char sex){
        this.sexo = sex;
    }
    
    public void setidade(int age){
        this.idade = age;
    }
    
    public String getCPF(){
        return this.CPF;
    }

    public String getnome(){
        return this.nome;
    }
    
    public char getsexo(){
        return this.sexo;
    }
    
    public int getidade(){
        return this.idade;
    }
