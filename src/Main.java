public class Main {
    public static void main(String[] args) {
        Veterinarian vet = new Veterinarian("Доктор Иванов");
        Dolly original = new Dolly(3, vet);

        // Так как clone() объявлен с throws, вызов нужно обернуть в try-catch
        try {
            Dolly cloned = original.clone();
            System.out.println("Оригинал: " + original);
            System.out.println("Клон:     " + cloned);
            System.out.println("Разные объекты: " + (original != cloned));
        } catch (CloneNotSupportedException e) {
            System.out.println("Ошибка клонирования: " + e.getMessage());
        }
    }
}
