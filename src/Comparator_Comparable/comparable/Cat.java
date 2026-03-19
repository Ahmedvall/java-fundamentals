package Comparator_Comparable.comparable;

public class Cat implements Comparable<Cat> {

    int age;
    String name;

    public Cat(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public int compareTo(Cat o) {
        // <0 if this < 0
        // 0 if this == 0
        // >0 if this > 0
        return this.age - o.age;
        // return o.age - this.age;    // this will inverse the sort
    }

    @Override
    public String toString() {
        return "Cat{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
