package wywei.business.util;

import org.opencv.core.Core;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * @author WangYunwei [2024-07-14]
 */
public class TestUtil {

    static {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }

    public static void main(String[] args) {

        TestEnum execute = TestEnum.TEST_1;

        switch (execute) {
            case TEST_1 -> {
                StringBuilder result = new StringBuilder();
                try {
                    // 执行命令
                    Process process = Runtime.getRuntime().exec("cmd /c hostname");
                    // 读取输出
                    BufferedReader
                        reader = new BufferedReader(
                        new InputStreamReader(process.getInputStream(), "UTF-8"));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        result.append(line);
                    }
                    int i = process.waitFor();
                    System.out.println("执行状态码:" + i);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                System.out.println("Windows10".contentEquals(result));
            }
            case TEST_2 -> {

            }
            default -> System.out.println("xxx");
        }

//        System.out.println("Welcome to OpenCV " + Core.VERSION);
//        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
//        Mat m  = Mat.eye(3, 3, CvType.CV_8UC1);
//        System.out.println("m = " + m.dump());

        // 加载图片
//        String file = "D:\\Pictures\\Scr.jpg";
//        Mat image = Imgcodecs.imread(file);
//
//        if (image.empty()) {
//            System.out.println("无法加载图片: " + file);
//            return;
//        }
//
//        // 转换为灰度图像
//        Mat grayImage = new Mat(image.size(), CvType.CV_8UC1);
//        Imgproc.cvtColor(image, grayImage, Imgproc.COLOR_BGR2GRAY);
//
//        // 保存处理后的图片
//        Imgcodecs.imwrite("output.jpg", grayImage);
//
//        System.out.println("图片已成功转换为灰度并保存");
    }

    enum TestEnum {
        TEST_1,
        TEST_2;
    }
}
