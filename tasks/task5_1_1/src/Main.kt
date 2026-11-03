// Task 5.1.1: main program
fun main(args: Array<String>)
{
    if(anagrams(args[0], args[1]))
    {
        println("The 2 words are an anagram of eachother")
    }
    else
    {
        println("The 2 words are not anagrams of each other")
    }
}