CREATE TABLE `semester`.`questionnaire` (
                                            `questionnaireID` INT NOT NULL AUTO_INCREMENT,
                                            `questionnaireType` INT NOT NULL,
                                            `title` VARCHAR(45) NOT NULL,
                                            `creationTime` DATE NOT NULL,
                                            `releaseTime` DATE NULL,
                                            `description` VARCHAR(45) NULL,
                                            `recycled` INT NULL,
                                            PRIMARY KEY (`questionnaireID`));