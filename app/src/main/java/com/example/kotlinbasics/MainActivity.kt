//package com.example.kotlinbasics
//import com.example.kotlinbasics.basics.practiceVariables
//import com.example.kotlinbasics.basics.showDataType
//import com.example.kotlinbasics.basics.employeeSalary
//import com.example.kotlinbasics.basics.employeeSalaryIncrement
//import com.example.kotlinbasics.basics.practiceOperators
//import com.example.kotlinbasics.basics.typeConversion
//import com.example.kotlinbasics.basics.operators
//import com.example.kotlinbasics.basics.practiceComparison
//import com.example.kotlinbasics.basics.comparison
//import com.example.kotlinbasics.basics.logicalAndOperator
//import com.example.kotlinbasics.basics.logicalOrOperator
//import com.example.kotlinbasics.basics.logicalNotOperator
//import com.example.kotlinbasics.basics.practiceLogicalOperators
//import com.example.kotlinbasics.basics.checkAge
//import com.example.kotlinbasics.basics.checkEmploySalary
//import com.example.kotlinbasics.basics.checkEmployeePerformance
//import com.example.kotlinbasics.basics.checkDepartment
//import com.example.kotlinbasics.basics.checkMarks
//import com.example.kotlinbasics.basics.practiceForLoop
//import com.example.kotlinbasics.basics.forLoopPractice
//import com.example.kotlinbasics.basics.practiceWhileLoop
//import com.example.kotlinbasics.basics.whileLooppractice
//import com.example.kotlinbasics.basics.greetEmployee
//import com.example.kotlinbasics.basics.registerStudent
//import com.example.kotlinbasics.basics.calculateSalary
//import com.example.kotlinbasics.basics.calculateFinalSalary
//import com.example.kotlinbasics.basics.isAdult
//import com.example.kotlinbasics.basics.welcomeEmployee
//import com.example.kotlinbasics.basics.calculateSum
//import com.example.kotlinbasics.basics.checkEligibility
//import com.example.kotlinbasics.basics.greetUser
//import com.example.kotlinbasics.basics.callEmployee
//import com.example.kotlinbasics.basics.employeeSalary1
//import com.example.kotlinbasics.basics.Eligibilitycheck
//import com.example.kotlinbasics.basics.calculate
//import com.example.kotlinbasics.basics.getOperation
//import com.example.kotlinbasics.basics.practiceForEach
//import com.example.kotlinbasics.basics.practiceForEachAgain
//import com.example.kotlinbasics.basics.practiceMap
//import com.example.kotlinbasics.basics.practiceStringMap
//import com.example.kotlinbasics.basics.practiceFilter
//import com.example.kotlinbasics.basics.newPracticeFilter
//import com.example.kotlinbasics.basics.practiceSortedBy
//import com.example.kotlinbasics.basics.practiceSorted
//import com.example.kotlinbasics.basics.practiceSortedDescending
//import com.example.kotlinbasics.basics.printWelcome
//import com.example.kotlinbasics.basics.isEven
//import com.example.kotlinbasics.basics.listCollection
//import com.example.kotlinbasics.basics.practiceMutableList
//import com.example.kotlinbasics.basics.practiceSet
//import com.example.kotlinbasics.basics.practiceMutableSet
//import com.example.kotlinbasics.basics.practiceMapCollection
//import com.example.kotlinbasics.basics.practiceMutableMap
//import com.example.kotlinbasics.basics.practiceMapOperations
//import com.example.kotlinbasics.basics.anyCollection
//import com.example.kotlinbasics.basics.practiceApply
//import com.example.kotlinbasics.basics.practiceApplyAgain
//import com.example.kotlinbasics.basics.practiceProfileRun
//import com.example.kotlinbasics.basics.againPracticeRun
//import com.example.kotlinbasics.basics.practiceAlso
//import com.example.kotlinbasics.basics.practiceConstructors
//
//
//
//import android.os.Bundle
//import androidx.activity.enableEdgeToEdge
//import androidx.appcompat.app.AppCompatActivity
//
//class MainActivity : AppCompatActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        practiceVariables()
//        showDataType()
//        employeeSalary()
//        employeeSalaryIncrement()
//        typeConversion()
//        practiceOperators()
//        operators()
//        practiceComparison()
//        comparison()
//        logicalAndOperator()
//        logicalOrOperator()
//        logicalNotOperator()
//        practiceLogicalOperators()
//        checkAge()
//        checkEmploySalary()
//        checkEmployeePerformance()
//        checkDepartment()
//        checkMarks()
//        practiceForLoop()
//        forLoopPractice()
//        practiceWhileLoop()
//        whileLooppractice()
//        greetEmployee("Salman")
//        greetEmployee("Salman", 29, true)
//        registerStudent("Adnan", 27, 85.5, true)
//        val salary =calculateSalary(50000,2000)
//        println(salary)
//        val finalSalary = calculateFinalSalary(40000, 2500, 1000)
//        println(finalSalary)
//        val result = isAdult(5)
//        println(result)
//        welcomeEmployee()
//        val add = calculateSum(6,10)
//        println(add)
//        checkEligibility(5)
//        greetUser()
//        callEmployee("Sulman")
//        val salaryFinal = employeeSalary1(50000, 10000, 5000)
//        println(salaryFinal)
//        val employee1 = Eligibilitycheck(25)
//        val employee2 = Eligibilitycheck(16)
//        println("Employee 1 Eligible: $employee1")
//        println("Employee 2 Eligible: $employee2")
//        val operation_result = calculate(20, 8) { x, y ->
//            x-y
//        }
//        println("Result of Subtraction is : $operation_result")
//
//
//        val divresult = calculate(20, 8) { x, y ->
//            x/y
//        }
//        println("Result of Division is : $divresult")
//
//        val get_operation = getOperation()
//        val main_result = get_operation(10,5)
//        println(main_result)
//        practiceForEach()
//        practiceForEachAgain()
//        practiceMap()
//        practiceStringMap()
//        practiceFilter()
//        newPracticeFilter()
//        practiceSortedBy()
//        practiceSorted()
//        practiceSortedDescending()
//        println("Salman".printWelcome())
//        println(10.isEven())
//        println(7.isEven())
//        listCollection()
//        practiceMutableList()
//        practiceSet()
//        practiceMutableSet()
//        practiceMapCollection()
//        practiceMutableMap()
//        practiceMapOperations()
//        anyCollection()
//        practiceApply()
//        practiceApplyAgain()
//        practiceProfileRun()
//        againPracticeRun()
//        practiceAlso()
//        practiceConstructors()
//
//
//    }
//}