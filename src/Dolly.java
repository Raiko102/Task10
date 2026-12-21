public class Dolly implements Cloneable {
    int age;
    Veterinarian veterinarian;

    public Dolly(int age, Veterinarian veterinarian) {
        this.age = age;
        this.veterinarian = veterinarian;
    }

    // Демонстрация throws: метод сообщает, что может выбросить CloneNotSupportedException
    @Override
    public Dolly clone() throws CloneNotSupportedException {
        return (Dolly) super.clone();
    }

    @Override
    public String toString() {
        return "Dolly{age=" + age + ", veterinarian=" + veterinarian + "}";
    }
}
