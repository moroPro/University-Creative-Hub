package creativehubapp;

// الوحدة البرمجية: إدارة المستخدمين ورفع المشاريع (User & Project Module)

// 1. الصنف الأب (User)
class User {
    protected int userId;
    protected String name;
    protected String email;

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public void login() {
        System.out.println("-> Success: " + name + " logged in to the system.");
    }
}

// 2. صنف الطالب (Student) يرث من المستخدم
class Student extends User {
    private String major;

    public Student(int userId, String name, String email, String major) {
        super(userId, name, email);
        this.major = major;
    }

    public void uploadProject(Project p) {
        System.out.println("-> Action: Student [" + this.name + "] uploaded a new project.");
    }
}

// 3. صنف المشروع (Project)
class Project {
    private int projectId;
    private String title;
    private String status;

    public Project(int projectId, String title) {
        this.projectId = projectId;
        this.title = title;
        this.status = "Pending Approval"; // الحالة الافتراضية
    }

    public void getDetails() {
        System.out.println("-> Project Details: ID: " + projectId + " | Title: '" + title + "' | Status: " + status);
    }
}

// 4. الصنف الرئيسي لتشغيل النظام (Main Class)
public class CreativeHubApp {
    public static void main(String[] args) {
        System.out.println("=== Welcome to University Creative Hub ===");
        
        // إنشاء حساب طالب جديد وتجربة تسجيل الدخول
        Student student1 = new Student(2026001, "Ahmad", "ahmad@uni.edu", "Multimedia Systems");
        student1.login();
        
        // قيام الطالب بإنشاء مشروع جديد ورفعه
        Project myProject = new Project(101, "3D Animation Short Film");
        student1.uploadProject(myProject);
        
        // عرض تفاصيل المشروع
        myProject.getDetails();
        
        System.out.println("==========================================");
    }
}