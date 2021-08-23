CREATE TABLE `semester`.`user` (
  `userID` VARCHAR(225) NOT NULL,
  `userName` VARCHAR(225) NOT NULL,
  `userPassword` VARCHAR(225) NOT NULL,
  `email` VARCHAR(225) NOT NULL,
  PRIMARY KEY (`userID`));

alter table user change userID userID varchar(255) character set utf8;
alter table user change userPassword userPassword varchar(255) character set utf8;
alter table user change userName userName varchar(255) character set utf8;
alter table user change email email varchar(255) character set utf8;
