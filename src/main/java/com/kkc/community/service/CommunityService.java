package com.kkc.community.service;

import com.kkc.community.entity.Community;
import com.kkc.community.repository.CommunityRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CommunityService {


    //private static final Logger log = LoggerFactory.getLogger(CommunityService.class);
    @Autowired
    CommunityRepository communityRepository;

    @Transactional
    public Community create(Community entity) {


        entity.setInsert_id("홍길동");
        //entity.setInsert_dt("");
        Community list = communityRepository.save(entity);

        log.info("**Service-create:" + list.toString());


        return list;
    }

    public List<Community> searchAll() {

        List<Community> list = (List<Community>)communityRepository.findAll();
        log.info("**Service-search:"+ list.toString());



        return list;
    }

    public Community search(Long id){

        //1.수정 할 데이터를 가져옴
        Community entity = communityRepository.findById(id).orElse(null);
        return entity;
    }

    @Transactional
    public Community update(Community entity) {


        //2.엔티티를 DB로 저장
        Community target = communityRepository.findById(entity.getCom_id()).orElse(null);
        log.info("***update - target:" + target);



        if(target == null){
            return null;
        }

        target.patch(entity);

        Community save =   communityRepository.save(target);
        return save;


    }

    @Transactional
    public void delete(Long id) {

        log.info("***Service-delete");
        Community target = communityRepository.findById(id).orElse(null);

        log.info("***Service-delete");

        //2.대상을 삭제
        if(target != null){
            communityRepository.delete(target);
            log.info("삭제완료");
            //rttr.addFlashAttribute("msg","[" + target.getId() + "." + target.getTitle() + "] 게시물 삭제 되었습니다."); //flash : 휘발성 메모리
        }
    }
}
