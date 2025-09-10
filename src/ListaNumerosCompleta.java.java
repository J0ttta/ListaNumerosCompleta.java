class ListaNumerosCompleta {
    private NodoInt inicio;

    public void adicionar(int valor) {
        NodoInt novo = new NodoInt(valor);
        if (inicio == null) {
            inicio = novo;
        } else {
            NodoInt atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
    }

    public int contarMaioresQue10() {
        int cont = 0;
        NodoInt atual = inicio;
        while (atual != null) {
            if (atual.valor > 10) cont++;
            atual = atual.proximo;
        }
        return cont;
    }

    public int somaMaioresQue10() {
        int soma = 0;
        NodoInt atual = inicio;
        while (atual != null) {
            if (atual.valor > 10) soma += atual.valor;
            atual = atual.proximo;
        }
        return soma;
    }

    public int somaMenoresOuIguais10() {
        int soma = 0;
        NodoInt atual = inicio;
        while (atual != null) {
            if (atual.valor <= 10) soma += atual.valor;
            atual = atual.proximo;
        }
        return soma;
    }

    public int contarPares() {
        int cont = 0;
        NodoInt atual = inicio;
        while (atual != null) {
            if (atual.valor % 2 == 0) cont++;
            atual = atual.proximo;
        }
        return cont;
    }
}
public class Main {
    public static void main(String[] args) {
        ListaNumerosCompleta lista = new ListaNumerosCompleta();
        lista.adicionar(5);
        lista.adicionar(12);
        lista.adicionar(8);
        lista.adicionar(20);
        lista.adicionar(3);

        System.out.println("Maiores que 10: " + lista.contarMaioresQue10());
        System.out.println("Soma maiores que 10: " + lista.somaMaioresQue10());
        System.out.println("Soma menores ou iguais a 10: " + lista.somaMenoresOuIguais10());
        System.out.println("Quantidade de pares: " + lista.contarPares());
    }
}
