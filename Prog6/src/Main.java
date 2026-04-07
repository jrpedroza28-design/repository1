import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //ArrayList<TipoDato> nombreLista;
        Scanner sc = new Scanner(System.in);
        ArrayList<Car> listCars = new ArrayList<>();
        ArrayList<Products> listProducts = new ArrayList<>();
        Products products = new Products();

        listCars.add(new Car(1L, "Chevrolet", "2026", "Blanco"));

        for (Car c : listCars){
            System.out.println(c.getId() + " "+ c.getBrand() + " " + c.getModel() + " "+ c.getColor());
        }


        for (int i = 0; i < listProducts.size(); i++){
            do {
                System.out.println("Digite el id: ");
                Long id = sc.nextLong();

                System.out.println("Digite el nombre del producto: ");
                String name = sc.next();

                listProducts.add(id,
                        name);
            }while();
        }
    }
}