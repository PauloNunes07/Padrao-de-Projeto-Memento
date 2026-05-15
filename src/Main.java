import memento.MementoDocumento;
import model.Documento;
import model.HistoricoDocumento;

public class Main {
    public static void main(String[] args) {
        // Criando documento e o historico
        Documento documento = new Documento("Aula Padrão De Projeto", "Memento", "Miqueias", "1");
        HistoricoDocumento historico = new HistoricoDocumento();

        // Salvando e exibindo a 1° Versão
        historico.adicionarDocumento(documento.salvar());
        System.out.println("----- Documento ------");
        documento.exibirDocumento();
        // Adicionando ao historico e alterando o conteudo e atualizando a versão
        documento.alterarConteudo("Proximo padrão");
        documento.alterarVersao("1.1");
        historico.adicionarDocumento(documento.salvar());
        documento.exibirDocumento();

        documento.alterarConteudo("Template method");
        documento.alterarVersao("1.2");
        System.out.println("----- Documento -----");
        documento.exibirDocumento();

        MementoDocumento memento1 = historico.ultimoDocumento();

        System.out.println("Restaurando documento");
        if(memento1 != null) {
            documento.restaurar(memento1);
        }

        System.out.println("----- Documento -----");
        documento.exibirDocumento();

        MementoDocumento memento2 = historico.ultimoDocumento();
        if(memento2 != null) {
            documento.restaurar(memento2);
        }

        // documento voltando ao seu esta inicial
        System.out.println("Restaurando documento");

        System.out.println("----- Documento -----");
        documento.exibirDocumento();




    }
}
