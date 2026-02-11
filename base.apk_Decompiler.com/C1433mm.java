package com.google.android.gms.internal.ads;

import A.d;
import B2.E0;
import K.h;
import L1.c;
import L1.m;
import M1.r;
import P1.F;
import Q1.a;
import W1.x;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import com.google.firebase.messaging.u;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.mm  reason: case insensitive filesystem */
public final class C1433mm extends E5 implements C1161gc {

    /* renamed from: r  reason: collision with root package name */
    public final Context f15282r;

    /* renamed from: s  reason: collision with root package name */
    public final C0710Cd f15283s;

    /* renamed from: t  reason: collision with root package name */
    public final C1747tt f15284t;

    /* renamed from: u  reason: collision with root package name */
    public final C1558pf f15285u;

    /* renamed from: v  reason: collision with root package name */
    public final ArrayDeque f15286v;

    /* renamed from: w  reason: collision with root package name */
    public final C1789ur f15287w;

    public C1433mm(Context context, C0710Cd cd, C1509oa oaVar, C1558pf pfVar, C1747tt ttVar, ArrayDeque arrayDeque, C1789ur urVar) {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
        H7.a(context);
        this.f15282r = context;
        this.f15283s = cd;
        this.f15284t = ttVar;
        this.f15285u = pfVar;
        this.f15286v = arrayDeque;
        this.f15287w = urVar;
    }

    public static C1306jr h4(C1306jr jrVar, C1438mr mrVar, C1904xa xaVar, C1745tr trVar, C1570pr prVar) {
        c a6 = xaVar.a("AFMA_getAdDictionary", C1860wa.f17355b, new Fi(11, (byte) 0));
        C7.T(jrVar, prVar);
        C1306jr a7 = mrVar.a(jrVar, C1350kr.BUILD_URL).o(a6).a();
        if (!((Boolean) C1062e8.f13994c.p()).booleanValue()) {
            return a7;
        }
        C1443mw r6 = C1443mw.r(a7);
        C0956br brVar = new C0956br(2, trVar, prVar);
        r6.a(new C1575pw(0, r6, brVar), C0724Ed.f9487g);
        return a7;
    }

    public static C1306jr i4(C1423mc mcVar, C1438mr mrVar, C0986cd cdVar) {
        C0693Aa aa = new C0693Aa(8, cdVar, mcVar);
        return mrVar.a(C7.t0(mcVar.f15205r), C1350kr.GMS_SIGNALS).o(aa).m(new Fi(10, (byte) 0)).a();
    }

    public static void j4(N2.c cVar, C1291jc jcVar, C1423mc mcVar) {
        Wv E02 = C7.E0(cVar, new C0789Nf(7), C0724Ed.f9481a);
        C0841Vb vb = new C0841Vb(23, mcVar, jcVar);
        E02.a(new C1575pw(0, E02, vb), C0724Ed.f9487g);
    }

