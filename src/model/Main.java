package model;

public class Main {

    public static void main(String[] args) {

        Lista<Integer> A = new Lista<>();
        Lista<Integer> B = new Lista<>();

        // Lista A
        A.addLast(3);
        A.addLast(5);
        A.addLast(8);
        A.addLast(12);
        A.addLast(9);
        A.addLast(7);
        A.addLast(16);

        // Lista B
        B.addLast(9);
        B.addLast(6);
        B.addLast(2);
        B.addLast(3);
        B.addLast(7);

        System.out.print("Lista A: ");
        A.imprimir();

        System.out.print("Lista B: ");
        B.imprimir();

        Lista<Integer> I = A.interseccao(B);
        Lista<Integer> U = A.uniao(B);

        System.out.print("Intersecção: ");
        I.imprimir();

        System.out.print("União: ");
        U.imprimir();
    }
}