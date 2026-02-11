package com.google.android.gms.internal.ads;

import java.util.Objects;
import n.C2477s;

public final class Yy {

    /* renamed from: a  reason: collision with root package name */
    public final Class f12987a;

    /* renamed from: b  reason: collision with root package name */
    public final C0932bB f12988b;

    public /* synthetic */ Yy(Class cls, C0932bB bBVar) {
        this.f12987a = cls;
        this.f12988b = bBVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Yy)) {
            return false;
        }
        Yy yy = (Yy) obj;
        if (!yy.f12987a.equals(this.f12987a) || !yy.f12988b.equals(this.f12988b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f12987a, this.f12988b});
    }

    public final String toString() {
        return C2477s.e(this.f12987a.getSimpleName(), ", object identifier: ", String.valueOf(this.f12988b));
    }
}
