package com.google.android.gms.internal.ads;

import F1.y;
import I1.f;
import M1.C0173x0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.View;
import com.google.ads.mediation.a;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ab  reason: case insensitive filesystem */
public final class C0895ab extends E5 implements C0826Ta {

    /* renamed from: r  reason: collision with root package name */
    public final a f13245r;

    public C0895ab(a aVar) {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        this.f13245r = aVar;
    }

    public final String B() {
        return this.f13245r.f8595a;
    }

    public final boolean D() {
        return this.f13245r.f8606m;
    }

    public final void Y0(C2573a aVar) {
        View view = (View) C2574b.j2(aVar);
        this.f13245r.getClass();
    }

    public final C2573a a() {
        Object obj = this.f13245r.f8604k;
        if (obj == null) {
            return null;
        }
        return new C2574b(obj);
    }

    public final double b() {
        Double d6 = this.f13245r.f8601g;
        if (d6 != null) {
            return d6.doubleValue();
        }
        return -1.0d;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 2:
                String str = this.f13245r.f8595a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 3:
                List z3 = z();
                parcel2.writeNoException();
                parcel2.writeList(z3);
                return true;
            case 4:
                String str2 = this.f13245r.f8597c;
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 5:
                L8 l5 = l();
                parcel2.writeNoException();
                F5.e(parcel2, l5);
                return true;
            case 6:
                String str3 = this.f13245r.f8599e;
                parcel2.writeNoException();
                parcel2.writeString(str3);
                return true;
            case 7:
                String str4 = this.f13245r.f8600f;
                parcel2.writeNoException();
                parcel2.writeString(str4);
                return true;
            case 8:
                double b6 = b();
                parcel2.writeNoException();
                parcel2.writeDouble(b6);
                return true;
            case 9:
                String str5 = this.f13245r.f8602h;
                parcel2.writeNoException();
                parcel2.writeString(str5);
                return true;
            case 10:
                String str6 = this.f13245r.f8603i;
                parcel2.writeNoException();
                parcel2.writeString(str6);
                return true;
            case 11:
                C0173x0 i7 = i();
                parcel2.writeNoException();
                F5.e(parcel2, i7);
                return true;
            case 12:
                parcel2.writeNoException();
                ClassLoader classLoader = F5.f9578a;
                parcel2.writeStrongBinder((IBinder) null);
                return true;
            case 13:
                m();
                parcel2.writeNoException();
                ClassLoader classLoader2 = F5.f9578a;
                parcel2.writeStrongBinder((IBinder) null);
                return true;
            case 14:
                n();
                parcel2.writeNoException();
                ClassLoader classLoader3 = F5.f9578a;
                parcel2.writeStrongBinder((IBinder) null);
                return true;
            case 15:
                C2573a a6 = a();
                parcel2.writeNoException();
                F5.e(parcel2, a6);
                return true;
            case 16:
                Bundle bundle = this.f13245r.f8605l;
                parcel2.writeNoException();
                F5.d(parcel2, bundle);
                return true;
            case 17:
                boolean z6 = this.f13245r.f8606m;
                parcel2.writeNoException();
                ClassLoader classLoader4 = F5.f9578a;
                parcel2.writeInt(z6 ? 1 : 0);
                return true;
            case 18:
                boolean z7 = this.f13245r.f8607n;
                parcel2.writeNoException();
                ClassLoader classLoader5 = F5.f9578a;
                parcel2.writeInt(z7 ? 1 : 0);
                return true;
            case 19:
                x();
                parcel2.writeNoException();
                return true;
            case 20:
                C2573a L12 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                Y0(L12);
                parcel2.writeNoException();
                return true;
            case 21:
                C2573a L13 = C2574b.L1(parcel.readStrongBinder());
                C2573a L14 = C2574b.L1(parcel.readStrongBinder());
                C2573a L15 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                r3(L13, L14, L15);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_22 /*22*/:
                C2573a L16 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                v2(L16);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_23 /*23*/:
                c();
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            case 24:
                g();
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            case Build.API_LEVELS.API_25 /*25*/:
                f();
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            default:
                return false;
        }
    }

    public final float c() {
        this.f13245r.getClass();
        return 0.0f;
    }

    public final Bundle d() {
        return this.f13245r.f8605l;
    }

    public final float f() {
        this.f13245r.getClass();
        return 0.0f;
    }

    public final float g() {
        this.f13245r.getClass();
        return 0.0f;
    }

    public final C0173x0 i() {
        C0173x0 x0Var;
        y yVar = this.f13245r.j;
        if (yVar == null) {
            return null;
        }
        synchronized (yVar.f1965a) {
            x0Var = yVar.f1966b;
        }
        return x0Var;
    }

    public final boolean j0() {
        return this.f13245r.f8607n;
    }

    public final H8 k() {
        return null;
    }

    public final L8 l() {
        M8 m8 = this.f13245r.f8598d;
        if (m8 != null) {
            return new B8(m8.f10793b, m8.f10794c, m8.f10795d, m8.f10796e, m8.f10797f);
        }
        return null;
    }

    public final C2573a m() {
        this.f13245r.getClass();
        return null;
    }

    public final C2573a n() {
        this.f13245r.getClass();
        return null;
    }

    public final String o() {
        return this.f13245r.f8597c;
    }

    public final void r3(C2573a aVar, C2573a aVar2, C2573a aVar3) {
        HashMap hashMap = (HashMap) C2574b.j2(aVar2);
        HashMap hashMap2 = (HashMap) C2574b.j2(aVar3);
        this.f13245r.getClass();
        if (f.f2365a.get((View) C2574b.j2(aVar)) != null) {
            throw new ClassCastException();
        }
    }

    public final String s() {
        return this.f13245r.f8600f;
    }

    public final String t() {
        return this.f13245r.f8603i;
    }

    public final String u() {
        return this.f13245r.f8602h;
    }

    public final String v() {
        return this.f13245r.f8599e;
    }

    public final void v2(C2573a aVar) {
        View view = (View) C2574b.j2(aVar);
        this.f13245r.getClass();
    }

    public final void x() {
        this.f13245r.getClass();
    }

    public final List z() {
        ArrayList arrayList = this.f13245r.f8596b;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                M8 m8 = (M8) it.next();
                arrayList2.add(new B8(m8.f10793b, m8.f10794c, m8.f10795d, m8.f10796e, m8.f10797f));
            }
        }
        return arrayList2;
    }
}
