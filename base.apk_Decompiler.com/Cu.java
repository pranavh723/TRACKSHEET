package com.google.android.gms.internal.ads;

import java.util.Comparator;

public final class Cu extends Eu {
    public static final Eu f(int i6) {
        if (i6 < 0) {
            return Eu.f9547b;
        }
        return i6 > 0 ? Eu.f9548c : Eu.f9546a;
    }

    public final int a() {
        return 0;
    }

    public final Eu b(int i6, int i7) {
        return f(Integer.compare(i6, i7));
    }

    public final Eu c(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    public final Eu d(boolean z3, boolean z6) {
        return f(Boolean.compare(z3, z6));
    }

    public final Eu e(boolean z3, boolean z6) {
        return f(Boolean.compare(z6, z3));
    }
}
