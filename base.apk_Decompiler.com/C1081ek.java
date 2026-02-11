package com.google.android.gms.internal.ads;

import M1.C0173x0;
import android.os.Bundle;
import android.os.Parcel;
import java.util.List;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ek  reason: case insensitive filesystem */
public final class C1081ek extends E5 implements T8 {

    /* renamed from: r  reason: collision with root package name */
    public final String f14032r;

    /* renamed from: s  reason: collision with root package name */
    public final C1386lj f14033s;

    /* renamed from: t  reason: collision with root package name */
    public final C1562pj f14034t;

    public C1081ek(String str, C1386lj ljVar, C1562pj pjVar) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
        this.f14032r = str;
        this.f14033s = ljVar;
        this.f14034t = pjVar;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        List list;
        L8 l8;
        double d6;
        String c2;
        String c6;
        C2573a aVar;
        C1386lj ljVar = this.f14033s;
        C1562pj pjVar = this.f14034t;
        switch (i6) {
            case 2:
                C2574b bVar = new C2574b(ljVar);
                parcel2.writeNoException();
                F5.e(parcel2, bVar);
                return true;
            case 3:
                String b6 = pjVar.b();
                parcel2.writeNoException();
                parcel2.writeString(b6);
                return true;
            case 4:
                synchronized (pjVar) {
                    list = pjVar.f15935e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String q6 = pjVar.q();
                parcel2.writeNoException();
                parcel2.writeString(q6);
                return true;
            case 6:
                synchronized (pjVar) {
                    l8 = pjVar.f15948s;
                }
                parcel2.writeNoException();
                F5.e(parcel2, l8);
                return true;
            case 7:
                String r6 = pjVar.r();
                parcel2.writeNoException();
                parcel2.writeString(r6);
                return true;
            case 8:
                synchronized (pjVar) {
                    d6 = pjVar.f15947r;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d6);
                return true;
            case 9:
                synchronized (pjVar) {
                    c2 = pjVar.c("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(c2);
                return true;
            case 10:
                synchronized (pjVar) {
                    c6 = pjVar.c("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(c6);
                return true;
            case 11:
                Bundle h6 = pjVar.h();
                parcel2.writeNoException();
                F5.d(parcel2, h6);
                return true;
            case 12:
                ljVar.q();
                parcel2.writeNoException();
                return true;
            case 13:
                C0173x0 i7 = pjVar.i();
                parcel2.writeNoException();
                F5.e(parcel2, i7);
                return true;
            case 14:
                Bundle bundle = (Bundle) F5.a(parcel, Bundle.CREATOR);
                F5.b(parcel);
                synchronized (ljVar) {
                    ljVar.f15086l.n(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                F5.b(parcel);
                boolean i8 = ljVar.i((Bundle) F5.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(i8 ? 1 : 0);
                return true;
            case 16:
                Bundle bundle2 = (Bundle) F5.a(parcel, Bundle.CREATOR);
                F5.b(parcel);
                synchronized (ljVar) {
                    ljVar.f15086l.r(bundle2);
                }
                parcel2.writeNoException();
                return true;
            case 17:
                H8 j = pjVar.j();
                parcel2.writeNoException();
                F5.e(parcel2, j);
                return true;
            case 18:
                synchronized (pjVar) {
                    aVar = pjVar.f15946q;
                }
                parcel2.writeNoException();
                F5.e(parcel2, aVar);
                return true;
            case 19:
                parcel2.writeNoException();
                parcel2.writeString(this.f14032r);
                return true;
            default:
                return false;
        }
    }
}
