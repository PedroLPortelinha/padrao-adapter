package padroesestruturais.adapter;

public class Editor {

    private ILeitor leitor;

    public Editor(ILeitor leitor) {
        this.leitor = leitor;
    }

    public void salvar(String conteudo) {
        leitor.escreverConteudo(conteudo);
    }

    public String carregar() {
        return leitor.lerConteudo();
    }
}
