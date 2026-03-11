import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class AccessControlTest {

    private AccessControlService accessControl;
    private User admin;
    private User moderator;
    private User regularUser;

    @BeforeEach
    void setUp() {
        accessControl = new AccessControlService();
        admin = new User("Boss", Role.ADMIN);
        moderator = new User("Staff", Role.MODERATOR);
        regularUser = new User("Guest", Role.USER);
    }

    @AfterEach
    void tearDown() {
        // Dọn dẹp đối tượng để đảm bảo tính độc lập tuyệt đối giữa các test
        admin = null;
        moderator = null;
        regularUser = null;
    }

    @Test
    @DisplayName("Quyền hạn của ADMIN: Phải làm được tất cả")
    void testAdminPermissions() {
        assertAll("Admin Rights",
                () -> assertTrue(accessControl.canPerformAction(admin, Action.DELETE_USER)),
                () -> assertTrue(accessControl.canPerformAction(admin, Action.LOCK_USER)),
                () -> assertTrue(accessControl.canPerformAction(admin, Action.VIEW_PROFILE))
        );
    }

    @Test
    @DisplayName("Quyền hạn của MODERATOR: Không được xóa user")
    void testModeratorPermissions() {
        assertAll("Moderator Rights",
                () -> assertFalse(accessControl.canPerformAction(moderator, Action.DELETE_USER)),
                () -> assertTrue(accessControl.canPerformAction(moderator, Action.LOCK_USER)),
                () -> assertTrue(accessControl.canPerformAction(moderator, Action.VIEW_PROFILE))
        );
    }

    @Test
    @DisplayName("Quyền hạn của USER: Chỉ được xem profile")
    void testUserPermissions() {
        assertAll("User Rights",
                () -> assertFalse(accessControl.canPerformAction(regularUser, Action.DELETE_USER)),
                () -> assertFalse(accessControl.canPerformAction(regularUser, Action.LOCK_USER)),
                () -> assertTrue(accessControl.canPerformAction(regularUser, Action.VIEW_PROFILE))
        );
    }
}