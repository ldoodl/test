package view;

import model.Student;
import service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;


public class StudentSwingView extends JFrame {
    private StudentService service = new StudentService();

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField tfId, tfName, tfAge, tfScore;
    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh;

    public StudentSwingView() {
        initUI();
        refreshTable();
        loadData();
    }
    private void initUI() {
        setTitle("🎓 学生管理系统");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        String[] columns = {"学号", "姓名", "年龄", "成绩"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBottom = new JPanel(new BorderLayout());

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelForm.add(new JLabel("学号："));
        tfId = new JTextField(8);
        panelForm.add(tfId);
        panelForm.add(new JLabel("姓名："));
        tfName = new JTextField(8);
        panelForm.add(tfName);
        panelForm.add(new JLabel("年龄："));
        tfAge = new JTextField(8);
        panelForm.add(tfAge);
        panelForm.add(new JLabel("分数："));
        tfScore = new JTextField(8);
        panelForm.add(tfScore);

        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnAdd = new JButton("➕ 添加");
        btnUpdate = new JButton("✏️ 修改");
        btnDelete = new JButton("🗑️ 删除");
        btnRefresh = new JButton("🔄 刷新");
        panelButtons.add(btnAdd);
        panelButtons.add(btnUpdate);
        panelButtons.add(btnDelete);
        panelButtons.add(btnRefresh);

        panelBottom.add(panelForm, BorderLayout.NORTH);
        panelBottom.add(panelButtons, BorderLayout.SOUTH);
        add(panelBottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(this::addStudent);
        btnUpdate.addActionListener(this::updateStudent);
        btnDelete.addActionListener(this::deleteStudent);
        btnRefresh.addActionListener(e->refreshTable());


        JPanel panelToolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        panelToolbar.add(new JLabel("🔍 搜索姓名:"));
        JTextField tfSearch = new JTextField(10);
        panelToolbar.add(tfSearch);
        JButton btnSearch = new JButton("搜索");
        panelToolbar.add(btnSearch);

        JButton btnSortScore = new JButton("⬇️ 按成绩排序");
        JButton btnSortAge = new JButton("⬆️ 按年龄排序");
        JButton btnStats = new JButton("📊 统计");
        panelToolbar.add(btnSortScore);
        panelToolbar.add(btnSortAge);
        panelToolbar.add(btnStats);


        btnSearch.addActionListener(e -> {
            String keyWord = tfSearch.getText().trim();
            List<Student> result = service.searchByName(keyWord);
            refreshTable(result);
        });

        btnSortScore.addActionListener(e -> {
            List<Student> result = service.sortByScoreDesc();
            refreshTable(result);
        });

        btnSortAge.addActionListener(e -> {
            List<Student> result = service.sortByAge();
            refreshTable(result);
        });

        btnStats.addActionListener(e -> {
            String stats = service.getStatistics();
            JOptionPane.showMessageDialog(this, stats, "📊 班级统计", JOptionPane.INFORMATION_MESSAGE);
        });


        add(panelToolbar, BorderLayout.NORTH);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    tfId.setText(tableModel.getValueAt(row, 0).toString());
                    tfName.setText(tableModel.getValueAt(row, 1).toString());
                    tfAge.setText(tableModel.getValueAt(row, 2).toString());
                    tfScore.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> list = service.findAllStudents();
        for (Student s : list) {
            tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getAge(),
                    s.getScore()
            });
        }
    }

    private void refreshTable(List<Student> list) {
        tableModel.setRowCount(0);
        for (Student s : list) {
            tableModel.addRow(new Object[]{
                    s.getId(), s.getName(), s.getAge(), s.getScore()
            });
        }
    }

    private void loadData() {
            service.loadData();
    }

    private void addStudent(ActionEvent e) {
        try {
            String id = tfId.getText().trim();
            String name = tfName.getText().trim();
            int age = Integer.parseInt(tfAge.getText().trim());
            double score = Double.parseDouble(tfScore.getText().trim());

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "学号和姓名不能为空");
                return;
            }
            Student s = new Student(id, name, age, score);
            boolean success = service.addStudent(s);
            if (success) {
                JOptionPane.showMessageDialog(this, "添加成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "学号已经存在，添加失败");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "年龄请输入整数，、成绩请输入数字");
        }

    }

    private void updateStudent(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "请先在表格中选中要修改的行");
            return;
        }
        try {
            String id = tfId.getText().trim();
            String name = tfName.getText().trim();
            int age = Integer.parseInt(tfAge.getText().trim());
            double score = Double.parseDouble(tfScore.getText().trim());

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "学号和姓名不能为空");
                return;
            }

            boolean success = service.updateStudent(id, name, age, score);
            if (success) {
                JOptionPane.showMessageDialog(this, "修改成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "未找到学号或者修改失败");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "年龄请输入整数，成绩请输入数字");
        }
    }
    private void deleteStudent(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "请先在表格中选中要删除的行");
            return ;
        }
        String id = tfId.getText().trim();
        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除的学号为：" + id + "的学生吗？", "确认删除", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = service.deleteStudent(id);
            if (success) {
                JOptionPane.showMessageDialog(this, "删除成功");
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "删除失败");
            }
        }
    }

    private void clearFields() {
        tfId.setText("");
        tfName.setText("");
        tfAge.setText("");
        tfScore.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentSwingView().setVisible(true);
        });
    }
}
