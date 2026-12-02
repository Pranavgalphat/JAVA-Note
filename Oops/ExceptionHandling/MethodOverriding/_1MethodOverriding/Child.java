package Oops.ExceptionHandling.MethodOverriding._1MethodOverriding;

import java.io.FileNotFoundException;

public class Child extends Parent{
    @Override
    public void readFile() throws FileNotFoundException {
        throw new FileNotFoundException("Reading file from Child");
    }
}
