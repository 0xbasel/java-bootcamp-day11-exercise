public class Main {
    public static void main(String[] args) {
        // Account 1
        Account a1 = new Account("1", "Basel's Account", 10000);
        System.out.println("ID: " + a1.getId());
        System.out.println("Name: " + a1.getName());
        System.out.println("Balance: " + a1.getBalance());

        System.out.println("===========================");

        System.out.println("Credit: 100000");
        System.out.println("Balance before credit: " + a1.getBalance());
        System.out.println("Balance after credit: " + a1.credit(100000));

        System.out.println("===========================");

        System.out.println("Credit: -100");
        System.out.println("Balance before credit: " + a1.getBalance());
        System.out.println("Balance after credit: " + a1.credit(-100));

        System.out.println("===========================");

        System.out.println("Debit: 10000");
        System.out.println("Balance before debit: " + a1.getBalance());
        System.out.println("Balance after debit: " + a1.debit(10000));

        System.out.println("===========================");

        System.out.println("Debit: 1000000");
        System.out.println("Balance before debit: " + a1.getBalance());
        System.out.println("Balance after debit: " + a1.debit(1000000));

        System.out.println("===========================");

        // Prints toString method of a1
        System.out.println(a1);

        System.out.println("===========================");

        // Account 2
        Account a2 = new Account("2", "Ahmed's Account", 0);
        System.out.println("ID: " + a2.getId());
        System.out.println("Name: " + a2.getName());
        System.out.println("Balance: " + a2.getBalance());

        System.out.println("===========================");

        System.out.println("Credit: 100");
        System.out.println("Balance before credit: " + a2.getBalance());
        System.out.println("Balance after credit: " + a2.credit(100));

        System.out.println("===========================");

        System.out.println("Transfer: 100");
        System.out.println("Balance before transfer to " + a1.getName() + ": " + a2.getBalance());
        System.out.println("Balance after transfer to " + a1.getName() + ": " + a2.transferTo(a1, 100));

        System.out.println("===========================");

        System.out.println("Transfer: 50");
        System.out.println("Balance before transfer to " + a1.getName() + ": " + a2.getBalance());
        System.out.println("Balance after transfer to " + a1.getName() + ": " + a2.transferTo(a1, 50));  // won't work because the balance is 0

        System.out.println("===========================");

        System.out.println(a2);

        System.out.println("===========================");

        // Account 3
        Account a3 = new Account();
        a3.setId("3");
        a3.setName("Sara's Account");
        a3.setBalance(10000);

        System.out.println("ID: " + a3.getId());
        System.out.println("Name: " + a3.getName());
        System.out.println("Balance: " + a3.getBalance());

        System.out.println("===========================");

        System.out.println("Transfer: 10000");
        System.out.println("Balance before transfer to " + a2.getName() + ": " + a3.getBalance());
        System.out.println("Balance after transfer to " + a2.getName() + ": " + a3.transferTo(a2, 10000));

        System.out.println("===========================");

        System.out.println("Credit: 1000000");
        System.out.println("Balance before credit: " + a3.getBalance());
        System.out.println("Balance after credit: " + a3.credit(1000000));

        System.out.println("===========================");

        System.out.println(a3);

        // ------ Q2 Starts here ------
        System.out.println("=========================== Q2 ===========================");

        // Employee 1
        Employee e1 = new Employee("1", "Ahmed", 20000);
        System.out.println("ID: " + e1.getId());
        System.out.println("Name: " + e1.getName());
        System.out.println("Salary: " + e1.getSalary());

        System.out.println("Annual salary: " + e1.getAnnualSalary());

        System.out.println("Raise salary by 10%: " + e1.raisedSalary(10));
        System.out.println("Raise salary by 0%: " + e1.raisedSalary(0));    // no difference
        System.out.println("Raise salary by -10%: " + e1.raisedSalary(-10));    // won't work

        System.out.println(e1);

        // Employee 2
        System.out.println("===========================");

        Employee e2 = new Employee("2", "Basel", 24000);
        System.out.println("ID: " + e2.getId());
        System.out.println("Name: " + e2.getName());
        System.out.println("Salary: " + e2.getSalary());

        System.out.println("Annual salary: " + e2.getAnnualSalary());

        System.out.println("Raise salary by 15%: " + e2.raisedSalary(15));


        System.out.println(e2);

        // Employee 3
        System.out.println("===========================");

        Employee e3 = new Employee();
        e3.setId("3");
        e3.setName("Sara");
        e3.setSalary(30000);

        System.out.println("ID: " + e3.getId());
        System.out.println("Name: " + e3.getName());
        System.out.println("Salary: " + e3.getSalary());

        System.out.println("Annual salary: " + e3.getAnnualSalary());

        System.out.println("Raise salary by 10%: " + e3.raisedSalary(10));

        System.out.println(e3);
    }
}