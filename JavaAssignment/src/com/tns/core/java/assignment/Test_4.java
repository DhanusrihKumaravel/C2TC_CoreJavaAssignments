package com.tns.core.java.assignment;

class A2 {
    int x = 10;
}
public class Test_4 extends A2{
	int x=20;
	@Override
	public String toString() {
		return "x="+x;
}

    public static void main(String[] args) {
	Test_4  b = new Test_4();
		System.out.println(b.toString());
	}
}



