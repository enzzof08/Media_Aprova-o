package escola.dst1.aprovacoes;

import escola.dst1.aprovacoes.model.AprovacaoAluno;

public class AprovacaoApp {
    public static void main(String[] args) {
        System.out.println("Iniciando Programa");
        AprovacaoAluno aprovacao = new AprovacaoAluno();
        aprovacao.ColetarDados();

    }
}
