package w3;

import n.C2477s;

/* renamed from: w3.i  reason: case insensitive filesystem */
public final class C2793i {

    /* renamed from: c  reason: collision with root package name */
    public static final C2793i f22283c = new C2793i(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f22284a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22285b;

    public C2793i(int i6, int i7) {
        this.f22284a = i6;
        this.f22285b = i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C2793i.class.getSimpleName());
        sb.append("[position = ");
        sb.append(this.f22284a);
        sb.append(", length = ");
        return C2477s.g(sb, this.f22285b, "]");
    }
}
