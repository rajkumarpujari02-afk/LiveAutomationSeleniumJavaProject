package AutomationNinja.Register;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductPage;
import pages.CartPage;

public class TC_AddToCart_MacBook extends BaseTest {

    @Test
    public void verifyAddMacBookToCartFlow() {

        try {
            HomePage homePage = new HomePage(driver, wait);
            ProductPage productPage = new ProductPage(driver, wait);
            CartPage cartPage = new CartPage(driver, wait);

            // 1) Open TutorialsNinja demo
            String url = "https://tutorialsninja.com/demo/";
            homePage.open(url);

            // 2) Go to MacBook product page from Featured
            homePage.clickMacBookFromFeatured();
            Assert.assertEquals(
                    productPage.getProductName(),
                    "MacBook",
                    "Product name should be MacBook"
            );

            // 3) Add to cart from product page
            productPage.clickAddToCart();

            String successText = productPage.getSuccessMessageText();
            Assert.assertTrue(
                    successText.contains("Success: You have added MacBook to your shopping cart!"),
                    "Success message is incorrect. Actual: " + successText
            );

            // 4) Navigate to Shopping Cart from success alert
            productPage.clickShoppingCartLinkFromAlert();

            // 5) Verify cart and MacBook item
            Assert.assertTrue(
                    cartPage.isCartTableDisplayed(),
                    "Cart table should be visible"
            );
            Assert.assertTrue(
                    cartPage.isMacBookPresentInCart(),
                    "MacBook should be present in cart"
            );
            Assert.assertEquals(
                    cartPage.getMacBookQuantity(),
                    "1",
                    "MacBook quantity should be 1"
            );

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}