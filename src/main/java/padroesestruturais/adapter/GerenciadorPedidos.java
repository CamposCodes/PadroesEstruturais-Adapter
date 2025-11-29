package padroesestruturais.adapter;

public class GerenciadorPedidos {
    
    PlataformaDelivery plataforma;
    AdapterIfood adapterIfood;
    
    public GerenciadorPedidos() {
        plataforma = new AdapterIfood();
        adapterIfood = new AdapterIfood();
    }
    
    public void setPlataforma(PlataformaDelivery plataforma) {
        this.plataforma = plataforma;
    }
    
    public void setPedido(String pedido) {
        plataforma.setPedido(pedido);
    }
    
    public String getPedido() {
        return adapterIfood.getPedido();
    }
    
    public String getPedidoPadronizado() {
        return plataforma.getPedido();
    }
}
