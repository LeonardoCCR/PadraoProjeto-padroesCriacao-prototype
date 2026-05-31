public class Metadados implements Cloneable {
    private String autor;

    public Metadados(String autor) {
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}