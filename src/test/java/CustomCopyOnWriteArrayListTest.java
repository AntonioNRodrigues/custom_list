import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomCopyOnWriteArrayListTest {

    @Test
    void addElementIncreasesSize() {
        CustomCopyOnWriteArrayList<String> list = new CustomCopyOnWriteArrayList<>();
        list.add("element");
        assertEquals(1, list.size());
    }

    @Test
    void getElementByIndex() {
        CustomCopyOnWriteArrayList<String> list = new CustomCopyOnWriteArrayList<>();
        list.add("element");
        assertEquals("element", list.get(0));
    }

    @Test
    void getElementByInvalidIndexThrowsException() {
        CustomCopyOnWriteArrayList<String> list = new CustomCopyOnWriteArrayList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }

    @Test
    void removeElementByIndex() {
        CustomCopyOnWriteArrayList<String> list = new CustomCopyOnWriteArrayList<>();
        list.add("element");
        list.remove(0);
        assertEquals(0, list.size());
    }

    @Test
    void removeElementByInvalidIndexThrowsException() {
        CustomCopyOnWriteArrayList<String> list = new CustomCopyOnWriteArrayList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
    }

    @Test
    void addElementBeyondInitialCapacity() {
        CustomCopyOnWriteArrayList<Integer> list = new CustomCopyOnWriteArrayList<>();
        for (int i = 0; i < 11; i++) {
            list.add(i);
        }
        assertEquals(11, list.size());
        assertEquals(10, list.get(10));
    }

    @Test
    void removeFromMiddleShiftsRemainingElements() {
        CustomCopyOnWriteArrayList<String> list = new CustomCopyOnWriteArrayList<>();
        list.add("first");
        list.add("removed");
        list.add("third");

        list.remove(1);

        assertEquals(2, list.size());
        assertEquals("first", list.get(0));
        assertEquals("third", list.get(1));

        list.add("fourth");
        assertEquals("fourth", list.get(2));
    }
}