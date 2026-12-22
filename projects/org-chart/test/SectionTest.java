import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SectionTest {

    private final Section section = new Section(1, "Development", new Person(2, "Head"));

    @Test
    void rejectsInvalidAndRepeatedUnits() {
        assertTrue(section.addUnit(new Person(3, "Ana")));
        assertFalse(section.addUnit(new Person(3, "Same id")));
        assertFalse(section.addUnit(new Person(4, "")));
        assertFalse(section.addUnit(null));
    }

    @Test
    void removesEveryUnitWithTheName() {
        section.addUnit(new Person(3, "Ana"));
        section.addUnit(new Person(4, "Luis"));
        section.addUnit(new Person(5, "Ana"));
        assertEquals(2, section.removeByName("Ana"));
        assertEquals(0, section.removeByName("Ana"));
        assertEquals(1, section.getUnitsByNameAndId().size());
    }

    @Test
    void hoursAreRecursive() {
        Section inner = new Section(10, "Java", new Person(11, "Mark"));
        inner.addUnit(new Person(12, "Mary"));
        section.addUnit(inner);
        assertEquals(15, section.getAssignedHours());
    }

    @Test
    void sortsByNameAndThenById() {
        section.addUnit(new Person(9, "Ana"));
        section.addUnit(new Person(5, "Luis"));
        section.addUnit(new Person(3, "Ana"));
        assertArrayEquals(new int[] {3, 9, 5},
                section.getUnitsByNameAndId().stream().mapToInt(Unit::getId).toArray());
    }
}
