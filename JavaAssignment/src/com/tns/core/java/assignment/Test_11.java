package com.tns.core.java.assignment;

class E2 {
    protected int x = 5;   // changed from private → protected
}

class F2 extends E2 {
    int x = 15;

    void print() {
        System.out.println("Parent x:"+ super.x);
        System.out.println("Child x:"+ this.x);
        
    }
}
    public class Test_11{
    public static void main(String[] args) {
        F2 obj = new F2();
        obj.print();
    }
}
