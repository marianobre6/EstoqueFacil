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


public class Produto implements Serializable {
        private static final long serialVersionUID=1L;
        String codigo,nome,categoria; BigDecimal preco; int saldo,minimo;
        Produto(String c,String n,String cat,BigDecimal p,int s,int m){codigo=c;nome=n;categoria=cat;preco=p;saldo=s;minimo=m;}
    }
