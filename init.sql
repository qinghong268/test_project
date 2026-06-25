CREATE TABLE IF NOT EXISTS employee (
	id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
	name VARCHAR(50) NOT NULL COMMENT '姓名',
	score INT NOT NULL DEFAULT(0) COMMENT '分数'
)COMMENT '员工信息';
CREATE TABLE IF NOT EXISTS tasks (
	id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
	name VARCHAR(50) NOT NULL COMMENT '任务名', 
	score INT NOT NULL DEFAULT(0) COMMENT '分数'
)COMMENT '任务列表';
CREATE TABLE IF NOT EXISTS completions (
	id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
	employee_id INT NOT NULL COMMENT '员工ID',
	task_id INT NOT NULL COMMENT '任务ID',
	UNIQUE KEY employee_tasks (employee_id, task_id)
)COMMENT '完成情况';
INSERT INTO employee (name) VALUES ('张三');
INSERT INTO employee (name) VALUES ('李四');
INSERT INTO employee (name) VALUES ('王五');
INSERT INTO tasks (name,score) VALUES ('任务1',100);
INSERT INTO tasks (name,score) VALUES ('任务2',200);
INSERT INTO tasks (name,score) VALUES ('任务3',300);