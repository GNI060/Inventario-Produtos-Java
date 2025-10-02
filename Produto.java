public class Produto {
    private int numeroDoItem;
    private String nomeDoProduto;
    private int unidadesEmEstoque;
    private double precoPorUnidade;
    private boolean ativo = true;

    public Produto(int numeroDoItem, String nomeDoProduto, int unidadesEmEstoque, double precoPorUnidade) {
        this.numeroDoItem = numeroDoItem;
        this.nomeDoProduto = nomeDoProduto;
        this.unidadesEmEstoque = unidadesEmEstoque;
        this.precoPorUnidade = precoPorUnidade;
        this.ativo = true;
    }

    // Getter
    public int getNumeroDoItem() {
        return numeroDoItem;
    }

    public String getNomeDoProduto() {
        return nomeDoProduto;
    }

    public int getUnidadesEmEstoque() {
        return unidadesEmEstoque;
    }

    public double getPrecoPorUnidade() {
        return precoPorUnidade;
    }

    public boolean isAtivo() {
        return ativo;
    }

    // Setters
    public void setNumeroDoItem(int numeroDoItem) {
        this.numeroDoItem = numeroDoItem;
    }

    public void setNomeDoProduto(String nomeDoProduto) {
        this.nomeDoProduto = nomeDoProduto;
    }

    public void setUnidadesEmEstoque(int unidadesEmEstoque) {
        this.unidadesEmEstoque = unidadesEmEstoque;
    }

    public void setPrecoPorUnidade(double precoPorUnidade) {
        this.precoPorUnidade = precoPorUnidade;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getStatusProduto() {
        return ativo ? "Ativo" : "Descontinuado";
    }

    public double getValorInventario() {
        return precoPorUnidade * unidadesEmEstoque;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Número do Item\t\t: %d\n" +
            "Nome\t\t\t: %s\n" +
            "Quantidade em Estoque\t: %d\n" +
            "Preço\t\t\t: R$ %.2f\n" +
            "Valor do Estoque\t\t: R$ %.2f\n" +
            "Status do Produto\t\t: %s",
            numeroDoItem, nomeDoProduto, unidadesEmEstoque, precoPorUnidade, 
            getValorInventario(), getStatusProduto()
        );
    }
}