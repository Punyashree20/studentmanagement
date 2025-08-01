package javaprj.studentmanagement;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class MapDemo {

	public static void main(String[] args) {
		LinkedHashMap<Integer, String> books=new LinkedHashMap<Integer, String>();
		books.put(13, "C++");
		books.put(1, "Python");
		books.put(10, "Java");
		books.put(11, "C");
		System.out.println(books);
	}

}
