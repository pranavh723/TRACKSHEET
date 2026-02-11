package com.google.android.gms.internal.ads;

import L1.m;
import android.os.Parcel;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.ql  reason: case insensitive filesystem */
public final class C1608ql extends E5 implements R9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Object f16141r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f16142s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ long f16143t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C1570pr f16144u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C0731Fd f16145v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C1651rl f16146w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1608ql(long j, C0731Fd fd, C1651rl rlVar, C1570pr prVar, Object obj, String str) {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        this.f16141r = obj;
        this.f16142s = str;
        this.f16143t = j;
        this.f16144u = prVar;
        this.f16145v = fd;
        this.f16146w = rlVar;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 2) {
            c();
        } else if (i6 != 3) {
            return false;
        } else {
            String readString = parcel.readString();
            F5.b(parcel);
            c4(readString);
        }
        parcel2.writeNoException();
        return true;
    }

    public final void c() {
        synchronized (this.f16141r) {
            C1651rl rlVar = this.f16146w;
            String str = this.f16142s;
            m.f2706B.j.getClass();
            rlVar.d(str, (int) (SystemClock.elapsedRealtime() - this.f16143t), "", true);
            this.f16146w.f16293l.c(this.f16142s);
            this.f16146w.f16296o.H(this.f16142s);
            C1789ur urVar = this.f16146w.f16297p;
            C1570pr prVar = this.f16144u;
            prVar.f0(true);
            urVar.b(prVar.m());
            this.f16145v.b(Boolean.TRUE);
        }
    }

    public final void c4(String str) {
        synchronized (this.f16141r) {
            C1651rl rlVar = this.f16146w;
            String str2 = this.f16142s;
            m.f2706B.j.getClass();
            rlVar.d(str2, (int) (SystemClock.elapsedRealtime() - this.f16143t), str, false);
            this.f16146w.f16293l.a(this.f16142s, "error");
            this.f16146w.f16296o.h(this.f16142s, "error");
            C1789ur urVar = this.f16146w.f16297p;
            C1570pr prVar = this.f16144u;
            prVar.C(str);
            prVar.f0(false);
            urVar.b(prVar.m());
            this.f16145v.b(Boolean.FALSE);
        }
    }
}
