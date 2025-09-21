package Cliente;

public class Cliente {
    //atributos
    private String nome;
    private String cpf;
    private String email;
    private int idade;

    //construtor
    public Cliente(String nome, String cpf, String email, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.idade = idade;
    }
    /*
    getters: Servem para "pegar" (get) o valor de um atributo
    setters: Servem para "Definir" (set) um novo valor para um atributo
    */

    //metodos getters and setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    //metodo personalizado
    public void exibirDados(){
        System.out.println("------ Dados do Cliente-----");
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF: " + this.cpf);
        System.out.println("Email: " + this.email);
        System.out.println("Idade: " + this.idade);
        System.out.println("------ Dados do Cliente-----");
    }
}
