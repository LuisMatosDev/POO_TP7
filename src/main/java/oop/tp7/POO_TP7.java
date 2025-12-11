package oop.tp7;

import java.util.Scanner;

/**
 * Classe principal do programa.
 * @author Luis Matos
 */
public class POO_TP7
{
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args)
    {
        System.out.println("=== Sistema de Registo de Utilizadores ===");
        
        String nome = null;
        int idade = 0;
        String email = null;
        
        boolean dadosValidos = false;
        
        try
        {
            nome = solicitarEValidarNome();
            
            idade = solicitarEValidarIdade();
            
            email = solicitarEValidarEmail();
            
            dadosValidos = true;
        }
        catch (Exception e)
        {
            System.err.println("Erro inesperado: " + e.getMessage());
            System.err.println("O programa será encerrado.");
            return;
        }
        finally
        {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("Processo de validação concluído.");
            
            if (dadosValidos)
            {
                System.out.println("Status: Todos os dados validados com sucesso!");
            }
            else
            {
                System.out.println("Status: Alguns dados não foram validados!");
            }
            
            System.out.println("=".repeat(50));
        }
        
        if (dadosValidos)
        {
            criarEExibirUtilizador(nome, idade, email);
        }
        
        scanner.close();
    }
    
    private static String solicitarEValidarNome()
    {
        String nome = null;
        boolean nomeValido = false;
        
        while(!nomeValido)
        {
            try
            {
                System.out.println("Digite o nome (sem dígitos): ");
                nome = scanner.nextLine();
                
                Validador.validarNome(nome);
                
                nomeValido = true;
                System.out.println("✓ Nome válido!\n");
            }
            catch (InvalidNameException e)
            {
                System.err.println("✗ Erro: " + e.getMessage());
                System.err.println("Por favor, tente novamente.\n");
            }
        }
        return nome;
    }
    
    private static int solicitarEValidarIdade()
    {
        int idade = 0;
        boolean idadeValida = false;
        
        while(!idadeValida)
        {
            try
            {
                System.out.println("Digite a idade (0-120: ");
                String idadeTexto = scanner.nextLine();
                
                idade = Validador.validarIdade(idadeTexto);
                
                idadeValida = true;
                System.out.println("✓ Idade válida!\n");
            }
            catch (InvalidAgeException e)
            {
                System.err.println("✗ Erro: " + e.getMessage());
                System.err.println("Por favor, tente nvovamente.\n");
            }
        }
        return idade;
    }
    
    private static String solicitarEValidarEmail()
    {
        String email = null;
        boolean emailValido = false;
        
        while(!emailValido)
        {
            try
            {
                System.out.println("Digite o email (deve terminar em .pt ou .com): ");
                email = scanner.nextLine();
                
                Validador.validarEmail(email);
                
                emailValido = true;
                System.out.println("✓ Email válido!\n");
            }
            catch (InvalidEmailException e)
            {
                System.err.println("✗ Erro: " + e.getMessage());
                System.err.println("Por favor, tente novamente.\n");
            }
        }
        return email;
    }
    
    private static void criarEExibirUtilizador(String nome, int idade, String email)
    {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Criando utilizador...");
        System.out.println("=".repeat(50));
        
        try
        {
            Utilizador utilizador = new Utilizador(nome, idade, email);
            
            System.out.println(utilizador.toString());
            
            System.out.println("\n  Utilizador criado com sucesso!");
        }
        catch (Exception e)
        {
            System.err.println("Erro ao criar utilizador: " + e.getMessage());
        }
    }
}
