package com.hamburgueria;

import com.hamburgueria.app.AtendimentoFacade;
import com.hamburgueria.app.Hamburgueria;
import com.hamburgueria.comportamento.AppCliente;
import com.hamburgueria.comportamento.ComandoAdicionarItem;
import com.hamburgueria.comportamento.DescontoCupom;
import com.hamburgueria.comportamento.GerenciadorComandos;
import com.hamburgueria.comportamento.HistoricoPedido;
import com.hamburgueria.comportamento.InterpretadorPreco;
import com.hamburgueria.comportamento.MementoPedido;
import com.hamburgueria.comportamento.PainelCozinha;
import com.hamburgueria.comportamento.PreparoCarne;
import com.hamburgueria.comportamento.SemDesconto;
import com.hamburgueria.comportamento.VisitorCalorias;
import com.hamburgueria.criacao.FabricaComboTradicional;
import com.hamburgueria.criacao.FabricaXBurguer;
import com.hamburgueria.criacao.HamburguerBuilder;
import com.hamburgueria.criacao.IFabricaCombo;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;
import com.hamburgueria.dominio.IItemPedido;
import com.hamburgueria.dominio.Ingrediente;
import com.hamburgueria.dominio.Pedido;
import com.hamburgueria.estrutura.AdapterPix;
import com.hamburgueria.estrutura.CaixaProxy;
import com.hamburgueria.estrutura.CategoriaCardapio;
import com.hamburgueria.estrutura.ComBacon;
import com.hamburgueria.estrutura.ComCheddarExtra;
import com.hamburgueria.estrutura.EntregaDelivery;
import com.hamburgueria.estrutura.FabricaIngredientes;
import com.hamburgueria.estrutura.GatewayPixExterno;
import com.hamburgueria.estrutura.ICaixa;
import com.hamburgueria.estrutura.IFormaPagamento;
import com.hamburgueria.estrutura.PagamentoDinheiro;
import com.hamburgueria.estrutura.TipoEntrega;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HamburgueriaIntegradaTest {

    @Test
    void singletonDeveRetornarSempreAMesmaInstancia() {
        Hamburgueria a = Hamburgueria.getInstancia();
        Hamburgueria b = Hamburgueria.getInstancia();
        assertEquals(a, b);
    }

    @Test
    void builderDeveConstruirHamburguerComIngredientes() {
        Hamburguer h = new HamburguerBuilder("Teste", 10.0)
                .comIngrediente(new Ingrediente("Queijo", 3.0, 100))
                .comIngrediente(new Ingrediente("Bacon", 4.0, 120))
                .construir();
        assertEquals(17.0, h.getPreco());
        assertEquals(220, h.getCalorias());
    }

    @Test
    void factoryMethodDeveCriarHamburguerCompleto() {
        Hamburguer h = new FabricaXBurguer().criar();
        assertEquals("X-Burguer", h.getNome());
        assertTrue(h.getPreco() > 0);
    }

    @Test
    void abstractFactoryDeveCriarFamiliaDeItens() {
        IFabricaCombo fabrica = new FabricaComboTradicional();
        assertEquals("X-Burguer", fabrica.criarHamburguer().getNome());
        assertEquals("Refrigerante", fabrica.criarBebida().getNome());
        assertEquals("Batata Frita", fabrica.criarAcompanhamento().getNome());
    }

    @Test
    void prototypeDeveClonarHamburguerCentralComDeepCopy() {
        Hamburguer original = new HamburguerBuilder("Original", 10.0)
                .comIngrediente(new Ingrediente("Queijo", 3.0, 100))
                .construir();
        Hamburguer clone = original.clone();

        assertNotSame(original, clone);
        assertNotSame(original.getIngredientes(), clone.getIngredientes());

        clone.adicionarIngrediente(new Ingrediente("Bacon", 4.0, 120));
        assertEquals(1, original.getIngredientes().size());
        assertEquals(2, clone.getIngredientes().size());
    }

    @Test
    void decoratorDeveEnvolverHamburguerMantendoInterfaceCentral() {
        Hamburguer base = new FabricaXBurguer().criar();
        double precoBase = base.getPreco();

        IItemPedido comBacon = new ComBacon(base);
        IItemPedido completo = new ComCheddarExtra(comBacon);

        assertEquals(precoBase + 4.0 + 3.5, completo.getPreco());
        assertTrue(completo.getDescricao().contains("Bacon"));
        assertTrue(completo.getDescricao().contains("Cheddar"));
    }

    @Test
    void decoratorEhItemPedidoEPodeEntrarNoPedido() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        IItemPedido lancheDecorado = new ComBacon(new FabricaXBurguer().criar());
        pedido.adicionarItem(lancheDecorado);
        assertEquals(1, pedido.getItens().size());
    }

    @Test
    void compositeDeveAgruparItensCentrais() {
        CategoriaCardapio cat = new CategoriaCardapio("Lanches");
        cat.adicionar(new FabricaXBurguer().criar());
        cat.adicionar(new Bebida("Suco", 8.0, 100, 300));
        assertEquals(8.0 + new FabricaXBurguer().criar().getPreco(), cat.getPreco());
    }

    @Test
    void flyweightDeveCompartilharIngredientes() {
        FabricaIngredientes fabrica = new FabricaIngredientes();
        Ingrediente q1 = fabrica.obter("Queijo", 3.0, 100);
        Ingrediente q2 = fabrica.obter("Queijo", 3.0, 100);
        assertEquals(q1, q2);
        assertEquals(1, fabrica.getQuantidadeCriada());
    }

    @Test
    void stateDeveAvancarPelosEstados() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        assertEquals("Recebido", pedido.getEstado().getNome());
        pedido.avancarEstado();
        assertEquals("Em Preparo", pedido.getEstado().getNome());
        pedido.avancarEstado();
        assertEquals("Pronto", pedido.getEstado().getNome());
        pedido.avancarEstado();
        assertEquals("Entregue", pedido.getEstado().getNome());
    }

    @Test
    void observerDeveSerNotificadoQuandoEstadoMuda() {
        Pedido pedido = new Pedido(7, new com.hamburgueria.comportamento.EstadoRecebido());
        PainelCozinha cozinha = new PainelCozinha();
        AppCliente app = new AppCliente();
        pedido.inscrever(cozinha);
        pedido.inscrever(app);

        pedido.avancarEstado();
        pedido.avancarEstado();

        assertEquals(2, cozinha.getNotificacoes().size());
        assertEquals(2, app.getNotificacoes().size());
        assertTrue(cozinha.getNotificacoes().get(0).contains("Em Preparo"));
    }

    @Test
    void strategyDeveAplicarDescontoNoPedido() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        pedido.adicionarItem(new Bebida("Refri", 100.0, 0, 500));

        pedido.setCalculoDesconto(new SemDesconto());
        assertEquals(100.0, pedido.getValorFinal());

        pedido.setCalculoDesconto(new DescontoCupom(10.0));
        assertEquals(90.0, pedido.getValorFinal());
    }

    @Test
    void mementoDeveSalvarERestaurarItensDoPedido() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        pedido.adicionarItem(new Bebida("Refri", 7.0, 0, 500));

        HistoricoPedido historico = new HistoricoPedido();
        historico.salvar(pedido.salvar());

        pedido.adicionarItem(new Bebida("Suco", 9.0, 0, 400));
        assertEquals(2, pedido.getItens().size());

        MementoPedido m = historico.desfazer();
        pedido.restaurar(m);
        assertEquals(1, pedido.getItens().size());
    }

    @Test
    void commandDeveAdicionarItensAoPedidoComUndo() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        GerenciadorComandos gerenciador = new GerenciadorComandos();

        gerenciador.executar(new ComandoAdicionarItem(pedido, new Bebida("A", 5.0, 0, 300)));
        gerenciador.executar(new ComandoAdicionarItem(pedido, new Bebida("B", 6.0, 0, 300)));
        assertEquals(2, pedido.getItens().size());

        gerenciador.desfazerUltimo();
        assertEquals(1, pedido.getItens().size());
    }

    @Test
    void iteratorDevePercorrerItensDoPedido() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        pedido.adicionarItem(new Bebida("A", 5.0, 0, 300));
        pedido.adicionarItem(new Bebida("B", 6.0, 0, 300));

        int contador = 0;
        for (IItemPedido item : pedido) {
            contador++;
        }
        assertEquals(2, contador);
    }

    @Test
    void visitorDeveCalcularCaloriasPercorrendoPedido() {
        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        pedido.adicionarItem(new Bebida("Refri", 7.0, 200, 500));
        pedido.adicionarItem(new Bebida("Suco", 9.0, 120, 400));

        VisitorCalorias visitor = new VisitorCalorias();
        for (IItemPedido item : pedido) {
            item.aceitar(visitor);
        }
        assertEquals(320, visitor.getTotal());
    }

    @Test
    void visitorDevePercorrerCompositeRecursivamente() {
        CategoriaCardapio cardapio = new CategoriaCardapio("Menu");
        cardapio.adicionar(new Bebida("Refri", 7.0, 200, 500));
        CategoriaCardapio sub = new CategoriaCardapio("Sucos");
        sub.adicionar(new Bebida("Laranja", 9.0, 120, 400));
        cardapio.adicionar(sub);

        VisitorCalorias visitor = new VisitorCalorias();
        cardapio.aceitar(visitor);
        assertEquals(320, visitor.getTotal());
    }

    @Test
    void templateMethodDeveSeguirEsqueletoFixo() {
        PreparoCarne preparo = new PreparoCarne();
        java.util.List<String> passos = preparo.preparar();
        assertEquals("Chapa acesa", passos.get(0));
        assertEquals("Pedido embalado", passos.get(passos.size() - 1));
        assertEquals(4, passos.size());
    }

    @Test
    void interpreterDeveAvaliarFormulaDePreco() {
        InterpretadorPreco i = new InterpretadorPreco("20 + 5 * 2");
        assertEquals(50.0, i.interpretar());
    }

    @Test
    void adapterDeveTraduzirPagamentoPixParaGatewayExterno() {
        IFormaPagamento pix = new AdapterPix(new GatewayPixExterno(), "loja@pix.com");
        assertTrue(pix.pagar(50.0));
        assertEquals("PIX", pix.getNome());
    }

    @Test
    void bridgeDeveCombinarEntregaComFormaPagamento() {
        IFormaPagamento pix = new AdapterPix(new GatewayPixExterno(), "loja@pix.com");
        TipoEntrega deliveryPix = new EntregaDelivery(pix, 8.0);
        assertTrue(deliveryPix.processar(50.0).contains("PIX"));

        IFormaPagamento dinheiro = new PagamentoDinheiro();
        TipoEntrega deliveryDinheiro = new EntregaDelivery(dinheiro, 8.0);
        assertTrue(deliveryDinheiro.processar(50.0).contains("Dinheiro"));
    }

    @Test
    void proxyDeveBloquearEstornoDeNaoGerente() {
        ICaixa caixa = new CaixaProxy();
        caixa.registrarVenda(100.0);
        assertThrows(IllegalArgumentException.class, () -> caixa.estornar(50.0, false));
        assertTrue(caixa.estornar(50.0, true).contains("Estorno"));
    }

    @Test
    void proxyDeveFazerLazyLoading() {
        CaixaProxy caixa = new CaixaProxy();
        assertFalse(caixa.caixaInicializado());
        caixa.registrarVenda(10.0);
        assertTrue(caixa.caixaInicializado());
    }

    @Test
    void facadeDeveCoordenarFluxoCompletoDePedido() {
        Hamburgueria.getInstancia().reiniciarContador();
        AtendimentoFacade facade = new AtendimentoFacade();

        Pedido pedido = facade.abrirPedido();
        pedido.adicionarItem(new FabricaXBurguer().criar());

        String validacao = facade.validarPedido(pedido);
        assertEquals("Pedido valido", validacao);

        double total = facade.fecharConta(pedido, new DescontoCupom(10.0));
        assertTrue(total > 0);

        IFormaPagamento pix = new AdapterPix(new GatewayPixExterno(), "loja@pix.com");
        String resultado = facade.finalizar(pedido, new EntregaDelivery(pix, 5.0));
        assertTrue(resultado.contains("Delivery"));
    }

    @Test
    void mesmoHamburguerPassaPorMultiplosPadroes() {
        Hamburguer h = new HamburguerBuilder("Integrado", 10.0)
                .comIngrediente(new Ingrediente("Queijo", 3.0, 100))
                .construir();

        IItemPedido decorado = new ComBacon(h);

        Pedido pedido = new Pedido(1, new com.hamburgueria.comportamento.EstadoRecebido());
        GerenciadorComandos ger = new GerenciadorComandos();
        ger.executar(new ComandoAdicionarItem(pedido, decorado));

        VisitorCalorias visitor = new VisitorCalorias();
        for (IItemPedido item : pedido) {
            item.aceitar(visitor);
        }

        Hamburguer clone = h.clone();

        assertEquals(1, pedido.getItens().size());
        assertEquals(100 + 120, visitor.getTotal());
        assertEquals(h.getPreco() + 4.0, decorado.getPreco());
        assertNotSame(h, clone);
    }
}
