create table recycle (
recycleID int  primary key not null AUTO_INCREMENT,
questionnaireID int not null,
questionID int not null,
questionPosition int not null,
userID varchar(225) not null,
answerTime DATETIME,
other varchar(255),
text varchar(255)
);

alter table recycle change userID userID varchar(255) character set utf8;