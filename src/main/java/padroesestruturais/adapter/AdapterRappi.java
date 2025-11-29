package padroesestruturais.adapter;

public class AdapterRappi implements PlataformaDelivery {
    
    private ApiRappi apiRappi;
    
    public AdapterRappi() {
        this.apiRappi = new ApiRappi();
    }
    
    @Override
    public String getPedido() {
        String xmlPedido = apiRappi.consultarPedidoXml();
        
        if (xmlPedido == null || xmlPedido.isEmpty()) {
            return "";
        }
        
        return converterXmlParaPadrao(xmlPedido);
    }
    
    @Override
    public void setPedido(String pedido) {
        String xmlPedido = converterPadraoParaXml(pedido);
        apiRappi.gravarPedidoXml(xmlPedido);
    }
    
    private String converterXmlParaPadrao(String xml) {
        String codigo = extrairTagXml(xml, "codigo");
        String produtos = extrairTagXml(xml, "produtos");
        String total = extrairTagXml(xml, "total");
        
        return "RAPPI|" + codigo + "|" + produtos + "|" + total;
    }
    
    private String converterPadraoParaXml(String pedido) {
        String[] partes = pedido.split("\\|");
        
        if (partes.length < 4) {
            return "";
        }
        
        return "<pedido><codigo>" + partes[1] + "</codigo><produtos>" + 
               partes[2] + "</produtos><total>" + partes[3] + "</total></pedido>";
    }
    
    private String extrairTagXml(String xml, String tag) {
        int inicio = xml.indexOf("<" + tag + ">") + tag.length() + 2;
        int fim = xml.indexOf("</" + tag + ">");
        return xml.substring(inicio, fim);
    }
}
