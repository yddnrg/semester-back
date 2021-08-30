CREATE TABLE `semester`.`skey` (
                                        `questionnaireID` INT NOT NULL,
                                        `secretKey` VARCHAR(255),
                                        PRIMARY KEY (`questionnaireID`));

alter table skey change secretKey secretKey varchar(255) character set utf8;

create table Question(
questionType varchar(255) not  null ,
questionID int primary key not null AUTO_INCREMENT,
stem varchar(255),
optionNumber int,
questionOption text,
answer text,
highScore int,
lowScore int,
score int,
fillBlankAnswer text,
formItemId int not null,
label text,
defaultValue text,
required bit,
placeholder text,
regList text,
showLabel bit,
span int,
displayType bit,
projectKey int not null,
expand text not null,
questionSort int not null
);
alter table Question AUTO_INCREMENT=1;

alter table Question change questionType questionType varchar(255) character set utf8;
alter table Question change stem stem varchar(255) character set utf8;
alter table Question change questionOption questionOption text character set utf8;
alter table Question change answer answer text character set utf8;
alter table Question change fillBlankAnswer fillBlankAnswer text character set utf8;
alter table Question change label label text character set utf8;
alter table Question change defaultValue defaultValue text character set utf8;
alter table Question change placeholder placeholder text character set utf8;
alter table Question change regList regList text character set utf8;
alter table Question change expand expand text character set utf8;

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

create table recycle (
recycleID int  primary key not null AUTO_INCREMENT,
questionnaireID int not null,
questionID int not null,
questionPosition int not null,
userID varchar(225) not null,
answerTime DATETIME,
other text,
text text
);

alter table recycle change userID userID varchar(255) character set utf8;
alter table recycle change other other text character set utf8;
alter table recycle change text text text character set utf8;

create table QuestionnaireSettings (
questionnaireID int not null,
startDate DATETIME,
endDate DATETIME,
maxNum int
);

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



