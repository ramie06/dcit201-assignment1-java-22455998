# dcit201-assignment1-java-22455998

Full Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Public Repository Link: https://github.com/ramie06/dcit201-assignment1-java-22455998.git

## Question 1
### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Caught invalid phone number: Invalid phone number. Must be 10 digits starting with 0.
Valid deposit: true
Invalid deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer: true
Withdraw > balance: false
Break daily limit: false
Change PIN: true
Withdraw with new PIN: true

--- Final Wallet States ---
Margaret Mensah (024****567): GHS 10400.00
Kofi Boateng (024****321): GHS 300.00
```

There is no setBalance() there to prevent unauthorized or accidental modification of the balance.
There is no getPin to protect user security because if the PIN could be retrieved, it could be intercepted.
If balance was public any part of the program could change it, hence bypassing all validation rules, leading to data corruption.

## Question 2
### How to run
```
```
cd q2-inheritance
javac *.java
java VehicleTest


### Output
```
Reg: GR-4764-24 | Capacity: 15
Fare for 20km: GHS 40.00
-------------------------
Reg: GA-2916-23 | Capacity: 20 | Route: Legon - Circle
Fare for 20km: GHS 21.00
-------------------------
Reg: AR-9837-22 | Capacity: 4 | A/C: Yes
Fare for 20km: GHS 45.60
-------------------------
Reg: AC-2974-21 | Capacity: 50 | Company: STC
Fare for 20km: GHS 50.00
-------------------------
Reg: VP-3574-20 | Capacity: 40 | Company: VIP | Wi-Fi: Yes
Fare for 20km: GHS 90.00
-------------------------

      Vehicle
     /   |   \
Trotro  Taxi  IntercityBus
               |
             VipBus

Compiler error for overriding getRegistrationNumber() in taxi:getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle; overridden method is final
The method getRegistrationNumber() in the Vehicle class is declared with the final keyword.
```

## Question 3
### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
ID: E001 | Name: David Ankrah | Role: Salaried | Pay: GH¢ 5000.00
ID: E002 | Name: Fatima Ali | Role: Hourly | Pay: GH¢ 3800.00
ID: E003 | Name: Kwame Mensah | Role: Commission | Pay: GH¢ 3500.00
ID: E004 | Name: Ama Boateng | Role: Intern | Pay: GH¢ 1200.00

Total Payroll: GH¢ 13500.00
Bonus (10%) for Fatima Ali: GH¢ 380.00
Bonus (15%) for Fatima Ali: GH¢ 570.00

--- Descriptions ---
David Ankrah is a Salaried Employee.
Fatima Ali is an Hourly Employee who worked 180.0 hours.
Kwame Mensah is a Commission Employee with total sales of GH¢ 10000.0.
Ama Boateng is an Intern on a fixed amount of GH¢ 1200.
```

Compile time is shown by the overloaded calculateBonus methods in the Pyroll class.Whilst run-time polymorphism is shown by the overridden methods (calculatePay(), getRole(), toString()) in the Employee hierarchy.
Each employee prints the correct role because toString() calls getRole(). Due to dynamic method dispatch, the JVM invokes the overridden getRole() method of the actual object instance, not the base Employee class version, even though the array type is Employee[].


## Question 4
### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```
### Output
```
--- Sending Notifications ---
[SMS] To: 0553526388 | Msg: Hello, this is a test message ... | Cost: $0.05
Failed: Invalid recipient (12345) for SMS
[SMS] To: 0244567890 | Msg: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: $0.10
[Email] To: test@example.com | Msg: Welcome to our service! | Cost: $0.00
Failed: Invalid recipient (invalid-email) for Email
[Push] To: tok_123456789012 | Msg: You have a new notification! | Cost: $0.00
Failed: Invalid recipient (short) for Push
Total Cost: GH¢ 0.15

--- Scheduling Notifications ---
SMS to 0553526388 scheduled for 2026-12-25 10:00 AM
SMS to 0244567890 scheduled for 2026-12-25 10:00 AM
Email to test@example.com scheduled for 2026-12-25 10:00 AM


Compiler error for new Notification(...): Notification is abstract; cannot be instantiated
Abstract classes cannot be instantiated directly. They are meant to be subclassed. They may contain abstract methods without implementation, so creating an object of them would result in an incomplete object.
Notification provides a common state (recipient, message) and a concrete implementation (send() method) that all notifications share, which is a characteristic of abstract classes whilst Schedulable defines a capability or contract (schedule method) that only some notifications have. Interfaces are used to define roles or capabilities that can be implemented by unrelated classes, allowing multiple inheritance of types.
```

### AI Tool Statement
Did I use AI tools? Yes
I used Ai to to explain the concept of pattern matching with instanceof and to debug a. regex error in my phone number validation. I did not use Ai to write the code for me.