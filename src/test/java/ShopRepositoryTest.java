import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class ShopRepositoryTest {

    @Test
    public void testAdd_newProduct_addedSuccessfully() {
        ShopRepository repo = new ShopRepository();
        Product product = new Product(1, "Book", 500);
        repo.add(product);

        Product[] all = repo.findAll();
        assertEquals(1, all.length);
        assertEquals(product, all[0]);
    }

    @Test
    public void testAdd_duplicateId_throwsAlreadyExistsException() {
        ShopRepository repo = new ShopRepository();
        Product product1 = new Product(1, "Book", 500);
        Product product2 = new Product(1, "Pen", 50);

        repo.add(product1);

        AlreadyExistsException exception = assertThrows(
                AlreadyExistsException.class,
                () -> repo.add(product2)
        );

        assertEquals("Product with id: 1 already exists", exception.getMessage());
    }

    @Test
    public void testRemoveById_existingProduct_removedSuccessfully() {
        ShopRepository repo = new ShopRepository();
        Product product1 = new Product(1, "Table", 1500);
        Product product2 = new Product(2, "Chair", 800);

        repo.add(product1);
        repo.add(product2);

        repo.removeById(1);

        Product[] all = repo.findAll();
        assertEquals(1, all.length);
        assertEquals(product2, all[0]);
    }

    @Test
    public void testRemoveById_nonExistingProduct_throwsNotFoundException() {
        ShopRepository repo = new ShopRepository();
        Product product = new Product(1, "Table", 1500);
        repo.add(product);

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> repo.removeById(999)
        );

        assertEquals("Element with id: 999 not found", exception.getMessage());

        // Проверяем, что в репозитории всё ещё есть товар
        assertEquals(1, repo.findAll().length);
    }
}
