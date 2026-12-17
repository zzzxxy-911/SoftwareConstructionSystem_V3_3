package system.dao;

import system.entity.CampusResource;
import system.utils.ResourceFileUtil;
import java.util.List;

/**
 * 资源 DAO（饿汉单例模式）
 */
public class ResourceDao {
    private static final ResourceDao INSTANCE = new ResourceDao();

    private ResourceDao() {}

    public static ResourceDao getInstance() {
        return INSTANCE;
    }

    public List<CampusResource> findAllResources() {
        return ResourceFileUtil.loadResources();
    }

    public void saveAllResources(List<CampusResource> list) {
        ResourceFileUtil.saveResources(list);
    }
}