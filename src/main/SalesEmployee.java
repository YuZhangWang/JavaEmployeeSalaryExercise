/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:48
 * @link: https://yuzhang.wang/
 */

package main;

public class SalesEmployee extends Employee
{
    private double MonthlySales;
    private double RoyaltyRate;

    void setMonthlySales(double MonthlySales)
    {
        this.MonthlySales = MonthlySales;
    }

    double getMonthlySales()
    {
        return MonthlySales;
    }

    double getRoyaltyRate()
    {
        return RoyaltyRate;
    }

    void setRoyaltyRate(double RoyaltyRate)
    {
        this.RoyaltyRate = RoyaltyRate;
    }

    @Override double getSalary(int Month)
    {
        double Salary;
        Salary = (MonthlySales * RoyaltyRate);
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
