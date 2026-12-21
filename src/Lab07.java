import java.util.Iterator;
import java.util.Set;

public class Lab07 {

    private static int passed = 0;
    private static int failed = 0;


    // เช้ค
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // เซตว่าง
        Set<String> s = new MySet<>();
        check("new set is empty", s.isEmpty());
        check("new set size 0", s.size() == 0);

        // เพิ่ม แต่ไม่รับค่าซ้ำ
        check("add new element returns true", s.add("hello"));
        check("add another element returns true", s.add("world"));
        check("add duplicate returns false", !s.add("hello"));
        check("size after adds is 2", s.size() == 2);
        check("not empty after adds", !s.isEmpty());

        // contains
        check("contains hello", s.contains("hello"));
        check("contains world", s.contains("world"));
        check("does not contain foo", !s.contains("foo"));
        check("contains with wrong type is false", !s.contains(261200));

        // ลบออก ลบอันที่ไม่มีจะคืนค่า false
        check("remove existing returns true", s.remove("hello"));
        check("remove missing returns false", !s.remove("hello"));
        check("remove wrong type returns false", !s.remove(261200));
        check("size after remove is 1", s.size() == 1);
        check("hello gone after remove", !s.contains("hello"));

        // มีnull ได้ (แค่ตัวเดียว)
        check("add null", s.add(null));
        check("contains null", s.contains(null));
        check("remove null", s.remove(null));

        // ลองทส 2เซต
        Set<Integer> a = new MySet<>();
        Set<Integer> b = new MySet<>();
        for (int i = 1; i <= 5; i++) a.add(i);      // {1,2,3,4,5}
        for (int i = 4; i <= 8; i++) b.add(i);      // {4,5,6,7,8}


        // สร้าง 2,3 มา compare
        Set<Integer> sub = new MySet<>();
        sub.add(2);
        sub.add(3);
        check("containsAll true for subset", a.containsAll(sub));
        check("containsAll false for non-subset", !a.containsAll(b));

        // union จะได้ตต 1-8 ซ้ำไม่เพิ่ม(4,5)
        Set<Integer> union = new MySet<>(a);
        check("addAll changes set", union.addAll(b));
        check("union size is 8", union.size() == 8);
        check("addAll with subset changes nothing", !union.addAll(sub));

        // setA-setB จากบรรทัด55,56
        Set<Integer> diff = new MySet<>(a);
        check("removeAll changes set", diff.removeAll(b));
        check("difference size is 3", diff.size() == 3);
        check("difference contains 1,2,3",
                diff.contains(1) && diff.contains(2) && diff.contains(3));
        check("removeAll with disjoint set changes nothing", !diff.removeAll(b));

        // intersect ก็คือ4,5
        Set<Integer> inter = new MySet<>(a);
        check("retainAll changes set", inter.retainAll(b));
        check("intersection size is 2", inter.size() == 2);
        check("intersection contains 4,5", inter.contains(4) && inter.contains(5));
        check("retainAll with superset changes nothing", !inter.retainAll(a));

        // ใช้ for loop วนในA
        int count = 0;
        int sum = 0;
        for (int x : a) {
            count++;
            sum += x;
        }
        check("iterator visits all 5 elements", count == 5);
        check("iterator sums to 15", sum == 15);

        // สร้าง iterater ตรวจและลบ
        Iterator<Integer> it = a.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();
        }
        check("iterator remove drops evens", a.size() == 3
                && a.contains(1) && a.contains(3) && a.contains(5));

        // clear ลบเบิ่ด
        b.clear();
        check("clear empties set", b.isEmpty() && b.size() == 0);

        // โชว์ว่าเทสผ่านบ่
        System.out.println("a = " + a);

        System.out.println();
        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}