# Adapter — Sistema de Pedidos (Delivery)

<p align="center">
	<a href="https://www.ufjf.br/" rel="noopener">
		<img width=261 height=148 src="https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Logo_da_UFJF.png/640px-Logo_da_UFJF.png" alt="Logo UFJF">
	</a>
</p>

<h3 align="center">DCC078-2025.3-A — Aspectos Avançados em Engenharia de Software (UFJF/ICE)</h3>

---

## 📝 Sumário
- [Sobre](#sobre)
- [Diagrama de Classe](#diagrama)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Exemplo de Uso](#exemplo)
- [Como Executar e Testes](#testes)
- [Autor](#autor)

## 🧐 Sobre <a name="sobre"></a>
> **Disciplina:** DCC078 – Aspectos Avançados em Engenharia de Software   </br>
> **Projeto:** Demonstração do padrão Adapter em um sistema de gerenciamento de pedidos de múltiplas plataformas de delivery   </br>
> **Docente:** Prof. Marco Antônio Pereira Araújo  </br>
> **Data de entrega:** 28/11/2025   </br>
> **Aluno:** [Gabriel Campos Lima Alves](#autor)  </br>

### Padrão Adapter
Implementação do padrão **Adapter** aplicada a um sistema de gerenciamento de pedidos de múltiplas plataformas de delivery (iFood, Rappi, Uber Eats). O foco é trabalhar com interfaces incompatíveis de forma uniforme, demonstrando:
- Uso de uma interface comum (`PlataformaDelivery`) que define o contrato para todas as plataformas
- Adaptação de múltiplos formatos (JSON, XML, Customizado) para um padrão único
- Conversão transparente de pedidos entre diferentes APIs
- Desacoplamento do código cliente das implementações específicas
- Facilidade de adicionar novas plataformas sem alterar código existente
- Tratamento uniforme de diferentes sistemas sem type casting

Também há uma interface de demonstração interativa inclusa: [Interface de Demonstração](https://camposcodes.github.io/PadroesEstruturais-Adapter/)

## 📐 Diagrama de Classe <a name="diagrama"></a>
O diagrama abaixo representa a arquitetura do projeto, enfatizando a adaptação de APIs com interfaces incompatíveis:

```
                    ┌─────────────────┐
                    │ PlataformaDelivery
                    │    (Interface)
                    └────────┬────────┘
                             │
                   ┌─────────┼─────────┐
                   │         │         │
        ┌──────────▼──┐  ┌──▼─────────┐  ┌───────────▼──┐
        │ AdapterIfood│  │ AdapterRappi│  │AdapterUberEats
        └──────────┬──┘  └──┬──────────┘  └───────────┬──┘
                   │         │                         │
        ┌──────────▼──┐  ┌──▼─────────┐  ┌───────────▼──┐
        │  ApiIfood   │  │  ApiRappi   │  │ ApiUberEats
        │   (JSON)    │  │   (XML)     │  │  (Custom)
        └─────────────┘  └─────────────┘  └──────────────┘

┌──────────────────────────────────────────────────────┐
│        GerenciadorPedidos (Client)
│   Utiliza PlataformaDelivery sem conhecer
│   os detalhes das APIs específicas
└──────────────────────────────────────────────────────┘
```

## 🚀 Funcionalidades <a name="funcionalidades"></a>
### Sistema de Gerenciamento de Pedidos - Delivery
- **PlataformaDelivery**: Interface que define o contrato comum para todas as plataformas
- **AdapterIfood**: Adapta a API JSON do iFood para a interface padrão
- **AdapterRappi**: Adapta a API XML do Rappi para a interface padrão
- **AdapterUberEats**: Adapta o formato customizado do Uber Eats para a interface padrão
- **ApiIfood, ApiRappi, ApiUberEats**: APIs adaptadas que simulam as plataformas reais com formatos diferentes
- **GerenciadorPedidos**: Cliente que utiliza os adapters sem conhecer detalhes das implementações específicas

### Recursos
- ✅ Implementação do padrão Adapter via interface `PlataformaDelivery`
- ✅ Conversão de 3 formatos diferentes (JSON, XML, Customizado) para um padrão único
- ✅ Adaptação transparente entre plataformas em tempo de execução
- ✅ Operações de mudança de plataforma dinâmica sem alterar o cliente
- ✅ Cobertura de testes com JUnit 5 (13 testes incluídos)
- ✅ Interface HTML5 interativa para demonstração visual

##  Tecnologias <a name="tecnologias"></a>
- **Java 11+**
- **JUnit 5** - Framework de testes
- **Maven** - Gerenciamento de dependências
- **Git** - Controle de versão
- **HTML5 / CSS3 / JavaScript** - Interface interativa de demonstração

## 📊 Exemplo de Uso <a name="exemplo"></a>
```java
// Criando gerenciador de pedidos
GerenciadorPedidos gerenciador = new GerenciadorPedidos();

// Usando adapter para iFood (JSON)
gerenciador.setPlataforma(new AdapterIfood());
gerenciador.setPedido("IFOOD|IF123|Café,Pão|15.50");

String pedidoPadrao = gerenciador.getPedidoPadronizado();
// Resultado: IFOOD|IF123|Café,Pão|15.50

// Trocando para Rappi (XML) - mesma interface!
gerenciador.setPlataforma(new AdapterRappi());
gerenciador.setPedido("RAPPI|RP456|Suco,Torta|22.00");

pedidoPadrao = gerenciador.getPedidoPadronizado();
// Resultado: RAPPI|RP456|Suco,Torta|22.00

// Trocando para Uber Eats (Customizado)
gerenciador.setPlataforma(new AdapterUberEats());
gerenciador.setPedido("UBEREATS|UE789|Cappuccino;Croissant|18.75");

pedidoPadrao = gerenciador.getPedidoPadronizado();
// Resultado: UBEREATS|UE789|Cappuccino;Croissant|18.75

// O cliente nunca precisou conhecer os detalhes de cada API!
```

## 🧪 Como Executar e Testes <a name="testes"></a>
### Pré-requisitos
- Java 11 ou superior
- Maven 3.6+

### Comandos
```bash
# Compilar o projeto
mvn clean compile

# Executar testes
mvn test

# Executar teste específico (exemplo)
mvn test -Dtest=padroesestruturais.adapter.GerenciadorPedidosTest

# Empacotar
mvn package
```

### Interface de Demonstração Interativa
- Abra o arquivo `index.html` para visualizar o padrão em ação
- A interface apresenta:
  - Explicação visual do padrão Adapter
  - Comparação de formatos (JSON, XML, Customizado)
  - Conversor interativo de pedidos (seção principal)
  - Exemplos de código da implementação
  - Plataformas de delivery e seus formatos
  - Benefícios e casos de uso do padrão
  - Demonstração ao vivo de múltiplas plataformas

### Testes Inclusos
1. **deveRetornarPedidoIfood** - Valida pedido armazenado no adapter iFood
2. **deveRetornarPedidoPadronizadoIfood** - Verifica conversão de pedido iFood
3. **deveRetornarPedidoRappi** - Testa troca de plataforma para Rappi
4. **deveRetornarPedidoUberEats** - Testa troca de plataforma para Uber Eats
5. **deveConverterJsonIfoodParaPadrao** - Valida conversão JSON → Padrão
6. **deveConverterXmlRappiParaPadrao** - Valida conversão XML → Padrão
7. **deveConverterFormatoUberEatsParaPadrao** - Valida conversão Uber Eats → Padrão
8. **deveTrocarPlataformaEmTempoDeExecucao** - Testa flexibilidade do adapter
9. **deveRetornarStringVaziaQuandoPedidoNulo** - Valida tratamento de null
10. **deveProcessarPedidosComCaracteresEspeciais** - Testa caracteres especiais
11. **deveProcessarMultiplosPedidosSequencialmente** - Valida múltiplos pedidos
12. **deveValidarInterfaceUniformeEntreAdapters** - Testa contrato comum

## 👨‍💻 Autor <a name="autor"></a>
**Gabriel Campos Lima Alves**  
Matrícula: 202176005  
Email: campos.gabriel@estudante.ufjf.br  
GitHub: [@CamposCodes](https://github.com/CamposCodes)

---

*Projeto de uso acadêmico exclusivo para a disciplina DCC078 - UFJF*
