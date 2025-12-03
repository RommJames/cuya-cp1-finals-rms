# 🏪 Romm's Retail Store Management System

**Version:** 3.0  
**Author:** Romm James Cuya  
**Language:** Java

A comprehensive command-line retail store management system with inventory tracking, billing, customer loyalty program, employee management, and supplier database.

---

## 📋 Table of Contents

- [Features](#features)
- [System Requirements](#system-requirements)
- [Installation & Setup](#installation--setup)
- [How to Run](#how-to-run)
- [Default Login Credentials](#default-login-credentials)
- [User Roles](#user-roles)
- [System Features & Tutorials](#system-features--tutorials)
  - [1. Login System](#1-login-system)
  - [2. Inventory Manager](#2-inventory-manager)
  - [3. Billing/Checkout System](#3-billingcheckout-system)
  - [4. Sales Report](#4-sales-report)
  - [5. Customer Manager](#5-customer-manager)
  - [6. User Manager (Admin Only)](#6-user-manager-admin-only)
  - [7. Supplier Manager (Admin Only)](#7-supplier-manager-admin-only)
- [Sample Outputs](#sample-outputs)
- [Troubleshooting](#troubleshooting)
- [Future Enhancements](#future-enhancements)

---

## ✨ Features

### Core Features
- 🔐 **Secure Login System** - Role-based access (Admin/Employee)
- 📦 **Inventory Management** - Add, view, search, update, and delete products
- 💰 **Point of Sale (POS)** - Complete billing and checkout system
- 🎁 **Loyalty Program** - Customer points system (100 points = PHP 10 discount)
- 📊 **Sales Reporting** - Track total revenue
- 👥 **Customer Database** - Manage customer information and loyalty points
- 👨‍💼 **Employee Management** - Admin can manage user accounts (Admin only)
- 🏭 **Supplier Management** - Maintain vendor database (Admin only)

### Technical Features
- Color-coded terminal interface (ANSI colors)
- Input validation and error handling
- Secure password input (hidden when typing)
- Loading animations
- Formatted currency display (PHP format)
- Screen clearing for better UX

---

## 💻 System Requirements

- **Java Development Kit (JDK):** Version 8 or higher
- **Operating System:** Windows, macOS, or Linux
- **Terminal/Console:** Command prompt, PowerShell, or terminal with ANSI color support

---

## 📥 Installation & Setup

### Step 1: Install Java
Ensure Java is installed on your system:
```bash
java -version
```

If not installed, download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK.

### Step 2: Download the Source Code
Save the `CuyaRetailStoreManagementV3.java` file to your desired directory.

### Step 3: Compile the Program
Open terminal/command prompt in the directory containing the file:
```bash
javac CuyaRetailStoreManagementV3.java
```

---

## 🚀 How to Run

Run the compiled program:
```bash
java CuyaRetailStoreManagementV3
```

For better password security (hidden input), run with console:
```bash
java -jar CuyaRetailStoreManagementV3
```

---

## 🔑 Default Login Credentials

### Admin Account
- **Username:** `admin`
- **Password:** `admin123`
- **Access:** Full system access (all features)

### Employee Account
- **Username:** `employee1`
- **Password:** `pass123`
- **Access:** Limited access (no user/supplier management)

---

## 👤 User Roles

### Admin
- Full access to all features
- Can manage employees/users
- Can manage suppliers
- Can perform all inventory and sales operations

### Employee
- Access to inventory management
- Access to billing/checkout
- Access to sales reports
- Access to customer management
- **Cannot** manage users or suppliers

---

## 📚 System Features & Tutorials

### 1. Login System

**How to Login:**
1. Launch the application
2. Enter your username
3. Enter your password (hidden for security)
4. System will validate credentials and load your dashboard

**Sample Output:**
```
#############################################################
#                                                           #
#            ROMM'S RETAIL STORE MANAGEMENT                 #
#                    Version: 3.0                           #
#                  Author: Romm James                       #
#                     SYSTEM LOGIN                          #
#                                                           #
#############################################################
=============================================================
Enter Username: admin
Enter Password: ********

Login Successful! Welcome, admin.
Loading System Processing: [████████████████████████████████]
```

---

### 2. Inventory Manager

Access inventory management to control product stock.

#### 2.1 Add Product

**Steps:**
1. From main menu, select `1` (Inventory Manager)
2. Select `1` (Add Product)
3. Enter product name
4. Enter price in PHP
5. Enter initial quantity
6. Product will be assigned an auto-generated ID

**Sample Output:**
```
ADD NEW PRODUCT
-------------------------
Generated Product ID: 105
Enter Product Name: Wireless Mouse
Enter Price (PHP): 450.00
Enter Quantity: 25

Product Wireless Mouse added successfully with ID 105!
```

#### 2.2 View Products

**Sample Output:**
```
INVENTORY LIST
ID         NAME                      PRICE (PHP) QTY       
--------------------------------------------------------
101        T-Shirt - Small           PHP 500.00  50        
102        Jeans - 32x32             PHP 1,200.00 30        
103        Sneakers - US 9           PHP 2,500.00 20        
104        Laptop Bag                PHP 850.50   45        
105        Wireless Mouse            PHP 450.00   25        
```

#### 2.3 Search Product

**Sample Output:**
```
Enter Product ID: 103
FOUND: Sneakers - US 9 | Price: PHP 2,500.00 | Qty: 20
```

#### 2.4 Update Product

**Sample Output:**
```
Enter Product ID to Update: 105
Current Product: Wireless Mouse (Price: PHP450.00, Qty: 25)
Leave blank for Name, or enter negative number for Price/Quantity, to skip update.

New Name (Current: Wireless Mouse): Gaming Mouse RGB
New Price (Current: PHP 450.00): 550.00
New Quantity (Current: 25): 30

Product 105 Updated Successfully!
```

#### 2.5 Delete Product

**Sample Output:**
```
Enter Product ID to Delete: 105
Product Gaming Mouse RGB Deleted Successfully!
```

---

### 3. Billing/Checkout System

Complete point-of-sale system with customer lookup and payment processing.

**Steps:**
1. From main menu, select `2` (Billing/Checkout)
2. Enter customer phone number (or `0` for non-member)
3. Add products by ID and quantity (enter `0` to finish)
4. Optionally use loyalty points for discount
5. Select payment method (Cash or Digital)
6. Confirm sale

**Sample Output:**
```
#############################################################
#                                                           #
#            ROMM'S RETAIL STORE MANAGEMENT                 #
#                  BILLING / CHECKOUT                       #
#                                                           #
#############################################################

Enter Customer Phone (or 0 for non-member): 09760791479
Member Found: Romm James Cuya. Points: 150

--- Add Items --- (Enter '0' for Product ID to finish)
Enter Product ID: 101
Quantity: 2
Added: T-Shirt - Small (2) for PHP 1,000.00
Current Total: PHP1,000.00

Enter Product ID: 103
Quantity: 1
Added: Sneakers - US 9 (1) for PHP 2,500.00
Current Total: PHP3,500.00

Enter Product ID: 0

--- Loyalty Points ---
You have 150 points. (100 points = PHP 10 discount)
Enter points to use (Max: 150, 0 to skip): 100
Discount Applied: PHP 10.00
New Total: PHP 3,490.00

--- Payment Method ---
1. Cash
2. Digital Payment (GCash/Bank)
Select Payment Type: 2
Enter Payment Details (e.g., GCash Ref #, Bank Acc #): GCash-123456789
Details Recorded: GCash-123456789

FINAL TOTAL BILL: PHP 3,490.00
Confirm Sale? (y/n): y

Generating Bill and Updating Inventory...
Processing: [████████████████████████████████]

Customer Romm James Cuya earned 349 loyalty points.
New Loyalty Points: 399

TRANSACTION COMPLETE.
TOTAL PAID: PHP 3,490.00
Payment Method: Digital (GCash-123456789)
```

---

### 4. Sales Report

View cumulative sales data.

**Sample Output:**
```
#############################################################
#                                                           #
#            ROMM'S RETAIL STORE MANAGEMENT                 #
#                    SALES REPORT                           #
#                                                           #
#############################################################
================ SALES SUMMARY ===============
Total Sales to Date: PHP 3,490.00
==============================================
```

---

### 5. Customer Manager

Manage customer database and loyalty program.

#### 5.1 Add Customer

**Sample Output:**
```
ADD NEW CUSTOMER
-------------------------
Generated Customer ID: 3
Enter Customer Name: John Doe
Enter Phone Number: 09123456789

Customer John Doe added successfully with ID 3!
```

#### 5.2 View Customers

**Sample Output:**
```
CUSTOMER LIST
ID         NAME                      PHONE           POINTS    
------------------------------------------------------------
1          Romm James Cuya           09760791479     399       
2          Lebromm James Harden      09662983903     500       
3          John Doe                  09123456789     0         
```

#### 5.3 Search Customer

**Sample Output:**
```
Enter Customer ID: 1
FOUND: Romm James Cuya | Phone: 09760791479 | Points: 399
```

#### 5.4 Update Customer

**Sample Output:**
```
Enter Customer ID to Update: 3
Current Customer: John Doe (Phone: 09123456789, Points: 0)
Leave blank for Name/Phone, or enter negative number for Points, to skip update.

New Name (Current: John Doe): John D. Doe
New Phone (Current: 09123456789): 
New Loyalty Points (Current: 0): 50

Customer 3 Updated Successfully!
```

---

### 6. User Manager (Admin Only)

Manage employee and admin accounts.

#### 6.1 Add User

**Sample Output:**
```
ADD NEW USER/EMPLOYEE
-------------------------
Enter Username: employee2
Enter Password: newpass123
Enter Role (Admin/Employee): Employee

User employee2 added successfully with role Employee!
```

#### 6.2 View Users

**Sample Output:**
```
USER LIST
USERNAME        ROLE      
--------------------------
admin           Admin     
employee1       Employee  
employee2       Employee  
```

#### 6.3 Update User

**Sample Output:**
```
Enter Username to Update: employee2
Current User: employee2 (Role: Employee)
Leave blank for Password/Role to skip update.

New Password (Leave blank for no change): updatedpass456
New Role (Admin/Employee - Leave blank for no change): 

User employee2 Updated Successfully!
```

#### 6.4 Delete User

**Sample Output:**
```
Enter Username to Delete: employee2
User employee2 Deleted Successfully!
```

---

### 7. Supplier Manager (Admin Only)

Maintain vendor/supplier database.

#### 7.1 Add Supplier

**Sample Output:**
```
ADD NEW SUPPLIER
-------------------------
Generated Supplier ID: 503
Enter Supplier Name: Tech Wholesale Inc.
Enter Contact Person: Mr. Tech
Enter Phone Number: 02-8999888

Supplier Tech Wholesale Inc. added successfully with ID 503!
```

#### 7.2 View Suppliers

**Sample Output:**
```
SUPPLIER LIST
ID         NAME                      CONTACT PERSON       PHONE          
----------------------------------------------------------------------
501        Alpha Garments Co.        Mr. A                02-8123456     
502        Best Footwear Inc.        Ms. B                02-8765432     
503        Tech Wholesale Inc.       Mr. Tech             02-8999888     
```

#### 7.3 Search Supplier

**Sample Output:**
```
Enter Supplier ID: 503
FOUND: Tech Wholesale Inc. | Contact: Mr. Tech | Phone: 02-8999888
```

#### 7.4 Update Supplier

**Sample Output:**
```
Enter Supplier ID to Update: 503
Current Supplier: Tech Wholesale Inc. (Contact: Mr. Tech, Phone: 02-8999888)
Leave blank for Name, Contact, or Phone to skip update.

New Name (Current: Tech Wholesale Inc.): Tech Wholesale Corp.
New Contact Person (Current: Mr. Tech): 
New Phone (Current: 02-8999888): 02-8999999

Supplier 503 Updated Successfully!
```

#### 7.5 Delete Supplier

**Sample Output:**
```
Enter Supplier ID to Delete: 503
Supplier Tech Wholesale Corp. Deleted Successfully!
```

---

## 🔧 Troubleshooting

### Issue: Colors not displaying properly
**Solution:** Ensure your terminal supports ANSI colors. Use Windows Terminal, iTerm2 (Mac), or modern Linux terminals.

### Issue: Password not hidden when typing
**Solution:** Run using `java` command (not through IDE). Console-based password masking requires system console.

### Issue: Screen not clearing
**Solution:** The program attempts to clear screen based on OS. Some IDEs may not support this. Run in native terminal.

### Issue: "InputMismatchException" errors
**Solution:** Enter correct data types:
- IDs and Quantities: whole numbers only
- Prices: decimal numbers (e.g., 100.50)
- Names: text

### Issue: Cannot delete currently logged-in user
**Solution:** This is by design. Log in with a different admin account to delete users.

---

## 🚀 Future Enhancements

- [ ] Database integration (MySQL/PostgreSQL)
- [ ] Report generation (PDF/Excel)
- [ ] Product categories and search by category
- [ ] Sales history and transaction logs
- [ ] Low stock alerts
- [ ] Barcode scanning support
- [ ] GUI version (JavaFX/Swing)
- [ ] Multi-store support
- [ ] Advanced reporting (daily/monthly/yearly)
- [ ] Tax calculations
- [ ] Return/refund management

---

## 📄 License

This project is developed for educational purposes.

---

## 👨‍💻 Author

**Romm James Cuya**  
Retail Store Management System V3.0

---

## 🤝 Contributing

Feel free to fork this project and submit pull requests for improvements!

---

## 📞 Support

For issues or questions, please refer to the troubleshooting section or contact the developer.

---

**Thank you for using Romm's Retail Store Management System!** 🎉
