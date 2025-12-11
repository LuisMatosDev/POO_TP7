package oop.tp7;

/**
 * Exceção personalizada para idades inválidas.
 * @author Luis Matos
 */
public class InvalidAgeException extends Exception
{
    public InvalidAgeException()
    {
        super("Idade inválida!");
    }
    
    public InvalidAgeException(String mensagem)
    {
        super(mensagem);
    }
}
