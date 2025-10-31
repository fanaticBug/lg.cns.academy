package com.kkc.community.dto;

import com.kkc.community.entity.Community;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data

public class CommunityForm {
    private Long com_id;
    private String com_title;
    private String com_content;
    private String insert_id;
    private LocalDateTime insert_dt;


    public Community toEntity(){
        return new Community(com_id, com_title, com_content, insert_id,insert_dt);
    }
}
