
public class ExceptionDemo5 {

	public static void main(String[] args) {
		
		
		Introvert i = new Introvert();
		
		try{
		i.doNotCallMe();
		
		}
		catch(Exception ie){
			
			System.out.println("Inside catch block");
		}

	}

}
