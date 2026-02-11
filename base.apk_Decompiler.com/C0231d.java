package N3;

import java.util.Objects;
import v.C2717e;

/* renamed from: N3.d  reason: case insensitive filesystem */
public abstract class C0231d {

    /* renamed from: a  reason: collision with root package name */
    public final C0247u f3472a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3473b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3474c;

    public C0231d(C0247u uVar, String str) {
        String str2;
        this.f3472a = uVar;
        this.f3473b = str;
        StringBuilder c2 = C2717e.c(str);
        if (uVar == null) {
            str2 = "";
        } else {
            str2 = "_" + uVar;
        }
        c2.append(str2);
        this.f3474c = c2.toString();
    }

    public final String a() {
        C0247u uVar = this.f3472a;
        if (uVar == null) {
            return "";
        }
        return uVar.f3537a.c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0231d)) {
            return false;
        }
        C0231d dVar = (C0231d) obj;
        C0247u uVar = this.f3472a;
        if (uVar == null || dVar.f3472a == null) {
            if (uVar == null && dVar.f3472a == null) {
                return true;
            }
            return false;
        } else if (!this.f3473b.equals(dVar.f3473b) || !a().equals(dVar.a())) {
            return false;
        } else {
            return true;
        }
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f3473b, a()});
    }
}
