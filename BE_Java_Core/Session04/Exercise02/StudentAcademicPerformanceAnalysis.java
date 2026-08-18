package vn.edu.rikkei.session04.ex02;

import java.util.Arrays;
import java.util.Scanner;

public class StudentAcademicPerformanceAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- HỆ THỐNG PHÂN TÍCH HỌC LỰC JAVA CORE ---");
        System.out.print("Nhập số lượng học viên (N): ");
        int n = scanner.nextInt();

        double[] scores = new double[n];

        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.printf("Nhập điểm HV #%d: ", i);
                double score = scanner.nextDouble();
                if (score >= 0.0 && score <= 10.0) {
                    scores[i] = score;
                    break;
                }
                System.out.println("=> Lỗi: Điểm thi phải từ 0.0 đến 10.0. Vui lòng nhập lại.");
            }
        }
        double maxScore = scores[0];
        int excellentCount = 0;
        StringBuilder excellentList = new StringBuilder();

        for (int i = 0; i < n; i++) {

            if (scores[i] > maxScore) {
                maxScore = scores[i];
            }

            if (scores[i] >= 8.0) {
                excellentCount++;
                excellentList.append(String.format("HV #%d (%.1f) | ", i, scores[i]));
            }
        }

        double excellentPercentage = (double) excellentCount / n * 100;
        String listStr = excellentList.length() > 0 ? excellentList.toString() : "Không có học viên Giỏi";

        System.out.println("\n+-------------------------------------------------------------+");
        System.out.println("|               PHÂN TÍCH KẾT QUẢ THI JAVA CORE               |");
        System.out.println("+-------------------------------------------------------------+");
        System.out.printf("| %-18s %-40s |\n", "Điểm thi lớp:", Arrays.toString(scores));
        System.out.printf("| %-18s %-40s |\n", "Điểm cao nhất:", String.format("%.2f điểm (Thủ khoa)", maxScore));
        System.out.printf("| %-18s %-40s |\n", "Số học viên Giỏi:", String.format("%d học viên (Tỷ lệ: %.1f%%)", excellentCount, excellentPercentage));
        System.out.printf("| %-18s %-40s |\n", "Danh sách HV Giỏi:", listStr);
        System.out.println("+-------------------------------------------------------------+");

        scanner.close();
    }
}
