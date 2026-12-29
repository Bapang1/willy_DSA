public class Student implements Person {
    String id;
    String name;
    int age;

    public Student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    protected int studyHours(){
        return age/2;
    }
    public String getId(){
        return id;
    }

    @Override
    public boolean equals(Person other) {
        if(!(other instanceof Student)) return false;

        Student s = (Student) other;
        return id.equals(s.id);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("id='").append(id).append('\'');
        sb.append(", name='").append(name).append('\'');
        sb.append(", age=").append(age);
        sb.append('}');
        return sb.toString();
    }
}
