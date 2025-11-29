package padroesestruturais.adapter;

public class AdapterIfood implements PlataformaDelivery {
    
    private ApiIfood apiIfood;
    
    public AdapterIfood() {
        this.apiIfood = new ApiIfood();
    }
    
    @Override
    public String getPedido() {
        String jsonPedido = apiIfood.obterPedidoJson();
        
        if (jsonPedido == null || jsonPedido.isEmpty()) {
            return "";
        }
        
        return converterJsonParaPadrao(jsonPedido);
    }
    
    @Override
    public void setPedido(String pedido) {
        String jsonPedido = converterPadraoParaJson(pedido);
        apiIfood.receberPedidoJson(jsonPedido);
    }
    
    private String converterJsonParaPadrao(String json) {
        String idPedido = extrairValor(json, "id_pedido");
        String itens = extrairValor(json, "itens");
        String valorTotal = extrairValor(json, "valor_total");
        
        return "IFOOD|" + idPedido + "|" + itens + "|" + valorTotal;
    }
    
    private String converterPadraoParaJson(String pedido) {
        String[] partes = pedido.split("\\|");
        
        if (partes.length < 4) {
            return "";
        }
        
        return "{\"id_pedido\":\"" + partes[1] + "\",\"itens\":\"" + 
               partes[2] + "\",\"valor_total\":\"" + partes[3] + "\"}";
    }
    
    private String extrairValor(String json, String campo) {
        int inicio = json.indexOf("\"" + campo + "\":\"") + campo.length() + 4;
        int fim = json.indexOf("\"", inicio);
        return json.substring(inicio, fim);
    }
}
