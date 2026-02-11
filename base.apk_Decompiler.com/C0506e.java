package a5;

import java.util.ConcurrentModificationException;
import java.util.Map;
import n5.h;
import o5.C2564a;

/* renamed from: a5.e  reason: case insensitive filesystem */
public final class C0506e implements Map.Entry, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public final C0507f f7266r;

    /* renamed from: s  reason: collision with root package name */
    public final int f7267s;

    /* renamed from: t  reason: collision with root package name */
    public final int f7268t;

    public C0506e(C0507f fVar, int i6) {
        h.e("map", fVar);
        this.f7266r = fVar;
        this.f7267s = i6;
        this.f7268t = fVar.f7280y;
    }

    public final void a() {
        if (this.f7266r.f7280y != this.f7268t) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!h.a(entry.getKey(), getKey()) || !h.a(entry.getValue(), getValue())) {
            return false;
        }
        return true;
    }

    public final Object getKey() {
        a();
        return this.f7266r.f7273r[this.f7267s];
    }

    public final Object getValue() {
        a();
        Object[] objArr = this.f7266r.f7274s;
        h.b(objArr);
        return objArr[this.f7267s];
    }

    public final int hashCode() {
        int i6;
        Object key = getKey();
        int i7 = 0;
        if (key != null) {
            i6 = key.hashCode();
        } else {
            i6 = 0;
        }
        Object value = getValue();
        if (value != null) {
            i7 = value.hashCode();
        }
        return i6 ^ i7;
    }

    public final Object setValue(Object obj) {
        a();
        C0507f fVar = this.f7266r;
        fVar.b();
        Object[] objArr = fVar.f7274s;
        if (objArr == null) {
            int length = fVar.f7273r.length;
            if (length >= 0) {
                objArr = new Object[length];
                fVar.f7274s = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        int i6 = this.f7267s;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
