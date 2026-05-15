package model;

import memento.MementoDocumento;

public class Documento {
    private String titulo;
    private String conteudo;
    private String autor;
    private String versao;

    public Documento(String titulo, String conteudo, String autor, String versao) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
        this.versao = versao;
    }

    public void alterarConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public void alterarAutor(String autor) {
        this.autor = autor;
    }
    public void alterarVersao(String versao) {
        this.versao = versao;
    }
    public void alterarTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void exibirDocumento() {
        System.out.println("titulo: " + titulo);
        System.out.println("autor: " + autor);
        System.out.println("conteudo: " + conteudo);
        System.out.println("versao: " + versao);
        System.out.println("================================================");
    }

    public MementoDocumento salvar() {
        return new MementoDocumento(titulo, conteudo, autor, versao);
    }

    public void restaurar(MementoDocumento memento) {
        this.titulo = memento.getTitulo();
        this.conteudo = memento.getConteudo();
        this.autor = memento.getAutor();
        this.versao = memento.getVersao();

    }


}
