
public class ExceptionDemo6 {

	public static void printValue(int a) throws MyException{
		
		if(a>10){
			
			MyException m =new MyException("Value is greater than 10");
			throw m;
		}
		
		System.out.println("Value:"+a);
		
	}
	
	public static void main(String[] args) {
		
		///ExceptionDemo6 e = new ExceptionDemo6();
		
		try{
		printValue(9);
		printValue(11);
		}
		catch(MyException me){
			
			System.out.println(me.getMsg());
		}

	}

}
