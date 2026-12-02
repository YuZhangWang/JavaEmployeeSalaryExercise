/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:48
 * @link: https://yuzhang.wang/
 */

package main;

public class SalariedEmployee extends Employee
{
    private double MonthSalary;

    void setMonthSalary(int MonthSalary)
    {
        this.MonthSalary = MonthSalary;
    }

    @Override double getSalary(int Month)
    {
        if (getEmployeeBirthdayMonth() == Month)
        {
            return (MonthSalary + 100);
        }
        else
        {
            return MonthSalary;
        }
    }
}