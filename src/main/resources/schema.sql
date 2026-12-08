CREATE TABLE pay (
                     pay_code     INT AUTO_INCREMENT PRIMARY KEY,
                     pay_writer   VARCHAR(20)  NOT NULL,
                     pay_title    VARCHAR(100) NOT NULL,
                     pay_content  TEXT,
                     pay_status   VARCHAR(10)  NOT NULL DEFAULT 'WAIT',
                     pay_admin    VARCHAR(20),
                     created_at   DATETIME DEFAULT CURRENT_TIMESTAMP,
                     processed_at DATETIME
);

CREATE TABLE member (
                        member_id   VARCHAR(20) PRIMARY KEY,
                        member_pw   VARCHAR(50) NOT NULL,
                        member_name VARCHAR(20) NOT NULL,
                        member_role VARCHAR(10) NOT NULL   -- USER / ADMIN
);

INSERT INTO member VALUES ('user1', '1234', '공성현', 'USER');
INSERT INTO member VALUES ('user2', '1234', '김사원', 'USER');
INSERT INTO member VALUES ('admin', '1234', '박부장', 'ADMIN');