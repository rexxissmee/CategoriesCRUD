package com.budgetwise.categoriescrud;

import android.content.Context;

// Import các class của Room
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * DATABASE CLASS: Kết nối Entity và DAO
 * entities: Danh sách các Entity (bảng) trong database
 * version: Version của database schema (tăng khi thay đổi cấu trúc bảng)
 * exportSchema: false = không export schema ra file JSON
 */
@Database(entities = {Category.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    // SINGLETON: Biến static lưu instance duy nhất
    private static AppDatabase instance;

    /**
     * ABSTRACT METHOD: Room sẽ tự động implement method này
     * @return CategoryDao instance để truy vấn
     */
    public abstract CategoryDao categoryDao();

    /**
     * GET INSTANCE: Lấy instance database (Singleton pattern)
     * synchronized: Đảm bảo thread-safe (nhiều thread gọi cùng lúc không tạo nhiều instance)
     * @param context Context của app (dùng để tạo database file)
     * @return AppDatabase instance duy nhất
     */
    public static synchronized AppDatabase getInstance(Context context) {
        // Kiểm tra instance đã tồn tại chưa
        if (instance == null) {
            // Chưa tồn tại → Tạo mới
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),  // Context (dùng ApplicationContext để tránh memory leak)
                            AppDatabase.class,                // Class database
                            "demo_db"                         // Tên file database (lưu tại /data/data/.../databases/demo_db)
                    )
                    .allowMainThreadQueries()
                    .build();                   // Build database instance
        }
        // Trả về instance (mới tạo hoặc đã có sẵn)
        return instance;
    }
}
