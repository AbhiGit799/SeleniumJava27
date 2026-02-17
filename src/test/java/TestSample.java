import java.io.IOException;
import java.util.ArrayList;

public class TestSample {

    public static void main(String[] args) throws IOException {

        DataDriven d = new DataDriven();

        ArrayList data =d.getData("Purchase");

        data.stream().forEach(x -> System.out.println(x));

        System.out.println("-----------------------------");

        // For Integer value in Row

        ArrayList data1 =d.getData("Add Profile");

        data1.stream().forEach(x -> System.out.println(x));


    }
}
