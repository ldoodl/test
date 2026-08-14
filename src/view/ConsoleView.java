package view;

import model.Student;
import service.StudentService;

import java.util.List;
import java.util.Scanner;


public class ConsoleView {
    private StudentService service = new StudentService();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        view.start();
    }

    private void start() {
        service.loadData();

        while (true) {
            System.out.println("\n=============== 学生管理系统 ===============");
            System.out.println("1. 添加学生");
            System.out.println("2. 查看全部学生");
            System.out.println("3. 根据学号修改学生");
            System.out.println("4. 根据学号删除学生");
            System.out.println("5. 退出系统");
            System.out.print("请选择操作（1-5）：");

            int choice = 0;
            try {
                choice = sc.nextInt();
            } catch(Exception e) {
                System.out.println("请输入数字");
                sc.nextLine();
                continue;
            }
            sc.nextLine();

            switch(choice) {
                case 1 -> addStudent();
                case 2 -> veiwAllStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("感谢使用，再见!");
                    System.exit(0);
                }
                default -> System.out.println("输入错误，请重新选择！");

            }
        }
    }

    private void addStudent() {
        System.out.print("请输入学号：");
        String id = sc.nextLine();

        System.out.print("请输入姓名：");
        String name = sc.nextLine();

        int age = 0;
        while(true) {
            try {
                System.out.print("请输入年龄（1-149）");
                age = sc.nextInt();
                if (age > 0 && age < 150) break;
                System.out.println("年龄范围应该在1-149之间");
            }
            catch (Exception e) {
                System.out.println("请输入整数！");
                sc.nextLine();
            }
        }
        double score = 0;
        while (true) {
            try {
                System.out.print("请输入成绩（0-100）");
                score = sc.nextDouble();
                if (score >= 0 && score <= 100) break;
                System.out.println("成绩范围在0-100之间");
            }
            catch(Exception e) {
                System.out.println("请输入数字！");
                sc.nextLine();
            }
        }
        sc.nextLine();

        Student s = new Student(id, name, age, score);
        boolean success = service.addStudent(s);

        if (success) {
            System.out.println("添加成功！");
        } else {
            System.out.println("学号已经存在，添加失败！");
        }

    }

    private void veiwAllStudents() {
        List<Student> list = service.findAllStudents();
        if (list.isEmpty()) {
            System.out.println("系统暂无学生数据，请先添加！");
            return ;
        }

        System.out.println("\n_________学生列表——————————————————");
        for (Student s : list) {
            System.out.println(s);
        }
        System.out.println("总共" + list.size() + "名学生。");
    }

    private void updateStudent() {
        System.out.print("请输入要修改的学号");
        String id = sc.nextLine();

        List<Student> list = service.findAllStudents();
        boolean exists = false;
        for (Student s : list) {
            if (s.getId().equals(id)) {
                exists = true;
                System.out.println("当前信息：" + s);
                break;
            }
        }
        if (!exists) {
            System.out.println("未找到该学号的学生");
            return ;
        }
        System.out.print("请输入新姓名（直接回车保留原值）：");
        String newName = sc.nextLine();

        System.out.print("请输入新年龄（输入0保留原值）：");
        int newAge = 0;
        try {
            newAge = sc.nextInt();
        } catch (Exception e) {
            System.out.println("输入无效，是为保留原值");
            sc.nextLine();
        }
        System.out.print("请输入新成绩（输入-1保留原值）：");
        double newScore = -1;
        try {
            newScore = sc.nextDouble();
        } catch (Exception e) {
            System.out.println("输入无效，视为保留原值");
            sc.nextLine();
        }
        sc.nextLine();

        boolean success = service.updateStudent(id, newName, newAge, newScore);
        if (success) {
            System.out.println("修改成功！");
        } else {
            System.out.println("修改失败！");
        }
    }

    private void deleteStudent() {
        System.out.print("请输入要删除的学号：");
        String id = sc.nextLine();

        boolean success = service.deleteStudent(id);

        if (success) {
            System.out.println("删除成功!");
        } else {
            System.out.println("未找到该学号的学生！");
        }
    }
}
