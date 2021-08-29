insert into questionnaire values(1,1,'投票问卷名称','u',0,'2021-08-29 12:34:01',null,'投票问卷描述', null, 1, 0,0);
insert into questionnaire values(2,2,'报名问卷名称','u',0,'2021-08-29 12:34:01',null,'报名问卷描述', null, 1, 0,0);
insert into questionnaire values(3,3,'考试问卷名称','u',0,'2021-08-29 12:34:01',null,'考试问卷描述', null, 1, 0,0);
insert into questionnaire values(4,4,'疫情问卷名称','u',0,'2021-08-29 12:34:01',null,'疫情问卷描述', null, 1, 0,0);

insert into question values('RADIO',1,'stem',0,null,'',0,0,0,null,101,'方案投票',null,1,null,'[]',1,24,0,1,'{"optionType":"default","border":false,"options":[{"label":"方案一","value":1,"rest":0,"tot":0},{"label":"方案二","value":2,"rest":0,"tot":0},{"label":"方案三","value":3,"tot":0,"rest":0},{"label":"方案四","value":4,"tot":0,"rest":0}],"size":"medium"}',65536);

insert into question values('INPUT',2,'stem',0,null,'',0,0,0,null,101,'姓名',null,1,'请输入姓名','[]',1,24,0,2,'{"prepend":"","prefixIcon":"","maxlength":null,"showWordLimit":false,"append":""}  ',65536);
insert into question values('INPUT',3,'stem',0,null,'',0,0,0,null,102,'手机号码',null,1,'请输入手机号码','[]',1,24,0,2,'{"prepend":"","prefixIcon":"","maxlength":"11","showWordLimit":false,"append":""}  ',131072);
insert into question values('RADIO',4,'stem',0,null,'',0,0,0,null,103,'选择报名团队',null,1,'此题为必填项目','[]',1,24,0,2,'{"optionType":"default","border":false,"options":[{"label":"团队一","value":1,"rest":"10","tot":"10"},{"label":"团队二","value":2,"rest":"20","tot":"20"},{"label":"团队三","value":3,"tot":"30","rest":"30"},{"label":"团队四","value":4,"tot":"40","rest":"40"}],"size":"medium"}',196608);

insert into question values('INPUT',5,'stem',0,null,'',0,0,0,null,101,'姓名',null,1,'请输入姓名','[]',1,24,0,3,'{"prepend":"","prefixIcon":"","maxlength":null,"showWordLimit":false,"append":""}  ',65536);
insert into question values('INPUT',6,'stem',0,null,'',0,0,0,null,102,'学号',null,1,'请输入学号','[]',1,24,0,3,'{"prepend":"","prefixIcon":"","maxlength":null,"showWordLimit":false,"append":""}  ',131072);
insert into question values('RADIO',7,'stem',0,null,'选项一',0,0,3,null,103,'单选题',null,1,'此题为必填项目','[]',1,24,0,3,'{"optionType":"default","border":false,"options":[{"label":"选项一","value":1,"rest":0,"tot":0},{"label":"选项二","value":2,"rest":0,"tot":0}],"size":"medium"}',196608);
insert into question values('CHECKBOX',8,'stem',0,null,'选项一,选项二',0,0,5,null,104,'多选题',null,1,'此题为必填项目','[]',1,24,0,3,'{"optionType":"default","size":"medium","options":[{"label":"选项一","value":1,"tot":0,"rest":0},{"label":"选项二","value":2,"tot":0,"rest":0}]}',262144);

insert into question values('INPUT',9,'stem',0,null,'',0,0,0,null,101,'姓名',null,1,'请输入姓名','[]',1,24,0,4,'{"prepend":"","prefixIcon":"","maxlength":null,"showWordLimit":false,"append":""}  ',65536);
insert into question values('INPUT',10,'stem',0,null,'',0,0,0,null,102,'学号',null,1,'请输入学号','[]',1,24,0,4,'{"prepend":"","prefixIcon":"","maxlength":null,"showWordLimit":false,"append":""}  ',131072);
insert into question values('RADIO',11,'stem',0,null,'',0,0,0,null,103,'当前体温',null,1,'此题为必填项目','[]',1,24,0,4,'{"optionType":"default","border":false,"options":[{"label":"36.3℃以下","value":1,"rest":0,"tot":0},{"label":"36.7℃","value":2,"rest":0,"tot":0},{"label":"37℃","value":3,"tot":0,"rest":0},{"label":"37.3℃以上","value":4,"tot":0,"rest":0}],"size":"medium"}',196608);
insert into question values('RADIO',12,'stem',0,null,'',0,0,0,null,104,'近期是否去过高风险地区',null,1,'此题为必填项目','[]',1,24,0,4,'{"optionType":"default","border":false,"options":[{"label":"是","value":1,"rest":0,"tot":0},{"label":"否","value":2,"rest":0,"tot":0}],"size":"medium"}',262144);
insert into question values('RADIO',13,'stem',0,null,'',0,0,0,null,105,'有无新冠相关症状',null,1,'此题为必填项目','[]',1,24,0,4,'{"optionType":"default","border":false,"options":[{"label":"有","value":1,"rest":0,"tot":0},{"label":"无","value":2,"rest":0,"tot":0}],"size":"medium"}',327680);
insert into question values('INPUT_MAP',14,'stem',0,null,'',0,0,0,null,106,'点击获取位置',null,1,'请选择位置点击获取位置','[]',1,24,0,4,null,393216);

insert into QuestionnaireSettings values(1,null,null,0);
insert into QuestionnaireSettings values(3,null,null,0);
insert into QuestionnaireSettings values(2,null,null,0);
insert into QuestionnaireSettings values(4,null,null,0);