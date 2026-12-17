package system.dao;

import system.entity.User;
import system.utils.FileUtil;
import java.util.List;

/**
 * 用户 DAO（饿汉单例模式）
 * 设计原则：保证全局唯一实例，避免重复读取文件
 */
public class UserDao {
    // 私有静态常量保存唯一实例（类加载时就创建）
    private static final UserDao INSTANCE = new UserDao();

    // 私有构造，禁止外部 new
    private UserDao() {}

    // 提供全局访问点
    public static UserDao getInstance() {
        return INSTANCE;
    }

    public List<User> findAllUsers() {
        return FileUtil.loadUsers();
    }

    public void saveUser(User user) {
        FileUtil.saveUser(user);
    }
}