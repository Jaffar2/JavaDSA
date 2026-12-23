package javaDSA;

// Classic JavaBean example demonstrating encapsulation
class BeanClass {

    private String eid;   // Hidden employee ID
    private String ename; // Hidden employee name

    // Return employee ID
    public String getEid() {
        return eid;
    }

    // Set employee ID with basic non-blank check
    public void setEid(String eid) {
        if (eid == null || eid.isBlank()) {
            throw new IllegalArgumentException("employee id must not be blank");
        }
        this.eid = eid;
    }

    // Return employee name
    public String getEname() {
        return ename;
    }

    // Set employee name with basic non-blank check
    public void setEname(String ename) {
        if (ename == null || ename.isBlank()) {
            throw new IllegalArgumentException("employee name must not be blank");
        }
        this.ename = ename;
    }
}

public class EncapsulationDemo {

    public static void main(String[] args) {
        // Create bean and test guarded setters/getters
        BeanClass b1 = new BeanClass();
        b1.setEid("E-111");
        b1.setEname("AAAA");

        System.out.println(b1.getEid());
        System.out.println(b1.getEname());
    }
}
