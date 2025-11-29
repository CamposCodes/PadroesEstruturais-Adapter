package padroesestruturais.adapter;

public class ApiRappi {
    
    private String xmlData;
    
    public String consultarPedidoXml() {
        return this.xmlData;
    }
    
    public void gravarPedidoXml(String xmlData) {
        this.xmlData = xmlData;
    }
}
