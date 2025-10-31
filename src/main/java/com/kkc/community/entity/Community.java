package com.kkc.community.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor

public class Community {

    @Id
    @GeneratedValue
    private Long com_id;

    @Column
    private String com_title;
    @Column
    private String com_content;
    @Column
    private String insert_id;
    @UpdateTimestamp
    private LocalDateTime insert_dt;



    public void patch(Community community) {
        if(community.com_title != null){
            this.com_title = community.com_title;
        }
        if(community.com_content != null){
            this.com_content = community.com_content;
        }

//        if(community.insert_id != null){
//            this.insert_id = community.insert_id;
//        }
//
//        if(community.insert_dt != null){
//            this.insert_dt = community.insert_dt;
//        }
    }


}
