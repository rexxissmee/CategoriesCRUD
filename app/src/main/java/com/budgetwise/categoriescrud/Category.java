package com.budgetwise.categoriescrud;

// Import các annotation của Room
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * ENTITY: Đại diện cho 1 bảng trong database
 * tableName = "categories" → Tên bảng trong SQLite
 */
@Entity(tableName = "categories")
public class Category {

    // PRIMARY KEY: Khóa chính, duy nhất cho mỗi row
    // autoGenerate = true: Room tự động tăng (1, 2, 3, ...)
    @PrimaryKey(autoGenerate = true)
    private int id;

    // Các cột thông thường (không cần annotation)
    private String name;           // Tên category
    private String description;    // Mô tả category
    private String imagePath;      // Đường dẫn file ảnh (VD: /data/data/.../IMG_123.jpg)

    /**
     * CONSTRUCTOR RỖNG
     * Room bắt buộc phải có constructor không tham số
     * Dùng để tạo object Category khi đọc từ database
     */
    public Category() {
    }

    /**
     * CONSTRUCTOR ĐẦY ĐỦ (không có id)
     * Dùng khi tạo Category mới (id sẽ tự động generate)
     * @param name Tên category
     * @param description Mô tả
     * @param imagePath Đường dẫn ảnh
     */
    public Category(String name, String description, String imagePath) {
        this.name = name;
        this.description = description;
        this.imagePath = imagePath;
    }

    // ==================== GETTER & SETTER ====================
    // Room và code bên ngoài dùng getter/setter để truy cập thuộc tính private

    /**
     * Lấy ID của category
     * @return ID (integer)
     */
    public int getId() {
        return id;
    }

    /**
     * Set ID cho category (Room tự động gọi khi load từ DB)
     * @param id ID mới
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Lấy tên category
     * @return Tên (String)
     */
    public String getName() {
        return name;
    }

    /**
     * Set tên category
     * @param name Tên mới
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Lấy mô tả
     * @return Mô tả (String)
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set mô tả
     * @param description Mô tả mới
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Lấy đường dẫn ảnh
     * @return Đường dẫn đầy đủ (String)
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Set đường dẫn ảnh
     * @param imagePath Đường dẫn mới
     */
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}
