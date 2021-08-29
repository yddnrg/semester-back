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
alter table Question change questionOption questionOption varchar(255) character set utf8;
alter table Question change answer answer varchar(255) character set utf8;
alter table Question change fillBlankAnswer fillBlankAnswer varchar(255) character set utf8;
alter table Question change label label varchar(255) character set utf8;
alter table Question change defaultValue defaultValue varchar(255) character set utf8;
alter table Question change placeholder placeholder varchar(255) character set utf8;
alter table Question change regList regList varchar(255) character set utf8;
alter table Question change expand expand text character set utf8;
