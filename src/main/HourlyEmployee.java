/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:48
 * @link: https://yuzhang.wang/
 */

package main;

public class HourlyEmployee extends Employee
{
    private double HourSalary;
    private double MonthHour;

    void setHourSalary(double HourSalary)
    {
        this.HourSalary = HourSalary;
    }

    void setMonthHour(double MonthHour)
    {
        this.MonthHour = MonthHour;
    }

    @Override double getSalary(int Month)
    {
        double Salary;
        if (MonthHour > 160)
        {
            Salary = (HourSalary * 160 + HourSalary * (MonthHour - 160) * 1.5);
        }
        else
        {
            Salary = (HourSalary * MonthHour);
        }
        if (getEmployeeBirthdayMonth() == Month)
        {
            return (Salary + 100);
        }
        else
        {
            return Salary;
        }
    }
}