import static org.junit.jupiter.api.Assertions.*;

import org.example.UserValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

class UserValidatorTest {

    private final UserValidator validator = new UserValidator();

    @Test
    @DisplayName("TC01: Username hợp lệ (6-20 ký tự, không khoảng trắng)")
    void testValidUsername() {
        String username = "user123";
        boolean result = validator.isValidUsername(username);
        assertTrue(result, "Username 'user123' phải được coi là hợp lệ");
    }

    @Test
    @DisplayName("TC02: Username quá ngắn (dưới 6 ký tự)")
    void testUsernameTooShort() {
        String username = "abc";

        boolean result = validator.isValidUsername(username);

        assertFalse(result, "Username 'abc' quá ngắn, phải trả về false");
    }

    @Test
    @DisplayName("TC03: Username chứa khoảng trắng")
    void testUsernameWithSpace() {
        // Arrange
        String username = "user name";

        // Act
        boolean result = validator.isValidUsername(username);

        // Assert
        assertFalse(result, "Username chứa khoảng trắng phải trả về false");
    }
}