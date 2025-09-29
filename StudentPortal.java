/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package myprojectone.portal;
import java.util.*;
/**
 *
 * @author Hp
 */
public class StudentPortal {
    private ArrayStudent student;
    private Scanner input;
    
    public StudentPortal() {
        student = new ArrayStudent();
        input = new Scanner(System.in);
    }
    
     public void addStudent() { // اضافة طالب جديد 
        System.out.print("ادخل ID: ");
        int id = input.nextInt();
        input.nextLine(); // consume newline
        System.out.print("ادخل الاسم: ");
        String name = input.nextLine();
        System.out.print("ادخل السنة: ");
        int year = input.nextInt();
        input.nextLine();
        System.out.print("ادخل التخصص: ");
        String major = input.nextLine();

        Student s = new Student(id, name, year, major);
        student.add(s);
        System.out.println("تمت إضافة الطالب بنجاح ");
    }
     
     public void displayAllStudents() { // عرض جميع الطلاب 
        if (student.isEmpty()) {
            System.out.println("لا يوجد طلاب حاليا.");
        } else {
        for (int i = 0; i < student.size(); i++) {
            Student s = (Student) student.get(i);
            System.out.print("ID: " + s.getId());
            System.out.print(" | الاسم: " + s.getName());
            System.out.print(" | السنة: " + s.getYear());
            System.out.print(" | التخصص: " + s.getMajor());
            System.out.print(" | GPA: " + s.calculateGPA());
            System.out.print(" | العلامات: ");
            s.getGrades().displayAll();
        }
    }
    }
     
