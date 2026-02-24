package Ejercicio2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
public void show() {

		Pattern pattern, patternini, patterncond;
		Matcher matcher, matcher2;
		String bucles, output, inic, cond;
		int contador = 1;

		pattern = Pattern.compile("for\\s*\\(([^{]+)\\)\\s*.",Pattern.MULTILINE);
		matcher = pattern.matcher("""
									String paint = String.format("%s", RESET); //Para formatear tanto color de texto como color de fondo
		
									for(int i = 1; i <= (width/2); i++) {
										for(int j = 1; j = width; j++) {
											paint = paint.concat(String.format("%s%s", back_color, " "));
										}
										for(int j = casa; j >= width; j++) {
											paint = paint.concat(String.format("%s%s", col_charac, charac));
										}
										for(j = 1; j <= width; j--) {
											paint = paint.concat(String.format("%s%s", back_color, " "));
										}
										paint = paint.concat("\n");
									}
				
									""");
		System.out.println("For(s) encontrado(s):");
		while(matcher.find()) {
			inic = "";
			cond = "";
			bucles = "for (".concat(matcher.group(1));
			patternini = Pattern.compile("for\\s\\(((int\\s*)?(\\p{Alpha}+))\\s*=\\s*\\(?((\\d+)|(\\p{Alpha}+))(([\\p{Punct}&&[/*+-]])((\\d+)|(\\p{Alpha}+)))?\\)?\\s*([\\p{Punct}&&[;]])");
			matcher2 = patternini.matcher(bucles);
			while(matcher2.find()) {
				inic = matcher2.group(0);
			}
			bucles = bucles.substring(inic.length());	
			patterncond = Pattern.compile("(\\p{Alpha}+)\\s*(((<)|(>))?(=))\\s*\\(?((\\d+)|(\\p{Alpha}+))(([\\p{Punct}&&[/*+-]])((\\d+)|(\\p{Alpha}+)))?\\)?\\s*([\\p{Punct}&&[;]])");
			matcher2 = patterncond.matcher(bucles);
			while(matcher2.find()) {
				cond = matcher2.group(0);
			}
			bucles = bucles.substring(cond.length()+2);	
			inic = inic.substring(5, inic.length()-1);
			cond = cond.substring(0, cond.length()-1);
			output = String.format("\nFor %d Inicialización: %-13s Condición: %-17s Incremento: %s", contador, inic, cond, bucles);
			System.out.println(output);
			contador++;
		}
}

public static void main(String[] args) {

	new Main().show();

}
}
