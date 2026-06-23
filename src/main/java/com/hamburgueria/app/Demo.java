package com.hamburgueria.app;

import com.hamburgueria.comportamento.AppCliente;
import com.hamburgueria.comportamento.ComandoAdicionarItem;
import com.hamburgueria.comportamento.DescontoCupom;
import com.hamburgueria.comportamento.GerenciadorComandos;
import com.hamburgueria.comportamento.HistoricoPedido;
import com.hamburgueria.comportamento.InterpretadorPreco;
import com.hamburgueria.comportamento.PainelCozinha;
import com.hamburgueria.comportamento.PreparoCarne;
import com.hamburgueria.comportamento.VisitorCalorias;
import com.hamburgueria.comportamento.VisitorRelatorio;
import com.hamburgueria.criacao.CatalogoHamburgueres;
import com.hamburgueria.criacao.FabricaComboTradicional;
import com.hamburgueria.criacao.IFabricaCombo;
import com.hamburgueria.dominio.Acompanhamento;
import com.hamburgueria.dominio.Bebida;
import com.hamburgueria.dominio.Hamburguer;
import com.hamburgueria.dominio.IItemPedido;
import com.hamburgueria.dominio.Pedido;
import com.hamburgueria.estrutura.AdapterPix;
import com.hamburgueria.estrutura.CategoriaCardapio;
import com.hamburgueria.estrutura.ComBacon;
import com.hamburgueria.estrutura.EntregaDelivery;
import com.hamburgueria.estrutura.FabricaIngredientes;
import com.hamburgueria.estrutura.GatewayPixExterno;
import com.hamburgueria.estrutura.IFormaPagamento;
import com.hamburgueria.estrutura.TipoEntrega;

public class Demo {

    public static void main(String[] args) {
        Hamburgueria loja = Hamburgueria.getInstancia();
        loja.reiniciarContador();

        AtendimentoFacade facade = new AtendimentoFacade();

        Pedido pedido = facade.abrirPedido();

        PainelCozinha cozinha = new PainelCozinha();
        AppCliente app = new AppCliente();
        pedido.inscrever(cozinha);
        pedido.inscrever(app);

        IFabricaCombo fabrica = new FabricaComboTradicional();
        Hamburguer lanche = fabrica.criarHamburguer();
        Bebida bebida = fabrica.criarBebida();
        Acompanhamento acomp = fabrica.criarAcompanhamento();

        IItemPedido lancheComBacon = new ComBacon(lanche);

        GerenciadorComandos comandos = new GerenciadorComandos();
        comandos.executar(new ComandoAdicionarItem(pedido, lancheComBacon));
        comandos.executar(new ComandoAdicionarItem(pedido, bebida));
        comandos.executar(new ComandoAdicionarItem(pedido, acomp));

        HistoricoPedido historico = new HistoricoPedido();
        historico.salvar(pedido.salvar());

        comandos.executar(new ComandoAdicionarItem(pedido, new Bebida("Agua", 4.0, 0, 500)));
        comandos.desfazerUltimo();

        String validacao = facade.validarPedido(pedido);

        int qtd = 0;
        for (IItemPedido item : pedido) {
            qtd++;
        }

        VisitorCalorias visitorCal = new VisitorCalorias();
        for (IItemPedido item : pedido) {
            item.aceitar(visitorCal);
        }

        VisitorRelatorio visitorRel = new VisitorRelatorio();
        for (IItemPedido item : pedido) {
            item.aceitar(visitorRel);
        }

        double total = facade.fecharConta(pedido, new DescontoCupom(10.0));

        CategoriaCardapio cardapio = new CategoriaCardapio("Cardapio");
        CategoriaCardapio lanches = new CategoriaCardapio("Lanches");
        lanches.adicionar(lanche);
        cardapio.adicionar(lanches);
        cardapio.adicionar(bebida);

        FabricaIngredientes flyweight = new FabricaIngredientes();
        flyweight.obter("Queijo", 3.0, 100);
        flyweight.obter("Queijo", 3.0, 100);
        flyweight.obter("Bacon", 4.0, 120);

        CatalogoHamburgueres catalogo = new CatalogoHamburgueres();
        catalogo.registrar("especial", lanche);
        Hamburguer clone = catalogo.criar("especial");

        PreparoCarne preparo = new PreparoCarne();

        InterpretadorPreco interpretador = new InterpretadorPreco("20 + 5 * 2");

        IFormaPagamento pix = new AdapterPix(new GatewayPixExterno(), "loja@pix.com");
        TipoEntrega entrega = new EntregaDelivery(pix, 8.0);

        pedido.avancarEstado();
        pedido.avancarEstado();
        pedido.avancarEstado();

    }
}
