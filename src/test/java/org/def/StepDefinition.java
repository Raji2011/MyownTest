package org.def;
import java.util.List;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition {

    @Given("To launch the amazon browser")
    public void to_launch_the_amazon_browser() {
        System.out.println("Amazon launched");
    }

    @When("to search products")
    public void to_search_products(DataTable dataTable) {

        List<List<String>> data = dataTable.asLists();

        for (List<String> row : data) {
            for (String product : row) {
                System.out.println("Searching product: " + product);
                // driver.findElement(searchBox).sendKeys(product);
            }
        }
    }

    @Then("to click login")
    public void to_click_login() {
        System.out.println("Login clicked");
    }
}