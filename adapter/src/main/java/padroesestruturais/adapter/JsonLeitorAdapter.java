package padroesestruturais.adapter;

public class JsonLeitorAdapter implements ILeitor {

    private ArquivoJson arquivoJson;

    public JsonLeitorAdapter(ArquivoJson arquivoJson) {
        this.arquivoJson = arquivoJson;
    }

    @Override
    public String lerConteudo() {
        return arquivoJson.obterJson();
    }

    @Override
    public void escreverConteudo(String texto) {
        arquivoJson.definirJson(texto);
    }
}
