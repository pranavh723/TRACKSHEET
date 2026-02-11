package com.google.android.gms.internal.ads;

import B2.X;
import F1.C0117b;
import F1.x;
import M1.C0159q;
import M1.C0173x0;
import M1.b1;
import M1.e1;
import Q1.e;
import Q1.j;
import S1.a;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Xa  reason: case insensitive filesystem */
public final class C0854Xa extends E5 implements C0770La {

    /* renamed from: r  reason: collision with root package name */
    public final Object f12709r;

    /* renamed from: s  reason: collision with root package name */
    public Kq f12710s;

    /* renamed from: t  reason: collision with root package name */
    public C1994zc f12711t;

    /* renamed from: u  reason: collision with root package name */
    public C2573a f12712u;

    public C0854Xa() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    public static final boolean f4(b1 b1Var) {
        if (b1Var.f2951w) {
            return true;
        }
        e eVar = C0159q.f3029f.f3030a;
        if (e.m()) {
            return true;
        }
        return false;
    }

    public static final String g4(b1 b1Var, String str) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return b1Var.f2940L;
        }
    }

    public final void A1(boolean z3) {
        Object obj = this.f12709r;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                ((AbstractAdViewAdapter) obj).onImmersiveModeUpdated(z3);
            } catch (Throwable th) {
                j.g("", th);
            }
        } else {
            String canonicalName = AbstractAdViewAdapter.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.d(canonicalName + " #009 Class mismatch: " + canonicalName2);
        }
    }

    public final boolean G() {
        return false;
    }

    public final boolean I() {
        Object obj = this.f12709r;
        if (!(obj instanceof a) && !Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            String canonicalName = a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
            throw new RemoteException();
        } else if (this.f12711t != null) {
            return true;
        } else {
            return false;
        }
    }

    public final void L() {
        Object obj = this.f12709r;
        if (obj instanceof S1.e) {
            try {
                ((S1.e) obj).onResume();
            } catch (Throwable th) {
                j.g("", th);
                throw new RemoteException();
            }
        }
    }

    public final void N0(C2573a aVar) {
        Context context = (Context) C2574b.j2(aVar);
    }

    public final C0805Qa P() {
        return null;
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [java.lang.Object, S1.k] */
    /* JADX WARNING: type inference failed for: r10v1, types: [java.lang.Object, S1.k] */
    public final void P3(C2573a aVar, b1 b1Var, String str, String str2, C0791Oa oa, D8 d8, ArrayList arrayList) {
        HashSet hashSet;
        C2573a aVar2 = aVar;
        b1 b1Var2 = b1Var;
        String str3 = str;
        String str4 = str2;
        C0791Oa oa2 = oa;
        Object obj = this.f12709r;
        boolean z3 = obj instanceof MediationNativeAdapter;
        if (z3 || (obj instanceof a)) {
            j.d("Requesting native ad from adapter.");
            if (z3) {
                try {
                    MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                    List list = b1Var2.f2950v;
                    Bundle bundle = null;
                    if (list != null) {
                        hashSet = new HashSet(list);
                    } else {
                        hashSet = null;
                    }
                    long j = b1Var2.f2947s;
                    if (j != -1) {
                        new Date(j);
                    }
                    boolean f42 = f4(b1Var2);
                    int i6 = b1Var2.f2952x;
                    boolean z6 = b1Var2.I;
                    g4(b1Var, str);
                    C0868Za za = new C0868Za(hashSet, f42, i6, d8, arrayList, z6);
                    Bundle bundle2 = b1Var2.f2934D;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle(mediationNativeAdapter.getClass().getName());
                    }
                    this.f12710s = new Kq(oa2);
                    mediationNativeAdapter.requestNativeAd((Context) C2574b.j2(aVar2), this.f12710s, e4(str3, b1Var2, str4), za, bundle);
                } catch (Throwable th) {
                    j.g("", th);
                    C7.u(aVar2, th, "adapter.requestNativeAd");
                    throw new RemoteException();
                }
            } else if (obj instanceof a) {
                try {
                    C0847Wa wa = new C0847Wa(this, oa2, 1);
                    Context context = (Context) C2574b.j2(aVar2);
                    e4(str3, b1Var2, str4);
                    d4(b1Var2);
                    f4(b1Var2);
                    g4(b1Var, str);
                    ((a) obj).loadNativeAdMapper(new Object(), wa);
                } catch (Throwable th2) {
                    j.g("", th2);
                    C7.u(aVar2, th2, "adapter.loadNativeAd");
                    throw new RemoteException();
                }
            }
        } else {
            j.i(MediationNativeAdapter.class.getCanonicalName() + " or " + a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
    }

    public final void T3(b1 b1Var, String str) {
        c4(b1Var, str);
    }

    public final void V0(C2573a aVar) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.d("Show app open ad from adapter.");
            j.f("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        String canonicalName = a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
        throw new RemoteException();
    }

    public final C0812Ra X() {
        return null;
    }

    public final void Y() {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.f("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
        throw new RemoteException();
    }

    /* JADX WARNING: type inference failed for: r7v1, types: [java.lang.Object, S1.m] */
    public final void Y2(C2573a aVar, b1 b1Var, String str, C0791Oa oa) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.d("Requesting rewarded ad from adapter.");
            try {
                C0840Va va = new C0840Va(this, oa, 2);
                Context context = (Context) C2574b.j2(aVar);
                e4(str, b1Var, (String) null);
                d4(b1Var);
                f4(b1Var);
                g4(b1Var, str);
                ((a) obj).loadRewardedAd(new Object(), va);
            } catch (Exception e4) {
                j.g("", e4);
                C7.u(aVar, e4, "adapter.loadRewardedAd");
                throw new RemoteException();
            }
        } else {
            String canonicalName = a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
            throw new RemoteException();
        }
    }

    public final void a() {
        Object obj = this.f12709r;
        if (obj instanceof S1.e) {
            try {
                ((S1.e) obj).onDestroy();
            } catch (Throwable th) {
                j.g("", th);
                throw new RemoteException();
            }
        }
    }

    public final void a4(C2573a aVar, C1994zc zcVar, List list) {
        j.i("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.google.android.gms.internal.ads.Ma} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v25, resolved type: com.google.android.gms.internal.ads.W8} */
    /* JADX WARNING: type inference failed for: r4v2, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r4v5, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r6v10, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r6v11, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r6v17, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r6v20, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r6v21, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r4v45, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 5 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r11, android.os.Parcel r12, android.os.Parcel r13) {
        /*
            r10 = this;
            java.lang.String r2 = "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener"
            r3 = 0
            java.lang.String r4 = "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener"
            r5 = 0
            switch(r11) {
                case 1: goto L_0x040c;
                case 2: goto L_0x0401;
                case 3: goto L_0x03c6;
                case 4: goto L_0x03be;
                case 5: goto L_0x03b6;
                case 6: goto L_0x036c;
                case 7: goto L_0x032c;
                case 8: goto L_0x0324;
                case 9: goto L_0x031c;
                case 10: goto L_0x02df;
                case 11: goto L_0x02c8;
                case 12: goto L_0x02c3;
                case 13: goto L_0x02b5;
                case 14: goto L_0x0266;
                case 15: goto L_0x025b;
                case 16: goto L_0x0250;
                case 17: goto L_0x0243;
                case 18: goto L_0x0236;
                case 19: goto L_0x0229;
                case 20: goto L_0x020f;
                case 21: goto L_0x01fc;
                case 22: goto L_0x01f2;
                case 23: goto L_0x01c6;
                case 24: goto L_0x01ac;
                case 25: goto L_0x019d;
                case 26: goto L_0x0191;
                case 27: goto L_0x0185;
                case 28: goto L_0x014d;
                case 29: goto L_0x0009;
                case 30: goto L_0x013d;
                case 31: goto L_0x0107;
                case 32: goto L_0x00cf;
                case 33: goto L_0x00c3;
                case 34: goto L_0x00b7;
                case 35: goto L_0x006d;
                case 36: goto L_0x0063;
                case 37: goto L_0x0050;
                case 38: goto L_0x0019;
                case 39: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            return r3
        L_0x000a:
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.V0(r2)
            throw r5
        L_0x0019:
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.Parcelable$Creator<M1.b1> r3 = M1.b1.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r12, r3)
            M1.b1 r3 = (M1.b1) r3
            java.lang.String r6 = r12.readString()
            android.os.IBinder r7 = r12.readStrongBinder()
            if (r7 != 0) goto L_0x0034
            goto L_0x0045
        L_0x0034:
            android.os.IInterface r4 = r7.queryLocalInterface(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r5 == 0) goto L_0x0040
            r5 = r4
            com.google.android.gms.internal.ads.Oa r5 = (com.google.android.gms.internal.ads.C0791Oa) r5
            goto L_0x0045
        L_0x0040:
            com.google.android.gms.internal.ads.Ma r5 = new com.google.android.gms.internal.ads.Ma
            r5.<init>(r7)
        L_0x0045:
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.e3(r2, r3, r6, r5)
            r13.writeNoException()
            goto L_0x0452
        L_0x0050:
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.j1(r2)
            r13.writeNoException()
            goto L_0x0452
        L_0x0063:
            r13.writeNoException()
            java.lang.ClassLoader r1 = com.google.android.gms.internal.ads.F5.f9578a
            r13.writeStrongBinder(r5)
            goto L_0x0452
        L_0x006d:
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.Parcelable$Creator<M1.e1> r3 = M1.e1.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r12, r3)
            M1.e1 r3 = (M1.e1) r3
            android.os.Parcelable$Creator<M1.b1> r6 = M1.b1.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r12, r6)
            M1.b1 r6 = (M1.b1) r6
            java.lang.String r7 = r12.readString()
            r8 = r5
            java.lang.String r5 = r12.readString()
            android.os.IBinder r9 = r12.readStrongBinder()
            if (r9 != 0) goto L_0x0096
            r4 = r8
            goto L_0x00a6
        L_0x0096:
            android.os.IInterface r4 = r9.queryLocalInterface(r4)
            boolean r8 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r8 == 0) goto L_0x00a1
            com.google.android.gms.internal.ads.Oa r4 = (com.google.android.gms.internal.ads.C0791Oa) r4
            goto L_0x00a6
        L_0x00a1:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r9)
        L_0x00a6:
            com.google.android.gms.internal.ads.F5.b(r12)
            r0 = r10
            r1 = r2
            r2 = r3
            r3 = r6
            r6 = r4
            r4 = r7
            r0.p2(r1, r2, r3, r4, r5, r6)
            r13.writeNoException()
            goto L_0x0452
        L_0x00b7:
            com.google.android.gms.internal.ads.sb r1 = r10.m()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r13, r1)
            goto L_0x0452
        L_0x00c3:
            com.google.android.gms.internal.ads.sb r1 = r10.l()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r13, r1)
            goto L_0x0452
        L_0x00cf:
            r8 = r5
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.Parcelable$Creator<M1.b1> r3 = M1.b1.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r12, r3)
            M1.b1 r3 = (M1.b1) r3
            java.lang.String r5 = r12.readString()
            android.os.IBinder r6 = r12.readStrongBinder()
            if (r6 != 0) goto L_0x00ec
            r4 = r8
            goto L_0x00fc
        L_0x00ec:
            android.os.IInterface r4 = r6.queryLocalInterface(r4)
            boolean r7 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r7 == 0) goto L_0x00f7
            com.google.android.gms.internal.ads.Oa r4 = (com.google.android.gms.internal.ads.C0791Oa) r4
            goto L_0x00fc
        L_0x00f7:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r6)
        L_0x00fc:
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.c1(r2, r3, r5, r4)
            r13.writeNoException()
            goto L_0x0452
        L_0x0107:
            r8 = r5
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.IBinder r4 = r12.readStrongBinder()
            if (r4 != 0) goto L_0x0118
            r5 = r8
            goto L_0x012c
        L_0x0118:
            java.lang.String r5 = "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback"
            android.os.IInterface r6 = r4.queryLocalInterface(r5)
            boolean r7 = r6 instanceof com.google.android.gms.internal.ads.R9
            if (r7 == 0) goto L_0x0126
            r5 = r6
            com.google.android.gms.internal.ads.R9 r5 = (com.google.android.gms.internal.ads.R9) r5
            goto L_0x012c
        L_0x0126:
            com.google.android.gms.internal.ads.P9 r6 = new com.google.android.gms.internal.ads.P9
            r6.<init>(r4, r5, r3)
            r5 = r6
        L_0x012c:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.V9> r3 = com.google.android.gms.internal.ads.V9.CREATOR
            java.util.ArrayList r3 = r12.createTypedArrayList(r3)
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.u2(r2, r5, r3)
            r13.writeNoException()
            goto L_0x0452
        L_0x013d:
            r8 = r5
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.k2(r2)
            throw r8
        L_0x014d:
            r8 = r5
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.Parcelable$Creator<M1.b1> r3 = M1.b1.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r12, r3)
            M1.b1 r3 = (M1.b1) r3
            java.lang.String r5 = r12.readString()
            android.os.IBinder r6 = r12.readStrongBinder()
            if (r6 != 0) goto L_0x016a
            r4 = r8
            goto L_0x017a
        L_0x016a:
            android.os.IInterface r4 = r6.queryLocalInterface(r4)
            boolean r7 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r7 == 0) goto L_0x0175
            com.google.android.gms.internal.ads.Oa r4 = (com.google.android.gms.internal.ads.C0791Oa) r4
            goto L_0x017a
        L_0x0175:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r6)
        L_0x017a:
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.Y2(r2, r3, r5, r4)
            r13.writeNoException()
            goto L_0x0452
        L_0x0185:
            com.google.android.gms.internal.ads.Ta r1 = r10.k()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r13, r1)
            goto L_0x0452
        L_0x0191:
            M1.x0 r1 = r10.g()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r13, r1)
            goto L_0x0452
        L_0x019d:
            boolean r2 = com.google.android.gms.internal.ads.F5.f(r12)
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.A1(r2)
            r13.writeNoException()
            goto L_0x0452
        L_0x01ac:
            r8 = r5
            com.google.android.gms.internal.ads.Kq r1 = r10.f12710s
            if (r1 == 0) goto L_0x01bd
            java.lang.Object r1 = r1.f10600u
            com.google.android.gms.internal.ads.Sn r1 = (com.google.android.gms.internal.ads.Sn) r1
            if (r1 == 0) goto L_0x01bd
            java.lang.Object r1 = r1.f11889s
            r5 = r1
            com.google.android.gms.internal.ads.W8 r5 = (com.google.android.gms.internal.ads.W8) r5
            goto L_0x01be
        L_0x01bd:
            r5 = r8
        L_0x01be:
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r13, r5)
            goto L_0x0452
        L_0x01c6:
            r8 = r5
            android.os.IBinder r4 = r12.readStrongBinder()
            p2.a r4 = p2.C2574b.L1(r4)
            android.os.IBinder r5 = r12.readStrongBinder()
            if (r5 == 0) goto L_0x01e6
            android.os.IInterface r6 = r5.queryLocalInterface(r2)
            boolean r7 = r6 instanceof com.google.android.gms.internal.ads.C1994zc
            if (r7 == 0) goto L_0x01e0
            com.google.android.gms.internal.ads.zc r6 = (com.google.android.gms.internal.ads.C1994zc) r6
            goto L_0x01e7
        L_0x01e0:
            com.google.android.gms.internal.ads.xc r6 = new com.google.android.gms.internal.ads.xc
            r6.<init>(r5, r2, r3)
            goto L_0x01e7
        L_0x01e6:
            r6 = r8
        L_0x01e7:
            java.util.ArrayList r2 = r12.createStringArrayList()
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.a4(r4, r6, r2)
            throw r8
        L_0x01f2:
            r13.writeNoException()
            java.lang.ClassLoader r1 = com.google.android.gms.internal.ads.F5.f9578a
            r13.writeInt(r3)
            goto L_0x0452
        L_0x01fc:
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.N0(r2)
            r13.writeNoException()
            goto L_0x0452
        L_0x020f:
            android.os.Parcelable$Creator<M1.b1> r2 = M1.b1.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.ads.F5.a(r12, r2)
            M1.b1 r2 = (M1.b1) r2
            java.lang.String r3 = r12.readString()
            r12.readString()
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.c4(r2, r3)
            r13.writeNoException()
            goto L_0x0452
        L_0x0229:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r13, r1)
            goto L_0x0452
        L_0x0236:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r13, r1)
            goto L_0x0452
        L_0x0243:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r13, r1)
            goto L_0x0452
        L_0x0250:
            r8 = r5
            r13.writeNoException()
            java.lang.ClassLoader r1 = com.google.android.gms.internal.ads.F5.f9578a
            r13.writeStrongBinder(r8)
            goto L_0x0452
        L_0x025b:
            r8 = r5
            r13.writeNoException()
            java.lang.ClassLoader r1 = com.google.android.gms.internal.ads.F5.f9578a
            r13.writeStrongBinder(r8)
            goto L_0x0452
        L_0x0266:
            r8 = r5
            android.os.IBinder r2 = r12.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.Parcelable$Creator<M1.b1> r3 = M1.b1.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r12, r3)
            M1.b1 r3 = (M1.b1) r3
            r5 = r2
            r2 = r3
            java.lang.String r3 = r12.readString()
            java.lang.String r6 = r12.readString()
            android.os.IBinder r7 = r12.readStrongBinder()
            if (r7 != 0) goto L_0x0289
            r4 = r8
            goto L_0x0299
        L_0x0289:
            android.os.IInterface r4 = r7.queryLocalInterface(r4)
            boolean r8 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r8 == 0) goto L_0x0294
            com.google.android.gms.internal.ads.Oa r4 = (com.google.android.gms.internal.ads.C0791Oa) r4
            goto L_0x0299
        L_0x0294:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r7)
        L_0x0299:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.D8> r7 = com.google.android.gms.internal.ads.D8.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.ads.F5.a(r12, r7)
            com.google.android.gms.internal.ads.D8 r7 = (com.google.android.gms.internal.ads.D8) r7
            r1 = r5
            r5 = r4
            r4 = r6
            r6 = r7
            java.util.ArrayList r7 = r12.createStringArrayList()
            com.google.android.gms.internal.ads.F5.b(r12)
            r0 = r10
            r0.P3(r1, r2, r3, r4, r5, r6, r7)
            r13.writeNoException()
            goto L_0x0452
        L_0x02b5:
            boolean r1 = r10.I()
            r13.writeNoException()
            java.lang.ClassLoader r2 = com.google.android.gms.internal.ads.F5.f9578a
            r13.writeInt(r1)
            goto L_0x0452
        L_0x02c3:
            r8 = r5
            r10.Y()
            throw r8
        L_0x02c8:
            android.os.Parcelable$Creator<M1.b1> r1 = M1.b1.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.ads.F5.a(r12, r1)
            M1.b1 r1 = (M1.b1) r1
            java.lang.String r2 = r12.readString()
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.c4(r1, r2)
            r13.writeNoException()
            goto L_0x0452
        L_0x02df:
            r8 = r5
            android.os.IBinder r1 = r12.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r1)
            android.os.Parcelable$Creator<M1.b1> r4 = M1.b1.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.ads.F5.a(r12, r4)
            M1.b1 r4 = (M1.b1) r4
            r12.readString()
            android.os.IBinder r5 = r12.readStrongBinder()
            if (r5 != 0) goto L_0x02fb
            r5 = r8
            goto L_0x030d
        L_0x02fb:
            android.os.IInterface r6 = r5.queryLocalInterface(r2)
            boolean r7 = r6 instanceof com.google.android.gms.internal.ads.C1994zc
            if (r7 == 0) goto L_0x0307
            r5 = r6
            com.google.android.gms.internal.ads.zc r5 = (com.google.android.gms.internal.ads.C1994zc) r5
            goto L_0x030d
        L_0x0307:
            com.google.android.gms.internal.ads.xc r6 = new com.google.android.gms.internal.ads.xc
            r6.<init>(r5, r2, r3)
            r5 = r6
        L_0x030d:
            java.lang.String r2 = r12.readString()
            com.google.android.gms.internal.ads.F5.b(r12)
            r10.m0(r1, r4, r5, r2)
            r13.writeNoException()
            goto L_0x0452
        L_0x031c:
            r10.L()
            r13.writeNoException()
            goto L_0x0452
        L_0x0324:
            r10.x1()
            r13.writeNoException()
            goto L_0x0452
        L_0x032c:
            r8 = r5
            android.os.IBinder r1 = r12.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r1)
            android.os.Parcelable$Creator<M1.b1> r2 = M1.b1.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.ads.F5.a(r12, r2)
            M1.b1 r2 = (M1.b1) r2
            java.lang.String r3 = r12.readString()
            java.lang.String r5 = r12.readString()
            android.os.IBinder r6 = r12.readStrongBinder()
            if (r6 != 0) goto L_0x034d
            r4 = r8
            goto L_0x035d
        L_0x034d:
            android.os.IInterface r4 = r6.queryLocalInterface(r4)
            boolean r7 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r7 == 0) goto L_0x0358
            com.google.android.gms.internal.ads.Oa r4 = (com.google.android.gms.internal.ads.C0791Oa) r4
            goto L_0x035d
        L_0x0358:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r6)
        L_0x035d:
            com.google.android.gms.internal.ads.F5.b(r12)
            r0 = r5
            r5 = r4
            r4 = r0
            r0 = r10
            r0.o0(r1, r2, r3, r4, r5)
            r13.writeNoException()
            goto L_0x0452
        L_0x036c:
            r8 = r5
            android.os.IBinder r0 = r12.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r0)
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r12, r0)
            r2 = r0
            M1.e1 r2 = (M1.e1) r2
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r12, r0)
            r3 = r0
            M1.b1 r3 = (M1.b1) r3
            java.lang.String r0 = r12.readString()
            java.lang.String r5 = r12.readString()
            android.os.IBinder r6 = r12.readStrongBinder()
            if (r6 != 0) goto L_0x0397
            r6 = r8
            goto L_0x03a9
        L_0x0397:
            android.os.IInterface r4 = r6.queryLocalInterface(r4)
            boolean r7 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r7 == 0) goto L_0x03a3
            com.google.android.gms.internal.ads.Oa r4 = (com.google.android.gms.internal.ads.C0791Oa) r4
        L_0x03a1:
            r6 = r4
            goto L_0x03a9
        L_0x03a3:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r6)
            goto L_0x03a1
        L_0x03a9:
            com.google.android.gms.internal.ads.F5.b(r12)
            r4 = r0
            r0 = r10
            r0.m1(r1, r2, r3, r4, r5, r6)
            r13.writeNoException()
            goto L_0x0452
        L_0x03b6:
            r10.a()
            r13.writeNoException()
            goto L_0x0452
        L_0x03be:
            r10.d0()
            r13.writeNoException()
            goto L_0x0452
        L_0x03c6:
            r8 = r5
            android.os.IBinder r0 = r12.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r0)
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r12, r0)
            r2 = r0
            M1.b1 r2 = (M1.b1) r2
            java.lang.String r3 = r12.readString()
            android.os.IBinder r0 = r12.readStrongBinder()
            if (r0 != 0) goto L_0x03e4
            r5 = r8
            goto L_0x03f5
        L_0x03e4:
            android.os.IInterface r4 = r0.queryLocalInterface(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r5 == 0) goto L_0x03f0
            r5 = r4
            com.google.android.gms.internal.ads.Oa r5 = (com.google.android.gms.internal.ads.C0791Oa) r5
            goto L_0x03f5
        L_0x03f0:
            com.google.android.gms.internal.ads.Ma r5 = new com.google.android.gms.internal.ads.Ma
            r5.<init>(r0)
        L_0x03f5:
            com.google.android.gms.internal.ads.F5.b(r12)
            r4 = 0
            r0 = r10
            r0.o0(r1, r2, r3, r4, r5)
            r13.writeNoException()
            goto L_0x0452
        L_0x0401:
            p2.a r0 = r10.n()
            r13.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r13, r0)
            goto L_0x0452
        L_0x040c:
            r8 = r5
            android.os.IBinder r0 = r12.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r0)
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r12, r0)
            r2 = r0
            M1.e1 r2 = (M1.e1) r2
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r12, r0)
            r3 = r0
            M1.b1 r3 = (M1.b1) r3
            java.lang.String r0 = r12.readString()
            android.os.IBinder r5 = r12.readStrongBinder()
            if (r5 != 0) goto L_0x0433
            r6 = r8
            goto L_0x0446
        L_0x0433:
            android.os.IInterface r4 = r5.queryLocalInterface(r4)
            boolean r6 = r4 instanceof com.google.android.gms.internal.ads.C0791Oa
            if (r6 == 0) goto L_0x0440
            r5 = r4
            com.google.android.gms.internal.ads.Oa r5 = (com.google.android.gms.internal.ads.C0791Oa) r5
            r6 = r5
            goto L_0x0446
        L_0x0440:
            com.google.android.gms.internal.ads.Ma r4 = new com.google.android.gms.internal.ads.Ma
            r4.<init>(r5)
            r6 = r4
        L_0x0446:
            com.google.android.gms.internal.ads.F5.b(r12)
            r5 = 0
            r4 = r0
            r0 = r10
            r0.m1(r1, r2, r3, r4, r5, r6)
            r13.writeNoException()
        L_0x0452:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0854Xa.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    /* JADX WARNING: type inference failed for: r7v1, types: [java.lang.Object, S1.m] */
    public final void c1(C2573a aVar, b1 b1Var, String str, C0791Oa oa) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.d("Requesting rewarded interstitial ad from adapter.");
            try {
                C0840Va va = new C0840Va(this, oa, 2);
                Context context = (Context) C2574b.j2(aVar);
                e4(str, b1Var, (String) null);
                d4(b1Var);
                f4(b1Var);
                g4(b1Var, str);
                ((a) obj).loadRewardedInterstitialAd(new Object(), va);
            } catch (Exception e4) {
                C7.u(aVar, e4, "adapter.loadRewardedInterstitialAd");
                throw new RemoteException();
            }
        } else {
            String canonicalName = a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
            throw new RemoteException();
        }
    }

    public final void c4(b1 b1Var, String str) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            Y2(this.f12712u, b1Var, str, new C0861Ya((a) obj, this.f12711t));
            return;
        }
        String canonicalName = a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
        throw new RemoteException();
    }

    public final void d0() {
        Object obj = this.f12709r;
        if (obj instanceof MediationInterstitialAdapter) {
            j.d("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
            } catch (Throwable th) {
                j.g("", th);
                throw new RemoteException();
            }
        } else {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
            throw new RemoteException();
        }
    }

    public final void d4(b1 b1Var) {
        Bundle bundle = b1Var.f2934D;
        if (bundle == null || bundle.getBundle(this.f12709r.getClass().getName()) == null) {
            new Bundle();
        }
    }

    /* JADX WARNING: type inference failed for: r7v1, types: [S1.f, java.lang.Object] */
    public final void e3(C2573a aVar, b1 b1Var, String str, C0791Oa oa) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.d("Requesting app open ad from adapter.");
            try {
                C0847Wa wa = new C0847Wa(this, oa, 2);
                Context context = (Context) C2574b.j2(aVar);
                e4(str, b1Var, (String) null);
                d4(b1Var);
                f4(b1Var);
                g4(b1Var, str);
                ((a) obj).loadAppOpenAd(new Object(), wa);
            } catch (Exception e4) {
                j.g("", e4);
                C7.u(aVar, e4, "adapter.loadAppOpenAd");
                throw new RemoteException();
            }
        } else {
            String canonicalName = a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
            throw new RemoteException();
        }
    }

    public final Bundle e4(String str, b1 b1Var, String str2) {
        j.d("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.f12709r instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (b1Var != null) {
                    bundle.putInt("tagForChildDirectedTreatment", b1Var.f2952x);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th) {
            j.g("", th);
            throw new RemoteException();
        }
    }

    public final C0173x0 g() {
        Object obj = this.f12709r;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                return ((AbstractAdViewAdapter) obj).getVideoController();
            } catch (Throwable th) {
                j.g("", th);
            }
        }
        return null;
    }

    public final C0798Pa i() {
        return null;
    }

    public final void j1(C2573a aVar) {
        Object obj = this.f12709r;
        if (!(obj instanceof a) && !(obj instanceof MediationInterstitialAdapter)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " or " + canonicalName2 + " #009 Class mismatch: " + canonicalName3);
            throw new RemoteException();
        } else if (obj instanceof MediationInterstitialAdapter) {
            d0();
        } else {
            j.d("Show interstitial ad from adapter.");
            j.f("Can not show null mediation interstitial ad.");
            throw new RemoteException();
        }
    }

    public final C0826Ta k() {
        com.google.ads.mediation.a aVar;
        Object obj = this.f12709r;
        if (obj instanceof MediationNativeAdapter) {
            Kq kq = this.f12710s;
            if (kq == null || (aVar = (com.google.ads.mediation.a) kq.f10599t) == null) {
                return null;
            }
            return new C0895ab(aVar);
        }
        boolean z3 = obj instanceof a;
        return null;
    }

    public final void k2(C2573a aVar) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.d("Show rewarded ad from adapter.");
            j.f("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        String canonicalName = a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
        throw new RemoteException();
    }

    public final C1685sb l() {
        Object obj = this.f12709r;
        if (!(obj instanceof a)) {
            return null;
        }
        x versionInfo = ((a) obj).getVersionInfo();
        return new C1685sb(versionInfo.f1962a, versionInfo.f1963b, versionInfo.f1964c);
    }

    public final C1685sb m() {
        Object obj = this.f12709r;
        if (!(obj instanceof a)) {
            return null;
        }
        x sDKVersionInfo = ((a) obj).getSDKVersionInfo();
        return new C1685sb(sDKVersionInfo.f1962a, sDKVersionInfo.f1963b, sDKVersionInfo.f1964c);
    }

    public final void m0(C2573a aVar, b1 b1Var, C1994zc zcVar, String str) {
        Object obj = this.f12709r;
        if ((obj instanceof a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.f12712u = aVar;
            this.f12711t = zcVar;
            zcVar.h1(new C2574b(obj));
            return;
        }
        String canonicalName = a.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
        throw new RemoteException();
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [S1.g, java.lang.Object] */
    public final void m1(C2573a aVar, e1 e1Var, b1 b1Var, String str, String str2, C0791Oa oa) {
        F1.j jVar;
        HashSet hashSet;
        C2573a aVar2 = aVar;
        e1 e1Var2 = e1Var;
        b1 b1Var2 = b1Var;
        String str3 = str;
        String str4 = str2;
        C0791Oa oa2 = oa;
        Object obj = this.f12709r;
        boolean z3 = obj instanceof MediationBannerAdapter;
        if (z3 || (obj instanceof a)) {
            j.d("Requesting banner ad from adapter.");
            boolean z6 = e1Var2.E;
            int i6 = e1Var2.f2969s;
            int i7 = e1Var2.f2972v;
            if (z6) {
                F1.j jVar2 = new F1.j(i7, i6);
                jVar2.f1937e = true;
                jVar2.f1938f = i6;
                jVar = jVar2;
            } else {
                jVar = new F1.j(i7, e1Var2.f2968r, i6);
            }
            if (z3) {
                try {
                    MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
                    List list = b1Var2.f2950v;
                    Bundle bundle = null;
                    if (list != null) {
                        hashSet = new HashSet(list);
                    } else {
                        hashSet = null;
                    }
                    long j = b1Var2.f2947s;
                    if (j != -1) {
                        new Date(j);
                    }
                    boolean f42 = f4(b1Var2);
                    int i8 = b1Var2.f2952x;
                    boolean z7 = b1Var2.I;
                    g4(b1Var, str);
                    X x6 = new X(hashSet, f42, i8, z7);
                    Bundle bundle2 = b1Var2.f2934D;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle(mediationBannerAdapter.getClass().getName());
                    }
                    mediationBannerAdapter.requestBannerAd((Context) C2574b.j2(aVar2), new Kq(oa2), e4(str3, b1Var2, str4), jVar, x6, bundle);
                } catch (Throwable th) {
                    j.g("", th);
                    C7.u(aVar2, th, "adapter.requestBannerAd");
                    throw new RemoteException();
                }
            } else if (obj instanceof a) {
                try {
                    C0840Va va = new C0840Va(this, oa2, 0);
                    Context context = (Context) C2574b.j2(aVar2);
                    e4(str3, b1Var2, str4);
                    d4(b1Var2);
                    f4(b1Var2);
                    g4(b1Var, str);
                    ((a) obj).loadBannerAd(new Object(), va);
                } catch (Throwable th2) {
                    j.g("", th2);
                    C7.u(aVar2, th2, "adapter.loadBannerAd");
                    throw new RemoteException();
                }
            }
        } else {
            j.i(MediationBannerAdapter.class.getCanonicalName() + " or " + a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
    }

    public final C2573a n() {
        Object obj = this.f12709r;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new C2574b(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th) {
                j.g("", th);
                throw new RemoteException();
            }
        } else if (obj instanceof a) {
            return new C2574b((Object) null);
        } else {
            String canonicalName = MediationBannerAdapter.class.getCanonicalName();
            String canonicalName2 = a.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " or " + canonicalName2 + " #009 Class mismatch: " + canonicalName3);
            throw new RemoteException();
        }
    }

    /* JADX WARNING: type inference failed for: r15v1, types: [java.lang.Object, S1.i] */
    public final void o0(C2573a aVar, b1 b1Var, String str, String str2, C0791Oa oa) {
        HashSet hashSet;
        Object obj = this.f12709r;
        boolean z3 = obj instanceof MediationInterstitialAdapter;
        if (z3 || (obj instanceof a)) {
            j.d("Requesting interstitial ad from adapter.");
            if (z3) {
                try {
                    MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
                    List list = b1Var.f2950v;
                    Bundle bundle = null;
                    if (list != null) {
                        hashSet = new HashSet(list);
                    } else {
                        hashSet = null;
                    }
                    long j = b1Var.f2947s;
                    if (j != -1) {
                        new Date(j);
                    }
                    boolean f42 = f4(b1Var);
                    int i6 = b1Var.f2952x;
                    boolean z6 = b1Var.I;
                    g4(b1Var, str);
                    X x6 = new X(hashSet, f42, i6, z6);
                    Bundle bundle2 = b1Var.f2934D;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle(mediationInterstitialAdapter.getClass().getName());
                    }
                    mediationInterstitialAdapter.requestInterstitialAd((Context) C2574b.j2(aVar), new Kq(oa), e4(str, b1Var, str2), x6, bundle);
                } catch (Throwable th) {
                    Throwable th2 = th;
                    j.g("", th2);
                    C7.u(aVar, th2, "adapter.requestInterstitialAd");
                    throw new RemoteException();
                }
            } else if (obj instanceof a) {
                try {
                    C0847Wa wa = new C0847Wa(this, oa, 0);
                    Context context = (Context) C2574b.j2(aVar);
                    e4(str, b1Var, str2);
                    d4(b1Var);
                    f4(b1Var);
                    g4(b1Var, str);
                    ((a) obj).loadInterstitialAd(new Object(), wa);
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    j.g("", th4);
                    C7.u(aVar, th4, "adapter.loadInterstitialAd");
                    throw new RemoteException();
                }
            }
        } else {
            j.i(MediationInterstitialAdapter.class.getCanonicalName() + " or " + a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
    }

    public final void p2(C2573a aVar, e1 e1Var, b1 b1Var, String str, String str2, C0791Oa oa) {
        Object obj = this.f12709r;
        if (obj instanceof a) {
            j.d("Requesting interscroller ad from adapter.");
            try {
                a aVar2 = (a) obj;
                Xi xi = new Xi(9, (Object) oa, (Object) aVar2);
                Context context = (Context) C2574b.j2(aVar);
                e4(str, b1Var, str2);
                d4(b1Var);
                f4(b1Var);
                g4(b1Var, str);
                int i6 = e1Var.f2972v;
                int i7 = e1Var.f2969s;
                F1.j jVar = new F1.j(i6, i7);
                jVar.f1939g = true;
                jVar.f1940h = i7;
                xi.A(new C0117b(7, aVar2.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", (C0117b) null));
            } catch (Exception e4) {
                j.g("", e4);
                C7.u(aVar, e4, "adapter.loadInterscrollerAd");
                throw new RemoteException();
            }
        } else {
            String canonicalName = a.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            j.i(canonicalName + " #009 Class mismatch: " + canonicalName2);
            throw new RemoteException();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008a, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.Ab)).booleanValue() != false) goto L_0x009b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u2(p2.C2573a r7, com.google.android.gms.internal.ads.R9 r8, java.util.ArrayList r9) {
        /*
            r6 = this;
            java.lang.Object r8 = r6.f12709r
            boolean r0 = r8 instanceof S1.a
            if (r0 == 0) goto L_0x00b5
            com.google.android.gms.internal.ads.oa r0 = new com.google.android.gms.internal.ads.oa
            r1 = 7
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x0015:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L_0x00a9
            java.lang.Object r2 = r9.next()
            com.google.android.gms.internal.ads.V9 r2 = (com.google.android.gms.internal.ads.V9) r2
            java.lang.String r2 = r2.f12367r
            int r3 = r2.hashCode()
            switch(r3) {
                case -1396342996: goto L_0x0067;
                case -1052618729: goto L_0x005d;
                case -239580146: goto L_0x0053;
                case 604727084: goto L_0x0049;
                case 1167692200: goto L_0x003f;
                case 1778294298: goto L_0x0035;
                case 1911491517: goto L_0x002b;
                default: goto L_0x002a;
            }
        L_0x002a:
            goto L_0x0071
        L_0x002b:
            java.lang.String r3 = "rewarded_interstitial"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 3
            goto L_0x0072
        L_0x0035:
            java.lang.String r3 = "app_open_ad"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 6
            goto L_0x0072
        L_0x003f:
            java.lang.String r3 = "app_open"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 5
            goto L_0x0072
        L_0x0049:
            java.lang.String r3 = "interstitial"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 1
            goto L_0x0072
        L_0x0053:
            java.lang.String r3 = "rewarded"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 2
            goto L_0x0072
        L_0x005d:
            java.lang.String r3 = "native"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 4
            goto L_0x0072
        L_0x0067:
            java.lang.String r3 = "banner"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0071
            r2 = 0
            goto L_0x0072
        L_0x0071:
            r2 = -1
        L_0x0072:
            F1.c r3 = F1.c.APP_OPEN_AD
            r4 = 0
            switch(r2) {
                case 0: goto L_0x0099;
                case 1: goto L_0x0096;
                case 2: goto L_0x0093;
                case 3: goto L_0x0090;
                case 4: goto L_0x008d;
                case 5: goto L_0x009b;
                case 6: goto L_0x007a;
                default: goto L_0x0078;
            }
        L_0x0078:
            r3 = r4
            goto L_0x009b
        L_0x007a:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.Ab
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r2 = r5.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0078
            goto L_0x009b
        L_0x008d:
            F1.c r3 = F1.c.NATIVE
            goto L_0x009b
        L_0x0090:
            F1.c r3 = F1.c.REWARDED_INTERSTITIAL
            goto L_0x009b
        L_0x0093:
            F1.c r3 = F1.c.REWARDED
            goto L_0x009b
        L_0x0096:
            F1.c r3 = F1.c.INTERSTITIAL
            goto L_0x009b
        L_0x0099:
            F1.c r3 = F1.c.BANNER
        L_0x009b:
            if (r3 == 0) goto L_0x0015
            B2.B r2 = new B2.B
            r3 = 17
            r2.<init>(r3)
            r1.add(r2)
            goto L_0x0015
        L_0x00a9:
            S1.a r8 = (S1.a) r8
            java.lang.Object r7 = p2.C2574b.j2(r7)
            android.content.Context r7 = (android.content.Context) r7
            r8.initialize(r7, r0, r1)
            return
        L_0x00b5:
            android.os.RemoteException r7 = new android.os.RemoteException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0854Xa.u2(p2.a, com.google.android.gms.internal.ads.R9, java.util.ArrayList):void");
    }

    public final void x1() {
        Object obj = this.f12709r;
        if (obj instanceof S1.e) {
            try {
                ((S1.e) obj).onPause();
            } catch (Throwable th) {
                j.g("", th);
                throw new RemoteException();
            }
        }
    }

    public C0854Xa(a aVar) {
        this();
        this.f12709r = aVar;
    }

    public C0854Xa(S1.e eVar) {
        this();
        this.f12709r = eVar;
    }
}
