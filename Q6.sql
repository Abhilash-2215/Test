create database company_db;
use company_db;

create table employees(
emplployee_id int,
employee_name varchar(100),
designation varchar(50),
department varchar(50),
salary double);

insert into employees values(1,"abhi","hi","cds",79000.0);

select * from employees
where salary>30000;

delete from employees where employee_id=105;
