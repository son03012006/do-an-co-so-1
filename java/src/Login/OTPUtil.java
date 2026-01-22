package Login;

import java.util.Random;

public class OTPUtil {
	public static String generateOTP(int length) {
		String digits = "0123456789";
		StringBuilder otp = new StringBuilder();
		Random rand = new Random();
		for (int i = 0; i < length; i++) {
			otp.append(digits.charAt(rand.nextInt(digits.length())));
		}
		return otp.toString();
	}
}
