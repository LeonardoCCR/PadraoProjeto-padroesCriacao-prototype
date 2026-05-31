import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocumentTest {

    @Test
    void testCloneDiferenteDaInstanciaOriginal() throws CloneNotSupportedException {
        Metadados metadados = new Metadados("Autor Original");
        Document original = new DefaultDocument("Contrato Base", "Texto Padrão", metadados);
        Document clone = original.clone();

        assertNotNull(clone);
        assertNotSame(original, clone);
    }

    @Test
    void testCloneMantemOsMesmosDadosDoOriginal() throws CloneNotSupportedException {
        Metadados metadados = new Metadados("Autor Original");
        Document original = new DefaultDocument("Relatório Anual", "Dados de 2026", metadados);
        Document clone = original.clone();

        assertEquals(original.toString(), clone.toString());
    }

    @Test
    void testAlteracaoNoCloneNaoAfetaOOriginal() throws CloneNotSupportedException {
        Metadados metadados = new Metadados("Autor Original");
        DefaultDocument original = new DefaultDocument("Termos de Uso", "Versão 1.0", metadados);

        DefaultDocument clone = (DefaultDocument) original.clone();

        clone.setTitulo("Termos de Uso - CLIENTE A");
        clone.setConteudo("Versão 1.0 com adendos");
        clone.getMetadados().setAutor("Autor Alterado");

        assertEquals("Termos de Uso", original.getTitulo());
        assertEquals("Versão 1.0", original.getConteudo());
        assertEquals("Autor Original", original.getMetadados().getAutor());

        assertEquals("Termos de Uso - CLIENTE A", clone.getTitulo());
        assertEquals("Versão 1.0 com adendos", clone.getConteudo());
        assertEquals("Autor Alterado", clone.getMetadados().getAutor());
    }

    @Test
    void testDeepCopyMetadados() throws CloneNotSupportedException {
        Metadados metadados = new Metadados("Autor Original");
        DefaultDocument original = new DefaultDocument("Contrato Base", "Texto Padrão", metadados);
        DefaultDocument clone = (DefaultDocument) original.clone();

        assertNotSame(original.getMetadados(), clone.getMetadados());
    }
}