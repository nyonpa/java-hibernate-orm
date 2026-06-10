package com.ORM;
public class StudentService {

    private final StudentDAO dao = new StudentDAO();

    public void createStudent(int id, String name, String tech) {
        Student s = new Student();
        s.setSid(id);
        s.setName(name);
        s.setTech(tech);

        dao.save(s);
    }

    public Student findStudent(int id) {
        return dao.get(id);
    }

    public void updateStudent(int id, String name, String tech) {
        dao.update(id, name, tech);
    }

    public void deleteStudent(int id) {
        dao.delete(id);
    }
}