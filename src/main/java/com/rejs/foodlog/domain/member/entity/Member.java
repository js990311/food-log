package com.rejs.foodlog.domain.member.entity;

import com.rejs.foodlog.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Entity
@SQLDelete(sql = "UPDATE members SET deleted_at = NOW() WHERE member_id = ?")
@SQLRestriction("deleted_at IS NULL")
@Table(name = "members")
public class Member extends BaseEntity {
    @Id
    @Column(name = "member_id")
    private Long id;

    @Column
    private String email;

    @Column
    private String password;

    @Column
    private MemberRole role;
}
