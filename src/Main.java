import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


public class Main
{
    private static ArrayList<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.dat";
    private static final Scanner sc = new Scanner(System.in);

//    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        loadData();   // 启动时加载
        while(true)
        {

//            System.out.println("📂 数据文件将保存在：" + new File(FILE_NAME).getAbsolutePath());

            System.out.println("\n===============学生管理系统===============");
            System.out.println("1.添加学生");
            System.out.println("2.查看全部学生");
            System.out.println("3.根据学号修改学生");
            System.out.println("4.根据学号删除学生");
            System.out.println("5.退出系统");
            System.out.println("请选择操作（1-5）：");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    addStudent();
                    saveData();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    updateStudent();
                    saveData();
                    break;
                case 4:
                    deleteStudent();
                    saveData();
                    break;
                case 5:
                    System.out.println("感谢使用，再见！");
                    System.exit(0);
                default:
                    System.out.println("输入有误，请重新选择！");
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData(){
        File file = new File(FILE_NAME);
        if (!file.exists()){
            System.out.println("未检测出数据文件，将创新出新系统");
            return;
        }
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file)))
        {
            students = (ArrayList<Student>) ois.readObject();
            System.out.println("成功加载" + students.size() + "条历史数据");;
        } catch(Exception e){
            System.out.println("数据加载失败，将使用空数据（可能文件孙环）");
        }
    }

    private static void saveData(){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
            oos.writeObject(students);
        } catch(Exception e) {
            System.out.println("数据保存失败：" + e.getMessage());
        }
    }

    public static void addStudent(){
        System.out.println("请输入学号：");
        String id = sc.nextLine();

        for (Student s: students){
            if (s.getId().equals(id)){
                System.out.println("学号已经存在，添加失败！");
                return;
            }
        }
        System.out.println("请输入姓名：");
        String name = sc.nextLine();
        int age = 0;
         while (true){
             try{
                 System.out.print("请输入年龄；");
                 age = sc.nextInt();
                 if (age > 0 && age < 150) {
                     break;
                 } else {
                     System.out.println("年龄范围应该在1-149之间");
                 }
                 } catch (Exception e) {
                     System.out.println("请输入整数");
                     sc.nextLine();
                 }
             }

//        System.out.println("请输入年龄： ");
//        int age = sc.nextInt();

//        System.out.println("请输入成绩：");
//        double score = sc.nextDouble();
//        sc.nextLine();

        double score = 0;
        while (true) {
            try {
                System.out.print("请输入成绩：");
                score = sc.nextDouble();
                if (score >= 0 && score <= 100) {
                    break;
                } else {
                    System.out.println("成绩范围应在 0~100 之间");
                }
            } catch (Exception e) {
                System.out.println("❌ 请输入数字！");
                sc.nextLine();
            }
        }
        sc.nextLine(); // 清除最后的回车


        Student newStu = new Student(id, name, age, score);
        students.add(newStu);
        System.out.println("添加成功！当前共有" + students.size() + "名学生。");
    }

    public static void viewAllStudents(){
        if (students.isEmpty()){
            System.out.println("系统暂无学生数据，请先添加！");
            return;
        }

        System.out.println("\n----------------学生列表----------");
        for (Student s : students){
            System.out.println(s);
        }
        System.out.println("总共" + students.size() + "名学生。");
    }

    public static void updateStudent(){
        System.out.print("请输入要修改的学号: ");
        String id = sc.nextLine();

        for (Student s : students){
            if (s.getId().equals(id)){
                System.out.println("当前信息：" + s);
                System.out.print("请输入新的姓名（直接回车保留原值）：");
                String newName = sc.nextLine();
                if (!newName.trim().isEmpty()){
                    s.setName(newName);
                }
                System.out.print("请输入新年龄（输入0保留原值）：");
                int newAge = sc.nextInt();
                if (newAge != 0)
                {
                    s.setAge(newAge);
                }
                System.out.print("请输入新成绩（输入-1保留原值）：");
                double newScore = sc.nextDouble();
                if (newScore != -1){
                    s.setScore(newScore);
                }
                sc.nextLine();
                System.out.println("修改成功 ！");
                return;
            }
        }
    }

    public static void deleteStudent(){
        System.out.print("请输出要删除的学号：");
        String id = sc.nextLine();

        for (int i = 0; i < students.size(); i ++)
        {
            if (students.get(i).getId().equals(id))
            {
                students.remove(i);
                System.out.println("删除成功！剩余" + students.size() + "名学生。");
                return;
            }
        }
        System.out.println("未找到该学号的学生！");
    }

}