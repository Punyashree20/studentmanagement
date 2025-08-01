package javaprj.studentmanagement;

import java.util.ArrayList;

public class DemoCollection {

	public static void main(String[] args) {
		ArrayList<Integer> num=new ArrayList<Integer>();
		num.add(100);
		num.add(40);
		num.add(20);
		num.add(50);
		
		System.out.println(num);
		System.out.println(num.get(2));
		num.addFirst(500);
		System.out.println(num);
		num.addLast(300);
		System.out.println(num);
		num.add(2, 1000);
        System.out.println(num);
        num.remove(3);
		System.out.println(num);

	}

}
