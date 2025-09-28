package anhtester.com.helpers;

import java.io.File;

public class SystemsHelper {

    //Hàm lấy đường dẫn tuyệt đối của project
    public static String getCurrentDir() {
        //lấy đường dẫn project + "/"
        String current = System.getProperty("user.dir") + File.separator;
        //seperator là dáu phân cách có thể /,\ phù hợp với hệ điều hành
        return current;
    }
}
