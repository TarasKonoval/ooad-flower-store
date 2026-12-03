package ua.edu.ucu.apps.flowerstore.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.flowerstore.store.FlowerBucket;
import ua.edu.ucu.apps.flowerstore.store.Item;

/** Extra test (not given): the description from the README example, word for word. */
class DecoratorDescriptionTest {

    @Test
    void descriptionMatchesTheReadme() {
        Item gift = new RibbonDecorator(new BasketDecorator(new PaperDecorator(new FlowerBucket())));
        assertEquals("Flower bucket, wrapped in paper, in a basket, with a ribbon", gift.getDescription());
        assertEquals(13 + 4 + 40, gift.getPrice());
    }
}
