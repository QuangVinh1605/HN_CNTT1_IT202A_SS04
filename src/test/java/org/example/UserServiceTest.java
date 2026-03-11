import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UserServiceTest {

    private final UserService userService = new UserService();

    @Test
    void testAgeIsExactly18() {
        boolean result = userService.checkRegistrationAge(18);
        assertEquals(true, result, "Người 18 tuổi phải được phép đăng ký.");
    }

    @Test
    void testAgeIsUnder18() {
        boolean result = userService.checkRegistrationAge(17);
        assertEquals(false, result, "Người dưới 18 tuổi không được phép đăng ký.");
    }

    @Test
    void testAgeIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            userService.checkRegistrationAge(-1);
        }, "Phải ném ra IllegalArgumentException khi tuổi âm.");
    }
}