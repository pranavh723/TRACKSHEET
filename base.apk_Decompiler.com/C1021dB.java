package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.dB  reason: case insensitive filesystem */
public abstract class C1021dB extends AbstractList implements FB {

    /* renamed from: r  reason: collision with root package name */
    public boolean f13856r;

    public C1021dB(boolean z3) {
        this.f13856r = z3;
    }

    public final boolean addAll(int i6, Collection collection) {
        b();
        return super.addAll(i6, collection);
    }

    public final void b() {
        if (!this.f13856r) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        b();
        super.clear();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i6 = 0; i6 < size; i6++) {
            if (!get(i6).equals(list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i7 = 0; i7 < size; i7++) {
            i6 = (i6 * 31) + get(i7).hashCode();
        }
        return i6;
    }

    public abstract Object remove(int i6);

    public final boolean remove(Object obj) {
        b();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        b();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        b();
        return super.retainAll(collection);
    }

    public boolean addAll(Collection collection) {
        b();
        return super.addAll(collection);
    }
}
