package entity;

public final class Worker {

    public static final int MIN_AGE = 18;
    public static final int MAX_AGE = 50;

    private String id;
    private String name;
    private int age;
    private double salary;
    private String workLocation;

    public Worker() {
    }

    public Worker(final String workerId, final String workerName,
            final int workerAge, final double workerSalary,
            final String location) {
        setId(workerId);
        setName(workerName);
        setAge(workerAge);
        setSalary(workerSalary);
        setWorkLocation(location);
    }

    public String getId() {
        return id;
    }

    public void setId(final String workerId) {
        this.id = requireNonBlank(workerId, "Code");
    }

    public String getName() {
        return name;
    }

    public void setName(final String workerName) {
        this.name = requireNonBlank(workerName, "Name")
                .replaceAll("\\s+", " ");
    }

    public int getAge() {
        return age;
    }

    public void setAge(final int workerAge) {
        if (workerAge < MIN_AGE || workerAge > MAX_AGE) {
            throw new IllegalArgumentException(
                    "Age must be in range " + MIN_AGE + " to " + MAX_AGE + ".");
        }
        this.age = workerAge;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(final double workerSalary) {
        if (!Double.isFinite(workerSalary) || workerSalary <= 0) {
            throw new IllegalArgumentException(
                    "Salary must be greater than 0.");
        }
        this.salary = workerSalary;
    }

    public String getWorkLocation() {
        return workLocation;
    }

    public void setWorkLocation(final String location) {
        this.workLocation = requireNonBlank(location, "Work location")
                .replaceAll("\\s+", " ");
    }

    private String requireNonBlank(final String value, final String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " must not be empty.");
        }
        return value.trim();
    }
}
