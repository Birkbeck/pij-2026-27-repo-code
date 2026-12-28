package pij.day14solutions.employee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Exercise 3.
 * Test class for Employee.
 */
class EmployeeTest {

    private Employee erica;
    private Employee derek;
    private Employee celia;
    private Employee colin;
    private Employee barry;
    private Employee betsy;

    @BeforeEach
    void setUpCompany() {
        erica = new Employee("Erica"); // Erica is the CEO
        derek = new Employee("Derek", erica);
        celia = new Employee("Celia", derek);
        colin = new Employee("Colin", derek);
        barry = new Employee("Barry", celia); // Barry and Betsy both have
        betsy = new Employee("Betsy", celia); // Celia as their line manager
    }
    @Test
    void testGetEmployeeHierarchy_0lineManagers(){
        String expected = "Erica";
        String actual = erica.getEmployeeHierarchy();
        assertEquals(expected, actual);
    }

    @Test
    void testGetEmployeeHierarchy_1lineManager(){
        Employee e2 = new Employee("Erica");
        Employee e1 = new Employee("Derek", e2);
        String expected = "Erica\n|\nDerek";
        String actual = e1.getEmployeeHierarchy();
        assertEquals(expected, actual);
    }


    @Test
    void testGetEmployeeHierarchy_2lineManagers(){
        String expected = """
                Erica
                |
                Derek
                |
                Celia"""; // alternative way of writing "Erica\n|\nDerek\n|\nCelia"
        String actual = celia.getEmployeeHierarchy();
        assertEquals(expected, actual);
    }

    @Test
    void testGetEmployeeHierarchy_3lineManagers(){
        String expected = """
                Erica
                |
                Derek
                |
                Celia
                |
                Betsy""";
        String actual = erica.getEmployeeHierarchy();
        assertEquals(expected, actual);
    }
}
