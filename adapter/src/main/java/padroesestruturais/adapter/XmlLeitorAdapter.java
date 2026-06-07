package padroesestruturais.adapter;

public class XmlLeitorAdapter implements ILeitor {

    private ArquivoXml arquivoXml;

    public XmlLeitorAdapter(ArquivoXml arquivoXml) {
        this.arquivoXml = arquivoXml;
    }

    @Override
    public String lerConteudo() {
        return arquivoXml.obterXml();
    }

    @Override
    public void escreverConteudo(String texto) {
        arquivoXml.definirXml(texto);
    }
}
