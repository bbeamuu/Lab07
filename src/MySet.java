import java.util.Collection;
import java.util.HashMap;   //collect info
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

// สร้างคลาสมาทำตามเซต
public class MySet<E> implements Set<E> {

    private static final Object PRESENT = Boolean.TRUE;

    private final Map<E, Object> map = new HashMap<>();

    //constไว้สร้างเซตว่าง
    public MySet() {
    }

    // รับข้อมูลเดิม
    public MySet(Collection<? extends E> c) {
        addAll(c);
    }

    //จน ข้อมูล
    @Override
    public int size() {
        return map.size();
    }

    //ตรวจเซตว่าว่างบ่
    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    //เช็คว่ามีในเซตบ่
    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    // ดึงคี แล้วก้วนเช้ค
    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    // เช็คว่าซ้ำบ่ ก่อนเพิ่ม
    @Override
    public boolean add(E e) {
        if (map.containsKey(e)) {
            return false;
        }
        map.put(e, PRESENT);
        return true;
    }

    // เช็คว่ามีบ่ ก่อนลบ
    @Override
    public boolean remove(Object o) {
        if (!map.containsKey(o)) {
            return false;
        }
        map.remove(o);
        return true;
    }

    // เช้คว่าเซตปัจจุบันมีสมาชิกทั้งหมดใน Coll c บ่
    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    // unionทั้งคู่รวมกัน
    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for (E e : c) {
            if (add(e)) {
                changed = true;
            }
        }
        return changed;
    }

    // intersect เก็บ
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    // ลบบตัวที่อยู่ใน Coll c ออก
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for (Object o : c) {
            if (remove(o)) {
                changed = true;
            }
        }
        return changed;
    }

    // ลบเบิ่ด
    @Override
    public void clear() {
        map.clear();
    }

    // return df ตามโจทย์

    @Override
    public Object[] toArray() {
        return null;
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return null;
    }

    @Override
    public boolean equals(Object o) {
        return false;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return map.keySet().toString();
    }
}