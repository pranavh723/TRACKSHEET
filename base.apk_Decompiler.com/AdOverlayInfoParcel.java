package com.google.android.gms.ads.internal.overlay;

import B2.C0025e;
import L1.f;
import M1.C0127a;
import M1.r;
import O1.c;
import O1.e;
import O1.k;
import O1.l;
import O1.m;
import Q1.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.ads.Ah;
import com.google.android.gms.internal.ads.C0722Eb;
import com.google.android.gms.internal.ads.C0724Ed;
import com.google.android.gms.internal.ads.C0767Ke;
import com.google.android.gms.internal.ads.C0781Me;
import com.google.android.gms.internal.ads.C0816Re;
import com.google.android.gms.internal.ads.C1501o9;
import com.google.android.gms.internal.ads.C1545p9;
import com.google.android.gms.internal.ads.Ci;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.Dl;
import com.google.android.gms.internal.ads.Em;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.Pi;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p2.C2574b;

public final class AdOverlayInfoParcel extends C2371a implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new C0025e(20);

    /* renamed from: P  reason: collision with root package name */
    public static final AtomicLong f8633P = new AtomicLong(0);

    /* renamed from: Q  reason: collision with root package name */
    public static final ConcurrentHashMap f8634Q = new ConcurrentHashMap();

    /* renamed from: A  reason: collision with root package name */
    public final int f8635A;

    /* renamed from: B  reason: collision with root package name */
    public final int f8636B;

    /* renamed from: C  reason: collision with root package name */
    public final String f8637C;

    /* renamed from: D  reason: collision with root package name */
    public final a f8638D;
    public final String E;

    /* renamed from: F  reason: collision with root package name */
    public final f f8639F;

    /* renamed from: G  reason: collision with root package name */
    public final C1501o9 f8640G;

    /* renamed from: H  reason: collision with root package name */
    public final String f8641H;
    public final String I;

    /* renamed from: J  reason: collision with root package name */
    public final String f8642J;

    /* renamed from: K  reason: collision with root package name */
    public final Ah f8643K;

    /* renamed from: L  reason: collision with root package name */
    public final Ci f8644L;

    /* renamed from: M  reason: collision with root package name */
    public final C0722Eb f8645M;

    /* renamed from: N  reason: collision with root package name */
    public final boolean f8646N;

    /* renamed from: O  reason: collision with root package name */
    public final long f8647O;

    /* renamed from: r  reason: collision with root package name */
    public final e f8648r;

    /* renamed from: s  reason: collision with root package name */
    public final C0127a f8649s;

    /* renamed from: t  reason: collision with root package name */
    public final m f8650t;

    /* renamed from: u  reason: collision with root package name */
    public final C0767Ke f8651u;

    /* renamed from: v  reason: collision with root package name */
    public final C1545p9 f8652v;

    /* renamed from: w  reason: collision with root package name */
    public final String f8653w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f8654x;

    /* renamed from: y  reason: collision with root package name */
    public final String f8655y;

    /* renamed from: z  reason: collision with root package name */
    public final c f8656z;

    public AdOverlayInfoParcel(C0127a aVar, m mVar, c cVar, C0816Re re, boolean z3, int i6, a aVar2, Ci ci, Em em) {
        this.f8648r = null;
        this.f8649s = aVar;
        this.f8650t = mVar;
        this.f8651u = re;
        this.f8640G = null;
        this.f8652v = null;
        this.f8653w = null;
        this.f8654x = z3;
        this.f8655y = null;
        this.f8656z = cVar;
        this.f8635A = i6;
        this.f8636B = 2;
        this.f8637C = null;
        this.f8638D = aVar2;
        this.E = null;
        this.f8639F = null;
        this.f8641H = null;
        this.I = null;
        this.f8642J = null;
        this.f8643K = null;
        this.f8644L = ci;
        this.f8645M = em;
        this.f8646N = false;
        this.f8647O = f8633P.getAndIncrement();
    }

    public static AdOverlayInfoParcel b(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception e4) {
            if (!((Boolean) r.f3035d.f3038c.a(H7.Bc)).booleanValue()) {
                return null;
            }
            L1.m.f2706B.f2714g.h("AdOverlayInfoParcel.getFromIntent", e4);
            return null;
        }
    }

    public static final C2574b c(Object obj) {
        if (((Boolean) r.f3035d.f3038c.a(H7.Bc)).booleanValue()) {
            return null;
        }
        return new C2574b(obj);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        Parcel parcel2 = parcel;
        int i7 = i6;
        int R6 = E1.R(parcel2, 20293);
        E1.K(parcel2, 2, this.f8648r, i7);
        E1.I(parcel2, 3, c(this.f8649s));
        E1.I(parcel2, 4, c(this.f8650t));
        E1.I(parcel2, 5, c(this.f8651u));
        E1.I(parcel2, 6, c(this.f8652v));
        E1.L(parcel2, 7, this.f8653w);
        E1.V(parcel2, 8, 4);
        parcel2.writeInt(this.f8654x ? 1 : 0);
        E1.L(parcel2, 9, this.f8655y);
        E1.I(parcel2, 10, c(this.f8656z));
        E1.V(parcel2, 11, 4);
        parcel2.writeInt(this.f8635A);
        E1.V(parcel2, 12, 4);
        parcel2.writeInt(this.f8636B);
        E1.L(parcel2, 13, this.f8637C);
        E1.K(parcel2, 14, this.f8638D, i7);
        E1.L(parcel2, 16, this.E);
        E1.K(parcel2, 17, this.f8639F, i7);
        E1.I(parcel2, 18, c(this.f8640G));
        E1.L(parcel2, 19, this.f8641H);
        E1.L(parcel2, 24, this.I);
        E1.L(parcel2, 25, this.f8642J);
        E1.I(parcel2, 26, c(this.f8643K));
        E1.I(parcel2, 27, c(this.f8644L));
        E1.I(parcel2, 28, c(this.f8645M));
        E1.V(parcel2, 29, 4);
        parcel2.writeInt(this.f8646N ? 1 : 0);
        E1.V(parcel2, 30, 8);
        long j = this.f8647O;
        parcel2.writeLong(j);
        E1.T(parcel2, R6);
        D7 d7 = H7.Bc;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            ScheduledFuture schedule = C0724Ed.f9484d.schedule(new l(j), (long) ((Integer) rVar.f3038c.a(H7.Dc)).intValue(), TimeUnit.SECONDS);
            f8634Q.put(Long.valueOf(j), new k(this.f8649s, this.f8650t, this.f8651u, this.f8640G, this.f8652v, this.f8656z, this.f8643K, this.f8644L, this.f8645M, schedule));
        }
    }

    public AdOverlayInfoParcel(C0127a aVar, C0781Me me, C1501o9 o9Var, C1545p9 p9Var, c cVar, C0816Re re, boolean z3, int i6, String str, a aVar2, Ci ci, Em em, boolean z6) {
        this.f8648r = null;
        this.f8649s = aVar;
        this.f8650t = me;
        this.f8651u = re;
        this.f8640G = o9Var;
        this.f8652v = p9Var;
        this.f8653w = null;
        this.f8654x = z3;
        this.f8655y = null;
        this.f8656z = cVar;
        this.f8635A = i6;
        this.f8636B = 3;
        this.f8637C = str;
        this.f8638D = aVar2;
        this.E = null;
        this.f8639F = null;
        this.f8641H = null;
        this.I = null;
        this.f8642J = null;
        this.f8643K = null;
        this.f8644L = ci;
        this.f8645M = em;
        this.f8646N = z6;
        this.f8647O = f8633P.getAndIncrement();
    }

    public AdOverlayInfoParcel(C0127a aVar, C0781Me me, C1501o9 o9Var, C1545p9 p9Var, c cVar, C0816Re re, boolean z3, int i6, String str, String str2, a aVar2, Ci ci, Em em) {
        this.f8648r = null;
        this.f8649s = aVar;
        this.f8650t = me;
        this.f8651u = re;
        this.f8640G = o9Var;
        this.f8652v = p9Var;
        this.f8653w = str2;
        this.f8654x = z3;
        this.f8655y = str;
        this.f8656z = cVar;
        this.f8635A = i6;
        this.f8636B = 3;
        this.f8637C = null;
        this.f8638D = aVar2;
        this.E = null;
        this.f8639F = null;
        this.f8641H = null;
        this.I = null;
        this.f8642J = null;
        this.f8643K = null;
        this.f8644L = ci;
        this.f8645M = em;
        this.f8646N = false;
        this.f8647O = f8633P.getAndIncrement();
    }

    public AdOverlayInfoParcel(e eVar, C0127a aVar, m mVar, c cVar, a aVar2, C0816Re re, Ci ci, String str) {
        this.f8648r = eVar;
        this.f8649s = aVar;
        this.f8650t = mVar;
        this.f8651u = re;
        this.f8640G = null;
        this.f8652v = null;
        this.f8653w = null;
        this.f8654x = false;
        this.f8655y = null;
        this.f8656z = cVar;
        this.f8635A = -1;
        this.f8636B = 4;
        this.f8637C = null;
        this.f8638D = aVar2;
        this.E = null;
        this.f8639F = null;
        this.f8641H = str;
        this.I = null;
        this.f8642J = null;
        this.f8643K = null;
        this.f8644L = ci;
        this.f8645M = null;
        this.f8646N = false;
        this.f8647O = f8633P.getAndIncrement();
    }

    public AdOverlayInfoParcel(e eVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z3, String str2, IBinder iBinder5, int i6, int i7, String str3, a aVar, String str4, f fVar, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z6, long j) {
        this.f8648r = eVar;
        this.f8653w = str;
        this.f8654x = z3;
        this.f8655y = str2;
        this.f8635A = i6;
        this.f8636B = i7;
        this.f8637C = str3;
        this.f8638D = aVar;
        this.E = str4;
        this.f8639F = fVar;
        this.f8641H = str5;
        this.I = str6;
        this.f8642J = str7;
        this.f8646N = z6;
        long j5 = j;
        this.f8647O = j5;
        if (((Boolean) r.f3035d.f3038c.a(H7.Bc)).booleanValue()) {
            k kVar = (k) f8634Q.remove(Long.valueOf(j5));
            if (kVar != null) {
                this.f8649s = kVar.f3618a;
                this.f8650t = kVar.f3619b;
                this.f8651u = kVar.f3620c;
                this.f8640G = kVar.f3621d;
                this.f8652v = kVar.f3622e;
                this.f8643K = kVar.f3624g;
                this.f8644L = kVar.f3625h;
                this.f8645M = kVar.f3626i;
                this.f8656z = kVar.f3623f;
                kVar.j.cancel(false);
                return;
            }
            throw new NullPointerException("AdOverlayObjects is null");
        }
        this.f8649s = (C0127a) C2574b.j2(C2574b.L1(iBinder));
        this.f8650t = (m) C2574b.j2(C2574b.L1(iBinder2));
        this.f8651u = (C0767Ke) C2574b.j2(C2574b.L1(iBinder3));
        this.f8640G = (C1501o9) C2574b.j2(C2574b.L1(iBinder6));
        this.f8652v = (C1545p9) C2574b.j2(C2574b.L1(iBinder4));
        this.f8656z = (c) C2574b.j2(C2574b.L1(iBinder5));
        this.f8643K = (Ah) C2574b.j2(C2574b.L1(iBinder7));
        this.f8644L = (Ci) C2574b.j2(C2574b.L1(iBinder8));
        this.f8645M = (C0722Eb) C2574b.j2(C2574b.L1(iBinder9));
    }

    public AdOverlayInfoParcel(C0816Re re, a aVar, String str, String str2, C0722Eb eb) {
        this.f8648r = null;
        this.f8649s = null;
        this.f8650t = null;
        this.f8651u = re;
        this.f8640G = null;
        this.f8652v = null;
        this.f8653w = null;
        this.f8654x = false;
        this.f8655y = null;
        this.f8656z = null;
        this.f8635A = 14;
        this.f8636B = 5;
        this.f8637C = null;
        this.f8638D = aVar;
        this.E = null;
        this.f8639F = null;
        this.f8641H = str;
        this.I = str2;
        this.f8642J = null;
        this.f8643K = null;
        this.f8644L = null;
        this.f8645M = eb;
        this.f8646N = false;
        this.f8647O = f8633P.getAndIncrement();
    }

    public AdOverlayInfoParcel(Pi pi, C0767Ke ke, int i6, a aVar, String str, f fVar, String str2, String str3, String str4, Ah ah, Em em, String str5) {
        this.f8648r = null;
        this.f8649s = null;
        this.f8650t = pi;
        this.f8651u = ke;
        this.f8640G = null;
        this.f8652v = null;
        this.f8654x = false;
        if (((Boolean) r.f3035d.f3038c.a(H7.f9908N0)).booleanValue()) {
            this.f8653w = null;
            this.f8655y = null;
        } else {
            this.f8653w = str2;
            this.f8655y = str3;
        }
        this.f8656z = null;
        this.f8635A = i6;
        this.f8636B = 1;
        this.f8637C = null;
        this.f8638D = aVar;
        this.E = str;
        this.f8639F = fVar;
        this.f8641H = str5;
        this.I = null;
        this.f8642J = str4;
        this.f8643K = ah;
        this.f8644L = null;
        this.f8645M = em;
        this.f8646N = false;
        this.f8647O = f8633P.getAndIncrement();
    }

    public AdOverlayInfoParcel(Dl dl, C0767Ke ke, a aVar) {
        this.f8650t = dl;
        this.f8651u = ke;
        this.f8635A = 1;
        this.f8638D = aVar;
        this.f8648r = null;
        this.f8649s = null;
        this.f8640G = null;
        this.f8652v = null;
        this.f8653w = null;
        this.f8654x = false;
        this.f8655y = null;
        this.f8656z = null;
        this.f8636B = 1;
        this.f8637C = null;
        this.E = null;
        this.f8639F = null;
        this.f8641H = null;
        this.I = null;
        this.f8642J = null;
        this.f8643K = null;
        this.f8644L = null;
        this.f8645M = null;
        this.f8646N = false;
        this.f8647O = f8633P.getAndIncrement();
    }
}
