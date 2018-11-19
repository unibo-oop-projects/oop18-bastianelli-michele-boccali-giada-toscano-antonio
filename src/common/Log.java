package common;

/**
 * Singleton class to write in the "standard" output stream.
 */
public final class Log {
	
	private static final Log SINGLETON = new Log();
	
	private Log(){};
	
	public static Log getLog(){
		return SINGLETON;
	}
	
	public void add(String s){
		 System.out.println(s);
	}
}