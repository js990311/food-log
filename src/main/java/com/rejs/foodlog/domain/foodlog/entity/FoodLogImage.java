package com.rejs.foodlog.domain.foodlog.entity;

import com.rejs.foodlog.domain.image.entity.StoredImage;
import com.rejs.foodlog.global.entity.BaseEntity;
import jakarta.persistence.*;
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
@SQLDelete(sql = "UPDATE food_log_images SET deleted_at = NOW() WHERE food_log_image_id = ?")
@SQLRestriction("deleted_at IS NULL")
@Table(name = "food_log_images")
public class FoodLogImage extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_log_image_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_log_id")
    private FoodLog foodLog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stored_image_id")
    private StoredImage storedImage;
}
