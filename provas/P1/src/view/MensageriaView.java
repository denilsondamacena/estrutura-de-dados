package view;

import controller.MensageriaController;

public class MensageriaView {

    public static void main(String[] args) {
        try {
            MensageriaController controller = new MensageriaController();
            System.out.println(controller.teste());

        } catch (Exception e) {
            System.out.println("Excecao capturada na visualizacao:");
            e.printStackTrace();
        }
    }
}
