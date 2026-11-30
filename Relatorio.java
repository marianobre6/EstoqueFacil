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


public class Relatorio {
    static class Totais {
        long entradas, saidas, vendas, movimentos, pedidos, abertos, finalizados, antigas;
        BigDecimal faturamento=BigDecimal.ZERO;
        void movimento(String[] m){long q=Long.parseLong(m[4]);movimentos++;if(m[3].equals("Entrada"))entradas+=q;else{saidas+=q;if(m[3].equals("Venda")){vendas+=q;faturamento=faturamento.add(new BigDecimal(m[6]));}else if(m.length<7)antigas++;}}
        void pedido(String[] p){pedidos++;if(p[5].equals("Finalizado"))finalizados++;else abertos++;}
        Object[] linha(String data){return new Object[]{data,entradas,saidas,vendas,movimentos,pedidos,abertos,finalizados,faturamento.toPlainString()};}
    }
    static Totais total(Estoque d,LocalDate inicio,LocalDate fim){Totais t=new Totais();for(String[] m:d.movimentos){LocalDate dia=LocalDate.parse(m[0]);if(!dia.isBefore(inicio)&&!dia.isAfter(fim))t.movimento(m);}for(String[] p:d.pedidos){LocalDate dia=LocalDate.parse(p[1]);if(!dia.isBefore(inicio)&&!dia.isAfter(fim))t.pedido(p);}return t;}
}
