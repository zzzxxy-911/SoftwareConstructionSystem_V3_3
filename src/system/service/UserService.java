package system.service;

import system.dao.UserDao;
import system.entity.Result;
import system.entity.User;
import system.exception.*;
import system.factory.DaoFactory;
import java.util.List;

/**
 * 用户业务逻辑类（饿汉单例）
 * 规范：依赖的 DAO 全部由 DaoFactory 获取
 */
public class UserService {

    // 饿汉单例：全局唯一实例
    private static final UserService INSTANCE = new UserService();

    // 私有构造，禁止外部 new
    private UserService() {}

    // 全局静态获取方法
    public static UserService getInstance() {
        return INSTANCE;
    }

    // 通过工厂获取 DAO 单例
    private final UserDao userDao = DaoFactory.getUserDao();

    public Result<User> executeLogin(String username, String password) {
        List<User> userList = userDao.findAllUsers();
        User targetUser = userList.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new UserNotExistsException("用户不存在！"));
        if (!targetUser.getPassword().equals(password)) {
            throw new WrongPasswordException("密码错误！");
        }
        return Result.success("登录成功！欢迎，" + targetUser.getUsername(), targetUser);
    }

    public Result<Void> executeRegister(String username, String password, String role) {
        if (username == null || username.trim().isEmpty()) {
            throw new ParamEmptyException("账号不能为空！");
        }
        if (password == null || password.length() < 6) {
            throw new ParamEmptyException("密码不能少于6位！");
        }
        List<User> userList = userDao.findAllUsers();
        if (userList.stream().anyMatch(u -> u.getUsername().equals(username))) {
            throw new UserExistsException("账号已存在！");
        }
        userDao.saveUser(new User(username, password, role));
        return Result.success("注册成功！请登录。");
    }
}