    public final void Y1(C1423mc mcVar, C1291jc jcVar) {
        Bundle bundle;
        if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue() && (bundle = mcVar.f15204D) != null) {
            d.p(m.f2706B.j, bundle, "service-connected");
        }
        C1306jr d42 = d4(mcVar, Binder.getCallingUid());
        j4(d42, jcVar, mcVar);
        if (((Boolean) C1280j8.f14665e.p()).booleanValue()) {
            C1747tt ttVar = this.f15284t;
            Objects.requireNonNull(ttVar);
            d42.a(new Tl(3, (Object) ttVar), this.f15283s);
        }
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [com.google.android.gms.internal.ads.jc] */
    /* JADX WARNING: type inference failed for: r3v10, types: [com.google.android.gms.internal.ads.jc] */
    /* JADX WARNING: type inference failed for: r3v15, types: [com.google.android.gms.internal.ads.jc] */
    /* JADX WARNING: type inference failed for: r3v20, types: [com.google.android.gms.internal.ads.jc] */
    /* JADX WARNING: type inference failed for: r3v24, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r3v25, types: [com.google.android.gms.internal.ads.kc] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r6, android.os.Parcel r7, android.os.Parcel r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener"
            r3 = 0
            switch(r6) {
                case 1: goto L_0x0135;
                case 2: goto L_0x011a;
                case 3: goto L_0x0008;
                case 4: goto L_0x00f0;
                case 5: goto L_0x00c6;
                case 6: goto L_0x009b;
                case 7: goto L_0x0074;
                case 8: goto L_0x0009;
                default: goto L_0x0008;
            }
        L_0x0008:
            return r1
        L_0x0009:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.dc> r6 = com.google.android.gms.internal.ads.C1030dc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.dc r6 = (com.google.android.gms.internal.ads.C1030dc) r6
            android.os.IBinder r1 = r7.readStrongBinder()
            if (r1 != 0) goto L_0x0018
            goto L_0x002b
        L_0x0018:
            java.lang.String r2 = "com.google.android.gms.ads.internal.request.ITrustlessTokenListener"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C1335kc
            if (r4 == 0) goto L_0x0025
            com.google.android.gms.internal.ads.kc r3 = (com.google.android.gms.internal.ads.C1335kc) r3
            goto L_0x002b
        L_0x0025:
            com.google.android.gms.internal.ads.kc r3 = new com.google.android.gms.internal.ads.kc
            r4 = 0
            r3.<init>(r1, r2, r4)
        L_0x002b:
            com.google.android.gms.internal.ads.F5.b(r7)
            com.google.android.gms.internal.ads.J3 r7 = com.google.android.gms.internal.ads.C1807v8.f17159a
            java.lang.Object r7 = r7.p()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L_0x0053
            java.lang.String r7 = ""
            android.os.Parcel r1 = r3.R()     // Catch:{ RemoteException -> 0x004c }
            r1.writeString(r7)     // Catch:{ RemoteException -> 0x004c }
            com.google.android.gms.internal.ads.F5.c(r1, r6)     // Catch:{ RemoteException -> 0x004c }
            r3.U2(r1, r0)     // Catch:{ RemoteException -> 0x004c }
            goto L_0x006f
        L_0x004c:
            r6 = move-exception
            java.lang.String r7 = "Service can't call client"
            P1.F.n(r7, r6)
            goto L_0x006f
        L_0x0053:
            com.google.android.gms.internal.ads.pf r7 = r5.f15285u
            r7.getClass()
            java.lang.String r7 = r6.f13877r
            com.google.android.gms.internal.ads.rw r7 = com.google.android.gms.internal.ads.C1662rw.f16339s
            com.google.android.gms.internal.ads.Xi r1 = new com.google.android.gms.internal.ads.Xi
            r2 = 23
            r4 = 0
            r1.<init>(r3, r6, r2, r4)
            com.google.android.gms.internal.ads.Cd r6 = com.google.android.gms.internal.ads.C0724Ed.f9487g
            com.google.android.gms.internal.ads.pw r2 = new com.google.android.gms.internal.ads.pw
            r3 = 0
            r2.<init>(r3, r7, r1)
            r7.a(r2, r6)
        L_0x006f:
            r8.writeNoException()
            goto L_0x0146
        L_0x0074:
            java.lang.String r6 = r7.readString()
            android.os.IBinder r1 = r7.readStrongBinder()
            if (r1 != 0) goto L_0x007f
            goto L_0x0090
        L_0x007f:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1291jc
            if (r3 == 0) goto L_0x008b
            r3 = r2
            com.google.android.gms.internal.ads.jc r3 = (com.google.android.gms.internal.ads.C1291jc) r3
            goto L_0x0090
        L_0x008b:
            com.google.android.gms.internal.ads.hc r3 = new com.google.android.gms.internal.ads.hc
            r3.<init>(r1)
        L_0x0090:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.f1(r6, r3)
            r8.writeNoException()
            goto L_0x0146
        L_0x009b:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.mc> r6 = com.google.android.gms.internal.ads.C1423mc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.mc r6 = (com.google.android.gms.internal.ads.C1423mc) r6
            android.os.IBinder r1 = r7.readStrongBinder()
            if (r1 != 0) goto L_0x00aa
            goto L_0x00bb
        L_0x00aa:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1291jc
            if (r3 == 0) goto L_0x00b6
            r3 = r2
            com.google.android.gms.internal.ads.jc r3 = (com.google.android.gms.internal.ads.C1291jc) r3
            goto L_0x00bb
        L_0x00b6:
            com.google.android.gms.internal.ads.hc r3 = new com.google.android.gms.internal.ads.hc
            r3.<init>(r1)
        L_0x00bb:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.x2(r6, r3)
            r8.writeNoException()
            goto L_0x0146
        L_0x00c6:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.mc> r6 = com.google.android.gms.internal.ads.C1423mc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.mc r6 = (com.google.android.gms.internal.ads.C1423mc) r6
            android.os.IBinder r1 = r7.readStrongBinder()
            if (r1 != 0) goto L_0x00d5
            goto L_0x00e6
        L_0x00d5:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1291jc
            if (r3 == 0) goto L_0x00e1
            r3 = r2
            com.google.android.gms.internal.ads.jc r3 = (com.google.android.gms.internal.ads.C1291jc) r3
            goto L_0x00e6
        L_0x00e1:
            com.google.android.gms.internal.ads.hc r3 = new com.google.android.gms.internal.ads.hc
            r3.<init>(r1)
        L_0x00e6:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.k1(r6, r3)
            r8.writeNoException()
            goto L_0x0146
        L_0x00f0:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.mc> r6 = com.google.android.gms.internal.ads.C1423mc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.mc r6 = (com.google.android.gms.internal.ads.C1423mc) r6
            android.os.IBinder r1 = r7.readStrongBinder()
            if (r1 != 0) goto L_0x00ff
            goto L_0x0110
        L_0x00ff:
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1291jc
            if (r3 == 0) goto L_0x010b
            r3 = r2
            com.google.android.gms.internal.ads.jc r3 = (com.google.android.gms.internal.ads.C1291jc) r3
            goto L_0x0110
        L_0x010b:
            com.google.android.gms.internal.ads.hc r3 = new com.google.android.gms.internal.ads.hc
            r3.<init>(r1)
        L_0x0110:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.Y1(r6, r3)
            r8.writeNoException()
            goto L_0x0146
        L_0x011a:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.bc> r6 = com.google.android.gms.internal.ads.C0941bc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.bc r6 = (com.google.android.gms.internal.ads.C0941bc) r6
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x0129
            goto L_0x012e
        L_0x0129:
            java.lang.String r1 = "com.google.android.gms.ads.internal.request.IAdResponseListener"
            r6.queryLocalInterface(r1)
        L_0x012e:
            com.google.android.gms.internal.ads.F5.b(r7)
            r8.writeNoException()
            goto L_0x0146
        L_0x0135:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.bc> r6 = com.google.android.gms.internal.ads.C0941bc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.bc r6 = (com.google.android.gms.internal.ads.C0941bc) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            r8.writeNoException()
            r8.writeInt(r1)
        L_0x0146:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1433mm.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    /* JADX WARNING: type inference failed for: r13v0, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv, N2.c] */
    /* JADX WARNING: type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv, N2.c] */
    public final N2.c c4(C1423mc mcVar, int i6) {
        C1423mc mcVar2 = mcVar;
        if (!((Boolean) C1588q8.f16050a.p()).booleanValue()) {
            return C7.o0(new Exception("Split request is disabled."));
        }
        Tq tq = mcVar2.f15213z;
        if (tq == null) {
            return C7.o0(new Exception("Pool configuration missing from request."));
        }
        if (tq.f12028u == 0 || tq.f12029v == 0) {
            return C7.o0(new Exception("Caching is disabled."));
        }
        u uVar = m.f2706B.f2723q;
        a b6 = a.b();
        C1789ur urVar = this.f15287w;
        Context context = this.f15282r;
        C1904xa H3 = uVar.H(context, b6, urVar);
        C1558pf pfVar = this.f15285u;
        pfVar.getClass();
        C0986cd cdVar = new C0986cd(pfVar.f15873b, new h((Object) mcVar2, i6, 7));
        C1438mr mrVar = (C1438mr) ((C1417mD) cdVar.f13673u).e();
        C1306jr i42 = i4(mcVar2, mrVar, cdVar);
        C1570pr e4 = J7.e(context, 9);
        C1306jr h42 = h4(i42, mrVar, H3, (C1745tr) ((C1417mD) cdVar.f13672t).e(), e4);
        C1350kr krVar = C1350kr.GET_URL_AND_CACHE_KEY;
        List asList = Arrays.asList(new N2.c[]{i42, h42});
        C1258im imVar = new C1258im(this, h42, i42, mcVar2, e4);
        Ku ku = Mu.f10874s;
        asList.getClass();
        Mu p6 = Mu.p(asList);
        A7 a7 = new A7(6);
        C0710Cd cd = C0724Ed.f9487g;
        ? zv = new Zv(p6, true, false);
        zv.f14613G = new C1225hw(zv, a7, cd);
        zv.w();
        ? zv2 = new Zv(p6, true, false);
        zv2.f14613G = new C1225hw(zv2, imVar, mrVar.f15307a);
        zv2.w();
        return new C1498o6(mrVar, krVar, (String) null, zv, asList, zv2).a();
    }

