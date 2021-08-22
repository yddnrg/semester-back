create table Question(
questionType int not  null ,
questionID int primary key not null AUTO_INCREMENT,
stem varchar(255) not null,
optionNumber int,
questionOption varchar(255),
answer varchar(255),
highScore int,
lowScore int,
fillBlankAnswer varchar(255),
formItemId int not null,
label varchar(255) not null,
defaultValue varchar(255) not null,
required bit not null,
placeholder varchar(255) not null,
regList varchar(255) not null,
showLabel bit not null,
span int not null,
displayType bit not null,
projectKey varchar(255) not null,
expand json not null,
questionSort varchar(255) not null
);
alter table Question AUTO_INCREMENT=1;