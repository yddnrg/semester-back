create table Question(
questionType varchar(255) not  null ,
questionID int primary key not null AUTO_INCREMENT,
stem varchar(255),
optionNumber int,
questionOption varchar(255),
answer varchar(255),
highScore int,
lowScore int,
fillBlankAnswer varchar(255),
formItemId int not null,
label varchar(255),
defaultValue varchar(255),
required bit,
placeholder varchar(255),
regList varchar(255),
showLabel bit,
span int,
displayType bit,
projectKey varchar(255) not null,
expand varchar(255) not null,
questionSort int not null
);
alter table Question AUTO_INCREMENT=1;

alter table Question change questionType questionType varchar(255) character set utf8;
alter table Question change stem stem varchar(255) character set utf8;
alter table Question change questionOption questionOption varchar(255) character set utf8;
alter table Question change answer answer varchar(255) character set utf8;
alter table Question change fillBlankAnswer fillBlankAnswer varchar(255) character set utf8;
alter table Question change label label varchar(255) character set utf8;
alter table Question change defaultValue defaultValue varchar(255) character set utf8;
alter table Question change placeholder placeholder varchar(255) character set utf8;
alter table Question change regList regList varchar(255) character set utf8;
alter table Question change projectKey projectKey varchar(255) character set utf8;
alter table Question change expand expand varchar(255) character set utf8;