    /* JADX WARNING: type inference failed for: r6v4, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r2v6, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r2v7, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r0v16, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r4v5, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    public final C1306jr d4(C1423mc mcVar, int i6) {
        C1345km kmVar;
        C1570pr prVar;
        C1306jr a6;
        C1423mc mcVar2 = mcVar;
        u uVar = m.f2706B.f2723q;
        a b6 = a.b();
        Context context = this.f15282r;
        C1904xa H3 = uVar.H(context, b6, this.f15287w);
        C1558pf pfVar = this.f15285u;
        pfVar.getClass();
        C0986cd cdVar = new C0986cd(pfVar.f15873b, new h((Object) mcVar2, i6, 7));
        c a7 = H3.a("google.afma.response.normalize", C1389lm.f15104d, C1860wa.f17356c);
        if (!((Boolean) C1588q8.f16050a.p()).booleanValue()) {
            String str = mcVar2.f15201A;
            kmVar = null;
            if (str != null && !str.isEmpty()) {
                F.m("Request contained a PoolKey but split request is disabled.");
            }
        } else {
            kmVar = g4(mcVar2.f15212y);
            if (kmVar == null) {
                F.m("Request contained a PoolKey but no matching parameters were found.");
            }
        }
        if (kmVar == null) {
            prVar = J7.e(context, 9);
        } else {
            prVar = kmVar.f14845d;
        }
        C1745tr trVar = (C1745tr) ((C1417mD) cdVar.f13672t).e();
        trVar.d(mcVar2.f15205r.getStringArrayList("ad_types"));
        C1609qm qmVar = new C1609qm(mcVar2.f15211x, trVar, prVar);
        Xi xi = new Xi(24, (Object) context, (Object) mcVar2.f15206s.f5011r);
        C1438mr mrVar = (C1438mr) ((C1417mD) cdVar.f13673u).e();
        C1570pr e4 = J7.e(context, 11);
        C1350kr krVar = C1350kr.PRE_PROCESS;
        C1350kr krVar2 = C1350kr.HTTP;
        if (kmVar == null) {
            C1306jr i42 = i4(mcVar2, mrVar, cdVar);
            C1306jr h42 = h4(i42, mrVar, H3, trVar, prVar);
            C1570pr e6 = J7.e(context, 10);
            List asList = Arrays.asList(new N2.c[]{h42, i42});
            C1340kh khVar = new C1340kh(h42, mcVar2, i42);
            Ku ku = Mu.f10874s;
            asList.getClass();
            Mu p6 = Mu.p(asList);
            A7 a72 = new A7(6);
            C0710Cd cd = C0724Ed.f9487g;
            c cVar = a7;
            ? zv = new Zv(p6, true, false);
            zv.f14613G = new C1225hw(zv, a72, cd);
            zv.w();
            ? zv2 = new Zv(p6, true, false);
            C0710Cd cd2 = mrVar.f15307a;
            zv2.f14613G = new C1225hw(zv2, khVar, cd2);
            zv2.w();
            C1438mr mrVar2 = mrVar;
            C1306jr a8 = new C1498o6(mrVar2, krVar2, (String) null, zv, asList, zv2).m(qmVar).m(new C1701sr(0, (Object) e6)).m(xi).a();
            C7.p0(a8, trVar, e6, false);
            C7.T(a8, e4);
            List asList2 = Arrays.asList(new N2.c[]{i42, h42, a8});
            E0 e02 = new E0(mcVar2, a8, i42, h42);
            Ku ku2 = Mu.f10874s;
            asList2.getClass();
            Mu p7 = Mu.p(asList2);
            A7 a73 = new A7(6);
            C0710Cd cd3 = C0724Ed.f9487g;
            ? zv3 = new Zv(p7, true, false);
            zv3.f14613G = new C1225hw(zv3, a73, cd3);
            zv3.w();
            ? zv4 = new Zv(p7, true, false);
            zv4.f14613G = new C1225hw(zv4, e02, cd2);
            zv4.w();
            C1350kr krVar3 = krVar;
            a6 = new C1498o6(mrVar2, krVar3, (String) null, zv3, asList2, zv4).o(cVar).a();
        } else {
            C1565pm pmVar = new C1565pm(kmVar.f14843b, kmVar.f14842a);
            C1570pr e7 = J7.e(context, 10);
            N2.c a9 = mrVar.a(C7.t0(pmVar), krVar2).m(qmVar).m(new C1701sr(0, (Object) e7)).m(xi).a();
            C7.p0(a9, trVar, e7, false);
            N2.c t02 = C7.t0(kmVar);
            C7.T(a9, e4);
            List asList3 = Arrays.asList(new N2.c[]{a9, t02});
            E4 e42 = new E4(8, a9, t02);
            Ku ku3 = Mu.f10874s;
            asList3.getClass();
            Mu p8 = Mu.p(asList3);
            A7 a74 = new A7(6);
            C0710Cd cd4 = C0724Ed.f9487g;
            ? zv5 = new Zv(p8, true, false);
            zv5.f14613G = new C1225hw(zv5, a74, cd4);
            zv5.w();
            ? zv6 = new Zv(p8, true, false);
            zv6.f14613G = new C1225hw(zv6, e42, mrVar.f15307a);
            zv6.w();
            a6 = new C1498o6(mrVar, krVar, (String) null, zv5, asList3, zv6).o(a7).a();
        }
        C7.p0(a6, trVar, e4, false);
        return a6;
    }

    public final N2.c e4(C1423mc mcVar, int i6) {
        C1423mc mcVar2 = mcVar;
        u uVar = m.f2706B.f2723q;
        a b6 = a.b();
        Context context = this.f15282r;
        C1904xa H3 = uVar.H(context, b6, this.f15287w);
        if (!((Boolean) C1719t8.f16697a.p()).booleanValue()) {
            return C7.o0(new Exception("Signal collection disabled."));
        }
        C1558pf pfVar = this.f15285u;
        pfVar.getClass();
        h hVar = new h((Object) mcVar2, i6, 7);
        C1558pf pfVar2 = pfVar.f15873b;
        C1417mD b7 = C1417mD.b(new C1126fl(pfVar2.f15898p, 25));
        Gp gp = new Gp(1, hVar);
        Gp gp2 = new Gp(2, hVar);
        Gp gp3 = new Gp(4, hVar);
        Gp gp4 = gp2;
        C1338kf kfVar = pfVar2.f15883g;
        C1417mD mDVar = pfVar2.f15877d;
        Gp gp5 = gp3;
        x xVar = new x(kfVar, mDVar, (C1636rD) gp, (C1636rD) gp4, (C1636rD) gp5, 17);
        C1294jf jfVar = new C1294jf(kfVar, 27);
        Gp gp6 = new Gp(0, hVar);
        C0712Cf cf = new C0712Cf(24, gp6);
        C1382lf lfVar = new C1382lf(mDVar, kfVar, 7);
        C1781uj ujVar = new C1781uj(26);
        Gp gp7 = new Gp(3, hVar);
        Gp gp8 = gp6;
        Gp gp9 = new Gp(6, hVar);
        C1417mD mDVar2 = pfVar2.f15860O;
        C1417mD mDVar3 = mDVar;
        Gp gp10 = gp7;
        Gp gp11 = gp5;
        Sk sk = new Sk(mDVar2, gp10, gp11, gp8, mDVar3, gp9, gp9);
        C1382lf lfVar2 = lfVar;
        C1524op opVar = new C1524op(gp8, mDVar2, mDVar, 1);
        Gp gp12 = new Gp(5, hVar);
        C1417mD b8 = C1417mD.b(Ih.f10304R);
        C1417mD b9 = C1417mD.b(C1554pb.f15813v);
        C1417mD b10 = C1417mD.b(C1766uB.f16892n);
        C0712Cf cf2 = cf;
        C1417mD b11 = C1417mD.b(C1554pb.f15814w);
        int i7 = C1549pD.f15769b;
        C1294jf jfVar2 = jfVar;
        LinkedHashMap F6 = C7.F(4);
        C1524op opVar2 = opVar;
        C1350kr krVar = C1350kr.GMS_SIGNALS;
        C1417mD mDVar4 = b7;
        I7.n("provider", b8);
        F6.put(krVar, b8);
        C1350kr krVar2 = C1350kr.BUILD_URL;
        I7.n("provider", b9);
        F6.put(krVar2, b9);
        C1350kr krVar3 = C1350kr.HTTP;
        I7.n("provider", b10);
        F6.put(krVar3, b10);
        C1350kr krVar4 = C1350kr.PRE_PROCESS;
        I7.n("provider", b11);
        F6.put(krVar4, b11);
        C1417mD b12 = C1417mD.b(new C0897ad(gp12, pfVar2.f15883g, new C1373lD(F6), 11));
        int i8 = C1680sD.f16435c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b12);
        C1417mD b13 = C1417mD.b(new Go(pfVar2.f15877d, new C1735th(new C1680sD(list, arrayList), 24), 17));
        Context context2 = pfVar2.f15871a.f14414b;
        I7.A(context2);
        Object e4 = pfVar2.f15856K0.e();
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        String string = ((C1423mc) hVar.f2547t).f15205r.getString("ms");
        if (string == null) {
            string = "";
        }
        C1786uo uoVar = new C1786uo(6, cd, string);
        C0710Cd cd2 = C0724Ed.f9481a;
        I7.A(cd2);
        ArrayList arrayList2 = mcVar2.f15209v;
        I7.A(arrayList2);
        C1786uo uoVar2 = new C1786uo(7, cd2, arrayList2);
        C1329kD a6 = C1417mD.a(xVar);
        C1329kD a7 = C1417mD.a(jfVar2);
        C1417mD.a(cf2);
        C1329kD a8 = C1417mD.a(lfVar2);
        C1329kD a9 = C1417mD.a(ujVar);
        C1417mD.a(sk);
        C1329kD a10 = C1417mD.a(opVar2);
        I7.A(cd2);
        C1745tr trVar = (C1745tr) mDVar4.e();
        Yk yk = (Yk) pfVar2.f15914x.e();
        HashSet hashSet = new HashSet();
        hashSet.add((Dp) e4);
        hashSet.add(uoVar);
        hashSet.add(uoVar2);
        D7 d7 = H7.f9828A5;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            hashSet.add((C1655rp) a6.e());
        }
        D7 d72 = H7.f9835B5;
        F7 f7 = rVar.f3038c;
        if (((Boolean) f7.a(d72)).booleanValue()) {
            hashSet.add((C1655rp) a7.e());
        }
        if (((Boolean) f7.a(H7.D5)).booleanValue()) {
            hashSet.add((C1655rp) a8.e());
        }
        if (((Boolean) f7.a(H7.f9854E5)).booleanValue()) {
            hashSet.add((C1655rp) a9.e());
        }
        if (((Boolean) f7.a(H7.f9987Z2)).booleanValue()) {
            hashSet.add((C1655rp) a10.e());
        }
        c a11 = H3.a("google.afma.request.getSignals", C1860wa.f17355b, C1860wa.f17356c);
        C1570pr e6 = J7.e(context, 22);
        C1498o6 o6 = ((C1438mr) b13.e()).a(C7.t0(mcVar2.f15205r), C1350kr.GET_SIGNALS).m(new C1701sr(0, (Object) e6)).o(new C0693Aa(9, new C1743tp(context2, cd2, hashSet, trVar, yk), mcVar2));
        C1350kr krVar5 = C1350kr.JS_SIGNALS;
        C1306jr a12 = ((C1438mr) o6.f15511w).a(o6.a(), krVar5).o(a11).a();
        C1745tr trVar2 = (C1745tr) mDVar4.e();
        Bundle bundle = mcVar2.f15205r;
        trVar2.d(bundle.getStringArrayList("ad_types"));
        trVar2.f(bundle.getBundle("extras"));
        C7.p0(a12, trVar2, e6, true);
        if (((Boolean) C1280j8.f14666f.p()).booleanValue()) {
            C1747tt ttVar = this.f15284t;
            Objects.requireNonNull(ttVar);
            a12.a(new Tl(3, (Object) ttVar), this.f15283s);
        }
        return a12;
    }

    public final void f1(String str, C1291jc jcVar) {
        j4(f4(str), jcVar, (C1423mc) null);
    }

    public final N2.c f4(String str) {
        if (!((Boolean) C1588q8.f16050a.p()).booleanValue()) {
            return C7.o0(new Exception("Split request is disabled."));
        }
        InputStream inputStream = new InputStream();
        if (g4(str) == null) {
            return C7.o0(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str))));
        }
        return C7.t0(inputStream);
    }

    public final synchronized C1345km g4(String str) {
        Iterator it = this.f15286v.iterator();
        while (it.hasNext()) {
            C1345km kmVar = (C1345km) it.next();
            if (kmVar.f14844c.equals(str)) {
                it.remove();
                return kmVar;
            }
        }
        return null;
    }

    public final void k1(C1423mc mcVar, C1291jc jcVar) {
        Bundle bundle;
        if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue() && (bundle = mcVar.f15204D) != null) {
            d.p(m.f2706B.j, bundle, "service-connected");
        }
        j4(e4(mcVar, Binder.getCallingUid()), jcVar, mcVar);
    }

    public final void x2(C1423mc mcVar, C1291jc jcVar) {
        j4(c4(mcVar, Binder.getCallingUid()), jcVar, mcVar);
    }
}
