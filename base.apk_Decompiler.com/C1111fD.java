package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.fD  reason: case insensitive filesystem */
public abstract class C1111fD implements Iterator, Closeable {

    /* renamed from: x  reason: collision with root package name */
    public static final W3 f14119x = new W3("eof ", 1);

    /* renamed from: r  reason: collision with root package name */
    public R3 f14120r;

    /* renamed from: s  reason: collision with root package name */
    public C1075ee f14121s;

    /* renamed from: t  reason: collision with root package name */
    public T3 f14122t = null;

    /* renamed from: u  reason: collision with root package name */
    public long f14123u = 0;

    /* renamed from: v  reason: collision with root package name */
    public long f14124v = 0;

    /* renamed from: w  reason: collision with root package name */
    public final ArrayList f14125w = new ArrayList();

    static {
        J7.x(C1111fD.class);
    }

    /* renamed from: b */
    public final T3 next() {
        T3 a6;
        T3 t32 = this.f14122t;
        if (t32 == null || t32 == f14119x) {
            C1075ee eeVar = this.f14121s;
            if (eeVar == null || this.f14123u >= this.f14124v) {
                this.f14122t = f14119x;
                throw new NoSuchElementException();
            }
            try {
                synchronized (eeVar) {
                    this.f14121s.f14020r.position((int) this.f14123u);
                    a6 = this.f14120r.a(this.f14121s, this);
                    this.f14123u = this.f14121s.b();
                }
                return a6;
            } catch (EOFException unused) {
                throw new NoSuchElementException();
            } catch (IOException unused2) {
                throw new NoSuchElementException();
            }
        } else {
            this.f14122t = null;
            return t32;
        }
    }

    public void close() {
    }

    public final boolean hasNext() {
        T3 t32 = this.f14122t;
        W3 w32 = f14119x;
        if (t32 == w32) {
            return false;
        }
        if (t32 != null) {
            return true;
        }
        try {
            this.f14122t = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f14122t = w32;
            return false;
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f14125w;
            if (i6 < arrayList.size()) {
                if (i6 > 0) {
                    sb.append(";");
                }
                sb.append(((T3) arrayList.get(i6)).toString());
                i6++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
