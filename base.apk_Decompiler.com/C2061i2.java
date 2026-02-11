package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.i2  reason: case insensitive filesystem */
public abstract class C2061i2 implements Cloneable {

    /* renamed from: r  reason: collision with root package name */
    public final C2066j2 f18456r;

    /* renamed from: s  reason: collision with root package name */
    public C2066j2 f18457s;

    public C2061i2(C2066j2 j2Var) {
        this.f18456r = j2Var;
        if (!j2Var.e()) {
            this.f18457s = (C2066j2) j2Var.o(4);
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void a(int i6, List list) {
        int size = list.size() - i6;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String sb2 = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 >= i6) {
                list.remove(size2);
            } else {
                throw new NullPointerException(sb2);
            }
        }
    }

    public final void b() {
        if (!this.f18457s.e()) {
            C2066j2 j2Var = (C2066j2) this.f18456r.o(4);
            H2.f18146c.a(j2Var.getClass()).f(j2Var, this.f18457s);
            this.f18457s = j2Var;
        }
    }

    /* renamed from: c */
    public final C2061i2 clone() {
        C2061i2 i2Var = (C2061i2) this.f18456r.o(5);
        i2Var.f18457s = d();
        return i2Var;
    }

    public final C2066j2 d() {
        if (!this.f18457s.e()) {
            return this.f18457s;
        }
        this.f18457s.g();
        return this.f18457s;
    }

    public final C2066j2 e() {
        C2066j2 d6 = d();
        d6.getClass();
        boolean z3 = true;
        byte byteValue = ((Byte) d6.o(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z3 = false;
            } else {
                z3 = H2.f18146c.a(d6.getClass()).i(d6);
                d6.o(2);
            }
        }
        if (z3) {
            return d6;
        }
        throw new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void f(C2066j2 j2Var) {
        C2066j2 j2Var2 = this.f18456r;
        if (!j2Var2.equals(j2Var)) {
            if (!this.f18457s.e()) {
                C2066j2 j2Var3 = (C2066j2) j2Var2.o(4);
                H2.f18146c.a(j2Var3.getClass()).f(j2Var3, this.f18457s);
                this.f18457s = j2Var3;
            }
            C2066j2 j2Var4 = this.f18457s;
            H2.f18146c.a(j2Var4.getClass()).f(j2Var4, j2Var);
        }
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [androidx.glance.appwidget.protobuf.d, java.lang.Object] */
    public final void g(byte[] bArr, int i6, C2031c2 c2Var) {
        if (!this.f18457s.e()) {
            C2066j2 j2Var = (C2066j2) this.f18456r.o(4);
            H2.f18146c.a(j2Var.getClass()).f(j2Var, this.f18457s);
            this.f18457s = j2Var;
        }
        try {
            K2 a6 = H2.f18146c.a(this.f18457s.getClass());
            C2066j2 j2Var2 = this.f18457s;
            ? obj = new Object();
            c2Var.getClass();
            a6.b(j2Var2, bArr, 0, i6, obj);
        } catch (C2110s2 e4) {
            throw e4;
        } catch (IndexOutOfBoundsException unused) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IOException e6) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e6);
        }
    }
}
