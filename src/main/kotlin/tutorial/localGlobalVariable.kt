package tutorial

var totalMark: Int = 0

fun totalMarks(mark1: Int, mark2: Int, mark3: Int, mark4: Int, mark5: Int){
    totalMark = mark1+mark2+mark3+mark4+mark5
    println("Total Marks is $totalMark")
}

fun calculatePercentage(){
    val percentage = (totalMark.toDouble()/500)*100
    println("Percentage is $percentage")
}

fun main(){
    val science = 88
    val math = 79
    val hindi = 55
    val english = 70
    val sst = 76
    totalMarks(science,math, hindi,english,sst)
    calculatePercentage()
}