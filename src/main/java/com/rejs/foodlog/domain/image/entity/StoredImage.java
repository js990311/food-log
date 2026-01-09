package com.rejs.foodlog.domain.image.entity;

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
@SQLDelete(sql = "UPDATE stored_images SET deleted_at = NOW() WHERE stored_image_id = ?")
@SQLRestriction("deleted_at IS NULL")
@Table(name = "stored_images")
public class StoredImage extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stored_image_id")
    private Long id;

    private String storedName;
}
