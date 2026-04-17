import java.util.List;

public class Carrinho {

  private int cliente;
  private List<Produto> produto;
  private int quantidade;

  public Carrinho(int cliente, List<Produto> produto, int quantidade) {
    this.cliente = cliente;
    this.produto = produto;
    this.quantidade = quantidade;
  }

  

}
