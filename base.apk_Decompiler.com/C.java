package N3;

import Q3.C0372j;
import java.util.Objects;

public final class C extends D {

    /* renamed from: a  reason: collision with root package name */
    public final C0247u f3383a;

    /* renamed from: b  reason: collision with root package name */
    public final C0372j f3384b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3385c;

    public C(C0247u uVar, C0372j jVar, Object obj) {
        this.f3383a = uVar;
        this.f3384b = jVar;
        this.f3385c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C.class == obj.getClass()) {
            C c2 = (C) obj;
            if (this.f3384b != c2.f3384b || !Objects.equals(this.f3383a, c2.f3383a) || !Objects.equals(this.f3385c, c2.f3385c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8 = 0;
        C0247u uVar = this.f3383a;
        if (uVar != null) {
            i6 = uVar.f3537a.hashCode();
        } else {
            i6 = 0;
        }
        int i9 = i6 * 31;
        C0372j jVar = this.f3384b;
        if (jVar != null) {
            i7 = jVar.hashCode();
        } else {
            i7 = 0;
        }
        int i10 = (i9 + i7) * 31;
        Object obj = this.f3385c;
        if (obj != null) {
            i8 = obj.hashCode();
        }
        return i10 + i8;
    }
}
