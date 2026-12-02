package Oops.Generics.Genericinterface.Student;

public interface Repository<Student> {
    void save(Student data);
       Student get();
      void update(Student data);
}
