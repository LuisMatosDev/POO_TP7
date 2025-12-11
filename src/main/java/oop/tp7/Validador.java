package oop.tp7;

import java.util.regex.Pattern;
        
/**
 * Classe responsável pela validação de dados do Utilizador.
 * @author Luis Matos
 */
public class Validador
{
    private static final Pattern NOME_PATTERN = Pattern.compile("^[A-Za-zÀ-ÿ\\s]+$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.(pt|com)$");
    
    public static void validarNome(String nome) throws InvalidNameException
    {
        if (nome == null || nome.trim().isEmpty())
        {
            throw new InvalidNameException("O nome não pode estar vazio!");
        }
        
        if (!NOME_PATTERN.matcher(nome).matches())
        {
            throw new InvalidNameException("O nome não pode conter dígitos ou caracteres especiais!");
        }
        
        if (nome.trim().length() < 2)
        {
            throw new InvalidNameException("O nome deve ter pelo menos 2 caracteres!");
        }
    }
    
    public static int validarIdade(String idadeTexto) throws InvalidAgeException
    {
        try
        {
            int idade = Integer.parseInt(idadeTexto);
            
            if (idade < 0 || idade > 120)
            {
                throw new InvalidAgeException("A idade deve estar entre 0 e 120 anos!");
            }
            
            return idade;
        }
        catch (NumberFormatException e)
        {
            throw new InvalidAgeException("A idade deve ser um número válido!");
        }
    }
    
    public static void validarEmail(String email) throws InvalidEmailException
    {      
        if (email == null || email.trim().isEmpty())
        {
            throw new InvalidEmailException("O email não pode estar vazio!");
        }
        
        if (!EMAIL_PATTERN.matcher(email.toLowerCase()).matches())
        {
            throw new InvalidEmailException("O email deve conter @ e terminar em .pt ou .com!");
        }
        
        if (email.length() < 5)
        {
            throw new InvalidEmailException("O email é muito curto! Deve possuir mais de 5 caracteres!");
        }
    }
    
    public static void validarUtilizador(String nome, String idadeTexto, String email)
            throws InvalidNameException, InvalidAgeException, InvalidEmailException
    {
        validarNome(nome);
        validarIdade(idadeTexto);
        validarEmail(email);
    }
}
