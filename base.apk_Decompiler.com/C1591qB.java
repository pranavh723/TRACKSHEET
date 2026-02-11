package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0522l;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.qB  reason: case insensitive filesystem */
public abstract class C1591qB extends I7 {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f16053d = Logger.getLogger(C1591qB.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f16054e = C1460nC.f15355e;

    /* renamed from: c  reason: collision with root package name */
    public Wt f16055c;

    public static int U(String str) {
        int i6;
        try {
            i6 = C1548pC.c(str);
        } catch (C1504oC unused) {
            i6 = str.getBytes(GB.f9722a).length;
        }
        return V(i6) + i6;
    }

    public static int V(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int W(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void X(String str, C1504oC oCVar) {
        f16053d.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", oCVar);
        byte[] bytes = str.getBytes(GB.f9722a);
        try {
            int length = bytes.length;
            l0(length);
            p(bytes, 0, length);
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(e4);
        }
    }

    public abstract void Y(byte b6);

    public abstract void Z(int i6, boolean z3);

    public abstract void a0(int i6, C1283jB jBVar);

    public abstract void b0(int i6, int i7);

    public abstract void c0(int i6);

    public abstract void d0(long j, int i6);

    public abstract void e0(long j);

    public abstract void f0(int i6, int i7);

    public abstract void g0(int i6);

    public abstract void h0(int i6, C0976cB cBVar, C1066eC eCVar);

    public abstract void i0(int i6, String str);

    public abstract void j0(int i6, int i7);

    public abstract void k0(int i6, int i7);

    public abstract void l0(int i6);

    public abstract void m0(long j, int i6);

    public abstract void n0(long j);
}
