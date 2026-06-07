package padroesestruturais.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EditorTest {

    @Test
    void deveSalvarECarregarConteudoJson() {
        ArquivoJson arquivoJson = new ArquivoJson();
        ILeitor adapter = new JsonLeitorAdapter(arquivoJson);
        Editor editor = new Editor(adapter);

        editor.salvar("{\"titulo\": \"Design Patterns\"}");

        assertEquals("{\"titulo\": \"Design Patterns\"}", editor.carregar());
    }

    @Test
    void deveSalvarECarregarConteudoXml() {
        ArquivoXml arquivoXml = new ArquivoXml();
        ILeitor adapter = new XmlLeitorAdapter(arquivoXml);
        Editor editor = new Editor(adapter);

        editor.salvar("<titulo>Design Patterns</titulo>");

        assertEquals("<titulo>Design Patterns</titulo>", editor.carregar());
    }

    @Test
    void deveUsarMesmaInterfaceParaDiferentesFormatos() {
        ArquivoJson arquivoJson = new ArquivoJson();
        ArquivoXml arquivoXml = new ArquivoXml();

        ILeitor jsonAdapter = new JsonLeitorAdapter(arquivoJson);
        ILeitor xmlAdapter = new XmlLeitorAdapter(arquivoXml);

        jsonAdapter.escreverConteudo("{ \"versao\": 1 }");
        xmlAdapter.escreverConteudo("<versao>1</versao>");

        assertEquals("{ \"versao\": 1 }", jsonAdapter.lerConteudo());
        assertEquals("<versao>1</versao>", xmlAdapter.lerConteudo());
    }
}
