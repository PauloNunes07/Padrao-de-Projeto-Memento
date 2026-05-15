import memento.MementoDocumento;
import model.Documento;
import model.HistoricoDocumento;

public class Main {
    public static void main(String[] args) {
        HistoricoDocumento historico = new HistoricoDocumento();
        // Criando documento inicial exibindo e salvando uma copia
        Documento documento = new Documento("Aulas Padrão de Projeto", "Memento", "Miqueias", "1");
        historico.adicionarDocumento(documento.salvar());

        // Alterando conteudo e salvando a alteraçao
        documento.alterarConteudo("Iterator");

        historico.adicionarDocumento(documento.salvar());
      //  documento.exibirDocumento();
      //  documento.exibirDocumento();
        documento.alterarVersao("2");
        historico.adicionarDocumento(documento.salvar());
       // historico.exibir();
        historico.ultimoDocumento();
        historico.ultimoDocumento();
        historico.exibir();




    }
}
