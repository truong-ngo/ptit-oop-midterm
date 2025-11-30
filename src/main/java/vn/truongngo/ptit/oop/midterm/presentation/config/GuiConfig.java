package vn.truongngo.ptit.oop.midterm.presentation.config;

import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.awt.Insets;

public final class GuiConfig {

    private GuiConfig() {}
    
    // Style
    public static final Dimension MAIN_WINDOW_SIZE = new Dimension(800, 600);
    public static final int TABLE_ROW_HEIGHT = 40;
    public static final int TABLE_ID_COLUMN_WIDTH = 50;
    public static final int TABLE_ACTION_COLUMN_MIN_WIDTH = 210; // Thêm hằng số mới
    public static final int LAYOUT_GAP = 10;
    public static final Insets LABEL_INSETS = new Insets(5, 5, 5, 5);
    public static final Insets FIELD_INSETS = new Insets(5, 0, 5, 5);
    public static final Border DIALOG_FORM_BORDER = BorderFactory.createEmptyBorder(10, 10, 10, 10);

    // Title
    public static final String MAIN_WINDOW_TITLE = "Danh sách khóa học";
    public static final String VIEW_DIALOG_TITLE = "Xem chi tiết khóa học";
    public static final String ADD_DIALOG_TITLE = "Thêm mới khóa học";
    public static final String EDIT_DIALOG_TITLE = "Chỉnh sửa khóa học";
    public static final String CONFIRM_DIALOG_TITLE = "Xác nhận";
    public static final String ERROR_DIALOG_TITLE = "Lỗi";
    public static final String SEARCH_PANEL_TITLE = "Tìm kiếm và chức năng";

    // Label
    public static final String LABEL_ID = "Id:";
    public static final String LABEL_CODE = "Mã khóa học:";
    public static final String LABEL_NAME = "Tên khóa học:";
    public static final String LABEL_FEE = "Học phí:";
    public static final String LABEL_FEE_FROM = "Học phí từ:";
    public static final String LABEL_FEE_TO = "đến:";
    public static final String LABEL_DURATION = "Thời lượng (giờ):";
    public static final String LABEL_DESCRIPTION = "Mô tả:";
    public static final String LABEL_CREATOR = "Người tạo:";

    // Button
    public static final String BUTTON_ADD_NEW = "Thêm mới";
    public static final String BUTTON_VIEW = "Xem";
    public static final String BUTTON_EDIT = "Sửa";
    public static final String BUTTON_DELETE = "Xóa";
    public static final String BUTTON_SAVE = "Lưu";
    public static final String BUTTON_CANCEL = "Hủy";
    public static final String BUTTON_RESET = "Reset";
    public static final String BUTTON_SEARCH = "Tìm kiếm";
    public static final String BUTTON_CLEAR_FILTER = "Xóa bộ lọc";

    // Message
    public static final String MSG_ADD_SUCCESS = "Thêm khóa học thành công!";
    public static final String MSG_UPDATE_SUCCESS = "Cập nhật thành công!";
    public static final String MSG_DELETE_SUCCESS = "Xóa thành công!";
    public static final String MSG_CONFIRM_DELETE = "Bạn có chắc chắn muốn xóa khóa học này?";
    
    public static final String ERR_STALE_DATA = "Dữ liệu đã cũ! Khóa học này có thể đã bị xóa bởi một người dùng khác.";
    public static final String ERR_UPDATE_NOT_FOUND = "Không thể cập nhật. Khóa học đã bị xóa trong lúc bạn đang chỉnh sửa.";
    public static final String ERR_DELETE_NOT_FOUND = "Không thể xóa. Khóa học này đã được xóa trước đó.";

    public static final String ERR_CODE_EMPTY = "Mã khóa học không được để trống.";
    public static final String ERR_INVALID_NUMBER = "Học phí và Thời lượng phải là số.";
    public static final String ERR_GENERIC_ADD = "Lỗi khi thêm: ";
    public static final String ERR_GENERIC_UPDATE = "Lỗi khi cập nhật: ";
    public static final String ERR_GENERIC_DELETE = "Lỗi khi xóa: ";
}