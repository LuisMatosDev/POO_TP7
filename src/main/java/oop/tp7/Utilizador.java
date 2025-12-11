package oop.tp7;

/**
 * Classe que representa a entidade Utilizador
 * @author Luis Matos
 */
public class Utilizador
{
    private String nome;
    private int idade;
    private String email;
    
    /**
     * Construtor sem parâmetros.
     */
    public Utilizador()
    {
        this.nome = "";
        this.idade = 0;
        this.email = "";
    }
    
    /**
     * Construtor com parâmetros.
     */
    public Utilizador(String nome, int idade, String email)
    {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public String getNome()
    {
        return nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public int getIdade()
    {
        return idade;
    }

    public void setIdade(int idade)
    {
        this.idade = idade;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    @Override
    public String toString()
    {
        return "Utilizador:\n" +
                " Nome: " + nome + "\n" +
                " Idade: " + idade + " anos\n" +
                " Email: " + email;
    }
}
