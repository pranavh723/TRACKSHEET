package h2;

import V4.i;
import g2.C2301b;
import i2.y;
import java.util.Arrays;

/* renamed from: h2.a  reason: case insensitive filesystem */
public final class C2321a {

    /* renamed from: a  reason: collision with root package name */
    public final int f19689a;

    /* renamed from: b  reason: collision with root package name */
    public final i f19690b;

    /* renamed from: c  reason: collision with root package name */
    public final C2301b f19691c;

    /* renamed from: d  reason: collision with root package name */
    public final String f19692d;

    public C2321a(i iVar, C2301b bVar, String str) {
        this.f19690b = iVar;
        this.f19691c = bVar;
        this.f19692d = str;
        this.f19689a = Arrays.hashCode(new Object[]{iVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2321a)) {
            return false;
        }
        C2321a aVar = (C2321a) obj;
        if (!y.l(this.f19690b, aVar.f19690b) || !y.l(this.f19691c, aVar.f19691c) || !y.l(this.f19692d, aVar.f19692d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f19689a;
    }
}
