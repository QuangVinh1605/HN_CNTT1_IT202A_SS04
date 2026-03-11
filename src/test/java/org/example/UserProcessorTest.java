import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class UserProcessorTest {

    private UserProcessor userProcessor;

    @BeforeEach
    void setUp() {
        // Khởi tạo đối tượng trước mỗi bài test
        userProcessor = new UserProcessor();
    }

    @Test
    @DisplayName("Kiểm tra email hợp lệ có ký tự @ và tên miền")
    void testValidEmailReturnsCorrectString() {
        String result = userProcessor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", result);
    }

    @Test
    @DisplayName("Kiểm tra email thiếu ký tự @ ném ngoại lệ")
    void testEmailMissingAtSignThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("usergmail.com");
        });
    }

    @Test
    @DisplayName("Kiểm tra email có @ nhưng thiếu tên miền")
    void testEmailMissingDomainThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("user@");
        });
    }

    @Test
    @DisplayName("Kiểm tra chuẩn hóa email về dạng chữ thường")
    void testEmailNormalizationToLowerCase() {
        String result = userProcessor.processEmail("Example@Gmail.com");
        assertEquals("example@gmail.com", result, "Email phải được chuyển về chữ thường hoàn toàn.");
    }
}