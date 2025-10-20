package com.cp.util;

import java.util.Locale;
import java.util.Random;

import net.datafaker.Faker;

public class GenId {

    // Refatoração 3 (Igor): Extrair Constante (Extract Constant) para o valor máximo do ID.
    // Definir um valor máximo para o ID gerado torna o código mais previsível e evita números negativos ou excessivamente grandes.
    private static final int MAX_ID_VALUE = 100000; // Define um valor máximo para os IDs gerados, para simplificar e garantir números positivos.

    // Refatoração 1 (Igor): Renomear Método (Rename Method) para maior clareza.
    // O nome original 'getIdPrimo' não indicava claramente a ação de gerar um ID primo.
    // 'generatePrimeId' é mais descritivo sobre o que o método faz.
    public int generatePrimeId(){
        // Refatoração 2 (Paolla): Substituir Recursão por Loop (Replace Recursion with Iteration).
        // A recursão em 'getIdPrimo' poderia causar StackOverflowError para números muito grandes ou muitos não-primos.
        // Um loop garante que a geração de um número primo seja feita de forma mais segura e eficiente.
        int id;
        do {
            id = new Random().nextInt(MAX_ID_VALUE); // Limita o valor máximo para evitar números negativos ou muito grandes.
        } while (!isPrime(id));
        AppLog.getInstance().info("Número primo gerado com sucesso!");
        return id;
    }

    public String getNome(){
        Faker faker = new Faker(new Locale("pt_BR"));
        String nome = faker.name().fullName();
        return nome;
    }

    // Refatoração 4 (Paolla): Renomear Parâmetro (Rename Parameter) para maior clareza.
    // 'inputNum' é genérico. 'number' é mais direto e claro no contexto de verificar se um número é primo.
    public static boolean isPrime(int number){
        // Refatoração 5 (Igor): Simplificar Condicionais (Simplify Conditional Expression).
        // Melhorar a legibilidade da lógica de verificação de números primos.
        if (number <= 1) {
            return false;
        }
        if (number <= 3) {
            return true;
        }
        if (number % 2 == 0 || number % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= number; i = i + 6) {
            if (number % i == 0 || number % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

}
