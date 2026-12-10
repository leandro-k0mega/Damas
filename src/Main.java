import java.util.Scanner;

public class Main {

    public static void exibir(char[][] tabuleiro){
        for(int i = 0; i < 8; i++){
            System.out.print(i + " ");
            for(int j = 0; j < 8; j++){
                System.out.print("|" + tabuleiro[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static boolean pecaJogador(char peca, String jogador){
        if(jogador.equals("Preto")){
            return peca == 'p' || peca == 'P';
        }
        else {
            return peca == 'b' || peca == 'B';
        }
    }

    public static boolean pecaAdversario(char peca, String jogador){
        if(jogador.equals("Preto")){
            return peca == 'b' || peca == 'B';
        }
        else {
            return peca == 'p' || peca == 'P';
        }
    }

    public static boolean movimentoValido(char[][] tabuleiro, String jogador, int lOrig, int cOrig, int lDest, int cDest) {
        if (lOrig < 0 || lOrig > 7 || cOrig < 0 || cOrig > 7 || lDest < 0 || lDest > 7 || cDest < 0 || cDest > 7) {
            return false;
        }

        char peca = tabuleiro[lOrig][cOrig];
        if (!pecaJogador(peca, jogador) || tabuleiro[lDest][cDest] != ' ') {
            return false;
        }

        int deltaLinha = lDest - lOrig;
        int deltaColuna = cDest - cOrig;

        if (Math.abs(deltaColuna) == 1 && Math.abs(deltaLinha) == 1) {
            if (peca == 'p') {
                return deltaLinha == -1;
            } else if (peca == 'b') {
                return deltaLinha == 1;
            } else {
                return true;
            }
        }


        if (Math.abs(deltaColuna) == 2 && Math.abs(deltaLinha) == 2) {
            int meioLinha = (lOrig + lDest) / 2;
            int meioColuna = (cOrig + cDest) / 2;
            char pecaMeio = tabuleiro[meioLinha][meioColuna];


            if (!pecaAdversario(pecaMeio, jogador)) {
                return false;
            }

            if (peca == 'p') {
                return deltaLinha == -2;
            } else if (peca == 'b') {
                return deltaLinha == 2;
            } else {
                return true;
            }
        }

        return false;
    }

    public static int contarPecas(char[][] tabuleiro, String jogador) {
        int total = 0;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (pecaJogador(tabuleiro[i][j], jogador)) {
                    total++;
                }
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tabuleiro = new char[8][8];
        String jogadorAtual = "Preto";

        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                if(i < 3 && (i + j) % 2 != 0){
                    tabuleiro[i][j] = 'b';
                }else if(i > 4 && (i + j) % 2 != 0) {
                    tabuleiro[i][j] = 'p';
                } else{
                tabuleiro[i][j] = ' ';
                }
            }
        }

        exibir(tabuleiro);

        while (contarPecas(tabuleiro, "Preto") > 0 && contarPecas(tabuleiro, "Branco") > 0) {
            System.out.println("\nVez do jogador " + jogadorAtual);

            int lOrig, cOrig, lDest, cDest;

            while (true) {
                System.out.print("Linha de origem (0-7): ");
                lOrig = sc.nextInt();
                System.out.print("Coluna de origem (0-7): ");
                cOrig = sc.nextInt();
                System.out.print("Linha de destino (0-7): ");
                lDest = sc.nextInt();
                System.out.print("Coluna de destino (0-7): ");
                cDest = sc.nextInt();

                if (movimentoValido(tabuleiro, jogadorAtual, lOrig, cOrig, lDest, cDest)) {
                    break;
                }
                System.out.println("Movimento inválido! Verifique a peça, a diagonal ou se a casa está livre.");
            }

            char pecaMovida = tabuleiro[lOrig][cOrig];
            tabuleiro[lDest][cDest] = pecaMovida;
            tabuleiro[lOrig][cOrig] = ' ';

            if (Math.abs(lDest - lOrig) == 2) {
                int meioLinha = (lOrig + lDest) / 2;
                int meioColuna = (cOrig + cDest) / 2;
                tabuleiro[meioLinha][meioColuna] = ' ';
                System.out.println("Peça adversária capturada!");
            }

            if (pecaMovida == 'p' && lDest == 0) {
                tabuleiro[lDest][cDest] = 'P';
                System.out.println("Peça preta promovida a Dama (P)!");
            } else if (pecaMovida == 'b' && lDest == 7) {
                tabuleiro[lDest][cDest] = 'B';
                System.out.println("Peça branca promovida a Dama (B)!");
            }

            exibir(tabuleiro);

            jogadorAtual = jogadorAtual.equals("Preto") ? "Branco" : "Preto";
        }

        if (contarPecas(tabuleiro, "Preto") == 0) {
            System.out.println("\nFim de jogo! O jogador Branco venceu!");
        } else {
            System.out.println("\nFim de jogo! O jogador Preto venceu!");
        }

    }
}