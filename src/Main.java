import java.util.Random;
import java.util.Scanner;

public class Main {

    static final int TAMANHO = 4;
    static final int MAX_TENTATIVAS = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] senha = preencherSenha();
        int[] tentativa = new int[TAMANHO];

        exibirRegras();

        boolean venceu = false;
        int numeroTentativas = 1;

        while (numeroTentativas <= MAX_TENTATIVAS && !venceu) {
            System.out.println();
            System.out.print("Tentativa " + numeroTentativas + ": ");
            lerTentativa(sc, tentativa);

            int corretos = contarCorretos(senha, tentativa);
            int deslocados = contarDeslocados(senha, tentativa);

            System.out.print("Senha digitada: ");
            for (int i = 0; i < TAMANHO; i++) {
                System.out.print(tentativa[i] + " ");
            }
            System.out.println();
            System.out.println("Digitos corretos: " + corretos);
            System.out.println("Digitos deslocados: " + deslocados);

            if (corretos == TAMANHO) {
                venceu = true;
            } else {
                numeroTentativas++;
            }
        }

        System.out.println();
        if (venceu) {
            System.out.println("Parabens! Voce descobriu a senha em " + numeroTentativas + " tentativa(s). Voce venceu!");
        } else {
            System.out.println("Suas tentativas acabaram. O computador venceu!");
        }
        System.out.print("Senha correta: ");
        for (int i = 0; i < TAMANHO; i++) {
            System.out.print(senha[i] + " ");
        }
        System.out.println();

        sc.close();
    }

    static void exibirRegras(){

        System.out.println("------- JOGO DA SENHA --------");
        System.out.println("Descubra a senha de 4 digitos (valores de 1 a 6)");
        System.out.println();
        System.out.println("/* REGRAS */");
        System.out.println("- Digite um numero por vez ou digite os 4 de uma vez com espacamento entre eles");
        System.out.println("- Voce tem 10 TENTATIVAS");
        System.out.println("- A senha so possui numeros de 1 a 6 ");
    }

    static int[] preencherSenha(){
        Random gerador = new Random();
        int[] senha = new int[TAMANHO];
        for (int i = 0; i < TAMANHO; i++) {
            senha[i] = gerador.nextInt(6) + 1;
        }

        return senha;
    }

    static void lerTentativa(Scanner entrada, int[] tentativa) {
        int numerosLidos = 0;
        while (numerosLidos < TAMANHO) {
            if (entrada.hasNextInt()) {
                int valor = entrada.nextInt();
                if (valor >= 1 && valor <= 6) {
                    tentativa[numerosLidos] = valor;
                    numerosLidos++;
                } else {
                    System.out.println("Valor invalido: " + valor + ". Digite apenas numeros de 1 a 6.");
                }
            } else {
                System.out.println("Entrada invalida: " + entrada.next() + ". Digite apenas numeros de 1 a 6.");
            }
        }
    }

    static int contarCorretos(int[] senha, int[] tentativa) {
        int corretos = 0;
        for (int i = 0; i < TAMANHO; i++) {
            if (senha[i] == tentativa[i]) {
                corretos++;
            }
        }
        return corretos;
    }

    static int contarDeslocados(int[] senha, int[] tentativa) {
        boolean[] usadoSenha = new boolean[TAMANHO];
        boolean[] usadoTentativa = new boolean[TAMANHO];

        for (int i = 0; i < TAMANHO; i++) {
            if (senha[i] == tentativa[i]) {
                usadoSenha[i] = true;
                usadoTentativa[i] = true;
            }
        }

        int deslocados = 0;
        for (int i = 0; i < TAMANHO; i++) {
            if (!usadoTentativa[i]) {
                for (int j = 0; j < TAMANHO; j++) {
                    if (!usadoSenha[j] && tentativa[i] == senha[j]) {
                        usadoSenha[j] = true;
                        deslocados++;
                        break;
                    }
                }
            }
        }
        return deslocados;
    }
}
