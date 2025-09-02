package Se01_SeleniumSessions;

public class Se09_FrameworkException extends RuntimeException {
	
	//here the FrameworkException class is customexception and it is an exception class because it is extending R
	//RuntimeException (. as it is extending RuntimeException(java library)) 1:23 se09 chapter video
	//syntax is throw new Se09_FrameworkException

	public Se09_FrameworkException(String mesg) {
		
		super(mesg);
	}
}
