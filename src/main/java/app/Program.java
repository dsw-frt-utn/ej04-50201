package app;

import data.Persistencia;
import views.MenuPrincipalView;

public class Program {
    public static void main(String[] args) {
        Persistencia.inicializar();
        MenuPrincipalView menu = new MenuPrincipalView();
        menu.setVisible(true);
    }
}  