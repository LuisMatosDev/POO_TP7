package oop.tp7;

/**
 * Exceção personalizada para nomes inválidos.
 * @author Luis Matos
 */
public class InvalidNameException extends Exception
{
    public InvalidNameException()
    {
        super("Nome inválido!");
    }
    
    public InvalidNameException(String mensagem)
    {
        super(mensagem);
    }
}
