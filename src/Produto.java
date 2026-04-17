public class Produto {

  private int id;
  private String descricao;
  private int quantidade;
  private double valorUnitario;

  public Produto(int id, String descricao, int quantidade, double valorUnitario) {
    this.id = id;
    this.descricao = descricao;
    this.quantidade = quantidade;
    this.valorUnitario = valorUnitario;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public int getQuantidade() {
    return quantidade;
  }

  public void setQuantidade(int quantidade) {
    this.quantidade = quantidade;
  }

  public double getValorUnitario() {
    return valorUnitario;
  }

  public void setValorUnitario(double valorUnitario) {
    this.valorUnitario = valorUnitario;
  }

  @Override
  public String toString() {
    return "Produto [descricao=" + descricao + ", quantidade=" + quantidade + ", valorUnitario=" + valorUnitario + "]";
  }
}
