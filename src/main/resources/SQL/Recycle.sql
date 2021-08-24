create table recycle (
recycleID int not null,
questionnaireID int not null,
questionID int not null,
questionPosition int not null,
userID varchar(225) not null,
answerTime DATE,
text varchar(255)
);

alter table recycle change userID userID varchar(255) character set utf8;