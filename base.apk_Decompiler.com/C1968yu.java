package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.yu  reason: case insensitive filesystem */
public final class C1968yu extends AbstractSet {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f17905r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Au f17906s;

    public /* synthetic */ C1968yu(Au au, int i6) {
        this.f17905r = i6;
        this.f17906s = au;
    }

    public final void clear() {
        switch (this.f17905r) {
            case 0:
                this.f17906s.clear();
                return;
            default:
                this.f17906s.clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.f17905r) {
            case 0:
                Au au = this.f17906s;
                Map d6 = au.d();
                if (d6 != null) {
                    return d6.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int h6 = au.h(entry.getKey());
                    if (h6 != -1 && J7.r(au.c()[h6], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f17906s.containsKey(obj);
        }
    }

    public final Iterator iterator() {
        switch (this.f17905r) {
            case 0:
                Au au = this.f17906s;
                Map d6 = au.d();
                if (d6 != null) {
                    return d6.entrySet().iterator();
                }
                return new C1924xu(au, 1);
            default:
                Au au2 = this.f17906s;
                Map d7 = au2.d();
                if (d7 != null) {
                    return d7.keySet().iterator();
                }
                return new C1924xu(au2, 0);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.f17905r) {
            case 0:
                Au au = this.f17906s;
                Map d6 = au.d();
                if (d6 != null) {
                    return d6.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!au.f()) {
                        int g6 = au.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = au.f8912r;
                        Objects.requireNonNull(obj2);
                        int w6 = J7.w(key, value, g6, obj2, au.a(), au.b(), au.c());
                        if (w6 != -1) {
                            au.e(w6, g6);
                            au.f8917w--;
                            au.f8916v += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Au au2 = this.f17906s;
                Map d7 = au2.d();
                if (d7 != null) {
                    return d7.keySet().remove(obj);
                }
                if (au2.j(obj) == Au.f8911A) {
                    return false;
                }
                return true;
        }
    }

    public final int size() {
        switch (this.f17905r) {
            case 0:
                return this.f17906s.size();
            default:
                return this.f17906s.size();
        }
    }
}
