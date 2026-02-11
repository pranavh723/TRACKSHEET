package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

public final class Iu extends C1792uu implements Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final Object f10370r;

    /* renamed from: s  reason: collision with root package name */
    public final List f10371s;

    public Iu(Object obj, List list) {
        this.f10370r = obj;
        this.f10371s = list;
    }

    public final Object getKey() {
        return this.f10370r;
    }

    public final Object getValue() {
        return this.f10371s;
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
