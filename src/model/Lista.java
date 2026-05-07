package model;

public class Lista<T> {

    private No<T> primeiro;
    private int tamanho;

    public Lista() {
        primeiro = null;
        tamanho = 0;
    }

    public boolean isEmpty() {
        return primeiro == null;
    }

    public void addLast(T valor) {
        No<T> novo = new No<>(valor);

        if (isEmpty()) {
            primeiro = novo;
        } else {
            No<T> atual = primeiro;

            while (atual.proximo != null) {
                atual = atual.proximo;
            }

            atual.proximo = novo;
        }

        tamanho++;
    }

    public void imprimir() {
        System.out.print("[");

        No<T> atual = primeiro;

        while (atual != null) {
            System.out.print(atual.dado);

            if (atual.proximo != null) {
                System.out.print(", ");
            }

            atual = atual.proximo;
        }

        System.out.println("]");
    }

    // 🔹 Verifica se elemento existe
    public boolean contains(T valor) {
        No<T> atual = primeiro;

        while (atual != null) {
            if (atual.dado.equals(valor)) {
                return true;
            }

            atual = atual.proximo;
        }

        return false;
    }

    // 🔹 INTERSECÇÃO
    public Lista<T> interseccao(Lista<T> outra) {

        Lista<T> resultado = new Lista<>();

        No<T> atual = primeiro;

        while (atual != null) {

            if (outra.contains(atual.dado)
                    && !resultado.contains(atual.dado)) {

                resultado.addLast(atual.dado);
            }

            atual = atual.proximo;
        }

        return resultado;
    }

    // 🔹 UNIÃO
    public Lista<T> uniao(Lista<T> outra) {

        Lista<T> resultado = new Lista<>();

        // copia lista atual
        No<T> atual = primeiro;

        while (atual != null) {

            if (!resultado.contains(atual.dado)) {
                resultado.addLast(atual.dado);
            }

            atual = atual.proximo;
        }

        // adiciona elementos da outra lista
        atual = outra.primeiro;

        while (atual != null) {

            if (!resultado.contains(atual.dado)) {
                resultado.addLast(atual.dado);
            }

            atual = atual.proximo;
        }

        return resultado;
    }
}
