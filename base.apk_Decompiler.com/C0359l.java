package P2;

import L1.k;
import java.util.Objects;
import n.C2477s;

/* renamed from: P2.l  reason: case insensitive filesystem */
public final class C0359l extends C0350c {

    /* renamed from: a  reason: collision with root package name */
    public final int f4703a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4704b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4705c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4706d;

    /* renamed from: e  reason: collision with root package name */
    public final C0358k f4707e;

    /* renamed from: f  reason: collision with root package name */
    public final C0358k f4708f;

    public C0359l(int i6, int i7, int i8, int i9, C0358k kVar, C0358k kVar2) {
        this.f4703a = i6;
        this.f4704b = i7;
        this.f4705c = i8;
        this.f4706d = i9;
        this.f4707e = kVar;
        this.f4708f = kVar2;
    }

    public static k b() {
        k kVar = new k(2);
        kVar.f2692t = null;
        kVar.f2691s = null;
        kVar.f2693u = null;
        kVar.f2694v = null;
        kVar.f2695w = null;
        kVar.f2696x = C0358k.j;
        return kVar;
    }

    public final boolean a() {
        if (this.f4707e != C0358k.j) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0359l)) {
            return false;
        }
        C0359l lVar = (C0359l) obj;
        if (lVar.f4703a == this.f4703a && lVar.f4704b == this.f4704b && lVar.f4705c == this.f4705c && lVar.f4706d == this.f4706d && lVar.f4707e == this.f4707e && lVar.f4708f == this.f4708f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C0359l.class, Integer.valueOf(this.f4703a), Integer.valueOf(this.f4704b), Integer.valueOf(this.f4705c), Integer.valueOf(this.f4706d), this.f4707e, this.f4708f});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb.append(this.f4707e);
        sb.append(", hashType: ");
        sb.append(this.f4708f);
        sb.append(", ");
        sb.append(this.f4705c);
        sb.append("-byte IV, and ");
        sb.append(this.f4706d);
        sb.append("-byte tags, and ");
        sb.append(this.f4703a);
        sb.append("-byte AES key, and ");
        return C2477s.g(sb, this.f4704b, "-byte HMAC key)");
    }
}
