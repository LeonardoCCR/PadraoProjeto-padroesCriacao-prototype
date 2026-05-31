public class DefaultDocument implements Document, Cloneable {
    private String titulo;
    private String conteudo;
    private Metadados metadados;
    //depois eu faço um clone próprio para o objeto associado

    public DefaultDocument(String titulo, String conteudo, Metadados metadados) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.metadados = metadados;
    }

    @Override
    public DefaultDocument clone() throws CloneNotSupportedException {

        DefaultDocument docClone = (DefaultDocument) super.clone();

        docClone.metadados = (Metadados) docClone.metadados.clone();

        return docClone;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Metadados getMetadados() {
        return metadados;
    }

    public void setMetadados(Metadados metadados) {
        this.metadados = metadados;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }


}