package pij.day11solutions.hrNew;

import java.util.Objects;

/**
 * Immutable class to represent the concept of an Employee with a name,
 * a salary, and an id. Equality is determined via the id. Authors of
 * subclasses must ensure that their subclasses are immutable as well.
 */
public class Employee {
    private final String name;
    private final long salaryInPence;
    private final int id;

    /**
     * Initialises a new Employee according to the parameters.
     *
     * @param name this Employee's name
     * @param salaryInPence this Employee's salary in pence
     * @param id this Employee's id
     * @throws NullPointerException if String is the null reference
     */
    public Employee(String name, long salaryInPence, int id) {
        this.name = Objects.requireNonNull(name);
        this.salaryInPence = salaryInPence; // also negative salaries are allowed
        this.id = id;
    }

    /**
     * Returns this Employee's name.
     *
     * @return this Employee's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns this Employee's salary in pence.
     *
     * @return this Employee's salary in pence
     */
    public long getSalaryInPence() {
        return salaryInPence;
    }

    /**
     * Returns this Employee's id.
     *
     * @return this Employee's id
     */
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return name + ", id " + id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Employee employee)) {
            return false;
        }
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}
