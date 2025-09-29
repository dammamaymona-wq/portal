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
public class ArrayStudent { // داينمك اراي 
    private Object[] data;
    private int size;
    private int capacity;

    public ArrayStudent() {
        capacity = 2; // مبدئي 
        data = new Student[capacity];
        size = 0;
    }

    public Object[] getData() {
        return data;
    }

    public void setData(Object[] data) {
        this.data = data;
    }
    

    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    private void resize(){
        capacity*=2;
        Object [] newdata = new Object[capacity];
        for (int i = 0; i < size; i++) {
            newdata[i]= data[i];
        }
        data = newdata;
    }
    
    public void disblayall(){
        for (int i = 0; i < size; i++) {
            System.out.println( data[i]);
        }
    }
    
    public void add(Object s){
        if( size == capacity){
            resize();
        }
        data[size] = s;
        size++;
    }
    
    public Object get(int index ){
        if (index < 0 || index >= size) {
            System.out.println(" Invalid index");
        }
        return data[index];
    }
    
    public void remove(int index){
         if (index < 0 || index >= size) {
            System.out.println(" Invalid index");
        }
        for (int i = index; i < size-1; i++) {
            data[i]= data[i+1];
        }
        size--;
    }
    
    public Student findById(int id) {
    for (int i = 0; i < size; i++) {
        if (data[i] instanceof Student) {  // نتأكد إنه العنصر Student
            Student s = (Student) data[i];
            if (s.getId() == id) {
                return s;
            }
        }
    }
    return null; // إذا ما لاقى الطالب
}

// Find Student by Name
    public Student findByName(String name) {
    for (int i = 0; i < size; i++) {
        if (data[i] instanceof Student) {  // نتأكد إنه العنصر Student
            Student s = (Student) data[i];
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
    }
    return null; // إذا ما لاقى الطالب
}
}
