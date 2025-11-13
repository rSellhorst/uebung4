package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    boolean x=true;
    boolean y=false;
    boolean a=true;
    boolean b=true;
    boolean c=true;
    int input=11;
    if ((input==10)||(input==11)) {
    	x=true;}
      else if ((input==0) || (input==1)) {
    	x=false; }
    
    if ((input==1)||(input==11)) {
        	y=true;}
       else if ((input==0) || (input==10)) {
        	y=false; }
    
    if ((x=true)&& (y=true)) {
    	a=true; }
    
    if ((x=true)|| (x!=y)) {
    	b=true; }
    
    if ((x=true) && (y=true)) {
    	c=false;}
      else if ((x=true)&& (y=false)) {
    	  c=true;}
      else if ((x=false)&& (y=true)) {
    	  c=false;}
      else if ((x=false)&& (y=false)) {
    	  c=true; }
    System.out.println("input ist "+input);
    System.out.print("x ist "+x);
    System.out.print("\ny ist "+y);
    System.out.print("\na ist "+a);
    System.out.print("\nb ist "+b);
    System.out.print("\nc ist "+c);
    }
	

}
