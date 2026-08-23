package Cliente;

public class Clienteteste {

	public static void main(String[] args) {
		
      Cliente Cliente1 = new Cliente("Richard" , 32);
      System.out.Println(Cliente1);
      
      Cliente Cliente2 = new Cliente("Richard" , 32);
      
      System.out.println(Cliente1.equals(Cliente2)) ;
      
      System.out.println(Cliente1.hashCode() + "l" + Cliente2.hashCode()
      
	}

}
