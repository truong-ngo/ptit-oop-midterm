CREATE TABLE course (
                        id BIGINT NOT NULL AUTO_INCREMENT,
                        code VARCHAR(255),
                        name VARCHAR(255),
                        fee DOUBLE,
                        duration INT,
                        description TEXT,
                        creator VARCHAR(255),
                        PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
