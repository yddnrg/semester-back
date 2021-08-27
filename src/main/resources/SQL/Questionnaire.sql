CREATE TABLE `semester`.`questionnaire` (
                                            `questionnaireID` INT NOT NULL AUTO_INCREMENT,
                                            `questionnaireType` INT NOT NULL,
                                            `title` VARCHAR(225) NOT NULL,
                                            `userName` VARCHAR(225) NOT NULL,
                                            `status` INT NOT NULL,
                                            `creationTime` DATE NOT NULL,
                                            `releaseTime` DATE NULL,
                                            `description` TEXT NULL,
                                            `recycled` INT NULL,
                                            `isShowed` boolean not null,
                                            `secretKey` VARCHAR(225) NOT NULL,
                                            PRIMARY KEY (`questionnaireID`));

alter table questionnaire change title title varchar(255) character set utf8;
alter table questionnaire change userName userName varchar(255) character set utf8;
<<<<<<< HEAD
alter table questionnaire change description description text character set utf8;
=======

alter table questionnaire change description description text character set utf8;

alter table questionnaire change secretKey secretKey varchar(255) character set utf8;
--alter table questionnaire change status status INT character set utf8;
>>>>>>> 52c859620a8897a5f5302990080535709f02515f
