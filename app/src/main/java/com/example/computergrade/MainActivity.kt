package com.example.computergrade

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var txtStudentNo: EditText
    lateinit var txtName: EditText
    lateinit var txtAge: EditText
    lateinit var txtMarks: EditText
    lateinit var txtSubject: EditText
    lateinit var btnEvaluate: Button
    lateinit var btnClear: Button
    lateinit var txtResult: TextView


    var grade = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtStudentNo = findViewById(R.id.txtStudentNo)
        txtName = findViewById(R.id.txtName)
        txtAge = findViewById(R.id.txtAge)
        txtMarks = findViewById(R.id.txtMarks)
        txtSubject = findViewById(R.id.txtSubject)
        btnEvaluate = findViewById(R.id.btnEvaluate)
        txtResult = findViewById(R.id.txtResult)
        btnClear = findViewById(R.id.btnClear)


        btnEvaluate.setOnClickListener {
            val studentNo = txtStudentNo.text.toString()
            val name = txtName.text.toString()
            val age = txtAge.text.toString()
            val marks = txtMarks.text.toString()
            val subject = txtSubject.text.toString()


            if (studentNo.isEmpty() || name.isEmpty() || age.isEmpty() || marks.isEmpty() || subject.isEmpty()) {
                txtResult.text = "All fields are required"
            } else {
                val age = age.toInt()

                if (age == null || age < 0) {
                    txtResult.text = "Invalid age"
                } else {
                    val marks = marks.toDouble()
                    if (marks == null || marks < 0.0 || marks > 100.0) {
                        txtResult.text = "ENTER A MARK BETWEEN 0 AND 100"
                    } else {
                        if (marks >= 100) {
                            grade = "none"
                        } else if (marks >= 90.0) {
                            grade = "A"



                            } else
                                if (marks >= 80.0) {
                                    grade = "B"
                                } else
                                    if (marks >= 70.0) {
                                        grade = "C"
                                    } else
                                        if (marks >= 60.0) {
                                            grade = "D"
                                        } else {
                                            if (marks >= 50.0) {
                                                grade = "E"
                                            } else {
                                                grade = "F"
                                            }


                                        }

                                txtResult.text = """
                                        Student No: $studentNo;
                                        Name: $name;
                                        Age: $age;
                                        Marks: $marks;
                                        Subject: $subject;
                                        Grade: $grade;
                                        """.trimIndent()


                            }

                        }
                    }

                }
        btnClear.setOnClickListener {
            txtStudentNo.text.clear()
            txtName.text.clear()
            txtAge.text.clear()
            txtMarks.text.clear()
            txtSubject.text.clear()
            txtResult.text = ""
        }



    }


}








