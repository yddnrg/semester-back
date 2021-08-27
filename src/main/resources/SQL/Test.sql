insert into questionnaire values(323,1,'a questionnaire test','user321321',
1,'2020-9-23','2020-9-28','its a test', 5, false);
-- 主键 问卷编号 试题编号, 试题位置, userid, , 时间, 选了啥, other（选择其他）

--问卷回收需要recycle表和question表的数据
insert into `recycle` values (
1, 323, 3, 1 , 200, '2001-2-20' ,'选项一',''
);

insert into `recycle` values (
2, 323, 3, 1 , 201, '2001-2-20' ,'选项二'
);
insert into `recycle` values (
3, 323, 3, 1 , 202, '2001-2-20' ,'选项一'
);
insert into `recycle` values (
4, 323, 4, 2 , 200, '2001-2-20' ,'选项二'
);
insert into `recycle` values (
5, 323, 4, 2 , 201, '2001-2-20' ,'选项二'
);
insert into `recycle` values (
6, 323, 4, 2 , 202, '2001-2-20' ,'选项二'
);


-- 几个重要属性:qusetionType:题目类型 formItemID:题目位置(目前没有与recycle中的位置关联 后期再改) label:问题内容
--projectKey:所属问卷编号关联recycle中的questionnaireID expand:包含有问题选项 选项在options中
--目前测试只要保证recycle表中试题编号对应试题的所属问卷编号与recycle表中的问卷编号对应就行
insert into question (questionType, stem, optionNumber, questionOption, answer, formItemId, label, defaultValue,
required, placeholder, regList, showLabel, span, displayType, projectKey,`questionSort`, expand) values ('RADIO',
'11111','4','23231 321312 233','222231',101,'label','2s',0,'222dd3d32','!~@@@@@?',0,12,0,323,65536,'{\"prepand\":\"\",\"maxlength\":\"23\",\"options\":
[{\"label\": \"选项一\",\"value\": 1}, {\"label\": \"选项二\",\"value\": 2}]}');

insert  into questionnaire values(
324, 1, '323323232', 'forTest', 1, '2002-9-9', '2008,9-8','nothing',0, false);

--user
insert into user values('200','用户0000001','1qaz2wsx','1932323231@buaa.edu.cn');