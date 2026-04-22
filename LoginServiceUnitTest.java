package web.service;

import org.junit.Assert;
import org.junit.Test;

/**
 * Unit tests for the login business logic only.
 */
public class LoginServiceUnitTest {

	@Test
	public void testValidLogin() {
		Assert.assertTrue(LoginService.login("ahsan", "ahsan_pass", "1990-01-01"));
	}

	@Test
	public void testInvalidUsername() {
		Assert.assertFalse(LoginService.login("wronguser", "ahsan_pass", "1990-01-01"));
	}

	@Test
	public void testInvalidPassword() {
		Assert.assertFalse(LoginService.login("ahsan", "wrongpass", "1990-01-01"));
	}

	@Test
	public void testInvalidDob() {
		Assert.assertFalse(LoginService.login("ahsan", "ahsan_pass", "2000-01-01"));
	}

	@Test
	public void testNullUsername() {
		Assert.assertFalse(LoginService.login(null, "ahsan_pass", "1990-01-01"));
	}

	@Test
	public void testNullPassword() {
		Assert.assertFalse(LoginService.login("ahsan", null, "1990-01-01"));
	}

	@Test
	public void testNullDob() {
		Assert.assertFalse(LoginService.login("ahsan", "ahsan_pass", null));
	}

	@Test
	public void testEmptyUsername() {
		Assert.assertFalse(LoginService.login("", "ahsan_pass", "1990-01-01"));
	}

	@Test
	public void testEmptyPassword() {
		Assert.assertFalse(LoginService.login("ahsan", "", "1990-01-01"));
	}

	@Test
	public void testEmptyDob() {
		Assert.assertFalse(LoginService.login("ahsan", "ahsan_pass", ""));
	}
}