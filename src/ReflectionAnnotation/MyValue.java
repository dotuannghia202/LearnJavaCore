package ReflectionAnnotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD) //Chỉ cho phép gắn trên thuộc tính (field)
@Retention(RetentionPolicy.RUNTIME) //Tồn tại lúc ứng dụng đang chạy để Reflection đọc
public @interface MyValue {
    String value() default ""; //Muốn khai báo một "thuộc tính" cho Annotation,
                                // bạn phải viết nó dưới dạng một Phương thức trừu tượng (Abstract Method) không có tham số.

}
