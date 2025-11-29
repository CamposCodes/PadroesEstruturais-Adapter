package padroesestruturais.adapter;

public class ApiUberEats {
    
    private String pedidoFormatado;
    
    public String lerPedido() {
        return this.pedidoFormatado;
    }
    
    public void registrarPedido(String pedidoFormatado) {
        this.pedidoFormatado = pedidoFormatado;
    }
}
