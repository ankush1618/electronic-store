package com.anku.electronic.store.helper;

import com.anku.electronic.store.dtos.PageableResponse;
import com.anku.electronic.store.dtos.UserDto;
import com.anku.electronic.store.entities.User;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

public class Helper {


    //U=Entity, V=Dto
    public static <U,V> PageableResponse<V> getPageableresponse(Page<U> page, Class<V> type){
        List<U> entity=page.getContent();
        // we have to convert list of Users to list of Dtos
        List<V> userDtosList=entity.stream()
                .map(object->new ModelMapper().map(object,type)).collect(Collectors.toList());
        PageableResponse<V> pageableRes=new PageableResponse<>();
        pageableRes.setContent(userDtosList);
        pageableRes.setPageNumber(page.getNumber()+1);
        pageableRes.setPageSize(page.getSize());
        pageableRes.setTotalElements(page.getTotalElements());
        pageableRes.setTotalPages(page.getTotalPages());
        pageableRes.setLastPage(page.isLast());
        return pageableRes;
    }
}
