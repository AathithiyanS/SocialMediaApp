package utils;

import java.util.regex.*;

public class Validator {

	public static boolean isValidUsername(String username) {
		if (username.length() < 4) {
			return false;
		}

		String regex = "^(?=.*\\w)[a-zA-Z0-9._]+$";
		return username.matches(regex);
	}

	public static boolean isValidPassword(String password) {
		if (password.isEmpty() || password.length() < 8 || password.length() > 20 || password.matches(".*\\s.*")) {
			return false;
		}

		boolean hasUpper = password.matches(".*[A-Z].*");
		boolean hasLower = password.matches(".*[a-z].*");
		boolean hasDigit = password.matches(".*[0-9].*");
		boolean hasSpecial = password.matches(".*[@#$%^&+=!].*");

		return (hasUpper && hasDigit && hasSpecial && hasLower);
	}

	public static boolean isValidName(String name) {
		return (!name.isEmpty() && name.matches("^[a-zA-Z_]+$"));
	}

	public static boolean isValidAge(int age) {
		return (age >= 13 && age <= 150);
	}

	public static boolean isValidEmail(String email) {
		if (email.isEmpty()) {
			return false;
		}

		Pattern emailPattern = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[a-zA-Z]+$");
		return emailPattern.matcher(email).matches();
	}

	public static boolean isValidBio(String bio) {
		return (bio.length() <= 100);
	}

	public static boolean isValidContent(String content) {
		return (!content.isEmpty());
	}
}
