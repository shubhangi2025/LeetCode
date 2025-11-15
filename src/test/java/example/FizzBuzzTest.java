package example;

import org.example.FizzBuzz;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class FizzBuzzTest {
@Test
    public void fizzBuzzTest(){
        Assert.assertArrayEquals(new String[]{"1","2","Fizz","4","Buzz"}, FizzBuzz.checkFizzBuzz(5));
    }
}
