//package com.example.kotlinbasics.basics
//
////Variable Practice
//fun practiceVariables (){
//    //We can not re-assigned reference again
//    val name = "Salman"
//    val Name = "Ahmed"
//    val age = 25
//    val email = "salmanqureshi@gmail.com"
//    var isLoggedIn = false
//    isLoggedIn = true
//
//    println("Name is : $name")
//    println("Name is : $Name")
//    println("Age is : ${age}")
//    println("Email is : ${email}")
//    println("LoggedIn : $isLoggedIn")
//
//}
//
////Show Data Type
//fun showDataType (){
//    //practice 2
//    val studentName: String = "Ahmed"
//    val studentAge: Int = 21
//    val studentHeight: Double = 5.8
//    val studentMarks: Float = 85.5f
//    var isPassed: Boolean = true
//    val grade: Char = 'A'
//
//    println("DataType of studentName is :${studentName} ${studentName::class.simpleName}")
//    println("DataType of studentAge is : ${studentAge::class.simpleName}")
//    println("DataType of studentHeight is : ${studentHeight::class.simpleName}")
//    println("DataType of studentMarks is : ${studentMarks::class.simpleName}")
//    println("DataType of isPassed is : ${isPassed::class.simpleName}")
//    println("DataType of grade is : ${grade::class.simpleName}")
//}
//
////Employee Salary calculation
//fun employeeSalary (){
//    val employeeName = "Ahsan"
//    val employeeBasicSalary = 30000
//    val employeeBonus = 5000
//    val employeeDeduction = 2000
//    val totalSalary = employeeBasicSalary + employeeBonus
//    val finalSalary = totalSalary - employeeDeduction
//
//    println("Employee Name is : ${employeeName}")
//    println("Employee Basic Salary is : ${employeeBasicSalary}")
//    println("Employee Bonus is : ${employeeBonus}")
//    println("Employee Deduction Amount is : ${employeeDeduction}")
//    println("Employee Total Salary is : ${totalSalary}")
//    println("After Deduction Employee Final Salary is : ${finalSalary}")
//
//}
//
////Increment in Salary
//fun employeeSalaryIncrement () {
//    val employeeName = "Adnan"
//    val employeeSalary = 40000
//    val IncrementPercentage = 10
//    val incrementAmount = employeeSalary * 10 / 100
//    val newSalary = employeeSalary + incrementAmount
//
//
//    println("Employee Name is : ${employeeName}")
//    println("Employee Basic Salary is : ${employeeSalary}")
//    println("Increment Percentage is : ${IncrementPercentage}%")
//    println("Increment Amount is : ${incrementAmount}")
//    println("Employee New Salary is : ${newSalary}")
//}
//
////Type Conversion
//fun typeConversion (){
//    val employeeAgeText = "28"
//    val employeeSalary = 45000
//
//    // Convert employeeAgeText into Int
//    var employeeAge = employeeAgeText.toInt()
//
//    // Convert employeeSalary into String
//    val salaryToString = employeeSalary.toString()
//
//    // Add 5 to employeeAge
//    employeeAge += 5
//
//    println("Employee Age is : ${employeeAge }")
//    println("Employee Salary as String is : ${salaryToString} ")
//
//}
//
////Operators
//
//fun practiceOperators() {
//
//    val firstNumber = 20
//    val secondNumber = 6
//
//    println(firstNumber + secondNumber)
//    println(firstNumber - secondNumber)
//    println(firstNumber * secondNumber)
//    println(firstNumber / secondNumber)
//    println(firstNumber % secondNumber)
//}
//
//// operator 2nd example
//fun operators(){
//    val salary = 45000
//    val bonus = 5000
//    val deduction = 2000
//    val totalSalary = salary + bonus
//    val finalSalary = totalSalary - deduction
//
//    val remainder = salary % bonus
//    println(totalSalary)
//    println(finalSalary)
//    println(remainder)
//
//
//}
//
////Comparison Operator
//fun practiceComparison() {
//
//    val employeeAge = 25
//    val minimumAge = 18
//
//    println(employeeAge == minimumAge)
//    println(employeeAge != minimumAge)
//    println(employeeAge > minimumAge)
//    println(employeeAge < minimumAge)
//    println(employeeAge >= minimumAge)
//    println(employeeAge <= minimumAge)
//}
//
////comparison operator 2nd example
//fun comparison (){
//    val employeeSalary = 50000
//    val minimumSalary = 30000
//    val maximumSalary = 60000
//
//    println(employeeSalary == minimumSalary)
//    println(employeeSalary != minimumSalary)
//    println(employeeSalary > minimumSalary)
//    println(employeeSalary < minimumSalary)
//    println(employeeSalary >= maximumSalary)
//
//}
//
////Logical && operator
//fun logicalAndOperator (){
//    val age = 25
//    val hasLicense = true
//
//    println(age >= 18 && hasLicense)
//}
//
////Logical || operator
//fun logicalOrOperator (){
//    val isAdmin = false
//    val isManager = true
//
//    println(isAdmin || isManager)
//}
//
////Logical ! operator
//fun logicalNotOperator (){
//    val isLoggedIn = false
//
//    println("------! operator Result----------")
//    println(!isLoggedIn)
//}
////All Logical Operators Example
//fun practiceLogicalOperators() {
//
//    val employeeAge = 25
//    val hasExperience = true
//    val isGraduate = false
//
//    println("----------All Logical Operators Example------")
//    // Age 18 ya us se zyada AND experience true hai?
//    println(employeeAge >= 18 && hasExperience)
//
//    // Graduate hai OR experience hai?
//    println(isGraduate || hasExperience)
//
//    // Graduate nahi hai?
//    println(!isGraduate)
//
//}
//
////If-else practice
//fun checkAge() {
//
//    val age = 16
//    println("-----If-else practice result-----")
//    if (age >= 18)
//        println("You are eligible")
//     else {
//        println("You are not eligible")
//    }
//}
//
////if else if practice
//fun checkEmploySalary(){
//    val salary = 5000
//    println("-----If-else if practice result-----")
//    if (salary >= 60000) {
//        println("High Salary")
//    }else if (salary >= 40000) {
//        println("Average Salary")
//    }else {
//        println("Low Salary")
//    }
//}
//
////if statement practice
//
//fun checkEmployeePerformance() {
//
//    val employeeMarks = 75
//    println("-----If-else if 2nd practice Result-----")
//    if (employeeMarks >= 90){
//        println("Excellent")
//    }else if (employeeMarks >= 70){
//        println("Good")
//    }else if (employeeMarks >= 50){
//        println("Average")
//    }else{
//        println("Needs Improvement")
//    }
//}
//
////When Else practice
//
//fun checkDepartment() {
//
//    val department = 2
//    println("-----When Else practice Result-----")
//    when (department) {
//        1 -> println("HR Department")
//        2 -> println("IT Department")
//        3 -> println("Finance Department")
//        4 -> println("Marketing Department")
//        else -> println("Invalid Department")
//    }
//}
//
////When Else 2nd practice
//fun checkMarks() {
//    val marks = 90
//    println("-----When Else 2nd practice Result-----")
//    when (marks) {
//        in 90..100 -> println("Excellent")
//        in 70..89 -> println("Good")
//        in 50..69 -> println("Average")
//        else -> println("Needs Improvement")
//    }
//}
//
////for Loop Practice
//fun practiceForLoop() {
//    println("-----For Loop practice Result-----")
//    for (number in 1..5) {
//        println(number)
//    }
//    //DownTo for reverse counting
//    for (number in 10 downTo 1 step 2) {
//        println(number)
//    }
//    //use step 2 agar 2 2 ka gap rakhna ho
//    for (number in 1..10 step 2) {
//        println(number)
//    }
//}
//
////for loop 2nd practice
//fun forLoopPractice() {
//    println("-----For Loop 2nd practice Result-----")
//    for (number in 1..10) {
//        println(number)
//    }
//    //DownTo for reverse counting
//    for (number in 10 downTo 1) {
//        println(number)
//    }
//    //use step 2 agar 2 2 ka gap rakhna ho
//    for (number in 2..20 step 2) {
//        println(number)
//    }
//}
//
//
////While Loops
//fun practiceWhileLoop() {
//    println("-----While Loop practice Result-----")
//    var number = 1
//
//    while (number <= 5) {
//        println(number)
//        number++
//    }
//}
//
////While loop 2nd practice
//fun whileLooppractice() {
//    println("-----While Loop 2nd practice Result-----")
//    var employeeCount = 1
//
//    while (employeeCount <= 10){
//        println(employeeCount)
//        employeeCount ++
//    }
//}
//
//
////Functions With parameters Practice
//fun greetEmployee(employeeName: String) {
//    println("-----Function with parameter practice Result-----")
//    println("Welcome $employeeName")
//}
//
////more the 2 parameter
//fun greetEmployee(employeeName: String, employeeAge: Int, hasExperience: Boolean) {
//    println("-----Function with parameter practice Result-----")
//    println("Welcome $employeeName")
//    println("Age: $employeeAge")
//    println("Experience: $hasExperience")
//}
//
////more the 3 parameter
//fun registerStudent(studentName: String, studentAge: Int, studentMarks: Double, isPassed: Boolean) {
//    println("-----Function with parameter practice Result-----")
//    println("Name: $studentName")
//    println("Age: $studentAge")
//    println("Marks: $studentMarks")
//    println("Passed: $isPassed")
//}
//
//
////Function with Return Type
//fun calculateSalary(basicSalary: Int, bonus: Int): Int {
//
//    println("-----Function with return type practice Result-----")
//
//    val totalSalary = basicSalary + bonus
//    return totalSalary
//}
//
////Function with return type 2nd example
//fun calculateFinalSalary(basicSalary: Int, bonus: Int, deduction: Int): Int {
//
//    println("-----Function with return type 2nd practice Result-----")
//    val totalSalary = basicSalary + bonus
//    val finalSalary = totalSalary - deduction
//
//    return finalSalary
//}
//
////function with boolean return type
//fun isAdult(age: Int): Boolean {
//    return age >= 18
//}
//
//
//// Function with default argument
//fun welcomeEmployee(employeeName: String = "Zain") {
//    println("Welcome $employeeName")
//}
//
////Single Expression Functions
//fun calculateSum(a: Int, b: Int): Int = a + b
//
////Single Expression Function 2nd example
//fun checkEligibility(age: Int): Boolean = age >=18
//
////Lambda Function
//
//val greetUser = {
//    println("Hello Sulman")
//}
//
////Lambda function with parameter
//
//val callEmployee = { employeeName: String ->
//    println("-----Lambda Function with poarameter-----")
//    println("Lister $employeeName")
//}
//
////Lambda functions examples
//val employeeSalary1 = {basicSalary : Int, bonus : Int, deduction : Int ->
//    basicSalary + bonus - deduction
//}
//
//val Eligibilitycheck = { age: Int ->
//    println("-----Lambda function with boolean return type-----")
//    age >= 18
//}
//
////High order function
//fun calculate( a: Int, b: Int,
//               operation: (Int, Int) -> Int
//            ) : Int {
//    return operation(a,b)
//}
//
//
//fun getOperation(): (Int, Int) -> Int {
//    return { a, b ->
//        a + b
//    }
//}
//
////forEach
//fun practiceForEach() {
//    val employeeNames = listOf("Ali", "Ahmed", "Salman")
//
//    employeeNames.forEach { name ->
//        println("Welcome $name")
//    }
//}
//
////forEach 2nd practical example
//fun practiceForEachAgain() {
//    val numbers = listOf(5, 10, 15, 20)
//
//numbers.forEach {
//    println(it * 2)
//}
//}
//
////Map() high order function
//fun practiceMap() {
//    val numbers = listOf(2, 4, 6)
//
//    val updatedNumbers = numbers.map { number ->
//        number + 10
//    }
//
//    println(updatedNumbers)
//}
////Add character and generate a new list
//fun practiceStringMap() {
//    val numbers = listOf("saa", "aaa", "ddd")
//
//    val updatedNumbers = numbers.map { number ->
//        number + 's'
//    }
//
//    println(updatedNumbers)
//}
//
//// Filter () practice examples
//fun practiceFilter() {
//
//    val ages = listOf(15, 18, 22, 16, 25)
//
//    val adults = ages.filter { age ->
//        age >= 18
//    }
//
//    println(adults)
//}
//
////Filter() 2nd practice example
//fun newPracticeFilter() {
//
//    val numbers = listOf(5, 10, 15, 20, 25, 30)
//
//    val evenNumbers = numbers.filter { number ->
//        number %2 ==0
//    }
//
//    println(evenNumbers)
//}
//
////sortedBy() practice examples
//
//fun practiceSortedBy() {
//
//    val names = listOf("Umer", "Ahmed", "Azam")
//
//    val sortedNames = names.sortedBy { name ->
//        name.length
//    }
//
//    println(sortedNames)
//}
//
//
////sorted practice examples
//
//fun practiceSorted() {
//
//    val names = listOf("Salman", "Akram", "Danish")
//
//    val sortedNames = names.sorted()
//
//
//    println(sortedNames)
//}
//
////sortedDescending() practice examples
//
//fun practiceSortedDescending() {
//
//    val names = listOf("Salman", "Akram", "Danish")
//
//    val sortedNames = names.sortedDescending()
//
//
//    println(sortedNames)
//}
//
//
//
//// Extension Function Example
//fun String.printWelcome() {
//    println("Welcome $this")
//}
//
////extension function 2nd example
//fun Int.isEven(): Boolean {
//    return this % 2 ==0
//}
//
//
////-------------------------Kotlin Collections----------------------
//
////Ordered items; duplicates allowed. it means list is mutable
//fun listCollection () {
//    val employeeNames = listOf("Ali", "Ahmed", "Salman")
//
//    println(employeeNames[0])
//    println(employeeNames[1])
//    println(employeeNames[2])
//
//    val listProperties = listOf("Ali", "Ahmed", "Salman")
//// List important properties
//    println(listProperties.size)
//    println(listProperties.first())
//    println(listProperties.last())
//}
//
////mutableListOf collection
//fun practiceMutableList() {
//
//    val employeeNames = mutableListOf("Ali", "Ahmed", "Salman")
//
//    employeeNames.add("Danish")
//    employeeNames.remove("Ahmed")
//    println(employeeNames)
//}
//
////SetOf collection....its not allow duplicate value
//fun practiceSet() {
//
//    val employeeNames = setOf("Ali", "Ahmed", "Salman", "Ali", "Ahmed")
//
//    println(employeeNames)
//}
//
//// If we want to add or remove anything in  alist we'll use mutableSetOf
//fun practiceMutableSet() {
//
//    val employeeNames = mutableSetOf("Ali", "Ahmed", "Salman")
//
//    employeeNames.add("Danish")
//    employeeNames.add("Ali")
//
//    employeeNames.remove("Ahmed")
//
//    println(employeeNames)
//}
////MapOf collection....use to store data in key-value pair
//fun practiceMapCollection() {
//
//    val employee = mapOf(
//        "name" to "Salman",
//        "salary" to 50000,
//        "department" to "Android"
//    )
//
//    println(employee)
//}
//
////mutableMapOf   collection to add, update and remove
//fun practiceMutableMap() {
//
//    val employee = mutableMapOf(
//        "name" to "Ali",
//        "age" to "25"
//    )
//
//    // Add
//    employee["salary"] = "40000"
//
//    // Update
//    employee["name"] = "Salman"
//
//    // Remove
//    employee.remove("age")
//
//    println(employee)
//}
////-------------------------------- Map Operations --------------------
////keys and values map operation
//fun practiceMapOperations() {
//
//    val employee = mapOf(
//        "name" to "Salman",
//        "age" to 25,
//        "salary" to 50000
//    )
//
//    println(employee.keys)
//    //Values
//    println(employee.values)
//
//    //containsKey use to check if any specific key exixt or not
//    println(employee.containsKey("name"))
//    println(employee.containsKey("email"))
//
//
//    //forEach
//    employee.forEach { keys, values ->
//        println("$keys : $values")
//    }
//
//
//    //to get value of any specific key we'll use get(key name)
//
//    println(employee.get("name"))
//    println(employee.get("email"))
//
//    //if key not available then it returns Null so if you want to show default value instead of null we'll use getOrElse()
//    //default value lambda ke andar dete hain
//    println(employee.getOrElse("name") {"Not found"})
//    println(employee.getOrElse("email") {"Not found"})
//
//    //getorDefault() default value directly dete hain
//    println(employee.getOrDefault("email", "Guest"))
//
//
//    //mapNotNull()   transform each item and remove the null value
//    val numbers = listOf("10", "20", "abc", "30")
//
//    val convertedNumbers = numbers.mapNotNull {
//        it.toIntOrNull()
//
//
//    }
//
//    println(convertedNumbers)
//
//    //if we don't want to use filterInstance then we can do this with the help of as?
//
//    val searchString = listOf("10", 20, "abc", 30)
//    val stringList = searchString.mapNotNull {
//        it as? String
//    }
//    println(stringList)
//
//    //just want to display string
//    val number = listOf(10, "20", "abc", 30)
//
//    val stringValues= number.filterIsInstance<String>()
//
//    println(stringValues)
//}
//
////any () collection function check at least one condition fulfilled
//
//fun anyCollection () {
//    val numbers = listOf(19, 15, 21, 25, 31)
//
//    val hasEvenNumber = numbers.any {
//        it % 2 == 0
//    }
//
//    println(hasEvenNumber)
//
//    //all() check all list items fulfilled the conditon
//    val ages = listOf(20, 25, 30)
//
//    val result = ages.all {
//        it >= 18
//    }
//
//    println(result)
//
//    //none() check no item fulfilled the condition
//    val age = listOf(12, 15, 16)
//
//    val result1 = age.none {
//        it >= 18
//    }
//
//    println(result1)
//
//    //find() returns 1st matching number in the list
//    val findNumbers = listOf(5, 10, 15, 20, 25)
//
//    val results2 = findNumbers.find {
//        it > 12
//    }
//
//    println(results2)
//
//    //Non-nullable variable:- in this variable we can not assign a value to null
//    //if we assign String = null it gives an error
//    val employeeName: String = "Salman"
//
//    println(employeeName)
//
//    //Nullable variable : if we need to allow null value then must be add ? allong with the data type
//    val emptyName: String? = null
//
//    println(emptyName)
//
//    //Safe Call Operator (?.)
//    val nameEmployee: String? = null
//
//    println(nameEmployee?.length)
//
//    //Elvis Operator
//    //we use elvis operator ?: when value is null then we place default value
//
//    val userName: String? = null
//
//    val displayName = userName ?: "Guest User"
//
//    println(displayName)
//
//
//    //Let
//    //we use let to perform action on variable when its not null
//
//    val userNameNew: String? = "Salman"
//
//    userNameNew?.let { name ->
//        println("Welcome $name")
//        println("Name Length: ${name.length}")
//    }
//
//
//
//}
//data class Employee(
//    var name: String = "",
//    var age: Int = 0
//)
//
////.apply ---------we use to confuigure multiple properties of any object
//
//fun practiceApply() {
//
//    val employee = Employee().apply {
//        name = "Ali"
//        age = 25
//    }
//
//    println("Name: ${employee.name}")
//    println("Age: ${employee.age}")
//}
//
//
//
//
////.apply 2nd practice example
//
//data class Students(
//    var name: String = "",
//    var age: Int = 0,
//    var phoneNumber: Int = 0
//)
//
//fun practiceApplyAgain() {
//
//    val student = Students().apply {
//        name = "Salman"
//        age = 25
//        phoneNumber = 123456789
//    }
//
//    println("Employee Name: ${student.name}")
//    println("Employee Age: ${student.age}")
//    println("Employee Salary: ${student.phoneNumber}")
//}
//
////.run -----we use this when we want to find result from the object means last expression
//data class Teacher(
//    var name: String = "",
//    var age: Int = 0,
//    var teacherSalary: Int = 0
//)
//
//fun practiceProfileRun() {
//
//    val teacher = Teacher().apply {
//        name = "Salman"
//        age = 25
//        teacherSalary = 80000
//    }
//
//    val profileDetails = teacher.run {
//        "Teacher Name: $name\nAge: $age\nteacher Salary: $teacherSalary"
//    }
//
//    println(profileDetails)
//}
//
////.run 2nd example
//
//data class EmployeeNew(
//    var name: String = "",
//    var age: Int = 0,
//    var salary: Int = 0
//)
//
//fun againPracticeRun() {
//
//    val newEmployee = EmployeeNew().apply {
//        name = "Ali"
//        age = 25
//        salary = 50000
//    }
//
//    val newemployeeDetails = newEmployee.run {
//        "Employee $name is $age years old and earns $salary"
//        // Yahan employee ki details ka message return karna hai
//    }
//
//    println(newemployeeDetails)
//}
//
////.it we use .it to get original object
//data class EmployeeIt(
//    var name: String = "",
//    var age: Int = 0,
//    var salary: Int = 0
//)
//fun practiceAlso() {
//
//    val employee = EmployeeIt().apply {
//        name = "Salman"
//        age = 25
//        salary = 60000
//    }
//
//    employee.also {
//        println("Employee Name: ${it.name}")
//        println("Employee Salary: ${it.salary}")
//    }
//}
//
////---------------OOP Concepts---------------
//data class User(
//    val username: String,
//    val email: String,
//    val age: Int
//)
//
//fun practiceConstructor() {
//
//    val user = User(
//        username = "Salman",
//        email = "salman@gmail.com",
//        age = 25
//    )
//
//    println(user.username)
//    println(user.email)
//    println(user.age)
//}
//
//class Studentss(
//    val name: String,
//    val age: Int,
//    val marks: Int
//)
//
//
//fun practiceConstructors () {
//    val userStudent = StudentPractice(
//        name = "Ahsan",
//        age = 28,
//        marks = 85
//    )
//
//    println(userStudent.name)
//    println(userStudent.age)
//    println(userStudent.marks)
//}
//
//// Polymorphism & Inheritance
//open class Animal {
//
//    open fun sound() {
//        println("Animal makes a sound")
//    }
//}
//
//// Dog class Animal ko inherit kar rahi hai.
//class Dog : Animal() {
//
//    // Parent ke sound function ko override kar rahe hain.
//    override fun sound() {
//        println("Dog barks")
//    }
//}
//
//// Cat class Animal ko inherit kar rahi hai.
//class Cat : Animal() {
//
//    // Parent ke sound function ko override kar rahe hain.
//    override fun sound() {
//        println("Cat meows")
//    }
//}
//// Encapsulation
//class BankAccount {
//
//    // Balance ko private rakha hai taake direct access na ho.
//    private var balance = 10000
//
//    // Balance check karne ke liye public function.
//    fun getBalance(): Int {
//        return balance
//    }
//
//    // Deposit ke zariye balance update kar rahe hain.
//    fun deposit(amount: Int) {
//        if (amount > 0) {
//            balance += amount
//        }
//    }
//}
////Interface an Abstract Class
//
//interface StudentActions {
//
//    // Implement karne wali class ko ye function dena hoga.
//    fun showData()
//}
//
//// Student class interface implement kar rahi hai.
//class StudentPractice : StudentActions {
//
//    override fun showData() {
//        println("Student data displayed")
//    }
//}
//
//
//
