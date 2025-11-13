package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//price abhängig von der zone 
    int zone=4;
    double price=9;
    System.out.println("zone" + zone);
    switch (zone) {
    case 1: 
    	System.out.println("2,00€");
    	break;
    case 2: 
    	System.out.println("2,35");
    	break;
    case 3:
    	System.out.println("2,85€");
    	break;
    case 4: 
    	System.out.println("2,85€");
    	break;
    case 5:
    	System.out.println("3,55€");
    	break;
    default:
    	System.out.println("4,00€");
    }
	}

}
