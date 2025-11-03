package application;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import entities.Produto;

public class Main {

    public static void main(String[] args) {
        List<Produto> list = new ArrayList<>();
        list.add(new Produto("Tv", 900.0));
        list.add(new Produto("Notebook", 1200.0));
        list.add(new Produto("Tablet", 400.0));

        // funçao anonima
        Comparator<Produto> comp = (p1, p2)  -> p1.getNome().toUpperCase().compareTo(p2.getNome().toUpperCase());

        list.sort(comp);

        for (Produto p : list) {
            System.out.println(p);
        }
    }
}