package view;

import controller.SegundaChanceController;

public class Paginacao {
    public static void main(String[] args) {
        SegundaChanceController controller = new SegundaChanceController(3);
        int[] acessos = {1, 2, 3, 3, 4, 2, 1, 2, 1, 2, 3, 4};
        System.out.println(controller.simular(acessos));
    }
}
