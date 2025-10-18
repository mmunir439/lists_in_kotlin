//list is data structure. it is like a array but it's size is not fixed
//it can take duplicate value
//element can be accessed by its indices in here.
//Lists created with listOf() cannot be changed (immutable).
fun immutableList(){
    val list=listOf("Muhammad Munir",2,4,"lahore");
    println(list)
}
//Lists can be changed using mutableListOf()
fun mutableList(){
val mutableListOf=mutableListOf("x",2,3);
    println(mutableListOf);
    mutableListOf.add(4);// adding one more element to mutableListOf()
    println("4 has been added to list")
    println(mutableListOf);
    mutableListOf.remove("x");
    println("x has beed removed")
    println(mutableListOf);
}
fun main(){
    println("enter 1 for mutable ")
    println("enter 2 for imutable ")
    val x=readLine()!!.toInt();
    when(x) {
        1 -> mutableList()
        2 -> immutableList();
        else->println("please enter 1 or 2")
    }
}