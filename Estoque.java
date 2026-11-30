package estoquefacil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.math.BigDecimal;


public class Estoque implements Serializable {
        private static final long serialVersionUID=1L;
        ArrayList<Produto> produtos=new ArrayList<>(); ArrayList<String[]> movimentos=new ArrayList<>(), pedidos=new ArrayList<>();
        int proximo=1;
        Estoque(){produtos.add(new Produto("CAD-001","Caderno A5","Papelaria",new BigDecimal("18.00"),20,10));produtos.add(new Produto("CAN-001","Caneta azul","Papelaria",new BigDecimal("3.50"),30,15));produtos.add(new Produto("REG-001","Régua 30 cm","Papelaria",new BigDecimal("5.00"),12,8));}
        Produto buscar(String c){for(Produto p:produtos)if(p.codigo.equalsIgnoreCase(c))return p;throw new IllegalArgumentException("Produto não encontrado.");}
        void mover(Produto p,String tipo,int q,String data){LocalDate.parse(data);if(q<=0)throw new IllegalArgumentException("Quantidade deve ser positiva.");if(!tipo.equals("Entrada")&&q>p.saldo)throw new IllegalArgumentException("Saldo insuficiente.");int novo=tipo.equals("Entrada")?Math.addExact(p.saldo,q):p.saldo-q; p.saldo=novo;movimentos.add(new String[]{data,p.codigo,p.nome,tipo,""+q,""+novo,tipo.equals("Venda")?p.preco.multiply(BigDecimal.valueOf(q)).toPlainString():"0"});}
        void pedir(Produto p,int q,String data){LocalDate.parse(data);if(q<=0)throw new IllegalArgumentException("Quantidade deve ser positiva.");pedidos.add(new String[]{String.format("PD-%03d",proximo++),data,p.codigo,p.nome,""+q,"Pendente"});}
    }
