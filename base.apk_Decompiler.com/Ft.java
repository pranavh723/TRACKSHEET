package com.google.android.gms.internal.ads;

import java.util.function.Predicate;

public final /* synthetic */ class Ft implements Predicate {
    public final boolean test(Object obj) {
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        return !str.trim().isEmpty();
    }
}
