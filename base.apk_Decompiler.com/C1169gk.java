package com.google.android.gms.internal.ads;

import M1.C0173x0;
import android.os.Bundle;
import android.os.Parcel;
import java.util.List;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.gk  reason: case insensitive filesystem */
public final class C1169gk extends E5 implements U8 {

    /* renamed from: r  reason: collision with root package name */
    public final String f14292r;

    /* renamed from: s  reason: collision with root package name */
    public final C1386lj f14293s;

    /* renamed from: t  reason: collision with root package name */
    public final C1562pj f14294t;

    public C1169gk(String str, C1386lj ljVar, C1562pj pjVar) {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
        this.f14292r = str;
        this.f14293s = ljVar;
        this.f14294t = pjVar;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        List list;
        L8 l8;
        C2573a aVar;
        switch (i6) {
            case 2:
                C2574b bVar = new C2574b(this.f14293s);
                parcel2.writeNoException();
                F5.e(parcel2, bVar);
                return true;
            case 3:
                String b6 = this.f14294t.b();
                parcel2.writeNoException();
                parcel2.writeString(b6);
                return true;
            case 4:
                C1562pj pjVar = this.f14294t;
                synchronized (pjVar) {
                    list = pjVar.f15935e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String q6 = this.f14294t.q();
                parcel2.writeNoException();
                parcel2.writeString(q6);
                return true;
            case 6:
                C1562pj pjVar2 = this.f14294t;
                synchronized (pjVar2) {
                    l8 = pjVar2.f15949t;
                }
                parcel2.writeNoException();
                F5.e(parcel2, l8);
                return true;
            case 7:
                String r6 = this.f14294t.r();
                parcel2.writeNoException();
                parcel2.writeString(r6);
                return true;
            case 8:
                String p6 = this.f14294t.p();
                parcel2.writeNoException();
                parcel2.writeString(p6);
                return true;
            case 9:
                Bundle h6 = this.f14294t.h();
                parcel2.writeNoException();
                F5.d(parcel2, h6);
                return true;
            case 10:
                this.f14293s.q();
                parcel2.writeNoException();
                return true;
            case 11:
                C0173x0 i7 = this.f14294t.i();
                parcel2.writeNoException();
                F5.e(parcel2, i7);
                return true;
            case 12:
                Bundle bundle = (Bundle) F5.a(parcel, Bundle.CREATOR);
                F5.b(parcel);
                C1386lj ljVar = this.f14293s;
                synchronized (ljVar) {
                    ljVar.f15086l.n(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 13:
                F5.b(parcel);
                boolean i8 = this.f14293s.i((Bundle) F5.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(i8 ? 1 : 0);
                return true;
            case 14:
                Bundle bundle2 = (Bundle) F5.a(parcel, Bundle.CREATOR);
                F5.b(parcel);
                C1386lj ljVar2 = this.f14293s;
                synchronized (ljVar2) {
                    ljVar2.f15086l.r(bundle2);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                H8 j = this.f14294t.j();
                parcel2.writeNoException();
                F5.e(parcel2, j);
                return true;
            case 16:
                C1562pj pjVar3 = this.f14294t;
                synchronized (pjVar3) {
                    aVar = pjVar3.f15946q;
                }
                parcel2.writeNoException();
                F5.e(parcel2, aVar);
                return true;
            case 17:
                String str = this.f14292r;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
