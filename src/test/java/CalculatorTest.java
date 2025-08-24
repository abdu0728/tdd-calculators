import app.tdd.Calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class CalculatorTest {
Calculator c;

@BeforeEach()
void setup(){
c = new Calculator();
}
@AfterEach()
void tearDown(){
c = null;
}
@Test
public void addition(){
    int a = 5;
    int b = 3;
    int actually= c.addition(a,b);
    int expected =a+b;
assertEquals(actually,expected);

}
@Test
    public void subtraction(){
    int a = 8;
    int b = 4;
    int actually = c.subtraction(a,b);
    int expected = a-b;
    assertEquals(actually,expected);
}
@Test
    public void multiply(){
    int a = 4;
    int b = 3;
    int actually= c.multiply(a,b);
    int expected = a*b;
    assertEquals(actually,expected);

}
@Test
    public void divide(){
    int a = 6;
    int b = 3;
    int actually = c.divide(a,b);
    int expected = a/b;
    assertEquals(actually,expected);
}
@Test
        public void add (){
        String num = "1,2,3";
        String actually = c.add(num);
        String expected ="1+2+3";
        assertEquals(expected,actually);
}
@Test
    public void arrayofnum(){
    int [] nums = {1,2,3};
    int actual = c.addarray(nums);
    int expected = 6;
    assertEquals(expected,actual);

}
}
