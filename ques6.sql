create database college_db;

use college_db;

create table students(
student_id int,
student_name varchar(100),
age int,
department varchar(50),
marks double);

insert into students values(1,"abhi",20,"cse",79.0);

select * from students
where marks>75;

update students
set marks=80
where student_id=1;