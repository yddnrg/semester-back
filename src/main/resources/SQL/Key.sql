CREATE TABLE `semester`.`skey` (
                                        `questionnaireID` INT NOT NULL,
                                        `secretKey` VARCHAR(225),
                                        PRIMARY KEY (`questionnaireID`));

alter table skey change secretKey secretKey varchar(255) character set utf8;