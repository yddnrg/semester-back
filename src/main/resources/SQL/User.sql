CREATE TABLE `semester`.`user` (
  `userID` varchar(255) NOT NULL,
  `userName` text NOT NULL,
  `userPassword` text NOT NULL,
  `email` VARCHAR(225) NOT NULL,
  PRIMARY KEY (`userID`));

alter table user change userID userID varchar(255) character set utf8;
alter table user change userPassword userPassword text character set utf8;
alter table user change userName userName text character set utf8;
alter table user change email email varchar(255) character set utf8;
