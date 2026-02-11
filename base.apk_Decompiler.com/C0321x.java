package O4;

import M4.C0179b;
import M4.C0200x;
import java.util.Arrays;
import q2.C2600e;

/* renamed from: O4.x  reason: case insensitive filesystem */
public final class C0321x {

    /* renamed from: a  reason: collision with root package name */
    public String f4290a;

    /* renamed from: b  reason: collision with root package name */
    public C0179b f4291b;

    /* renamed from: c  reason: collision with root package name */
    public C0200x f4292c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0321x)) {
            return false;
        }
        C0321x xVar = (C0321x) obj;
        if (!this.f4290a.equals(xVar.f4290a) || !this.f4291b.equals(xVar.f4291b) || !C2600e.e((Object) null, (Object) null) || !C2600e.e(this.f4292c, xVar.f4292c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4290a, this.f4291b, null, this.f4292c});
    }
}
