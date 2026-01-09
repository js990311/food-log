package com.rejs.foodlog.domain.foodlog.entity;

import com.rejs.foodlog.domain.member.entity.Member;
import com.rejs.foodlog.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Entity
@SQLDelete(sql = "UPDATE food_logs SET deleted_at = NOW() WHERE food_log_id = ?")
@SQLRestriction("deleted_at IS NULL")
@Table(name = "food_logs")
public class FoodLog extends BaseEntity {
    @Id
    @Column(name = "food_log_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private MealType mealType;

    @Column
    private String description;

    @Column
    private LocalDateTime eatenAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;
}
