package ReflectionAnnotation;

public class User {

    //Dán nhãn Annotation với giá trị "Hello World từ Reflection!"
    @MyValue(value = "Hello  World từ Reflection!")
    private String greeting;

    public String getGreeting(){
        return greeting;
    }
}
