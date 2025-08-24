package app.tdd;

public class Calculator {
public int addition(int a, int b){
int result = a + b;
return result;
}
public int subtraction(int a, int b){
    int result = a-b;
    return result;
}
public int multiply(int a,int b){

    int result = a*b;
    return result;
}

public int divide(int a,int b){
    int result = a/b;
    return result;

}
public String add(String input){

    String result =input.replace ("," , "+");
    return result;
}
public int addarray(int [] numbers){
    int sum = 0;
    for (int n : numbers){
        sum+=n;
    }
        return sum;
    }


}
