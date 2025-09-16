
public class Introvert {
	
	public void doNotCallMe() throws IllegalAccessException{
		
		System.out.println("Inside doNotCallMe method");
		IllegalAccessException ie = new IllegalAccessException();
		throw ie;
		
		
	}

}
