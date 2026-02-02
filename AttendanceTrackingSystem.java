import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.*;

/* ================= STUDENT MODEL ================= */
class Student {
    String name, regNo, password;
    Map<Integer, Map<String, int[]>> attendance = new HashMap<>();

    Student(String name, String regNo, String password) {
        this.name = name;
        this.regNo = regNo;
        this.password = password;
    }
}

/* ================= MAIN SYSTEM ================= */
public class AttendanceTrackingSystem {

    static Map<String, Student> students = new HashMap<>();

    static String[][] SUBJECTS = {
        {"Maths 1","Physics","Chemistry","Programming","English","EVS"},
        {"Maths 2","DSA","OOPS","Digital Logic","Physics 2","Environmental"},
        {"DBMS","OS","CN","TOC","WT","Maths 3"},
        {"DAA","SE","AI","ML","Compiler","Cybersecurity"},
        {"Cloud","Mobile Computing","Crypto","Java","Analytics","Elective"},
        {"NLP","IoT","Blockchain","Big Data","Elective","Elective"},
        {"Deep Learning","AR/VR","CV","Robotics","Elective","Elective"},
        {"QML","Edge Computing","Advanced Crypto","Project","Elective","Elective"}
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AttendanceTrackingSystem::studentInputPage);
    }

    /* ================= STUDENT INPUT ================= */
    static void studentInputPage() {
        JFrame f = new JFrame("Add Student");
        f.setSize(400,300);
        f.setLayout(new GridLayout(5,2));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField name = new JTextField();
        JTextField reg = new JTextField();
        JTextField dob = new JTextField();

        JButton next = new JButton("Proceed");

        f.add(new JLabel("Name")); f.add(name);
        f.add(new JLabel("Register No")); f.add(reg);
        f.add(new JLabel("DOB (DD-MM)")); f.add(dob);
        f.add(new JLabel()); f.add(next);

        next.addActionListener(e -> {
            try {
                String month = dob.getText().split("-")[1];
                String pass = monthName(month);

                Student s = new Student(name.getText(), reg.getText(), pass);
                students.put(reg.getText(), s);

                f.dispose();
                attendanceEntryPage(s, 0);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f,"Invalid DOB format");
            }
        });

        f.setVisible(true);
    }

    /* ================= ATTENDANCE ENTRY ================= */
    static void attendanceEntryPage(Student s, int sem) {
        JFrame f = new JFrame("Attendance Entry - Semester " + (sem+1));
        f.setSize(700,400);
        f.setLayout(new BorderLayout());

        JPanel grid = new JPanel(new GridLayout(0,4));
        Map<String,int[]> semData =
                s.attendance.computeIfAbsent(sem,k->new HashMap<>());

        JTextField[] a = new JTextField[6];
        JTextField[] t = new JTextField[6];

        for(int i=0;i<6;i++){
            grid.add(new JLabel(SUBJECTS[sem][i]));
            grid.add(new JLabel("Attended"));
            a[i]=new JTextField(); grid.add(a[i]);
            t[i]=new JTextField(); grid.add(t[i]);
        }

        JButton save = new JButton("Save & Go to Login");

        save.addActionListener(e->{
            try{
                for(int i=0;i<6;i++){
                    int at = Integer.parseInt(a[i].getText());
                    int to = Integer.parseInt(t[i].getText());
                    if(at>to || at<0 || to<0)
                        throw new Exception();
                    semData.put(SUBJECTS[sem][i],new int[]{at,to});
                }
                f.dispose();
                loginPage();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(f,"Invalid attendance values");
            }
        });

        f.add(grid,BorderLayout.CENTER);
        f.add(save,BorderLayout.SOUTH);
        f.setVisible(true);
    }

    /* ================= LOGIN ================= */
    static void loginPage() {
        JFrame f = new JFrame("Login");
        f.setSize(300,200);
        f.setLayout(new GridLayout(3,2));

        JTextField reg = new JTextField();
        JPasswordField pass = new JPasswordField();
        JButton login = new JButton("Login");

        login.addActionListener(e->{
            Student s = students.get(reg.getText());
            if(s!=null && s.password.equals(new String(pass.getPassword()))){
                f.dispose();
                dashboard(s);
            } else {
                JOptionPane.showMessageDialog(f,"Invalid credentials");
            }
        });

        f.add(new JLabel("Register No")); f.add(reg);
        f.add(new JLabel("Password (Birth Month)")); f.add(pass);
        f.add(new JLabel()); f.add(login);

        f.setVisible(true);
    }

    /* ================= DASHBOARD (KEY FIX) ================= */
    static void dashboard(Student s) {
        JFrame f = new JFrame("Dashboard - " + s.name);
        f.setSize(400,300);
        f.setLayout(new GridLayout(4,1));

        JButton update = new JButton("Update Semester Attendance");
        JButton report = new JButton("Generate Full Report");
        JButton logout = new JButton("Logout");

        update.addActionListener(e->{
            Integer[] opts={1,2,3,4,5,6,7,8};
            int sem = JOptionPane.showOptionDialog(
                    f,"Select Semester","Semester",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,opts,opts[0]
            );
            if(sem>=0){
                f.dispose();
                attendanceEntryPage(s,sem);
            }
        });

        report.addActionListener(e->{
            f.dispose();
            reportPage(s);
        });

        logout.addActionListener(e->{
            f.dispose();
            studentInputPage();
        });

        f.add(update);
        f.add(report);
        f.add(logout);
        f.setVisible(true);
    }

    /* ================= REPORT ================= */
    static void reportPage(Student s) {
        JFrame f = new JFrame("Attendance Report - " + s.name);
        f.setSize(900,450);
        f.setLayout(new BorderLayout());

        String[] cols={"Sem","Subject","Attended","Total","%"};
        ArrayList<Object[]> rows=new ArrayList<>();

        int A=0,T=0;

        for(int sem:s.attendance.keySet()){
            for(String sub:s.attendance.get(sem).keySet()){
                int[] d=s.attendance.get(sem).get(sub);
                double p=d[1]==0?0:(d[0]*100.0/d[1]);
                rows.add(new Object[]{sem+1,sub,d[0],d[1],
                        String.format("%.2f",p)});
                A+=d[0]; T+=d[1];
            }
        }

        JTable table=new JTable(rows.toArray(new Object[0][]),cols);
        JScrollPane sp=new JScrollPane(table);

        double overall=T==0?0:(A*100.0/T);
        JLabel status=new JLabel(
                "Overall Attendance: "+String.format("%.2f",overall)+"%  "+
                (overall>=85?"✅ Eligible":"❌ Not Eligible"),
                SwingConstants.CENTER
        );

        JButton back=new JButton("Back to Dashboard");
        back.addActionListener(e->{ f.dispose(); dashboard(s); });

        f.add(back,BorderLayout.NORTH);
        f.add(sp,BorderLayout.CENTER);
        f.add(status,BorderLayout.SOUTH);
        f.setVisible(true);
    }

    static String monthName(String m){
        String[] months={"january","february","march","april","may","june",
                "july","august","september","october","november","december"};
        return months[Integer.parseInt(m)-1];
    }
}
