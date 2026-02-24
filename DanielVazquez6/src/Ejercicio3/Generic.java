package Ejercicio3;

import java.time.LocalDateTime;
import java.time.temporal.Temporal;

public class Generic <T extends Temporal>{

	private T attribute;
	private Type tipo;
	
	public Generic(T atributo, Type type) {
		this.attribute = atributo;
		this.tipo = type;
	}
	
	public String operate(long amount) throws Exception{	
		switch(this.tipo.name()) {
			case "TIME" -> {
				return ((((LocalDateTime) this.attribute).plusDays(7*amount)).toLocalDate()).toString();
			}
			case "HOUR" -> {
				return ((((LocalDateTime) this.attribute).minusHours(amount)).toLocalTime()).toString();
			}
			case "BOTH" -> {
				return ((((LocalDateTime) this.attribute).plusDays(7*amount)).minusHours(amount)).toString();
			}
			default -> throw new Exception("Tipo no definido");
		}
	}

	public boolean equalType(Generic<?> objectcomp) {
		if((this.attribute.getClass().getSimpleName()).equalsIgnoreCase(objectcomp.getAttribute())) {
			return true;
		}else {
    		return false;
    	}
	}
	
	public String getAttribute() {
		return attribute.getClass().getSimpleName();
	}

	public void setAttribute(T attribute) {
		this.attribute = attribute;
	}

	public Type getTipo() {
		return tipo;
	}

	public void setTipo(Type tipo) {
		this.tipo = tipo;
	}
	
}
