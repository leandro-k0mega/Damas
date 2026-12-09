import java.util.Scanner;

public class Main {

    public static void exibir(char[][] tabuleiro){
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                System.out.print("|" + tabuleiro[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tabuleiro = new char[8][8];
        String jogadorAtual = "Preto";
        int jogada = 0, i, j, linha, coluna;

        for(i = 0; i < 3; i++){
            for(j = 0; j < 8; j++){
                if((i + j) % 2 != 0){
                    tabuleiro[i][j] = 'b';
                }
            }
        }

        for(i = 0; i < 3; i++){
            for(j = 0; j < 8; j++){
                if((i + j) % 2 == 0){
                    tabuleiro[i][j] = ' ';
                }
            }
        }

        for(i = 3; i < 5; i++){
            for(j = 0; j < 8; j++){
                tabuleiro[i][j] = ' ';
            }
        }

        for(i = 5; i < 8; i++){
            for(j = 0; j < 8; j++){
                if((i + j) % 2 != 0){
                    tabuleiro[i][j] = 'p';
                }
            }
        }

        for(i = 5; i < 8; i++){
            for(j = 0; j < 8; j++){
                if((i + j) % 2 == 0){
                    tabuleiro[i][j] = ' ';
                }
            }
        }

        exibir(tabuleiro);

        do{
            System.out.println("\nVez do jogador " + jogadorAtual);
            if(jogadorAtual.equals("Preto")){
                System.out.print("Digite a linha da peca que você deseja mover (entre 5 a 7): ");
                i = sc.nextInt();
                System.out.print("Digite a coluna da peca que você deseja mover (entre 0 a 7): ");
                j = sc.nextInt();
                System.out.print("Digite a linha para onde está peca deve ir (entre 0 a 4): ");
                linha = sc.nextInt();
                System.out.print("Digite a coluna para onde está peca deve ir (entre 0 a 7): ");
                coluna = sc.nextInt();
            }
            else{
                System.out.print("Digite a linha da peca que você deseja mover (entre 0 a 2): ");
                i = sc.nextInt();
                System.out.print("Digite a coluna da peca que você deseja mover (entre 0 a 7): ");
                j = sc.nextInt();
                System.out.print("Digite a linha para onde está peca deve ir (entre 0 a 4): ");
                linha = sc.nextInt();
                System.out.print("Digite a coluna para onde está peca deve ir (entre 0 a 7): ");
                coluna = sc.nextInt();
            }
            while(i < 0 || i > 7 || j < 0 || j > 7 || linha < 0 || linha > 7 || coluna < 0 || coluna > 7 || tabuleiro[linha][coluna] != ' '){
                System.out.println("Essa posição não existe ou já está ocupada! Tente novamente.");
                if(jogadorAtual.equals("Preto")){
                    System.out.print("Digite a linha da peca que você deseja mover (entre 0 a 7): ");
                    i = sc.nextInt();
                    System.out.print("Digite a coluna da peca que você deseja mover (entre 0 a 7): ");
                    j = sc.nextInt();
                    System.out.print("Digite a linha para onde está peca deve ir (entre 0 a 7): ");
                    linha = sc.nextInt();
                    System.out.print("Digite a coluna para onde está peca deve ir (entre 0 a 7): ");
                    coluna = sc.nextInt();
                }
                else {
                    System.out.print("Digite a linha da peca que você deseja mover (entre 0 a 7): ");
                    i = sc.nextInt();
                    System.out.print("Digite a coluna da peca que você deseja mover (entre 0 a 7): ");
                    j = sc.nextInt();
                    System.out.print("Digite a linha para onde está peca deve ir (entre 0 a 7): ");
                    linha = sc.nextInt();
                    System.out.print("Digite a coluna para onde está peca deve ir (entre 0 a 7): ");
                    coluna = sc.nextInt();
                }
            }

            int deltaLinha = linha - i;
            int deltaColuna = coluna - j;

            boolean b = Math.abs(deltaColuna) == 1;

            exibir(tabuleiro);

            jogadorAtual = (jogadorAtual.equals("Preto")) ? "Branco" : "Preto";

        } while((i >= 0 && i <= 7) && (j >= 0 && j <= 7) && (linha >= 0 && linha <= 7) && (coluna >= 0 && coluna <= 7) &&
                tabuleiro[linha][coluna] == ' ' && (tabuleiro[i][j] == 'b' || tabuleiro[i][j] == 'B' ||
                tabuleiro[i][j] == 'p' || tabuleiro[i][j] == 'P'));

    }
}