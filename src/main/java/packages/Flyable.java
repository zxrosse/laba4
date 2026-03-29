package packages;

public interface Flyable {
    void startEngine();
    default void checkSystems() {
        System.out.println(" Системы навигации исправны.");
    }
}