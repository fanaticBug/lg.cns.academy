package com.kkc.community.controller;


import com.kkc.community.dto.CommunityForm;
import com.kkc.community.entity.Community;
import com.kkc.community.repository.CommunityRepository;
import com.kkc.community.service.CommunityService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Slf4j
@Controller
public class CommunityController {

    //private static final Logger log = LoggerFactory.getLogger(CommunityController.class);
    @Autowired
    private CommunityService communityService;


    @GetMapping("/edit")
    public String edit(){
        return "community/edit";
    }

//    @GetMapping("/community/main")
//    public String main(){
//        return "community/main";
//    }


    //전체 조회
    @GetMapping("/search")
    public String searchAll(Model model){


        //log.info("****Controll-search");
        List<Community> comList = communityService.searchAll();
        model.addAttribute("community", comList);


        return "community/main";
    }





    //디테일 조회
    @GetMapping("/Search/{id}")
    public String search(@PathVariable Long id, Model model){



        Community entity = communityService.search(id);
        //log.info("edit" + entity.toString());
        //2.가져온 데이터를 모델에 등록
        model.addAttribute("community", entity);



        return "/community/detail";
    }


    //저장
    @PostMapping("/create")
    public String create(CommunityForm form){


//        log.info("****Controll-create");
//        log.info(form.toString());

        communityService.create(form.toEntity());



        return "redirect:/search";
    }

    //업데이트
    @PostMapping("/update")
    public String update(CommunityForm form){

        log.info("****Controll-update");
        log.info(form.toString());

        communityService.update(form.toEntity());




        return "redirect:/search";
    }

    //삭제
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){

        log.info("****Controll-delete: id- " + id );

        communityService.delete(id);



        return "redirect:/search";
    }




}
