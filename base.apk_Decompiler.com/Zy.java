package com.google.android.gms.internal.ads;

import java.util.Objects;
import n.C2477s;

public final class Zy {

    /* renamed from: a  reason: collision with root package name */
    public final Class f13125a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f13126b;

    public /* synthetic */ Zy(Class cls, Class cls2) {
        this.f13125a = cls;
        this.f13126b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Zy)) {
            return false;
        }
        Zy zy = (Zy) obj;
        if (!zy.f13125a.equals(this.f13125a) || !zy.f13126b.equals(this.f13126b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f13125a, this.f13126b});
    }

    public final String toString() {
        return C2477s.e(this.f13125a.getSimpleName(), " with serialization type: ", this.f13126b.getSimpleName());
    }
}
