package com.notification.notification.ServiceLayer.DocumentsService;

import com.notification.notification.BusinessLayer.DocumentsBusiness.documentsBusiness;
import com.notification.notification.DataTransferLayer.DocumentsDto.documentsDto;
import com.notification.notification.HelperLayer.DocumentsDao.MapperHelperDocuments;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class documentsService implements IdocumentsService{

    @Autowired
    private documentsBusiness documentsbusiness;

    @Override
    public List<documentsDto> getall() {
        return documentsbusiness.getall()
                .stream()
                .map(MapperHelperDocuments::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public int save(documentsDto document) {
        return documentsbusiness.save(MapperHelperDocuments.toDao(document));
    }

    @Override
    public int update(documentsDto document) {
        return documentsbusiness.update(MapperHelperDocuments.toDao(document));
    }

    @Override
    public int delete(int id) {
        return documentsbusiness.delete(id);
    }
}
