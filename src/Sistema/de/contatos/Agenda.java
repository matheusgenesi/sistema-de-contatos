package Sistema.de.contatos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
public class Agenda {
    private ArrayList<Contatos> contatos;

    public Agenda() {
        contatos = new ArrayList<>();
    }

    public void adicionarContatos(Contatos c){
          contatos.add(c);
    }


    public Contatos buscarContatos(String nome){
        for (Contatos c : contatos){
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }

        }
        return null;
    }

    public boolean removerContatos(String nome){
        Iterator<Contatos> iter = contatos.iterator();

        while(iter.hasNext()){

            Contatos c = iter.next();
            if(c.getNome().equals(nome)){
                iter.remove();
                return true;
            }

        }
        return false;

    }

}

