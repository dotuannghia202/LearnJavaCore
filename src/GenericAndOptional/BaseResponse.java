package GenericAndOptional;

//Tạo generic class
public class BaseResponse<T> {
    private int code;
    private String message;
    private T data;

    public BaseResponse(int code, String message, T data){
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> BaseResponse<T> success(T data){
        return new BaseResponse<>(200, "Fetch data sucessfully!", data);
    }

    public static <T> BaseResponse<T> error(int code, String message){
        return new BaseResponse<>(code, message, null);
    }

    //Getter & toString
    public int getCode() {
        return this.code;
    }

    public String getMessage(){
        return this.message;
    }

    public T getData(){
        return this.data;
    }

    public String toString(){
        return "BaseResponse{" + "code=" + code + ", message='" + message + '\'' + ", data=" + data + '}';
    }
}
