
package sorting;

class Emp2 {

    private int id;
    private String name;
    private double sal;

    public Emp2(int id, String name, double sal) {
        this.id = id;
        this.name = name;
        this.sal = sal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSal() {
        return sal;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }

    @Override
    public String toString() {
        return "Emp [id=" + id + ", name=" + name + ", sal=" + sal + "]";
    }
}

public class Twod_array1 {

    public static void main(String[] args) {

        Emp2[][] e = {
            { new Emp2(134, "sharath", 55000.78),
              new Emp2(56, "shravani", 42000.54) },

            { new Emp2(18, "Chetan", 68000.21),
              new Emp2(200, "manoj", 49000.99) }
        };

        int rows = e.length;
        int cols = e[0].length;

        // Sorting all elements irrespective of rows and columns
        for (int i = 0; i < rows * cols - 1; i++) {

            for (int j = 0; j < rows * cols - 1 - i; j++) {

                int r1 = j / cols;
                int c1 = j % cols;

                int r2 = (j + 1) / cols;
                int c2 = (j + 1) % cols;

                if (e[r1][c1].getId() > e[r2][c2].getId()) {

                    Emp2 temp = e[r1][c1];
                    e[r1][c1] = e[r2][c2];
                    e[r2][c2] = temp;
                }
            }
        }

        // Printing
        for (int j = 0; j < e.length; j++) {

            for (int j2 = 0; j2 < e[j].length; j2++) {

                System.out.print(e[j][j2] + " ");
            }

            System.out.println();
        }
    }
}
