package h3;

public class H3_main {
	public static void main(String[] args) {
		float celsiusFloat = 14.2f;
		float fahrenheitFloat = 8f;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 10;
		
	fahrenheitFloat = celsiusFloat *9/5 + 32;
	fahrenheitDouble = celsiusDouble *9/5 + 32;
	System.out.println("FahrenheitFloat: " + fahrenheitFloat);
	System.out.println("FahrenheitDouble: "+ fahrenheitDouble);
	}

}
