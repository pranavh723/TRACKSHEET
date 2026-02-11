package P2;

import com.google.firebase.messaging.u;
import java.util.Objects;
import n.C2477s;

/* renamed from: P2.o  reason: case insensitive filesystem */
public final class C0362o extends C0350c {

    /* renamed from: a  reason: collision with root package name */
    public final int f4716a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4717b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4718c;

    /* renamed from: d  reason: collision with root package name */
    public final C0358k f4719d;

    public C0362o(int i6, int i7, int i8, C0358k kVar) {
        this.f4716a = i6;
        this.f4717b = i7;
        this.f4718c = i8;
        this.f4719d = kVar;
    }

    public static u b() {
        u uVar = new u(6, false);
        uVar.f18908s = null;
        uVar.f18909t = null;
        uVar.f18910u = null;
        uVar.f18911v = C0358k.f4687m;
        return uVar;
    }

    public final boolean a() {
        if (this.f4719d != C0358k.f4687m) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0362o)) {
            return false;
        }
        C0362o oVar = (C0362o) obj;
        if (oVar.f4716a == this.f4716a && oVar.f4717b == this.f4717b && oVar.f4718c == this.f4718c && oVar.f4719d == this.f4719d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C0362o.class, Integer.valueOf(this.f4716a), Integer.valueOf(this.f4717b), Integer.valueOf(this.f4718c), this.f4719d});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesEax Parameters (variant: ");
        sb.append(this.f4719d);
        sb.append(", ");
        sb.append(this.f4717b);
        sb.append("-byte IV, ");
        sb.append(this.f4718c);
        sb.append("-byte tag, and ");
        return C2477s.g(sb, this.f4716a, "-byte key)");
    }
}
