/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.listaenlazadasimplefx.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ListaSimpleEnlazada {

    private Node head;

    public ListaSimpleEnlazada() {
        head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void insertarInicio(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    public void insertarFinal(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            head = newNode;
            return;
        }

        Node aux = head;
        while (aux.next != null) {
            aux = aux.next;
        }
        aux.next = newNode;
    }

    public void eliminarInicio() {
        if (!isEmpty()) {
            head = head.next;
        }
    }

    public void removeLast() {
        if (isEmpty()) {
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node aux = head;
        while (aux.next.next != null) {
            aux = aux.next;
        }
        aux.next = null;
    }

    public int search(int value) {
        Node actual = head;
        int index = 0;

        while (actual != null) {
            if (actual.value == value) {
                return index;
            }
            actual = actual.next;
            index++;
        }
        return -1;
    }

    public List<Integer> toList() {
    List<Integer> list = new ArrayList<>();
    Node actual = head;

    while (actual != null) {
        list.add(actual.value);
        actual = actual.next;
    }
    return list;
}
}
