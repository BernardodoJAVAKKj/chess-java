package org.example.Service;

import org.example.Entidades.Rei;
import org.example.Entidades.Tabuleiro;
import org.example.Entidades.Pecas;
import org.example.Enum.Cor;

public class XadrezService {

    private Tabuleiro tabuleiro;

    private Cor turnoAtual;

    public XadrezService(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
        this.turnoAtual = Cor.WHITE;
    }


    public void colocarPeca(Pecas peca, int linha, int coluna) {
        tabuleiro.colocarPeca(peca, linha, coluna);
    }

    private void trocarTurno() {
        turnoAtual = (turnoAtual == Cor.WHITE) ? Cor.BLACK : Cor.WHITE;
    }

    public boolean moverPeca(int origemLinha, int origemColuna,
                             int destinoLinha, int destinoColuna) {

        Pecas p = tabuleiro.getPeca(origemLinha, origemColuna);

        // 1. existe peça?
        if (p == null) {
            System.out.println("Não existe peça na posição de origem.");
            return false;
        }

        // 2. turno correto?
        if (p.getCor() != turnoAtual) {
            System.out.println("Não é o turno dessa peça.");
            return false;
        }

        // 3. movimento válido?
        if (!p.movimentoValido(destinoLinha, destinoColuna, tabuleiro)) {
            System.out.println("Movimento inválido.");
            return false;
        }

        Pecas destino = tabuleiro.getPeca(destinoLinha, destinoColuna);

        // 4. não pode capturar peça da mesma cor
        if (destino != null && destino.getCor() == p.getCor()) {
            System.out.println("Não pode capturar sua própria peça.");
            return false;
        }

        // 5. movimento seguro (não pode se colocar em xeque)
        if (!movimentoSeguro(p, origemLinha, origemColuna, destinoLinha, destinoColuna)) {
            System.out.println("Movimento inválido: você ficaria em xeque!");
            return false;
        }

        // 6. mover peça
        tabuleiro.removerPeca(origemLinha, origemColuna);
        tabuleiro.colocarPeca(p, destinoLinha, destinoColuna);

        // 7. trocar turno
        trocarTurno();

        // 8. verificar xeque no adversário
        if (estaEmXeque(turnoAtual)) {
            System.out.println("XEQUE no jogador " + turnoAtual);

            if (estaEmXequeMate(turnoAtual)) {
                System.out.println("XEQUE-MATE! Fim de jogo.");
            }
        }

        return true;
    }


    private Pecas encontrarRei(Cor cor) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Pecas p = tabuleiro.getPeca(i, j);

                if (p != null && p.getCor() == cor && p instanceof Rei) {
                    return p;
                }
            }
        }
        return null;
    }

    public boolean estaEmXeque(Cor cor) {

        Pecas rei = encontrarRei(cor);

        if (rei == null) {
            return false;
        }

        int linhaRei = rei.getLinha();
        int colunaRei = rei.getColuna();

        // percorre o tabuleiro
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                Pecas p = tabuleiro.getPeca(i, j);

                // pega só peças inimigas
                if (p != null && p.getCor() != cor) {

                    // se alguma consegue atacar o rei → xeque
                    if (p.movimentoValido(linhaRei, colunaRei, tabuleiro)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean movimentoSeguro(Pecas p, int origemLinha, int origemColuna,
                                    int destinoLinha, int destinoColuna) {

        Pecas destino = tabuleiro.getPeca(destinoLinha, destinoColuna);

        // simula movimento
        tabuleiro.removerPeca(origemLinha, origemColuna);
        tabuleiro.colocarPeca(p, destinoLinha, destinoColuna);

        // verifica se ficou em xeque
        boolean emXeque = estaEmXeque(p.getCor());

        // desfaz movimento
        tabuleiro.removerPeca(destinoLinha, destinoColuna);
        tabuleiro.colocarPeca(p, origemLinha, origemColuna);

        // restaura peça capturada (se existia)
        if (destino != null) {
            tabuleiro.colocarPeca(destino, destinoLinha, destinoColuna);
        }

        return !emXeque;
    }

    private boolean existeMovimentoValido(Cor cor) {

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                Pecas p = tabuleiro.getPeca(i, j);

                if (p != null && p.getCor() == cor) {

                    // tenta todos os destinos possíveis
                    for (int linha = 0; linha < 8; linha++) {
                        for (int coluna = 0; coluna < 8; coluna++) {

                            if (p.movimentoValido(linha, coluna, tabuleiro)) {

                                Pecas destino = tabuleiro.getPeca(linha, coluna);

                                // não pode capturar peça própria
                                if (destino != null && destino.getCor() == cor) {
                                    continue;
                                }

                                // verifica se o movimento é seguro
                                if (movimentoSeguro(p, i, j, linha, coluna)) {
                                    return true; // encontrou saída
                                }
                            }
                        }
                    }
                }
            }
        }

        return false; // nenhum movimento resolve
    }

    public boolean estaEmXequeMate(Cor cor) {

        if (!estaEmXeque(cor)) {
            return false;
        }

        if (existeMovimentoValido(cor)) {
            return false;
        }

        return true;
    }

    public Cor getTurnoAtual() {
        return turnoAtual;
    }

}