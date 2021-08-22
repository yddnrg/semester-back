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
expand json not null,
questionSort int not null
);
alter table Question AUTO_INCREMENT=1;