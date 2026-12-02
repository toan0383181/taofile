import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.FileNotFoundException;

public class ReadFileExample {
    public void readFileText(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("loi" + filePath);
        }
        int sum = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                sum += Integer.parseInt(line);
            }
            System.out.println("tong = " + sum);

        } catch (FileNotFoundException e) {
            System.err.println("Lỗi: Không tìm thấy file!");
        } catch (NumberFormatException e) {
            System.err.println("Lỗi: File chứa ký tự không phải số");
        } catch (IOException e) {
            System.err.println("Lỗi: Đọc file!");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("NHap duong dan toi file:");
        String path = scanner.nextLine();
        ReadFileExample readFileExample = new ReadFileExample();
        readFileExample.readFileText(path);

        scanner.close();

    }

}