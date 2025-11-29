package padroesestruturais.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GerenciadorPedidosTest {

    @Test
    void deveRetornarPedidoIfood() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();
        gerenciador.setPedido("IFOOD|IF123|Café,Pão|15.50");

        assertEquals("IFOOD|IF123|Café,Pão|15.50", gerenciador.getPedido());
    }

    @Test
    void deveRetornarPedidoPadronizadoIfood() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();
        gerenciador.setPedido("IFOOD|IF123|Café,Pão|15.50");

        assertEquals("IFOOD|IF123|Café,Pão|15.50", gerenciador.getPedidoPadronizado());
    }

    @Test
    void deveRetornarPedidoRappi() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();
        gerenciador.setPlataforma(new AdapterRappi());
        gerenciador.setPedido("RAPPI|RP456|Suco,Torta|22.00");

        assertEquals("RAPPI|RP456|Suco,Torta|22.00", gerenciador.getPedidoPadronizado());
    }

    @Test
    void deveRetornarPedidoUberEats() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();
        gerenciador.setPlataforma(new AdapterUberEats());
        gerenciador.setPedido("UBEREATS|UE789|Cappuccino;Croissant|18.75");

        assertEquals("UBEREATS|UE789|Cappuccino;Croissant|18.75", gerenciador.getPedidoPadronizado());
    }

    @Test
    void deveConverterJsonIfoodParaPadrao() {
        AdapterIfood adapter = new AdapterIfood();
        adapter.setPedido("IFOOD|IF999|Expresso,Brownie|12.00");

        String pedidoPadrao = adapter.getPedido();

        assertTrue(pedidoPadrao.contains("IFOOD"));
        assertTrue(pedidoPadrao.contains("IF999"));
        assertTrue(pedidoPadrao.contains("Expresso,Brownie"));
        assertTrue(pedidoPadrao.contains("12.00"));
    }

    @Test
    void deveConverterXmlRappiParaPadrao() {
        AdapterRappi adapter = new AdapterRappi();
        adapter.setPedido("RAPPI|RP777|Sanduíche,Refrigerante|25.50");

        String pedidoPadrao = adapter.getPedido();

        assertTrue(pedidoPadrao.contains("RAPPI"));
        assertTrue(pedidoPadrao.contains("RP777"));
        assertTrue(pedidoPadrao.contains("Sanduíche,Refrigerante"));
        assertTrue(pedidoPadrao.contains("25.50"));
    }

    @Test
    void deveConverterFormatoUberEatsParaPadrao() {
        AdapterUberEats adapter = new AdapterUberEats();
        adapter.setPedido("UBEREATS|UE555|Smoothie;Muffin|16.90");

        String pedidoPadrao = adapter.getPedido();

        assertTrue(pedidoPadrao.contains("UBEREATS"));
        assertTrue(pedidoPadrao.contains("UE555"));
        assertTrue(pedidoPadrao.contains("Smoothie;Muffin"));
        assertTrue(pedidoPadrao.contains("16.90"));
    }

    @Test
    void deveTrocarPlataformaEmTempoDeExecucao() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();
        
        gerenciador.setPlataforma(new AdapterIfood());
        gerenciador.setPedido("IFOOD|IF100|Café|5.00");
        assertTrue(gerenciador.getPedidoPadronizado().startsWith("IFOOD"));

        gerenciador.setPlataforma(new AdapterRappi());
        gerenciador.setPedido("RAPPI|RP200|Suco|7.00");
        assertTrue(gerenciador.getPedidoPadronizado().startsWith("RAPPI"));

        gerenciador.setPlataforma(new AdapterUberEats());
        gerenciador.setPedido("UBEREATS|UE300|Chá|4.50");
        assertTrue(gerenciador.getPedidoPadronizado().startsWith("UBEREATS"));
    }

    @Test
    void deveRetornarStringVaziaQuandoPedidoNulo() {
        AdapterIfood adapter = new AdapterIfood();

        String pedido = adapter.getPedido();

        assertEquals("", pedido);
    }

    @Test
    void deveProcessarPedidosComCaracteresEspeciais() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();
        gerenciador.setPedido("IFOOD|IF888|Café com Leite,Pão de Queijo|20.00");

        String pedido = gerenciador.getPedidoPadronizado();

        assertTrue(pedido.contains("Café com Leite"));
        assertTrue(pedido.contains("Pão de Queijo"));
    }

    @Test
    void deveProcessarMultiplosPedidosSequencialmente() {
        GerenciadorPedidos gerenciador = new GerenciadorPedidos();

        gerenciador.setPedido("IFOOD|IF001|Item1|10.00");
        assertEquals("IFOOD|IF001|Item1|10.00", gerenciador.getPedidoPadronizado());

        gerenciador.setPedido("IFOOD|IF002|Item2|15.00");
        assertEquals("IFOOD|IF002|Item2|15.00", gerenciador.getPedidoPadronizado());

        gerenciador.setPedido("IFOOD|IF003|Item3|20.00");
        assertEquals("IFOOD|IF003|Item3|20.00", gerenciador.getPedidoPadronizado());
    }

    @Test
    void deveValidarInterfaceUniformeEntreAdapters() {
        PlataformaDelivery plat1 = new AdapterIfood();
        PlataformaDelivery plat2 = new AdapterRappi();
        PlataformaDelivery plat3 = new AdapterUberEats();

        plat1.setPedido("IFOOD|IF1|Teste|10.00");
        plat2.setPedido("RAPPI|RP1|Teste|10.00");
        plat3.setPedido("UBEREATS|UE1|Teste|10.00");

        assertNotNull(plat1.getPedido());
        assertNotNull(plat2.getPedido());
        assertNotNull(plat3.getPedido());
    }
}
