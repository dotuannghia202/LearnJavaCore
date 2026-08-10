package ReflectionAnnotation;

import java.lang.reflect.Field;

//Gỉa lập Spring Container
public class DependencyInjector {
    //Hàm tiêm dữ liệu tự động cho bất kỳ object nào truyền vào
    public static void inject(Object object) {
        //Lấy ra đối tượng  Class<?> đại diện cho object
        Class<?> clazz = object.getClass();
        //lay ra danh sách các biến (field) được khai báo trong class kể cả private
        Field[] fields = clazz.getDeclaredFields();

        for(Field field : fields){
            //kiểm tra xem có được gắn nhãn hay khoong?
            if(field.isAnnotationPresent(MyValue.class)){
                //lấy ra thông tin gán trên biến đó
                MyValue annotation = field.getAnnotation(MyValue.class);
                String valueToInject = annotation.value();

                try{
                    //điểm mấu chốt phá vỡ rào cản private của thuộc tính
                    field.setAccessible(true);
                    //Gán giá trị lấy từ Annotation vào biến của đối tượng
                    field.set(object, valueToInject);
                }catch (IllegalAccessException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
