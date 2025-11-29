package padroesestruturais.adapter;

public class AdapterUberEats implements PlataformaDelivery {
    
    private ApiUberEats apiUberEats;
    
    public AdapterUberEats() {
        this.apiUberEats = new ApiUberEats();
    }
    
    @Override
    public String getPedido() {
        String pedidoUber = apiUberEats.lerPedido();
        
        if (pedidoUber == null || pedidoUber.isEmpty()) {
            return "";
        }
        
        return converterUberParaPadrao(pedidoUber);
    }
    
    @Override
    public void setPedido(String pedido) {
        String pedidoUber = converterPadraoParaUber(pedido);
        apiUberEats.registrarPedido(pedidoUber);
    }
    
    private String converterUberParaPadrao(String pedidoUber) {
        return "UBEREATS|" + pedidoUber;
    }
    
    private String converterPadraoParaUber(String pedido) {
        String[] partes = pedido.split("\\|");
        
        if (partes.length < 4) {
            return "";
        }
        
        return partes[1] + "|" + partes[2] + "|" + partes[3];
    }
}
