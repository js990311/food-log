CREATE TABLE `stored_images` (
                      `stored_image_id`	BIGINT	NOT NULL AUTO_INCREMENT,
                      `stored_name`	VARCHAR(255)	NULL,
                      created_at datetime(6),
                      updated_at datetime(6),
                      deleted_at datetime(6)

);

CREATE TABLE `Member` (
                      `member_id`	BIGINT	NOT NULL AUTO_INCREMENT,
                      `email`	VARCHAR(255)	NULL,
                      `password`	VARCHAR(255)	NULL,
                      `role`	VARCHAR(255)	NULL COMMENT 'ROLE_ADMIN, ROLE_USER',
                      created_at datetime(6),
                      updated_at datetime(6),
                      deleted_at datetime(6)
);

CREATE TABLE `food_log_images` (
                               `food_log_image_id`	BIGINT	NOT NULL AUTO_INCREMENT,
                               `stored_image_id`	BIGINT	NOT NULL,
                               `food_log_id`	BIGINT	NOT NULL,
                               created_at datetime(6),
                               updated_at datetime(6),
                               deleted_at datetime(6)
);

CREATE TABLE `food_logs` (
                         `food_log_id`	BIGINT	NOT NULL AUTO_INCREMENT,
                         `meal_type`	VARCHAR(255)	NULL COMMENT 'BREAKFAST, LUNCH, DINNER, SNACK',
                         `description`	VARCHAR(255)	NULL,
                         `eaten_at`	datetime(6)	NULL,
                         `member_id`	BIGINT	NOT NULL,
                         created_at datetime(6),
                         updated_at datetime(6),
                         deleted_at datetime(6)
);

ALTER TABLE `stored_images` ADD CONSTRAINT `PK_IMAGES` PRIMARY KEY (
                                                         `stored_image_id`
);

ALTER TABLE `Member` ADD CONSTRAINT `PK_MEMBER` PRIMARY KEY (
                                                         `member_id`
);

ALTER TABLE `food_log_images` ADD CONSTRAINT `PK_FOOD_LOG_IMAGES` PRIMARY KEY (
                                                                           `food_log_image_id`
);

ALTER TABLE `food_logs` ADD CONSTRAINT `PK_FOOD_LOGS` PRIMARY KEY (
                                                               `food_log_id`
);

ALTER TABLE `food_log_images` ADD CONSTRAINT `FK_images_TO_food_log_images_1` FOREIGN KEY (
                                                                                       `stored_image_id`
)
REFERENCES `stored_images` (
                     `stored_image_id`
    );

ALTER TABLE `food_log_images` ADD CONSTRAINT `FK_food_logs_TO_food_log_images_1` FOREIGN KEY (
                                                                                          `food_log_id`
)
REFERENCES `food_logs` (
                        `food_log_id`
    );

ALTER TABLE `food_logs` ADD CONSTRAINT `FK_Member_TO_food_logs_1` FOREIGN KEY (
                                                                           `member_id`
)
REFERENCES `Member` (
                     `member_id`
    );

