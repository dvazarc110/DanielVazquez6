package Ejercicio3;

import java.time.LocalDateTime;
import java.time.YearMonth;

public class Main {

	public void show() throws Exception {
	LocalDateTime date = LocalDateTime.now();
	YearMonth year4 = YearMonth.now();
	
	Generic<LocalDateTime> object1 = new Generic<>(date, Type.TIME);
	Generic<LocalDateTime> object2 = new Generic<>(date, Type.HOUR);
	Generic<LocalDateTime> object3 = new Generic<>(date, Type.BOTH);
	Generic<YearMonth> object4 = new Generic<>(year4, Type.BOTH);
	
	System.out.println(object1.operate(4));
	System.out.println(object2.operate(5));
	System.out.println(object3.operate(6));
	
	System.out.printf("\nEl objeto nº1 es de tipo %s y el objeto 2 es de tipo %s, %s.\n", object1.getAttribute(), object2.getAttribute(), object1.equalType(object2)? "son del mismo tipo" : "no son del mismo tipo");
	System.out.printf("\nEl objeto nº1 es de tipo %s y el objeto 4 es de tipo %s, %s.\n", object1.getAttribute(), object4.getAttribute(), object1.equalType(object4)? "son del mismo tipo" : "no son del mismo tipo");
	}
	
	public static void main(String[] args) throws Exception {

		new Main().show();

	}
}
