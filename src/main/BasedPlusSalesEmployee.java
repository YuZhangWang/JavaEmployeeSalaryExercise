/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:48
 * @link: https://yuzhang.wang/
 */

package main;

public class BasedPlusSalesEmployee extends SalesEmployee
{
    private double BasicSalary;

    void setBasicSalary(double BasicSalary)
    {
        this.BasicSalary = BasicSalary;
    }

    @Override double getSalary(int Month)
    {
        double Salary;
        Salary = (BasicSalary + (getMonthlySales() * getRoyaltyRate()));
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
