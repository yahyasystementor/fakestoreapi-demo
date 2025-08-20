package systementor.fakestoreapi;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import systementor.fakestoreapi.model.Root;
import systementor.fakestoreapi.repository.ProductRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
@Component
public class ApiRequest {



    ProductRepository productRepository;

    public ApiRequest(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void fetchAndSaveItems () throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        URL url = new URL("https://fakestoreapi.com/products"); // hämta alla
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.connect();

        try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {

                sb.append(line);
            }

            Root[] products = mapper.readValue(sb.toString(), Root[].class);

            for (Root p : products) {
                productRepository.save(p);
                System.out.println("Saved product: " + p.getTitle());
            }
        }
    }

}
