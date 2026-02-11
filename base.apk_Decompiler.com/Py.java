package com.google.android.gms.internal.ads;

import java.util.Objects;
import n.C2477s;

public final class Py {

    /* renamed from: a  reason: collision with root package name */
    public final Class f11448a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f11449b;

    public /* synthetic */ Py(Class cls, Class cls2) {
        this.f11448a = cls;
        this.f11449b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Py)) {
            return false;
        }
        Py py = (Py) obj;
        if (!py.f11448a.equals(this.f11448a) || !py.f11449b.equals(this.f11449b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f11448a, this.f11449b});
    }

    public final String toString() {
        return C2477s.e(this.f11448a.getSimpleName(), " with primitive type: ", this.f11449b.getSimpleName());
    }
}
