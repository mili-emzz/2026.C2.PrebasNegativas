package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import pages.CartPage;
import pages.ContactPage;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.*;

public class NegativeTests extends BaseTest {

    // 1️⃣ Producto inexistente
    @Test
    void agregarProductoInexistente() {
        HomePage home = new HomePage(driver);

        boolean exists = home.productExists("ProductoFake999");

        assertFalse(exists, "El producto inexistente no debería estar en la página.");
    }

    // 2️⃣ Enviar formulario vacío
    @Test
    void enviarFormularioVacio() {
        HomePage home = new HomePage(driver);
        home.clickContact();

        ContactPage contact = new ContactPage(driver);
        contact.clickSendEmptyForm();

        Alert alert = driver.switchTo().alert();
        String mensaje = alert.getText();

        assertNotNull(mensaje);
        alert.accept();
    }

    // 3️⃣ Eliminar producto que no está en carrito
    @Test
    void eliminarProductoNoEnCarrito() {
        HomePage home = new HomePage(driver);
        home.goToCart();

        CartPage cart = new CartPage(driver);

        assertFalse(cart.isDeleteButtonPresent(),
                "No debería existir botón Delete si el carrito está vacío.");
    }

    // 4️⃣ Capturar alerta sin acción
    @Test
    void capturarAlertaSinHacerClick() {
        assertThrows(NoAlertPresentException.class, () -> {
            driver.switchTo().alert();
        });
    }
}
