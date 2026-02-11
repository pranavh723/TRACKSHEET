package b5;

import java.util.Comparator;
import n5.h;

/* renamed from: b5.a  reason: case insensitive filesystem */
public final class C0632a implements Comparator {

    /* renamed from: s  reason: collision with root package name */
    public static final C0632a f8468s = new C0632a(0);

    /* renamed from: t  reason: collision with root package name */
    public static final C0632a f8469t = new C0632a(1);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8470r;

    public /* synthetic */ C0632a(int i6) {
        this.f8470r = i6;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.f8470r) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                h.e("a", comparable);
                h.e("b", comparable2);
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                h.e("a", comparable3);
                h.e("b", comparable4);
                return comparable4.compareTo(comparable3);
        }
    }

    public final Comparator reversed() {
        switch (this.f8470r) {
            case 0:
                return f8469t;
            default:
                return f8468s;
        }
    }
}
