package com.budgetwise.categoriescrud;

// Import các annotation của Room
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * DAO (Data Access Object): Nơi định nghĩa các phương thức truy vấn database
 * Room sẽ tự động implement interface này
 */
@Dao
public interface CategoryDao {

    /**
     * INSERT: Thêm 1 category mới vào database
     * Room tự động generate: INSERT INTO categories (name, description, imagePath) VALUES (?, ?, ?)
     * @param category Object cần thêm
     * @return ID của row vừa thêm (long)
     */
    @Insert
    long insert(Category category);

    /**
     * UPDATE: Cập nhật category đã có trong database
     * Room tự động generate: UPDATE categories SET name=?, description=?, imagePath=? WHERE id=?
     * @param category Object cần update (phải có id)
     */
    @Update
    void update(Category category);

    /**
     * DELETE: Xóa category khỏi database
     * Room tự động generate: DELETE FROM categories WHERE id=?
     * @param category Object cần xóa (dựa vào id)
     */
    @Delete
    void delete(Category category);

    /**
     * SELECT ALL: Lấy tất cả categories
     * ORDER BY id DESC: Sắp xếp theo id giảm dần (mới nhất lên đầu)
     * @return Danh sách tất cả categories
     */
    @Query("SELECT * FROM categories ORDER BY id DESC")
    List<Category> getAllCategories();

    /**
     * SELECT BY ID: Lấy 1 category theo id
     * :id là parameter binding (id từ method parameter)
     * @param id ID cần tìm
     * @return Category object hoặc null nếu không tìm thấy
     */
    @Query("SELECT * FROM categories WHERE id = :id")
    Category getCategoryById(int id);
}
