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


public class Aplicacao {
    public static void main(String[] args){if(args.length>0&&args[0].equals("--teste")){Estoque d=new Estoque();Produto p=d.buscar("CAD-001");d.mover(p,"Saída",7,"2026-11-29");d.mover(p,"Saída",4,"2026-11-29");d.pedir(p,3,"2026-11-29");if(p.saldo!=9||p.saldo>p.minimo||d.pedidos.size()!=1)throw new AssertionError();try{d.mover(p,"Saída",10,"2026-11-29");throw new AssertionError();}catch(IllegalArgumentException ok){}d.mover(p,"Entrada",5,"2026-11-29");if(p.saldo!=14)throw new AssertionError();d.mover(p,"Venda",2,"2026-11-30");p.preco=new BigDecimal("99.00");Relatorio.Totais dia=Relatorio.total(d,LocalDate.parse("2026-11-30"),LocalDate.parse("2026-11-30"));Relatorio.Totais mes=Relatorio.total(d,LocalDate.parse("2026-11-01"),LocalDate.parse("2026-11-30"));if(dia.vendas!=2||dia.faturamento.compareTo(new BigDecimal("36.00"))!=0||mes.saidas!=13||mes.entradas!=5||mes.pedidos!=1||mes.movimentos!=4)throw new AssertionError("Resumo incorreto");System.out.println("Testes de estoque, pedidos, resumo diário e mensal aprovados.");return;}SwingUtilities.invokeLater(()->{try{new TelaGrafica(TelaGrafica.carregar()).setVisible(true);}catch(Exception e){JOptionPane.showMessageDialog(null,"Não foi possível abrir os dados: "+e.getMessage());}});}
}
