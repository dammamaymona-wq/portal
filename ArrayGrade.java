/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package myprojectone.portal;

/**
 *
 * @author Hp
 */
public class ArrayGrade {
    private double[] data;
    private int size;
    private int capacity;

    public ArrayGrade() {
        capacity = 2; // حجم مبدئي
        data = new double[capacity];
        size = 0;
    }

    public double[] getData() {
        return data;
    }

    public void setData(double[] data) {
        this.data = data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void resize() {
        capacity *= 2;
        double[] newData = new double[capacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    public void add(double grade) {
        if (size == capacity) {
            resize();
        }
        data[size] = grade;
        size++;
    }

    public double get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        return data[index];
    }

    public void displayAll() {
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    public double average() {
        if (size == 0) return 0;
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += data[i];
        }
        return sum / size;
    }
    
    public void set(int index, double grade) {
        if (index < 0 || index >= size) {
        System.out.println("Invalid index");
    }
    data[index] = grade;
}
    
}
