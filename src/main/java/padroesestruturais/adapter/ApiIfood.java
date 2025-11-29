package padroesestruturais.adapter;

public class ApiIfood {
    
    private String jsonPedido;
    
    public String obterPedidoJson() {
        return this.jsonPedido;
    }
    
    public void receberPedidoJson(String jsonPedido) {
        this.jsonPedido = jsonPedido;
    }
}
