create table recycle (
recycleID int not null,
questionnaireID int not null,
questionID int not null,
questionPosition int not null,
userID varchar(20) not null,
answerTime DATE,
text varchar(255)
)