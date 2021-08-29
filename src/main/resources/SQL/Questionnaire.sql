CREATE TABLE `semester`.`questionnaire` (
                                            `questionnaireID` INT NOT NULL AUTO_INCREMENT,
                                            `questionnaireType` INT NOT NULL,
                                            `title` text NOT NULL,
                                            `userName` VARCHAR(225) NOT NULL,
                                            `status` INT NOT NULL,
                                            `creationTime` DATETIME NOT NULL,
                                            `releaseTime` DATETIME NULL,
                                            `description` TEXT NULL,
                                            `recycled` INT NULL,
                                            `isShowed` boolean not null,
                                            `onlyOnce` boolean not null,
                                            `showNum` boolean not null,
                                            PRIMARY KEY (`questionnaireID`));

alter table questionnaire change title title text character set utf8;
alter table questionnaire change userName userName text character set utf8;
alter table questionnaire change description description text character set utf8;
