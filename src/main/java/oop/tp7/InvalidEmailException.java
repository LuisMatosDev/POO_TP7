package oop.tp7;

/**
 * Exceção personalizada para emails inválidos.
 * @author Luis Matos
 */
public class InvalidEmailException extends Exception
{
    public InvalidEmailException()
    {
        super("Email inválido!");
    }
    
    public InvalidEmailException(String mensagem)
    {
        super(mensagem);
    }
}
