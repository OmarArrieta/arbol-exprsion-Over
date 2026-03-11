package Aplicacion_arbol;

import java.util.Stack;

public class ArbolExpresion {

    class Nodo {

        String valor;
        Nodo izquierdo, derecho;

        public Nodo(String valor) {
            this.valor = valor;
            this.izquierdo = this.derecho = null;
        }

        @Override
        public String toString() {
            return "{" + this.valor + "}";
        }
    }

    Nodo raiz;

    // Pasar expresión de infija a posfija
    public String infijaAposfija(String expresion) {

        StringBuilder nuevaExpresion = new StringBuilder();
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < expresion.length(); i++) {
            char aux = expresion.charAt(i);

            if (aux == ' ') {
                continue;
            }

            if (Character.isDigit(aux)) {
                nuevaExpresion.append(aux).append(" ");
            } else if (aux == '(') {
                pila.push(aux);
            } else if (aux == ')') {

                while (!pila.isEmpty() && pila.peek() != '(') {
                    nuevaExpresion.append(pila.pop()).append(" ");
                }
                pila.pop(); // eliminar '('

            } else {

                while (!pila.isEmpty() && precedencia(pila.peek()) >= precedencia(aux)) {
                    nuevaExpresion.append(pila.pop()).append(" ");
                }

                pila.push(aux);
            }
        }

        while (!pila.isEmpty()) {
            nuevaExpresion.append(pila.pop()).append(" ");
        }

        return nuevaExpresion.toString();
    }

    private int precedencia(char car) {
        switch (car) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
        }
        return 0;
    }

    // Construir árbol desde expresión posfija
    public Nodo construirArbol(String expresion) {

        Stack<Nodo> pila = new Stack<>();
        String[] tokens = expresion.split(" ");

        for (String token : tokens) {

            if (token.isEmpty()) {
                continue;
            }

            if (!esOperador(token)) {

                pila.push(new Nodo(token));

            } else {

                Nodo derecho = pila.pop();
                Nodo izquierdo = pila.pop();

                Nodo nuevo = new Nodo(token);
                nuevo.izquierdo = izquierdo;
                nuevo.derecho = derecho;

                pila.push(nuevo);
            }
        }

        raiz = pila.pop();
        return raiz;
    }

    private boolean esOperador(String token) {
        return token.equals("+")
                || token.equals("-")
                || token.equals("*")
                || token.equals("/");
    }

    // Evaluar el árbol
    public double evaluar(Nodo nodo) {

        if (nodo == null) {
            return 0;
        }

        if (!esOperador(nodo.valor)) {
            return Double.parseDouble(nodo.valor);
        }

        double izq = evaluar(nodo.izquierdo);
        double der = evaluar(nodo.derecho);

        switch (nodo.valor) {
            case "+":
                return izq + der;
            case "-":
                return izq - der;
            case "*":
                return izq * der;
            case "/":
                return izq / der;
        }

        return 0;
    }

    public static void main(String[] args) {

        ArbolExpresion arbol = new ArbolExpresion();

        String infija = "3+5*2";

        String posfija = arbol.infijaAposfija(infija);
        System.out.println("Posfija: " + posfija);

        ArbolExpresion.Nodo raiz = arbol.construirArbol(posfija);

        double resultado = arbol.evaluar(raiz);

        System.out.println("Resultado: " + resultado);
    }
}
