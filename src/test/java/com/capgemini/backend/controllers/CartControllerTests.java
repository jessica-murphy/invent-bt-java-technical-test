package com.capgemini.backend.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.capgemini.backend.models.ItemsResponse;
import com.capgemini.backend.models.Product;
import com.capgemini.backend.services.CartService;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@EnableWebMvc
@SpringBootTest(classes = CartController.class)
@AutoConfigureRestTestClient
public class CartControllerTests {

  @Autowired
  private RestTestClient restTestClient;

  @MockitoBean
  private CartService cartService;

  @Test
  public void shouldReturnListOfItems() throws Exception {
    ArrayList<Product> expectedProducts = new ArrayList<>();

    expectedProducts.add(new Product("Apple", 60));
    expectedProducts.add(new Product("Orange", 25));

    when(cartService.getProducts()).thenReturn(expectedProducts);

    ItemsResponse actualResponse = restTestClient.get()
        .uri("/items")
        .exchange()
        .expectStatus().isOk()
        .expectBody(ItemsResponse.class)
        .returnResult().getResponseBody();

    assertThat(actualResponse).isNotNull();

    assertThat(actualResponse.getProductList())
        .isNotNull()
        .isNotEmpty()
        .containsExactlyElementsOf(expectedProducts);
  }

}
