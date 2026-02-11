package com.google.android.gms.internal.ads;

import M1.C0175y0;
import Q1.j;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.Ve  reason: case insensitive filesystem */
public final /* synthetic */ class C0844Ve implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0851We f12428r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f12429s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f12430t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f12431u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ boolean f12432v;

    public /* synthetic */ C0844Ve(C0851We we, int i6, int i7, boolean z3, boolean z6) {
        this.f12428r = we;
        this.f12429s = i6;
        this.f12430t = i7;
        this.f12431u = z3;
        this.f12432v = z6;
    }

    public final void run() {
        boolean z3;
        int i6;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        C0175y0 y0Var;
        C0175y0 y0Var2;
        C0175y0 y0Var3;
        C0851We we = this.f12428r;
        int i7 = this.f12429s;
        int i8 = this.f12430t;
        boolean z10 = this.f12431u;
        boolean z11 = this.f12432v;
        synchronized (we.f12594s) {
            try {
                boolean z12 = we.f12599x;
                boolean z13 = false;
                if (z12 || i8 != 1) {
                    i6 = i8;
                    z3 = false;
                } else {
                    i8 = 1;
                    i6 = 1;
                    z3 = true;
                }
                if (i7 != i8) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6 || i6 != 1) {
                    z7 = false;
                } else {
                    z7 = true;
                    i6 = 1;
                }
                if (!z6 || i6 != 2) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                if (!z6 || i6 != 3) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (z12 || z3) {
                    z13 = true;
                }
                we.f12599x = z13;
                if (z3) {
                    C0175y0 y0Var4 = we.f12598w;
                    if (y0Var4 != null) {
                        y0Var4.d();
                    }
                }
                if (z7 && (y0Var3 = we.f12598w) != null) {
                    y0Var3.U2(y0Var3.R(), 2);
                }
                if (z8 && (y0Var2 = we.f12598w) != null) {
                    y0Var2.f();
                }
                if (z9) {
                    C0175y0 y0Var5 = we.f12598w;
                    if (y0Var5 != null) {
                        y0Var5.b();
                    }
                    we.f12593r.F();
                }
                if (!(z10 == z11 || (y0Var = we.f12598w) == null)) {
                    Parcel R6 = y0Var.R();
                    ClassLoader classLoader = F5.f9578a;
                    R6.writeInt(z11 ? 1 : 0);
                    y0Var.U2(R6, 5);
                }
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
