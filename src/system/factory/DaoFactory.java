package system.factory;

import system.dao.*;

/**
 * DAO 工厂类（简单工厂模式）
 * 设计原则：统一封装对象创建逻辑，业务层无需关心实例如何创建
 */
public class DaoFactory {

    /** 获取用户 DAO 实例 */
    public static UserDao getUserDao() {
        return UserDao.getInstance();
    }

    /** 获取资源 DAO 实例 */
    public static ResourceDao getResourceDao() {
        return ResourceDao.getInstance();
    }

    /** 获取预约 DAO 实例 */
    public static ReserveRecordDao getReserveRecordDao() {
        return ReserveRecordDao.getInstance();
    }
}