package com.google.android.gms.internal.ads;

import A.d;
import androidx.glance.appwidget.protobuf.C0571d;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.wB  reason: case insensitive filesystem */
public abstract class C1854wB implements Cloneable {

    /* renamed from: r  reason: collision with root package name */
    public final C1942yB f17337r;

    /* renamed from: s  reason: collision with root package name */
    public C1942yB f17338s;

    public C1854wB(C1942yB yBVar) {
        this.f17337r = yBVar;
        if (!yBVar.r()) {
            this.f17338s = yBVar.n();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void e(int i6, List list) {
        String h6 = d.h(list.size() - i6, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size >= i6) {
                list.remove(size);
            } else {
                throw new NullPointerException(h6);
            }
        }
    }

    public final void a(byte[] bArr, C1634rB rBVar) {
        int length = bArr.length;
        d();
        try {
            YB.f12805c.a(this.f17338s.getClass()).h(this.f17338s, bArr, 0, length, new C0571d(rBVar));
        } catch (IB e4) {
            throw e4;
        } catch (IndexOutOfBoundsException unused) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IOException e6) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e6);
        }
    }

    public final C1942yB b() {
        C1942yB c2 = c();
        c2.getClass();
        if (C1942yB.v(c2, true)) {
            return c2;
        }
        throw new C1154gC();
    }

    public final C1942yB c() {
        if (!this.f17338s.r()) {
            return this.f17338s;
        }
        C1942yB yBVar = this.f17338s;
        yBVar.getClass();
        YB.f12805c.a(yBVar.getClass()).a(yBVar);
        yBVar.j();
        return this.f17338s;
    }

    public final Object clone() {
        C1854wB wBVar = (C1854wB) this.f17337r.s(5, (C1942yB) null);
        wBVar.f17338s = c();
        return wBVar;
    }

    public final void d() {
        if (!this.f17338s.r()) {
            C1942yB n6 = this.f17337r.n();
            YB.f12805c.a(n6.getClass()).c(n6, this.f17338s);
            this.f17338s = n6;
        }
    }
}
