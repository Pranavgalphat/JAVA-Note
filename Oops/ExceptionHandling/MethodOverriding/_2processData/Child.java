package Oops.ExceptionHandling.MethodOverriding._2processData;

import java.io.IOException;

public class Child extends Parent{
    @Override
    public void processData()throws IOException {
        throw new IOException("Data processing failed");
    }
}
