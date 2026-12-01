package main.tdas.Excepciones;

public class InvalidOperationException extends RuntimeException{
	public InvalidOperationException(String msg) {
		super(msg);
	}
}