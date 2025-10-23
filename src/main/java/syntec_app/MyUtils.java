package syntec_app;

import java.lang.String;
public class MyUtils {

	public static String removeSpace (String base) {
		return base.trim().replaceAll("\\s", "");
	}
	
	public static String splitTake (String base) {
		return base.split("-")[0];
	}
}
