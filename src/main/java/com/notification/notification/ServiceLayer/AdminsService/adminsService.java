package com.notification.notification.ServiceLayer.AdminsService;

import com.notification.notification.BusinessLayer.AdminsBusiness.adminsBusiness;
import com.notification.notification.DataTransferLayer.AdminsDto.adminsDto;
import com.notification.notification.HelperLayer.AdminsDao.MapperHelperAdmin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class adminsService implements  IadminsService{

    @Autowired
    private adminsBusiness adminsbusiness;

    @Override
    public List<adminsDto> getall() {
        return adminsbusiness.getall()
                .stream()
                .map(MapperHelperAdmin::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public int save(adminsDto admin) {
        return adminsbusiness.save(MapperHelperAdmin.toDao(admin));
    }

    @Override
    public int update(adminsDto admin) {
        return adminsbusiness.update(MapperHelperAdmin.toDao(admin));
    }

    @Override
    public int delete(int id) {
        return adminsbusiness.delete(id);
    }

    @Override
    public adminsDto login(adminsDto admin) {
        return MapperHelperAdmin.toDto(adminsbusiness.login(MapperHelperAdmin.toDao(admin)));
    }
}
