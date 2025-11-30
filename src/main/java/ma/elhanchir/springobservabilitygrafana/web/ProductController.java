package ma.elhanchir.springobservabilitygrafana.web;

import ma.elhanchir.springobservabilitygrafana.entities.Product;
import ma.elhanchir.springobservabilitygrafana.model.Post;
import ma.elhanchir.springobservabilitygrafana.repositories.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {
    private ProductRepository productRepository;
    private RestClient restClient;
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    public ProductController(ProductRepository productRepository, RestClient.Builder restClient) {
        this.productRepository = productRepository;
        this.restClient = restClient
                .baseUrl("https://jsonplaceholder.typicode.com")
                .build();
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        logger.info("Getting all products");
        return productRepository.findAll();
    }

    @GetMapping("/posts")
    public List<Post> allPosts(){
        logger.info("Getting all posts");
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Post>>() {});
    }

}