     public void findStudentById() { // بحث عن طالب بال ID تاعه 
        System.out.print("ادخل ID: ");
        int id = input.nextInt();
        Student s = student.findById(id);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("الطالب غير موجود ");
        }
    }
     
     public void findStudentByName() { // بحث عن طالب باستخدام ال اسم 
        System.out.print("ادخل الاسم: ");
        input.nextLine();
        String name = input.nextLine();
        Student s = student.findByName(name);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("الطالب غير موجود ");
        }
    }
     
     public void removeStudent() { // حذف الطالب 
        System.out.print("ادخل رقم الطالب (ID) للحذف: ");
        int id = input.nextInt();
        Student s = student.findById(id);
        if (s != null) {
        // نحدد موقع الطالب في المصفوفة
        for (int i = 0; i < student.size(); i++) {
            if (student.get(i) == s) {
                student.remove(i);
                System.out.println("تم حذف الطالب ");
                return;
            }
        }
    } else {
        System.out.println("الطالب غير موجود ");
    }
}
     
     public void enterGradesForStudent() { // علامات الطالب يلي بدي اياه 
        System.out.print("ادخل ID الطالب: ");
        int id = input.nextInt();
        Student s = student.findById(id);
        if (s != null) {
            s.enterGradesFromUser();
            System.out.println("تم إدخال العلامات ");
        } else {
            System.out.println("الطالب غير موجود ");
        }
    }
    public void sortByYear() {
        
        for (int i = 0; i < student.size() - 1; i++) {
            for (int j = 0; j < student.size() - i - 1; j++) {
                Student s1 = (Student) student.get(j);
                Student s2 = (Student) student.get(j + 1);
                if (s1.getYear() > s2.getYear()) { // الترتيب تصاعدي
                Object temp = student.get(j);
                student.getData()[j] = student.get(j + 1);
                student.getData()[j + 1] = temp;
            }
        }
    }
    System.out.println("تم ترتيب الطلاب حسب السنة ");
}
     
    public void sortByGPA() {
    for (int i = 0; i < student.size() - 1; i++) {
        for (int j = 0; j < student.size() - i - 1; j++) {
            Student s1 = (Student) student.get(j);
            Student s2 = (Student) student.get(j + 1);
            if (s1.calculateGPA() < s2.calculateGPA()) { // الترتيب تنازلي
                Object temp = student.get(j);
                student.getData()[j] = student.get(j + 1);
                student.getData()[j + 1] = temp;
            }
        }
    }
    System.out.println("تم ترتيب الطلاب حسب GPA ");
}
    
    public void updateStudent() {
        System.out.print("ادخل ID الطالب للتعديل: ");
    int id = input.nextInt();
    input.nextLine(); 
    Student s = student.findById(id);

    if (s != null) {
        System.out.println("ادخل القيم الجديدة (اترك فارغاً إذا لا تريد تغييرها):");

        // تعديل الاسم
        System.out.print("الاسم الحالي: " + s.getName() + " | الاسم الجديد: ");
        String newName = input.nextLine();
        if (!newName.isEmpty()) {
            s.setName(newName);
        }

        // تعديل السنة
        System.out.print("السنة الحالية: " + s.getYear() + " | السنة الجديدة: ");
        String yearInput = input.nextLine();
        if (!yearInput.isEmpty()) {
            try {
                int newYear = Integer.parseInt(yearInput);
                s.setYear(newYear);
            } catch (NumberFormatException e) {
                System.out.println("تم إدخال سنة غير صالحة، لم يتم التغيير.");
            }
        }

        // تعديل التخصص
        System.out.print("التخصص الحالي: " + s.getMajor() + " | التخصص الجديد: ");
        String newMajor = input.nextLine();
        if (!newMajor.isEmpty()) {
            s.setMajor(newMajor);
        }

        System.out.println("تم تعديل بيانات الطالب ");
    } else {
        System.out.println("الطالب غير موجود ");
    }

    }
     public void updateGradesForStudent() {
    System.out.print("ادخل ID الطالب لتعديل علاماته: ");
    int id = input.nextInt();
    Student s = student.findById(id);

    if (s != null) {
        boolean exit = false;
        while (!exit) {
            System.out.println("\nعلامات الطالب الحاليّة:");
            s.getGrades().displayAll();

            System.out.println("اختر عملية:");
            System.out.println("1. تعديل علامة محددة");
            System.out.println("2. إضافة علامة جديدة");
            System.out.println("3. خروج");
            System.out.print("الخيار: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ادخل رقم المادة التي تريد تعديل علامتها (index يبدأ من 0): ");
                    int index = input.nextInt();
                    System.out.print("ادخل العلامة الجديدة: ");
                    double newGrade = input.nextDouble();
                    try {
                        s.getGrades().set(index, newGrade);
                        System.out.println("تم تعديل العلامة ");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("رقم المادة غير صحيح ");
                    }
                    break;
                case 2:
                    System.out.print("ادخل العلامة الجديدة: ");
                    double grade = input.nextDouble();
                    s.addGrade(grade);
                    System.out.println("تم إضافة العلامة ");
                    break;
                case 3:
                    exit = true;
                    break;
                default:
                    System.out.println("خيار غير صحيح ");
            }
        }
    } else {
        System.out.println("الطالب غير موجود ");
    }
}
   
      public void menu() {
        while (true) {
            System.out.println("\n===== Student Portal =====");
            System.out.println("1. إضافة طالب");
            System.out.println("2. عرض جميع الطلاب");
            System.out.println("3. البحث عن طالب بالـ ID");
            System.out.println("4. البحث عن طالب بالاسم");
            System.out.println("5. حذف طالب");
            System.out.println("6. إدخال علامات لطالب");
            System.out.println("7. تعديل بيانات طالب");
            System.out.println("8. تعديل علامات طالب");
            System.out.println("9. ترتيب الطلاب حسب السنة");
            System.out.println("10. ترتيب الطلاب حسب GPA");
            System.out.println("11. خروج");
            System.out.print("اختر خيار: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    findStudentById();
                    break;
                case 4:
                    findStudentByName();
                    break;
                case 5:
                    removeStudent();
                    break;
                case 6:
                    enterGradesForStudent();
                    break;
                case 7:
                    updateStudent();
                    break;
                case 8:
                    updateGradesForStudent();
                    break;
                case 9:
                   sortByYear();
                    displayAllStudents();
                    break;
                case 10:
                    sortByGPA();
                    displayAllStudents();
                    break;
                case 11:
                    System.out.println("إلى اللقاء ");
                    return;
                default:
                    System.out.println("خيار غير صحيح ");
            }
        }
    }
      
      
      
      


}
