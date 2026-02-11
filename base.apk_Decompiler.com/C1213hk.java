package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0173x0;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p2.C2573a;
import p2.C2574b;
import s.j;

/* renamed from: com.google.android.gms.internal.ads.hk  reason: case insensitive filesystem */
public final class C1213hk extends E5 implements W8 {

    /* renamed from: r  reason: collision with root package name */
    public final Context f14431r;

    /* renamed from: s  reason: collision with root package name */
    public final C1562pj f14432s;

    /* renamed from: t  reason: collision with root package name */
    public C1913xj f14433t;

    /* renamed from: u  reason: collision with root package name */
    public C1386lj f14434u;

    public C1213hk(Context context, C1562pj pjVar, C1913xj xjVar, C1386lj ljVar) {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        this.f14431r = context;
        this.f14432s = pjVar;
        this.f14433t = xjVar;
        this.f14434u = ljVar;
    }

    public final boolean M(C2573a aVar) {
        C1913xj xjVar;
        Object j22 = C2574b.j2(aVar);
        if (!(j22 instanceof ViewGroup) || (xjVar = this.f14433t) == null || !xjVar.c((ViewGroup) j22, true)) {
            return false;
        }
        this.f14432s.m().z(new Sn(19, this));
        return true;
    }

    /* JADX WARNING: type inference failed for: r8v19, types: [java.util.Map, s.j] */
    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        j jVar;
        j jVar2;
        List list;
        j jVar3;
        j jVar4;
        C1386lj ljVar;
        String str;
        J8 j8;
        J8 j82 = null;
        int i7 = 0;
        switch (i6) {
            case 1:
                String readString = parcel.readString();
                F5.b(parcel);
                C1562pj pjVar = this.f14432s;
                synchronized (pjVar) {
                    jVar = pjVar.f15952w;
                }
                parcel2.writeNoException();
                parcel2.writeString((String) jVar.get(readString));
                return true;
            case 2:
                String readString2 = parcel.readString();
                F5.b(parcel);
                C1562pj pjVar2 = this.f14432s;
                synchronized (pjVar2) {
                    jVar2 = pjVar2.f15951v;
                }
                parcel2.writeNoException();
                F5.e(parcel2, (L8) jVar2.get(readString2));
                return true;
            case 3:
                C1562pj pjVar3 = this.f14432s;
                try {
                    synchronized (pjVar3) {
                        jVar3 = pjVar3.f15951v;
                    }
                    synchronized (pjVar3) {
                        jVar4 = pjVar3.f15952w;
                    }
                    String[] strArr = new String[(jVar3.f21306t + jVar4.f21306t)];
                    int i8 = 0;
                    for (int i9 = 0; i9 < jVar3.f21306t; i9++) {
                        strArr[i8] = (String) jVar3.f(i9);
                        i8++;
                    }
                    while (i7 < jVar4.f21306t) {
                        strArr[i8] = (String) jVar4.f(i7);
                        i8++;
                        i7++;
                    }
                    list = Arrays.asList(strArr);
                } catch (NullPointerException e4) {
                    m.f2706B.f2714g.h("InternalNativeCustomTemplateAdShim.getAvailableAssetNames", e4);
                    list = new ArrayList();
                }
                parcel2.writeNoException();
                parcel2.writeStringList(list);
                break;
            case 4:
                String a6 = this.f14432s.a();
                parcel2.writeNoException();
                parcel2.writeString(a6);
                return true;
            case 5:
                String readString3 = parcel.readString();
                F5.b(parcel);
                C1386lj ljVar2 = this.f14434u;
                if (ljVar2 != null) {
                    synchronized (ljVar2) {
                        ljVar2.f15086l.Y(readString3);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                C1386lj ljVar3 = this.f14434u;
                if (ljVar3 != null) {
                    synchronized (ljVar3) {
                        if (!ljVar3.f15097w) {
                            ljVar3.f15086l.B();
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 7:
                C0173x0 i10 = this.f14432s.i();
                parcel2.writeNoException();
                F5.e(parcel2, i10);
                return true;
            case 8:
                C1386lj ljVar4 = this.f14434u;
                if (ljVar4 != null) {
                    ljVar4.q();
                }
                this.f14434u = null;
                this.f14433t = null;
                parcel2.writeNoException();
                return true;
            case 9:
                C2573a g6 = g();
                parcel2.writeNoException();
                F5.e(parcel2, g6);
                return true;
            case 10:
                C2573a L12 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                boolean M6 = M(L12);
                parcel2.writeNoException();
                parcel2.writeInt(M6 ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                ClassLoader classLoader = F5.f9578a;
                parcel2.writeStrongBinder((IBinder) null);
                return true;
            case 12:
                C1386lj ljVar5 = this.f14434u;
                if (ljVar5 == null || ljVar5.f15088n.c()) {
                    C1562pj pjVar4 = this.f14432s;
                    if (pjVar4.l() != null && pjVar4.m() == null) {
                        i7 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = F5.f9578a;
                parcel2.writeInt(i7);
                return true;
            case 13:
                C1562pj pjVar5 = this.f14432s;
                Mm o6 = pjVar5.o();
                if (o6 != null) {
                    Fi fi = m.f2706B.f2729w;
                    C1133fs fsVar = o6.f10849a;
                    fi.getClass();
                    Fi.n(fsVar);
                    if (pjVar5.l() != null) {
                        pjVar5.l().a("onSdkLoaded", new j(0));
                    }
                    i7 = 1;
                } else {
                    Q1.j.i("Trying to start OMID session before creation.");
                }
                parcel2.writeNoException();
                ClassLoader classLoader3 = F5.f9578a;
                parcel2.writeInt(i7);
                return true;
            case 14:
                C2573a L13 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                Object j22 = C2574b.j2(L13);
                if (!(!(j22 instanceof View) || this.f14432s.o() == null || (ljVar = this.f14434u) == null)) {
                    ljVar.e((View) j22);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                try {
                    C1562pj pjVar6 = this.f14432s;
                    synchronized (pjVar6) {
                        str = pjVar6.f15954y;
                    }
                    if (Objects.equals(str, "Google")) {
                        Q1.j.i("Illegal argument specified for omid partner name.");
                    } else if (TextUtils.isEmpty(str)) {
                        Q1.j.i("Not starting OMID session. OM partner name has not been configured.");
                    } else {
                        C1386lj ljVar6 = this.f14434u;
                        if (ljVar6 != null) {
                            ljVar6.r(str, false);
                        }
                    }
                } catch (NullPointerException e6) {
                    m.f2706B.f2714g.h("InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement", e6);
                }
                parcel2.writeNoException();
                break;
            case 16:
                try {
                    C1474nj njVar = this.f14434u.f15082C;
                    synchronized (njVar) {
                        j8 = njVar.f15420a;
                    }
                    j82 = j8;
                } catch (NullPointerException e7) {
                    m.f2706B.f2714g.h("InternalNativeCustomTemplateAdShim.getMediaContent", e7);
                }
                parcel2.writeNoException();
                F5.e(parcel2, j82);
                break;
            case 17:
                C2573a L14 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                boolean h02 = h0(L14);
                parcel2.writeNoException();
                parcel2.writeInt(h02 ? 1 : 0);
                return true;
            default:
                return false;
        }
        return true;
    }

    public final String d() {
        return this.f14432s.a();
    }

    public final C2573a g() {
        return new C2574b(this.f14431r);
    }

    public final boolean h0(C2573a aVar) {
        C1913xj xjVar;
        C0767Ke ke;
        Object j22 = C2574b.j2(aVar);
        if (!(j22 instanceof ViewGroup) || (xjVar = this.f14433t) == null || !xjVar.c((ViewGroup) j22, false)) {
            return false;
        }
        C1562pj pjVar = this.f14432s;
        synchronized (pjVar) {
            ke = pjVar.j;
        }
        ke.z(new Sn(19, this));
        return true;
    }
}
