package basicprograms;

public class Constructor {
	static {
		System.out.println("this is static block");
	}
	{
		System.out.println("non-static block");
	}
	public Constructor() {
		System.out.println("this is constructor");
	}
	public Constructor(int a) {
		
		System.out.println("parametarised constructor");
	}

	public static void main(String[] args) {
		System.out.println("Main method");
		Constructor c= new Constructor();
		Constructor c1= new Constructor(15);
		
	}

}
