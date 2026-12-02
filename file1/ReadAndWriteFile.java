package file1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.FileAlreadyExistsException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReadAndWriteFile {
    public List<Integer> readFile(String filePath) {
        List<Integer> numbers = new ArrayList<>();
        File file = new File(filePath);
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] tokens = line.trim().split("\\s+");
                for (String token : tokens) {
                    numbers.add(Integer.parseInt(line));
                }
            }

        } catch (FileAlreadyExistsException e) {
            System.err.println("loi");
        } catch (NumberFormatException e) {
            System.err.println("nhap sai dinh dang so");
        } catch (IOException e) {
            System.err.println("loi");
            return null;
        }
        return numbers;
    }

    public int findMax(List<Integer> numbers) {
        int max = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) > max) {
                max = numbers.get(i);
            }
        }
        return max;
    }

    // 3. Phương thức ghi giá trị lớn nhất ra file result.txt
    public void writeFile(String filePath, int max) {
        try (BufferedWriter br = new BufferedWriter(new FileWriter(filePath))) {
            br.write("gia tri lon nha la:" + max);
            br.newLine();
            System.out.println("da ghi ket qua thanh cong vao file:" + new File(filePath).getAbsolutePath());
        } catch (IOException e) {
            System.err.println("loi");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ReadAndWriteFile manager = new ReadAndWriteFile();

        System.out.println("nhap file dan toi nguon:");
        String inputPath = scanner.nextLine();

        List<Integer> numbers = manager.readFile(inputPath);

        if (numbers == null) {
            scanner.close();
            return;
        }

        if (numbers.isEmpty()) {
            System.out.println("loi: File rong");
            scanner.close();
            return;
        }

        int maxValue = manager.findMax(numbers);
        System.out.println("cac so dc doc:" + numbers);
        System.out.println("gia tri lon nhat:" + maxValue);
        manager.writeFile("alo.txt", maxValue);

        scanner.close();
    }

}
