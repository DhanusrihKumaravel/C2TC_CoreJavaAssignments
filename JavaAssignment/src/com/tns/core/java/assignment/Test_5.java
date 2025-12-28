package com.tns.core.java.assignment;

class A3 {
    void display() {
        System.out.println("A display");
      }
}

class B3 extends A3 {
	void displayB() {
        System.out.println("B display");
        }
}

public class Test_5{
		public static void main(String[] arg ){
    B3 obj = new B3();
    obj.display();
    obj.display();
    }
}



