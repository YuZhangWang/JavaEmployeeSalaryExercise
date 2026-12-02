/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:48
 * @link: https://yuzhang.wang/
 */

package main;

public class Test
{
    public static void main(String[] args)
    {
        Employee[] EmployeeValue = new Employee[4];
        SalariedEmployee Employee1 = new SalariedEmployee();
        HourlyEmployee Employee2 = new HourlyEmployee();
        SalesEmployee Employee3 = new SalesEmployee();
        BasedPlusSalesEmployee Employee4 = new BasedPlusSalesEmployee();

        // 员工张三，一月生日,固定工资员工,月薪5000元
        Employee1.setEmployeeName("张三");
        Employee1.setEmployeeBirthdayMonth(1);
        Employee1.setMonthSalary(5000);
        EmployeeValue[0] = Employee1;
        // 员工李四，二月生日，时薪工资员工，时薪18元，工作时长170小时
        Employee2.setEmployeeName("李四");
        Employee2.setEmployeeBirthdayMonth(2);
        Employee2.setHourSalary(18);
        Employee2.setMonthHour(170);
        EmployeeValue[1] = Employee2;
        // 员工王五，三月生日，销售员工，销售额10000件，提成率0.05
        Employee3.setEmployeeName("王五");
        Employee3.setEmployeeBirthdayMonth(3);
        Employee3.setMonthlySales(10000);
        Employee3.setRoyaltyRate(0.05);
        EmployeeValue[2] = Employee3;
        // 员工赵六，四月生日，有固定底薪的销售人员，销售额8000件，提成率0.06，底薪3000
        Employee4.setEmployeeName("赵六");
        Employee4.setEmployeeBirthdayMonth(4);
        Employee4.setBasicSalary(3000);
        Employee4.setMonthlySales(8000);
        Employee4.setRoyaltyRate(0.06);
        EmployeeValue[3] = Employee4;

        System.out.println("员工" + EmployeeValue[0].getEmployeeName() + "一月工资为" + EmployeeValue[0].getSalary(1));
        System.out.println("员工" + EmployeeValue[1].getEmployeeName() + "一月工资为" + EmployeeValue[1].getSalary(1));
        System.out.println("员工" + EmployeeValue[2].getEmployeeName() + "一月工资为" + EmployeeValue[2].getSalary(1));
        System.out.println("员工" + EmployeeValue[3].getEmployeeName() + "一月工资为" + EmployeeValue[3].getSalary(1));
    }
}
