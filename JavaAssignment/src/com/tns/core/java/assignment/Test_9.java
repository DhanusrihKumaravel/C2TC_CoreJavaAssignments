package com.tns.core.java.assignment;

class C3 {
    final void show() {
    	 C3 obj = new D3();   
         
        System.out.println("C3");
    }
}

class D3 extends C3 {
	 C3 obj = new C3();
	 D3(){
       System.out.println("D3");
    }
}

public class Test_9 {
       public static void main(String args[]) {
    	   C3 c = new C3();
    	   c.show();
       }
        
  }


