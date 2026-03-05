import java.util.Arrays;

public class destroying_asteroids {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        long m = mass;
        Arrays.sort(asteroids);
        for (int asteroid : asteroids) {
            if (m >= asteroid) m += asteroid;
            else return false;
        }
        return true;
    }

    public static void main(String[] args) {
        destroying_asteroids destroyingAsteroids = new destroying_asteroids();
        int mass = 81583;
        int[] astroid = {1,2,3,4,8};
        System.out.println(destroyingAsteroids.asteroidsDestroyed(mass,astroid));
    }
}