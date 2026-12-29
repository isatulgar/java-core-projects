public class Main{
    public static void main(String[] args){
        Teacher t1 = new Teacher("Mahmut Hoca","TRH","555");
        Teacher t2 = new Teacher("Asya Hoca","FZK","000");
        Teacher t3 = new Teacher("Külyutmaz", "BIO", "1111");

        Course tarih = new Course("Tarih", "101","TRH");
        tarih.addTeacher(t1);
        
        Course fizik = new Course("Fizik", "102", "FZK");
        fizik.addTeacher(t2);

        Course biyoloji = new Course("Biyoloji", "101", "BIO");
        biyoloji.addTeacher(t3);

        Student s1 = new Student("İrem Demir", "123","4", tarih,fizik, biyoloji);
        s1.addBulkExamNote(100, 78, 50);
        s1.isPass();

        Student s2 = new Student("Mehmet Demir", "444", "4", tarih, fizik, biyoloji);
        s2.addBulkExamNote(70, 35, 30);
        s2.isPass();

        Student s3 = new Student("Ali Sönmez", "333","4", tarih, fizik,biyoloji);
        s3.addBulkExamNote(100, 90, 10);
        s3.isPass();
    }
}