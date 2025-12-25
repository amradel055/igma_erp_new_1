package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.ResItemImageDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.ResItem;
import com.isag.entity.ResItemImage;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class ResItemImageServiceImple implements ResItemImageService {

    @EJB
    private GenericDAO dao;

    @Override
    public ResItemImageDTO save(ResItemImageDTO resItemImageDTO, IsagUser isagUser) {
        ResItemImage resItemImage = mapToEntity(resItemImageDTO, isagUser);
        return mapTODTO(dao.updateEntity(resItemImage));
    }

    @Override
    public List<ResItemImageDTO> saveList(List<ResItemImageDTO> resItemImageDTOList) {
        for (ResItemImageDTO itemImageDTO : resItemImageDTOList) {
            itemImageDTO = save(itemImageDTO, null);
        }
        return resItemImageDTOList;
    }

    public ResItemImage addResItemImage(ResItemImage ResItemImage) {
        return dao.updateEntity(ResItemImage);
    }

    public void deleteResItemImage(ResItemImage ResItemImage) {
        dao.deleteEntity(ResItemImage);
    }

    public ResItemImage getResItemImage(Integer ResItemImageId) {
        return dao.findEntityById(ResItemImage.class, ResItemImageId);
    }

    @Override
    public List<ResItemImageDTO> getResItemImages(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        List<ResItemImage> entityList = dao.findListByQuery("SELECT i FROM ResItemImage i WHERE i.itemId.id = :itemId  ", params);
        return returnListDTO(entityList);

    }

    public ResItemImageDTO mapTODTO(ResItemImage entity) {

        ResItemImageDTO dTO = new ResItemImageDTO();
        initMapToDTO(dTO, entity);

        return dTO;
    }

    private void initMapToDTO(ResItemImageDTO dTO, ResItemImage entity) {
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setItemId(entity.getItemId() != null ? entity.getItemId().getId() : null);
        dTO.setImage(entity.getImage());
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
    }

    public ResItemImage mapToEntity(ResItemImageDTO dTO, IsagUser isagUser) {
        ResItemImage entity = new ResItemImage();
        if (dTO.getItemId() != null) {
            ResItem item = new ResItem();
            item.setId(dTO.getItemId());
            entity.setItemId(item);
        }

        entity.setImage(dTO.getImage());
        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());

        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
//            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? dTO.getDeletedDate() : null);
        }

        entity.setCompanyId(isagUser.getCompanyId());

        return entity;
    }

    private List<ResItemImageDTO> returnListDTO(List<ResItemImage> list) {
        List<ResItemImageDTO> dTOList = new ArrayList<>();
        for (ResItemImage entity : list) {
            dTOList.add(mapTODTO(entity));
        }
        return dTOList;
    }

}
