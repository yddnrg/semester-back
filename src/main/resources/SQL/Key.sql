CREATE TABLE `semester`.`skey` (
                                        `questionnaireID` INT NOT NULL,
                                        `secretKey` VARCHAR(225),
                                        PRIMARY KEY (`questionnaireID`));

alter table questionnaire change secretKey secretKey varchar(255) character set utf8;