package Java.OOP1;
// data transfer
/* 
class Veh{
    private final int id;
    private final String name;

    public Veh(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Veh{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 37 * hash + this.id;
        hash = 37 * hash + Objects.hashCode(this.name);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Veh other = (Veh) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }
    


}
*/


// for above class Veh we have around 30-40 lines code..
// but with record key word we can make it just in few lines..


record Veh(int id, String name){ }

public class RecordClass {
    public static void main(String[] args) {
        Veh v1 = new Veh(1, "Raj");
        System.out.println(v1);
    }
}
