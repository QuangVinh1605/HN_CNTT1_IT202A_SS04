import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class PasswordServiceTest {

    private final PasswordService service = new PasswordService();

    @Test
    @DisplayName("Kiểm tra tổng hợp các cấp độ mật khẩu")
    void testPasswordStrengthLevels() {
        assertAll("Đánh giá độ mạnh mật khẩu",
                () -> assertEquals("Mạnh", service.evaluatePasswordStrength("Abc123!@"), "TC01 thất bại"),


                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("abc123!@"), "TC02 thiếu chữ hoa"),
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("ABC123!@"), "TC03 thiếu chữ thường"),
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("Abcdef!@"), "TC04 thiếu số"),
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("Abc12345"), "TC05 thiếu ký tự đặc biệt"),



                () -> assertEquals("Yếu", service.evaluatePasswordStrength("Ab1!"), "TC06 quá ngắn"),
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("password"), "TC07 chỉ có chữ thường"),
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("ABC12345"), "TC08 chỉ có chữ hoa và số")
        );
    }
}