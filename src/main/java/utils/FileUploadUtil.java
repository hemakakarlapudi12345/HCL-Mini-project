package utils;

public class FileUploadUtil {

    public static void uploadFileUsingPath(String autoitPath, String imagePath) {
        try {
            Runtime.getRuntime().exec(autoitPath + " " + imagePath);
        } catch (Exception e) {
            System.out.println("AutoIt Execution Failed!");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        uploadFileUsingPath(
            "C:\\Users\\nuvvu\\Downloads\\AutoitCode1.exe",
            "C:\\Users\\nuvvu\\Downloads\\testfile.png"
        );
    }
}