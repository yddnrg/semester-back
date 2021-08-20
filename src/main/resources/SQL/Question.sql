create table Choice (
questionType int not  null,
questionID int primary key not null,
stem varchar(255) not null,
optionNumber int not null,
questionOption varchar(255) not null,
answer varchar(255) not null
);
alter table Choice AUTO_INCREMENT =1;

create table Score (
questionType int not  null,
questionID int primary key not null,
stem varchar(255) not null,
point int,
highScore int not null,
lowScore int not null
);
alter table Score AUTO_INCREMENT = 1;

create table FillBlanks(
questionType int not  null,
questionID int primary key not null,
stem varchar(255) not null,
answer varchar(255) not null
);
alter table FillBlanks AUTO_INCREMENT=1;