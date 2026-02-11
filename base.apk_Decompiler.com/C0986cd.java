package com.google.android.gms.internal.ads;

import A1.p;
import B2.C0044k0;
import B2.V0;
import F3.c;
import L1.m;
import M1.r;
import O4.X1;
import O4.d2;
import P1.F;
import P1.H;
import P1.K;
import P2.C0354g;
import P2.C0358k;
import P2.C0359l;
import Q1.j;
import Q3.D;
import S3.A;
import S3.C0380b;
import S3.C0384f;
import S3.E;
import S3.y;
import T.L;
import T.M;
import T.f0;
import T3.g;
import T3.h;
import T3.k;
import U3.d;
import U3.f;
import U3.i;
import W1.l;
import W1.x;
import X2.t;
import X4.a;
import Y0.V;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.View;
import com.google.android.gms.internal.measurement.B1;
import com.google.android.gms.internal.measurement.C2048g;
import com.google.android.gms.internal.measurement.C2054h0;
import com.google.android.gms.internal.measurement.C2078m;
import com.google.android.gms.internal.measurement.C2083n;
import com.google.android.gms.internal.measurement.C2088o;
import com.google.android.gms.internal.measurement.C2112t;
import com.google.android.gms.internal.measurement.C2135x2;
import com.google.android.gms.internal.measurement.D0;
import com.google.android.gms.internal.measurement.E1;
import com.google.android.gms.internal.measurement.q4;
import e3.C2247a;
import f3.n;
import i1.C2336a;
import io.flutter.Build;
import java.io.IOException;
import java.io.Reader;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import m2.C2399a;
import m2.b;
import org.json.JSONException;
import org.json.JSONObject;
import w1.C2765b;
import x3.u0;
import x5.C2929t;
import x5.C2931v;
import x5.W;

/* renamed from: com.google.android.gms.internal.ads.cd  reason: case insensitive filesystem */
public class C0986cd implements C2765b, R1, C1531ow, C0745Hd, C1220hr, C2336a {

    /* renamed from: w  reason: collision with root package name */
    public static C0986cd f13669w;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13670r;

    /* renamed from: s  reason: collision with root package name */
    public Object f13671s;

    /* renamed from: t  reason: collision with root package name */
    public Object f13672t;

    /* renamed from: u  reason: collision with root package name */
    public Object f13673u;

    /* renamed from: v  reason: collision with root package name */
    public Object f13674v;

    public /* synthetic */ C0986cd(int i6, boolean z3) {
        this.f13670r = i6;
    }

    public static C0986cd q(Reader reader, C1423mc mcVar) {
        try {
            C0986cd cdVar = new C0986cd(new JsonReader(reader), mcVar);
            b.d(reader);
            return cdVar;
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e4) {
            throw new Ll("unable to parse ServerResponse", e4);
        } catch (Throwable th) {
            b.d(reader);
            throw th;
        }
    }

    public static synchronized C0986cd w(Context context) {
        synchronized (C0986cd.class) {
            try {
                C0986cd cdVar = f13669w;
                if (cdVar != null) {
                    return cdVar;
                }
                Context applicationContext = context.getApplicationContext();
                H7.a(applicationContext);
                m mVar = m.f2706B;
                H d6 = mVar.f2714g.d();
                d6.p(applicationContext);
                applicationContext.getClass();
                C2399a aVar = mVar.j;
                aVar.getClass();
                C1118fd fdVar = mVar.f2730x;
                I7.G(C1118fd.class, fdVar);
                C0986cd cdVar2 = new C0986cd(applicationContext, aVar, d6, fdVar);
                f13669w = cdVar2;
                C0856Xc xc = (C0856Xc) ((C1417mD) cdVar2.f13672t).e();
                SharedPreferences sharedPreferences = xc.f12717b;
                sharedPreferences.registerOnSharedPreferenceChangeListener(xc);
                xc.onSharedPreferenceChanged(sharedPreferences, "gad_has_consent_for_cookies");
                D7 d7 = H7.f9856F0;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                    xc.onSharedPreferenceChanged(sharedPreferences, "IABTCF_TCString");
                } else {
                    xc.onSharedPreferenceChanged(sharedPreferences, "IABTCF_PurposeConsents");
                }
                C1250id idVar = (C1250id) ((C1417mD) f13669w.f13674v).e();
                if (((Boolean) rVar.f3038c.a(H7.f10148y0)).booleanValue()) {
                    HashMap I = K.I((String) rVar.f3038c.a(H7.f10153z0));
                    for (String a6 : I.keySet()) {
                        idVar.a(a6);
                    }
                    C1162gd gdVar = new C1162gd(idVar, I);
                    synchronized (idVar) {
                        idVar.f14562b.add(gdVar);
                    }
                }
                C0986cd cdVar3 = f13669w;
                return cdVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.mC, com.google.android.gms.internal.ads.Kh] */
    public Kh A(Set set) {
        return new C1416mC(set);
    }

    public C1182gx B() {
        C1701sr srVar;
        C0932bB b6;
        C1444mx mxVar = (C1444mx) this.f13671s;
        if (mxVar != null) {
            C1701sr srVar2 = (C1701sr) this.f13672t;
            if (srVar2 == null || (srVar = (C1701sr) this.f13673u) == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (mxVar.f15313a == ((C0932bB) srVar2.f16645s).f13419a.length) {
                if (mxVar.f15314b != ((C0932bB) srVar.f16645s).f13419a.length) {
                    throw new GeneralSecurityException("HMAC key size mismatch");
                } else if (mxVar.a() && ((Integer) this.f13674v) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                } else if (((C1444mx) this.f13671s).a() || ((Integer) this.f13674v) == null) {
                    C1400lx lxVar = ((C1444mx) this.f13671s).f15317e;
                    if (lxVar == C1400lx.f15140e) {
                        b6 = Ey.f9554a;
                    } else if (lxVar == C1400lx.f15139d) {
                        b6 = Ey.a(((Integer) this.f13674v).intValue());
                    } else if (lxVar == C1400lx.f15138c) {
                        b6 = Ey.b(((Integer) this.f13674v).intValue());
                    } else {
                        throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(((C1444mx) this.f13671s).f15317e)));
                    }
                    return new C1182gx((C1444mx) this.f13671s, (C1701sr) this.f13672t, (C1701sr) this.f13673u, b6, (Integer) this.f13674v);
                } else {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
            } else {
                throw new GeneralSecurityException("AES key size mismatch");
            }
        } else {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
    }

    public C1795ux C() {
        Integer num = (Integer) this.f13671s;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        } else if (((Integer) this.f13672t) == null) {
            throw new GeneralSecurityException("IV size is not set");
        } else if (((Integer) this.f13673u) != null) {
            int intValue = num.intValue();
            ((Integer) this.f13672t).getClass();
            ((Integer) this.f13673u).getClass();
            return new C1795ux(intValue, (Mw) this.f13674v);
        } else {
            throw new GeneralSecurityException("Tag size is not set");
        }
    }

    public C0354g a() {
        l lVar;
        C2247a b6;
        C0359l lVar2 = (C0359l) this.f13671s;
        if (lVar2 != null) {
            l lVar3 = (l) this.f13672t;
            if (lVar3 == null || (lVar = (l) this.f13673u) == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (lVar2.f4703a == ((C2247a) lVar3.f6343s).f19373a.length) {
                if (lVar2.f4704b != ((C2247a) lVar.f6343s).f19373a.length) {
                    throw new GeneralSecurityException("HMAC key size mismatch");
                } else if (lVar2.a() && ((Integer) this.f13674v) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                } else if (((C0359l) this.f13671s).a() || ((Integer) this.f13674v) == null) {
                    C0358k kVar = ((C0359l) this.f13671s).f4707e;
                    if (kVar == C0358k.j) {
                        b6 = t.f6686a;
                    } else if (kVar == C0358k.f4684i) {
                        b6 = t.a(((Integer) this.f13674v).intValue());
                    } else if (kVar == C0358k.f4683h) {
                        b6 = t.b(((Integer) this.f13674v).intValue());
                    } else {
                        throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + ((C0359l) this.f13671s).f4707e);
                    }
                    return new C0354g((C0359l) this.f13671s, (l) this.f13672t, (l) this.f13673u, b6, (Integer) this.f13674v);
                } else {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
            } else {
                throw new GeneralSecurityException("AES key size mismatch");
            }
        } else {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
    }

    public P2.r b() {
        Integer num = (Integer) this.f13671s;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        } else if (((C0358k) this.f13674v) == null) {
            throw new GeneralSecurityException("Variant is not set");
        } else if (((Integer) this.f13672t) == null) {
            throw new GeneralSecurityException("IV size is not set");
        } else if (((Integer) this.f13673u) != null) {
            return new P2.r(num.intValue(), ((Integer) this.f13672t).intValue(), ((Integer) this.f13673u).intValue(), (C0358k) this.f13674v);
        } else {
            throw new GeneralSecurityException("Tag size is not set");
        }
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [S3.A, java.lang.Object] */
    public HashMap c(Map map, Map map2, Set set) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (k kVar : map.values()) {
            d dVar = (d) map2.get(kVar.f5910a);
            h hVar = kVar.f5910a;
            if (set.contains(hVar) && (dVar == null || (dVar.f5983b instanceof U3.l))) {
                hashMap.put(hVar, kVar);
            } else if (dVar != null) {
                U3.h hVar2 = dVar.f5983b;
                hashMap2.put(hVar, hVar2.d());
                hVar2.a(kVar, hVar2.d(), new n(new Date()));
            } else {
                hashMap2.put(hVar, f.f5984b);
            }
        }
        hashMap2.putAll(l(hashMap));
        HashMap hashMap3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            ? obj = new Object();
            obj.f5489a = (k) entry.getValue();
            obj.f5490b = (f) hashMap2.get(entry.getKey());
            hashMap3.put((h) entry.getKey(), obj);
        }
        return hashMap3;
    }

    /* JADX INFO: finally extract failed */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public void d(L5.g r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f13674v
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            monitor-enter(r11)
            boolean r12 = r0.remove(r12)     // Catch:{ all -> 0x00c0 }
            if (r12 == 0) goto L_0x00b8
            monitor-exit(r11)
            byte[] r12 = I5.b.f2370a
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            monitor-enter(r11)
            java.lang.Object r0 = r11.f13672t     // Catch:{ all -> 0x003c }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x003c }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x003c }
            java.lang.String r1 = "readyAsyncCalls.iterator()"
            n5.h.d(r1, r0)     // Catch:{ all -> 0x003c }
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x003c }
            r2 = 0
            if (r1 == 0) goto L_0x0046
            java.lang.Object r0 = r0.next()     // Catch:{ all -> 0x003c }
            if (r0 != 0) goto L_0x0040
            java.lang.Object r0 = r11.f13673u     // Catch:{ all -> 0x003c }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x003c }
            int r0 = r0.size()     // Catch:{ all -> 0x003c }
            r1 = 64
            if (r0 < r1) goto L_0x003b
            goto L_0x0046
        L_0x003b:
            throw r2     // Catch:{ all -> 0x003c }
        L_0x003c:
            r0 = move-exception
            r12 = r0
            goto L_0x00b6
        L_0x0040:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException     // Catch:{ all -> 0x003c }
            r12.<init>()     // Catch:{ all -> 0x003c }
            throw r12     // Catch:{ all -> 0x003c }
        L_0x0046:
            monitor-enter(r11)     // Catch:{ all -> 0x003c }
            java.lang.Object r0 = r11.f13673u     // Catch:{ all -> 0x00b2 }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x00b2 }
            r0.size()     // Catch:{ all -> 0x00b2 }
            java.lang.Object r0 = r11.f13674v     // Catch:{ all -> 0x00b2 }
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch:{ all -> 0x00b2 }
            r0.size()     // Catch:{ all -> 0x00b2 }
            monitor-exit(r11)     // Catch:{ all -> 0x003c }
            monitor-exit(r11)
            int r0 = r12.size()
            if (r0 <= 0) goto L_0x00b1
            r0 = 0
            java.lang.Object r12 = r12.get(r0)
            if (r12 != 0) goto L_0x00ab
            monitor-enter(r11)
            java.lang.Object r12 = r11.f13671s     // Catch:{ all -> 0x009d }
            java.util.concurrent.ThreadPoolExecutor r12 = (java.util.concurrent.ThreadPoolExecutor) r12     // Catch:{ all -> 0x009d }
            if (r12 != 0) goto L_0x00a0
            java.util.concurrent.ThreadPoolExecutor r3 = new java.util.concurrent.ThreadPoolExecutor     // Catch:{ all -> 0x009d }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x009d }
            java.util.concurrent.SynchronousQueue r9 = new java.util.concurrent.SynchronousQueue     // Catch:{ all -> 0x009d }
            r9.<init>()     // Catch:{ all -> 0x009d }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x009d }
            r12.<init>()     // Catch:{ all -> 0x009d }
            java.lang.String r1 = I5.b.f2376g     // Catch:{ all -> 0x009d }
            r12.append(r1)     // Catch:{ all -> 0x009d }
            java.lang.String r1 = " Dispatcher"
            r12.append(r1)     // Catch:{ all -> 0x009d }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x009d }
            java.lang.String r1 = "name"
            n5.h.e(r1, r12)     // Catch:{ all -> 0x009d }
            I5.a r10 = new I5.a     // Catch:{ all -> 0x009d }
            r10.<init>(r12, r0)     // Catch:{ all -> 0x009d }
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 60
            r4 = 0
            r3.<init>(r4, r5, r6, r8, r9, r10)     // Catch:{ all -> 0x009d }
            r11.f13671s = r3     // Catch:{ all -> 0x009d }
            goto L_0x00a0
        L_0x009d:
            r0 = move-exception
            r12 = r0
            goto L_0x00a9
        L_0x00a0:
            java.lang.Object r12 = r11.f13671s     // Catch:{ all -> 0x009d }
            java.util.concurrent.ThreadPoolExecutor r12 = (java.util.concurrent.ThreadPoolExecutor) r12     // Catch:{ all -> 0x009d }
            n5.h.b(r12)     // Catch:{ all -> 0x009d }
            monitor-exit(r11)
            throw r2
        L_0x00a9:
            monitor-exit(r11)     // Catch:{ all -> 0x009d }
            throw r12
        L_0x00ab:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException
            r12.<init>()
            throw r12
        L_0x00b1:
            return
        L_0x00b2:
            r0 = move-exception
            r12 = r0
            monitor-exit(r11)     // Catch:{ all -> 0x00b2 }
            throw r12     // Catch:{ all -> 0x003c }
        L_0x00b6:
            monitor-exit(r11)
            throw r12
        L_0x00b8:
            java.lang.AssertionError r12 = new java.lang.AssertionError     // Catch:{ all -> 0x00c0 }
            java.lang.String r0 = "Call wasn't in-flight!"
            r12.<init>(r0)     // Catch:{ all -> 0x00c0 }
            throw r12     // Catch:{ all -> 0x00c0 }
        L_0x00c0:
            r0 = move-exception
            r12 = r0
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0986cd.d(L5.g):void");
    }

    public c e(Iterable iterable) {
        return h(((E) this.f13671s).F(iterable), new HashSet());
    }

    public c f(D d6, T3.b bVar, C3.c cVar) {
        HashMap z3 = ((C0380b) this.f13673u).z(d6.f5125f, bVar.f5894t);
        HashMap s6 = ((E) this.f13671s).s(d6, bVar, z3.keySet(), cVar);
        for (Map.Entry entry : z3.entrySet()) {
            if (!s6.containsKey(entry.getKey())) {
                s6.put((h) entry.getKey(), k.g((h) entry.getKey()));
            }
        }
        c cVar2 = g.f5902a;
        for (Map.Entry entry2 : s6.entrySet()) {
            d dVar = (d) z3.get(entry2.getKey());
            if (dVar != null) {
                f fVar = f.f5984b;
                n nVar = new n(new Date());
                dVar.f5983b.a((k) entry2.getValue(), fVar, nVar);
            }
            if (d6.g((k) entry2.getValue())) {
                cVar2 = cVar2.k((h) entry2.getKey(), (k) entry2.getValue());
            }
        }
        return cVar2;
    }

    public c g(D d6, T3.b bVar, C3.c cVar) {
        k kVar;
        D d7 = d6;
        boolean e4 = d7.e();
        T3.m mVar = d7.f5125f;
        if (e4) {
            F3.b bVar2 = g.f5902a;
            h hVar = new h(mVar);
            d E = ((C0380b) this.f13673u).E(hVar);
            if (E == null || (E.f5983b instanceof U3.l)) {
                kVar = ((E) this.f13671s).x(hVar);
            } else {
                kVar = k.g(hVar);
            }
            if (E != null) {
                E.f5983b.a(kVar, f.f5984b, new n(new Date()));
            }
            if (kVar.d()) {
                return bVar2.k(kVar.f5910a, kVar);
            }
            return bVar2;
        }
        String str = d7.f5126g;
        if (str != null) {
            u0.l("Currently we only support collection group queries at the root.", mVar.h(), new Object[0]);
            c cVar2 = g.f5902a;
            for (T3.m b6 : ((C0384f) this.f13674v).c(str)) {
                for (Map.Entry entry : f(new D((T3.m) b6.b(str), (String) null, d7.f5124e, d7.f5120a, d7.f5127h, d7.f5128i, d7.j, d7.f5129k), bVar, cVar)) {
                    cVar2 = cVar2.k((h) entry.getKey(), (k) entry.getValue());
                }
            }
            return cVar2;
        }
        T3.b bVar3 = bVar;
        C3.c cVar3 = cVar;
        return f(d6, bVar, cVar);
    }

    public Object get() {
        return new p((Executor) ((a) this.f13671s).get(), (B1.d) ((a) this.f13672t).get(), (A1.d) ((V) this.f13673u).get(), (C1.c) ((a) this.f13674v).get());
    }

    public c h(Map map, HashSet hashSet) {
        HashMap hashMap = new HashMap();
        j(hashMap, map.keySet());
        c cVar = g.f5902a;
        for (Map.Entry entry : c(map, hashMap, hashSet).entrySet()) {
            cVar = cVar.k((h) entry.getKey(), ((A) entry.getValue()).f5489a);
        }
        return cVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007a, code lost:
        r9 = r2;
        r15 = r4;
        r13 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(byte[] r35, int r36, int r37, com.google.android.gms.internal.ads.S1 r38) {
        /*
            r34 = this;
            r0 = r34
            r1 = r36
            r2 = 128(0x80, float:1.794E-43)
            int r4 = r1 + r37
            java.lang.Object r5 = r0.f13671s
            com.google.android.gms.internal.ads.fn r5 = (com.google.android.gms.internal.ads.C1128fn) r5
            r6 = r35
            r5.h(r4, r6)
            r5.j(r1)
            java.lang.Object r1 = r0.f13674v
            java.util.zip.Inflater r1 = (java.util.zip.Inflater) r1
            if (r1 != 0) goto L_0x0021
            java.util.zip.Inflater r1 = new java.util.zip.Inflater
            r1.<init>()
            r0.f13674v = r1
        L_0x0021:
            java.lang.Object r1 = r0.f13674v
            java.util.zip.Inflater r1 = (java.util.zip.Inflater) r1
            java.lang.Object r4 = r0.f13672t
            com.google.android.gms.internal.ads.fn r4 = (com.google.android.gms.internal.ads.C1128fn) r4
            boolean r1 = com.google.android.gms.internal.ads.So.f(r5, r4, r1)
            if (r1 == 0) goto L_0x0036
            byte[] r1 = r4.f14189a
            int r4 = r4.f14191c
            r5.h(r4, r1)
        L_0x0036:
            java.lang.Object r1 = r0.f13673u
            com.google.android.gms.internal.ads.d2 r1 = (com.google.android.gms.internal.ads.C1012d2) r1
            r4 = 0
            r1.f13790d = r4
            r1.f13791e = r4
            r1.f13792f = r4
            r1.f13793g = r4
            r1.f13794h = r4
            r1.f13795i = r4
            com.google.android.gms.internal.ads.fn r6 = r1.f13787a
            r6.g(r4)
            r1.f13789c = r4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x0053:
            int r7 = r5.o()
            r9 = 3
            if (r7 < r9) goto L_0x0259
            int r7 = r5.f14191c
            int r10 = r5.v()
            int r11 = r5.z()
            int r12 = r5.f14190b
            int r12 = r12 + r11
            if (r12 <= r7) goto L_0x0073
            r5.j(r7)
            r9 = r2
            r15 = r4
            r13 = 0
            r17 = 1
            goto L_0x0250
        L_0x0073:
            int[] r7 = r1.f13788b
            if (r10 == r2) goto L_0x0185
            switch(r10) {
                case 20: goto L_0x00e7;
                case 21: goto L_0x00a4;
                case 22: goto L_0x0081;
                default: goto L_0x007a;
            }
        L_0x007a:
            r9 = r2
            r15 = r4
            r13 = 0
        L_0x007d:
            r17 = 1
            goto L_0x024d
        L_0x0081:
            r7 = 19
            if (r11 >= r7) goto L_0x0086
            goto L_0x007a
        L_0x0086:
            int r7 = r5.z()
            r1.f13790d = r7
            int r7 = r5.z()
            r1.f13791e = r7
            r7 = 11
            r5.k(r7)
            int r7 = r5.z()
            r1.f13792f = r7
            int r7 = r5.z()
            r1.f13793g = r7
            goto L_0x007a
        L_0x00a4:
            r7 = 4
            if (r11 >= r7) goto L_0x00a8
            goto L_0x007a
        L_0x00a8:
            r5.k(r9)
            int r9 = r5.v()
            r9 = r9 & r2
            int r10 = r11 + -4
            if (r9 == 0) goto L_0x00d0
            r9 = 7
            if (r10 < r9) goto L_0x007a
            int r9 = r5.x()
            if (r9 < r7) goto L_0x007a
            int r7 = r5.z()
            r1.f13794h = r7
            int r7 = r5.z()
            r1.f13795i = r7
            int r9 = r9 + -4
            r6.g(r9)
            int r10 = r11 + -11
        L_0x00d0:
            int r7 = r6.f14190b
            int r9 = r6.f14191c
            if (r7 >= r9) goto L_0x007a
            if (r10 <= 0) goto L_0x007a
            int r9 = r9 - r7
            int r9 = java.lang.Math.min(r10, r9)
            byte[] r10 = r6.f14189a
            r5.f(r10, r7, r9)
            int r7 = r7 + r9
            r6.j(r7)
            goto L_0x007a
        L_0x00e7:
            int r9 = r11 % 5
            r10 = 2
            if (r9 == r10) goto L_0x00f0
            r37 = r5
            goto L_0x017d
        L_0x00f0:
            r5.k(r10)
            java.util.Arrays.fill(r7, r4)
            int r11 = r11 / 5
            r9 = r4
        L_0x00f9:
            if (r9 >= r11) goto L_0x0178
            int r10 = r5.v()
            int r14 = r5.v()
            int r15 = r5.v()
            int r16 = r5.v()
            int r17 = r5.v()
            double r13 = (double) r14
            int r15 = r15 + -128
            int r2 = r16 + -128
            int r16 = r17 << 24
            int r17 = com.google.android.gms.internal.ads.So.f11890a
            r17 = 1
            double r3 = (double) r15
            r19 = 4608992865850220347(0x3ff66e978d4fdf3b, double:1.402)
            double r19 = r19 * r3
            r21 = r3
            double r3 = r19 + r13
            int r3 = (int) r3
            r4 = 255(0xff, float:3.57E-43)
            int r3 = java.lang.Math.min(r3, r4)
            r15 = 0
            int r3 = java.lang.Math.max(r15, r3)
            int r3 = r3 << 16
            r37 = r5
            double r4 = (double) r2
            r19 = 4599871095020959050(0x3fd60663c74fb54a, double:0.34414)
            double r19 = r19 * r4
            double r19 = r13 - r19
            r23 = 4604607620821057148(0x3fe6da3c21187e7c, double:0.71414)
            double r21 = r21 * r23
            r23 = r3
            double r2 = r19 - r21
            int r2 = (int) r2
            r15 = 255(0xff, float:3.57E-43)
            int r2 = java.lang.Math.min(r2, r15)
            r3 = 0
            int r2 = java.lang.Math.max(r3, r2)
            int r2 = r2 << 8
            r19 = 4610659197712347431(0x3ffc5a1cac083127, double:1.772)
            double r4 = r4 * r19
            double r4 = r4 + r13
            int r4 = (int) r4
            int r4 = java.lang.Math.min(r4, r15)
            int r4 = java.lang.Math.max(r3, r4)
            r3 = r16 | r23
            r2 = r2 | r3
            r2 = r2 | r4
            r7[r10] = r2
            int r9 = r9 + 1
            r5 = r37
            r2 = 128(0x80, float:1.794E-43)
            r4 = 0
            goto L_0x00f9
        L_0x0178:
            r37 = r5
            r2 = 1
            r1.f13789c = r2
        L_0x017d:
            r5 = r37
            r9 = 128(0x80, float:1.794E-43)
            r13 = 0
            r15 = 0
            goto L_0x007d
        L_0x0185:
            r37 = r5
            int r2 = r1.f13790d
            if (r2 == 0) goto L_0x01a3
            int r2 = r1.f13791e
            if (r2 == 0) goto L_0x01a3
            int r2 = r1.f13794h
            if (r2 == 0) goto L_0x01a3
            int r2 = r1.f13795i
            if (r2 == 0) goto L_0x01a3
            int r2 = r6.f14191c
            if (r2 == 0) goto L_0x01a3
            int r3 = r6.f14190b
            if (r3 != r2) goto L_0x01a3
            boolean r2 = r1.f13789c
            if (r2 != 0) goto L_0x01a9
        L_0x01a3:
            r9 = 128(0x80, float:1.794E-43)
            r17 = 1
            goto L_0x0238
        L_0x01a9:
            r15 = 0
            r6.j(r15)
            int r2 = r1.f13794h
            int r3 = r1.f13795i
            int r2 = r2 * r3
            int[] r3 = new int[r2]
            r15 = 0
        L_0x01b5:
            if (r15 >= r2) goto L_0x01f2
            int r4 = r6.v()
            if (r4 == 0) goto L_0x01c7
            r17 = 1
            int r5 = r15 + 1
            r4 = r7[r4]
            r3[r15] = r4
            r15 = r5
            goto L_0x01b5
        L_0x01c7:
            r17 = 1
            int r4 = r6.v()
            if (r4 == 0) goto L_0x01b5
            r5 = r4 & 63
            r9 = r4 & 64
            if (r9 == 0) goto L_0x01dc
            int r5 = r5 << 8
            int r9 = r6.v()
            r5 = r5 | r9
        L_0x01dc:
            r9 = 128(0x80, float:1.794E-43)
            r4 = r4 & r9
            if (r4 != 0) goto L_0x01e5
            r4 = 0
            r10 = r7[r4]
            goto L_0x01eb
        L_0x01e5:
            int r4 = r6.v()
            r10 = r7[r4]
        L_0x01eb:
            int r4 = r15 + r5
            java.util.Arrays.fill(r3, r15, r4, r10)
            r15 = r4
            goto L_0x01b5
        L_0x01f2:
            r9 = 128(0x80, float:1.794E-43)
            r17 = 1
            int r2 = r1.f13794h
            int r4 = r1.f13795i
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r22 = android.graphics.Bitmap.createBitmap(r3, r2, r4, r5)
            int r2 = r1.f13792f
            float r2 = (float) r2
            int r3 = r1.f13790d
            float r3 = (float) r3
            float r26 = r2 / r3
            int r2 = r1.f13793g
            float r2 = (float) r2
            int r4 = r1.f13791e
            float r4 = (float) r4
            float r23 = r2 / r4
            int r2 = r1.f13794h
            float r2 = (float) r2
            float r30 = r2 / r3
            int r2 = r1.f13795i
            float r2 = (float) r2
            float r31 = r2 / r4
            com.google.android.gms.internal.ads.og r18 = new com.google.android.gms.internal.ads.og
            r28 = -2147483648(0xffffffff80000000, float:-0.0)
            r29 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r19 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r33 = 0
            r20 = r19
            r21 = r19
            r32 = r28
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r13 = r18
        L_0x0236:
            r15 = 0
            goto L_0x023a
        L_0x0238:
            r13 = 0
            goto L_0x0236
        L_0x023a:
            r1.f13790d = r15
            r1.f13791e = r15
            r1.f13792f = r15
            r1.f13793g = r15
            r1.f13794h = r15
            r1.f13795i = r15
            r6.g(r15)
            r1.f13789c = r15
            r5 = r37
        L_0x024d:
            r5.j(r12)
        L_0x0250:
            if (r13 == 0) goto L_0x0255
            r8.add(r13)
        L_0x0255:
            r2 = r9
            r4 = r15
            goto L_0x0053
        L_0x0259:
            com.google.android.gms.internal.ads.N1 r7 = new com.google.android.gms.internal.ads.N1
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = r9
            r7.<init>(r8, r9, r11)
            r1 = r38
            r1.k(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0986cd.i(byte[], int, int, com.google.android.gms.internal.ads.S1):void");
    }

    public void j(Map map, Set set) {
        TreeSet treeSet = new TreeSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (!map.containsKey(hVar)) {
                treeSet.add(hVar);
            }
        }
        map.putAll(((C0380b) this.f13673u).n(treeSet));
    }

    public Object k(Object obj) {
        Void voidR = (Void) obj;
        return ((Um) ((Pn) this.f13671s).f11414e).b((C1964yq) this.f13672t, (C1700sq) this.f13673u, (Rm) this.f13674v);
    }

    public HashMap l(Map map) {
        f fVar;
        ArrayList l5 = ((y) this.f13672t).l(map.keySet());
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Iterator it = l5.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            Iterator it2 = iVar.b().iterator();
            while (it2.hasNext()) {
                h hVar = (h) it2.next();
                k kVar = (k) map.get(hVar);
                if (kVar != null) {
                    if (hashMap.containsKey(hVar)) {
                        fVar = (f) hashMap.get(hVar);
                    } else {
                        fVar = f.f5984b;
                    }
                    hashMap.put(hVar, iVar.a(kVar, fVar));
                    int i6 = iVar.f5991a;
                    if (!treeMap.containsKey(Integer.valueOf(i6))) {
                        treeMap.put(Integer.valueOf(i6), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(i6))).add(hVar);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (h hVar2 : (Set) entry.getValue()) {
                if (!hashSet.contains(hVar2)) {
                    U3.h c2 = U3.h.c((k) map.get(hVar2), (f) hashMap.get(hVar2));
                    if (c2 != null) {
                        hashMap2.put(hVar2, c2);
                    }
                    hashSet.add(hVar2);
                }
            }
            ((C0380b) this.f13673u).d(((Integer) entry.getKey()).intValue(), hashMap2);
        }
        return hashMap;
    }

    public void m() {
        this.f13672t = 12;
    }

    public void n(int i6) {
        if (i6 == 16 || i6 == 24 || i6 == 32) {
            this.f13671s = Integer.valueOf(i6);
            return;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(i6)}));
    }

    public void o() {
        this.f13673u = 16;
    }

    /* JADX WARNING: Removed duplicated region for block: B:112:0x0340  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x03a7  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x03a9  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03b1  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x03bd  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x03f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p(java.lang.Object r28) {
        /*
            r27 = this;
            r1 = r27
            int r0 = r1.f13670r
            switch(r0) {
                case 14: goto L_0x007e;
                default: goto L_0x0007;
            }
        L_0x0007:
            r0 = r28
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            java.lang.Object r2 = r1.f13671s
            com.google.android.gms.internal.ads.sq r2 = (com.google.android.gms.internal.ads.C1700sq) r2
            java.lang.Object r3 = r1.f13672t
            com.google.android.gms.internal.ads.uq r3 = (com.google.android.gms.internal.ads.C1788uq) r3
            r0.s(r2, r3)
            com.google.android.gms.internal.ads.Ye r0 = r0.I()
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.P9
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r4.f3038c
            java.lang.Object r3 = r5.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0042
            if (r0 == 0) goto L_0x0042
            java.lang.Object r3 = r1.f13674v
            com.google.android.gms.internal.ads.pk r3 = (com.google.android.gms.internal.ads.C1563pk) r3
            com.google.android.gms.internal.ads.Qr r5 = r3.j
            java.lang.Object r6 = r1.f13673u
            com.google.android.gms.internal.ads.Wf r6 = (com.google.android.gms.internal.ads.C0852Wf) r6
            com.google.android.gms.internal.ads.zm r7 = r3.f15963i
            r0.b(r6, r7, r5)
            com.google.android.gms.internal.ads.Yk r3 = r3.f15958d
            r0.e(r6, r7, r3)
        L_0x0042:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Gc
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r3 = r4.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x007d
            if (r0 == 0) goto L_0x007d
            L1.m r3 = L1.m.f2706B
            com.google.android.gms.internal.ads.fd r3 = r3.f2730x
            com.google.android.gms.internal.ads.Re r4 = r0.f12912r
            android.content.Context r5 = r4.getContext()
            boolean r3 = r3.e(r5)
            if (r3 == 0) goto L_0x007d
            java.lang.String r3 = "/logScionEvent"
            r0.h(r3)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            com.google.android.gms.internal.ads.t9 r5 = new com.google.android.gms.internal.ads.t9
            android.content.Context r4 = r4.getContext()
            java.util.HashMap r2 = r2.f16637w0
            r6 = 1
            r5.<init>(r6, r4, r2)
            r0.a(r3, r5)
        L_0x007d:
            return
        L_0x007e:
            r10 = r28
            java.lang.String r10 = (java.lang.String) r10
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.M9
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c
            java.lang.Object r0 = r3.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r3 = r1.f13671s
            r13 = r3
            java.util.Map r13 = (java.util.Map) r13
            if (r0 == 0) goto L_0x009e
            java.lang.String r0 = "u"
            r13.put(r0, r10)
        L_0x009e:
            java.lang.Object r0 = r1.f13674v
            r11 = r0
            com.google.android.gms.internal.ads.C9 r11 = (com.google.android.gms.internal.ads.C9) r11
            r11.getClass()
            java.lang.Object r0 = r1.f13672t
            r12 = r0
            M1.a r12 = (M1.C0127a) r12
            r3 = r12
            com.google.android.gms.internal.ads.Ke r3 = (com.google.android.gms.internal.ads.C0767Ke) r3
            com.google.android.gms.internal.ads.sq r0 = r3.D0()
            com.google.android.gms.internal.ads.uq r4 = r3.i0()
            r5 = 0
            java.lang.String r6 = ""
            if (r0 == 0) goto L_0x00c6
            if (r4 == 0) goto L_0x00c6
            boolean r0 = r0.b()
            java.lang.String r6 = r4.f17077b
            r14 = r0
        L_0x00c4:
            r15 = r6
            goto L_0x00c8
        L_0x00c6:
            r14 = r5
            goto L_0x00c4
        L_0x00c8:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.ua
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00f0
            java.lang.String r0 = "sc"
            boolean r6 = r13.containsKey(r0)
            if (r6 == 0) goto L_0x00f0
            java.lang.Object r0 = r13.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r6 = "0"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L_0x00f0
            r8 = r5
            goto L_0x00f1
        L_0x00f0:
            r8 = 1
        L_0x00f1:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.tc
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r6 = "true"
            if (r0 == 0) goto L_0x0118
            java.lang.String r0 = "ig_cl"
            boolean r7 = r13.containsKey(r0)
            if (r7 == 0) goto L_0x0118
            java.lang.Object r0 = r13.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L_0x0118
            r17 = 1
            goto L_0x011a
        L_0x0118:
            r17 = r5
        L_0x011a:
            java.lang.Object r0 = r1.f13673u
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r0 = "expand"
            boolean r0 = r0.equalsIgnoreCase(r7)
            java.lang.String r9 = "custom_close"
            java.lang.String r4 = "1"
            if (r0 == 0) goto L_0x014c
            boolean r0 = r3.r0()
            if (r0 == 0) goto L_0x0138
            java.lang.String r0 = "Cannot expand WebView that is already expanded."
            Q1.j.i(r0)
            goto L_0x0488
        L_0x0138:
            r11.g(r5)
            java.lang.Object r0 = r13.get(r9)
            boolean r0 = r4.equals(r0)
            int r2 = com.google.android.gms.internal.ads.C9.a(r13)
            r3.J(r2, r0, r8)
            goto L_0x0488
        L_0x014c:
            java.lang.String r0 = "webapp"
            boolean r0 = r0.equalsIgnoreCase(r7)
            if (r0 == 0) goto L_0x01b1
            r11.g(r5)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Eb
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0173
            java.lang.String r0 = "is_allowed_for_lock_screen"
            java.lang.Object r0 = r13.get(r0)
            boolean r0 = java.util.Objects.equals(r0, r4)
            if (r0 == 0) goto L_0x0173
            r12 = 1
            goto L_0x0174
        L_0x0173:
            r12 = r5
        L_0x0174:
            if (r10 == 0) goto L_0x018a
            java.lang.Object r0 = r13.get(r9)
            boolean r0 = r4.equals(r0)
            int r9 = com.google.android.gms.internal.ads.C9.a(r13)
            r7 = r3
            r11 = r8
            r8 = r0
            r7.T(r8, r9, r10, r11, r12)
            goto L_0x0488
        L_0x018a:
            r16 = r8
            java.lang.Object r0 = r13.get(r9)
            boolean r4 = r4.equals(r0)
            int r5 = com.google.android.gms.internal.ads.C9.a(r13)
            java.lang.String r0 = "html"
            java.lang.Object r0 = r13.get(r0)
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "baseurl"
            java.lang.Object r0 = r13.get(r0)
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            r8 = r16
            r3.x0(r4, r5, r6, r7, r8)
            goto L_0x0488
        L_0x01b1:
            r16 = r8
            java.lang.String r0 = "chrome_custom_tab"
            boolean r0 = r0.equalsIgnoreCase(r7)
            r4 = 0
            com.google.android.gms.internal.ads.zm r8 = r11.f9096v
            if (r0 == 0) goto L_0x0287
            android.content.Context r0 = r3.getContext()
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f9853E4
            java.lang.Object r7 = r2.a(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x01db
            java.lang.String r0 = "User opt out chrome custom tab."
            P1.F.m(r0)
            r0 = 10
            r11.i(r0)
            goto L_0x01fb
        L_0x01db:
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10156z4
            java.lang.Object r2 = r2.a(r7)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x01f1
            java.lang.String r0 = r.g.b(r0, r4)
            if (r0 == 0) goto L_0x01f5
            r5 = 1
            goto L_0x01f5
        L_0x01f1:
            boolean r5 = com.google.android.gms.internal.ads.S7.a(r0)
        L_0x01f5:
            if (r5 != 0) goto L_0x020a
            r0 = 4
            r11.i(r0)
        L_0x01fb:
            java.lang.String r0 = "use_first_package"
            r13.put(r0, r6)
            java.lang.String r0 = "use_running_process"
            r13.put(r0, r6)
            r11.f(r12, r13, r14, r15, r16, r17)
            goto L_0x0488
        L_0x020a:
            r9 = r16
            r13 = r17
            r2 = 1
            r11.g(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L_0x0223
            java.lang.String r0 = "Cannot open browser with null or empty url"
            Q1.j.i(r0)
            r0 = 7
            r11.i(r0)
            goto L_0x0488
        L_0x0223:
            android.net.Uri r18 = android.net.Uri.parse(r10)
            android.content.Context r16 = r3.getContext()
            com.google.android.gms.internal.ads.T4 r17 = r3.d0()
            android.view.View r19 = r3.L()
            android.app.Activity r20 = r3.d()
            com.google.android.gms.internal.ads.Eq r21 = r3.W()
            android.net.Uri r0 = com.google.android.gms.internal.ads.C9.c(r16, r17, r18, r19, r20, r21)
            android.net.Uri r0 = com.google.android.gms.internal.ads.C9.d(r0)
            if (r14 == 0) goto L_0x0257
            if (r8 == 0) goto L_0x0257
            android.content.Context r2 = r3.getContext()
            java.lang.String r4 = r0.toString()
            boolean r2 = r11.h(r12, r2, r4, r15)
            if (r2 == 0) goto L_0x0257
            goto L_0x0488
        L_0x0257:
            com.google.android.gms.internal.ads.A9 r2 = new com.google.android.gms.internal.ads.A9
            r2.<init>(r11)
            r11.f9098x = r2
            O1.e r16 = new O1.e
            java.lang.String r18 = r0.toString()
            O1.a r0 = r11.f9098x
            p2.b r2 = new p2.b
            r2.<init>(r0)
            r23 = 0
            r24 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 1
            r25 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r0 = r16
            r3.t0(r0, r9, r13, r15)
            goto L_0x0488
        L_0x0287:
            r9 = r16
            java.lang.String r0 = "app"
            boolean r0 = r0.equalsIgnoreCase(r7)
            if (r0 == 0) goto L_0x029f
            java.lang.String r0 = "system_browser"
            java.lang.Object r0 = r13.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r6.equalsIgnoreCase(r0)
            if (r0 != 0) goto L_0x02a2
        L_0x029f:
            r6 = r17
            goto L_0x02a9
        L_0x02a2:
            r16 = r9
            r11.f(r12, r13, r14, r15, r16, r17)
            goto L_0x0488
        L_0x02a9:
            java.lang.String r0 = "open_app"
            boolean r0 = r0.equalsIgnoreCase(r7)
            java.lang.String r4 = "p"
            if (r0 == 0) goto L_0x0305
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.W7
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0488
            r2 = 1
            r11.g(r2)
            java.lang.Object r0 = r13.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x02d4
            java.lang.String r0 = "Package name missing from open app action."
            Q1.j.i(r0)
            goto L_0x0488
        L_0x02d4:
            if (r14 == 0) goto L_0x02e2
            if (r8 == 0) goto L_0x02e2
            android.content.Context r2 = r3.getContext()
            boolean r2 = r11.h(r12, r2, r0, r15)
            if (r2 != 0) goto L_0x0488
        L_0x02e2:
            android.content.Context r2 = r3.getContext()
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            if (r2 != 0) goto L_0x02f3
            java.lang.String r0 = "Cannot get package manager from open app action."
            Q1.j.i(r0)
            goto L_0x0488
        L_0x02f3:
            android.content.Intent r0 = r2.getLaunchIntentForPackage(r0)
            if (r0 == 0) goto L_0x0488
            O1.e r2 = new O1.e
            O1.a r4 = r11.f9098x
            r2.<init>(r0, r4)
            r3.t0(r2, r9, r6, r15)
            goto L_0x0488
        L_0x0305:
            r2 = 1
            r11.g(r2)
            java.lang.String r0 = "intent_url"
            java.lang.Object r0 = r13.get(r0)
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x032b
            android.content.Intent r0 = android.content.Intent.parseUri(r2, r5)     // Catch:{ URISyntaxException -> 0x031d }
            goto L_0x032c
        L_0x031d:
            r0 = move-exception
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "Error parsing the url: "
            java.lang.String r2 = r5.concat(r2)
            Q1.j.g(r2, r0)
        L_0x032b:
            r0 = 0
        L_0x032c:
            if (r0 == 0) goto L_0x0385
            android.net.Uri r2 = r0.getData()
            if (r2 == 0) goto L_0x0385
            android.net.Uri r2 = r0.getData()
            android.net.Uri r5 = android.net.Uri.EMPTY
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x0385
            android.content.Context r18 = r3.getContext()
            com.google.android.gms.internal.ads.T4 r19 = r3.d0()
            android.view.View r21 = r3.L()
            android.app.Activity r22 = r3.d()
            com.google.android.gms.internal.ads.Eq r23 = r3.W()
            r20 = r2
            android.net.Uri r2 = com.google.android.gms.internal.ads.C9.c(r18, r19, r20, r21, r22, r23)
            android.net.Uri r2 = com.google.android.gms.internal.ads.C9.d(r2)
            java.lang.String r5 = r0.getType()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x0382
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.X7
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r1 = r1.a(r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0382
            java.lang.String r1 = r0.getType()
            r0.setDataAndType(r2, r1)
            goto L_0x0385
        L_0x0382:
            r0.setData(r2)
        L_0x0385:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.s8
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.String r2 = "event_id"
            if (r1 == 0) goto L_0x03a9
            java.lang.String r1 = "intent_async"
            boolean r1 = r1.equalsIgnoreCase(r7)
            if (r1 == 0) goto L_0x03a9
            boolean r1 = r13.containsKey(r2)
            if (r1 == 0) goto L_0x03a9
            r1 = 1
            goto L_0x03aa
        L_0x03a9:
            r1 = 0
        L_0x03aa:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            if (r1 == 0) goto L_0x03b9
            com.google.android.gms.internal.ads.B9 r7 = new com.google.android.gms.internal.ads.B9
            r7.<init>(r9, r12, r5, r13)
            r11.f9098x = r7
            r9 = 0
        L_0x03b9:
            java.lang.String r7 = "openIntentAsync"
            if (r0 == 0) goto L_0x03f3
            if (r14 == 0) goto L_0x03e7
            if (r8 == 0) goto L_0x03e7
            android.content.Context r4 = r3.getContext()
            android.net.Uri r8 = r0.getData()
            java.lang.String r8 = r8.toString()
            boolean r4 = r11.h(r12, r4, r8, r15)
            if (r4 == 0) goto L_0x03e7
            if (r1 == 0) goto L_0x0488
            java.lang.Object r0 = r13.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.put(r0, r1)
            com.google.android.gms.internal.ads.ca r12 = (com.google.android.gms.internal.ads.C0983ca) r12
            r12.a(r7, r5)
            goto L_0x0488
        L_0x03e7:
            O1.e r1 = new O1.e
            O1.a r2 = r11.f9098x
            r1.<init>(r0, r2)
            r3.t0(r1, r9, r6, r15)
            goto L_0x0488
        L_0x03f3:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L_0x041d
            android.net.Uri r18 = android.net.Uri.parse(r10)
            android.content.Context r16 = r3.getContext()
            com.google.android.gms.internal.ads.T4 r17 = r3.d0()
            android.view.View r19 = r3.L()
            android.app.Activity r20 = r3.d()
            com.google.android.gms.internal.ads.Eq r21 = r3.W()
            android.net.Uri r0 = com.google.android.gms.internal.ads.C9.c(r16, r17, r18, r19, r20, r21)
            android.net.Uri r0 = com.google.android.gms.internal.ads.C9.d(r0)
            java.lang.String r10 = r0.toString()
        L_0x041d:
            if (r14 == 0) goto L_0x043e
            if (r8 == 0) goto L_0x043e
            android.content.Context r0 = r3.getContext()
            boolean r0 = r11.h(r12, r0, r10, r15)
            if (r0 == 0) goto L_0x043e
            if (r1 == 0) goto L_0x0488
            java.lang.Object r0 = r13.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.put(r0, r1)
            com.google.android.gms.internal.ads.ca r12 = (com.google.android.gms.internal.ads.C0983ca) r12
            r12.a(r7, r5)
            goto L_0x0488
        L_0x043e:
            O1.e r16 = new O1.e
            java.lang.String r0 = "i"
            java.lang.Object r0 = r13.get(r0)
            r17 = r0
            java.lang.String r17 = (java.lang.String) r17
            java.lang.String r0 = "m"
            java.lang.Object r0 = r13.get(r0)
            r19 = r0
            java.lang.String r19 = (java.lang.String) r19
            java.lang.Object r0 = r13.get(r4)
            r20 = r0
            java.lang.String r20 = (java.lang.String) r20
            java.lang.String r0 = "c"
            java.lang.Object r0 = r13.get(r0)
            r21 = r0
            java.lang.String r21 = (java.lang.String) r21
            java.lang.String r0 = "f"
            java.lang.Object r0 = r13.get(r0)
            r22 = r0
            java.lang.String r22 = (java.lang.String) r22
            java.lang.String r0 = "e"
            java.lang.Object r0 = r13.get(r0)
            r23 = r0
            java.lang.String r23 = (java.lang.String) r23
            O1.a r0 = r11.f9098x
            r24 = r0
            r18 = r10
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            r0 = r16
            r3.t0(r0, r9, r6, r15)
        L_0x0488:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0986cd.p(java.lang.Object):void");
    }

    public C2083n r(D0 d02, B1... b1Arr) {
        C2083n nVar = C2083n.f18489f;
        for (B1 K4 : b1Arr) {
            nVar = P5.d.K(K4);
            u0.P((D0) this.f13673u);
            if ((nVar instanceof C2088o) || (nVar instanceof C2078m)) {
                nVar = ((C2112t) this.f13671s).c(d02, nVar);
            }
        }
        return nVar;
    }

    public void s() {
        this.f13672t = 12;
    }

    public void t(Throwable th) {
        switch (this.f13670r) {
            case 14:
                m.f2706B.f2714g.h("OpenGmsgHandler.attributionReportingManager", th);
                return;
            default:
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0071, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void u(com.google.android.gms.internal.ads.C3 r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.Object r0 = r3.f13671s     // Catch:{ all -> 0x002d }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x002d }
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r0.remove(r4)     // Catch:{ all -> 0x002d }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0070
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x002d }
            if (r1 != 0) goto L_0x0070
            boolean r1 = com.google.android.gms.internal.ads.I3.f10252a     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x002f
            int r1 = r0.size()     // Catch:{ all -> 0x002d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x002d }
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4}     // Catch:{ all -> 0x002d }
            java.lang.String r2 = "%d waiting requests for cacheKey=%s; resend to network"
            com.google.android.gms.internal.ads.I3.c(r2, r1)     // Catch:{ all -> 0x002d }
            goto L_0x002f
        L_0x002d:
            r4 = move-exception
            goto L_0x0072
        L_0x002f:
            r1 = 0
            java.lang.Object r1 = r0.remove(r1)     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.C3 r1 = (com.google.android.gms.internal.ads.C3) r1     // Catch:{ all -> 0x002d }
            java.lang.Object r2 = r3.f13671s     // Catch:{ all -> 0x002d }
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch:{ all -> 0x002d }
            r2.put(r4, r0)     // Catch:{ all -> 0x002d }
            java.lang.Object r4 = r1.f9085v     // Catch:{ all -> 0x002d }
            monitor-enter(r4)     // Catch:{ all -> 0x002d }
            r1.f9079B = r3     // Catch:{ all -> 0x006d }
            monitor-exit(r4)     // Catch:{ all -> 0x006d }
            java.lang.Object r4 = r3.f13673u     // Catch:{ InterruptedException -> 0x004c }
            java.util.concurrent.PriorityBlockingQueue r4 = (java.util.concurrent.PriorityBlockingQueue) r4     // Catch:{ InterruptedException -> 0x004c }
            r4.put(r1)     // Catch:{ InterruptedException -> 0x004c }
            monitor-exit(r3)
            return
        L_0x004c:
            r4 = move-exception
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x002d }
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch:{ all -> 0x002d }
            java.lang.String r0 = "Couldn't add request to queue. %s"
            com.google.android.gms.internal.ads.I3.b(r0, r4)     // Catch:{ all -> 0x002d }
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x002d }
            r4.interrupt()     // Catch:{ all -> 0x002d }
            java.lang.Object r4 = r3.f13672t     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.s3 r4 = (com.google.android.gms.internal.ads.C1670s3) r4     // Catch:{ all -> 0x002d }
            r0 = 1
            r4.f16413u = r0     // Catch:{ all -> 0x002d }
            r4.interrupt()     // Catch:{ all -> 0x002d }
            monitor-exit(r3)
            return
        L_0x006d:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x006d }
            throw r0     // Catch:{ all -> 0x002d }
        L_0x0070:
            monitor-exit(r3)
            return
        L_0x0072:
            monitor-exit(r3)     // Catch:{ all -> 0x002d }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0986cd.u(com.google.android.gms.internal.ads.C3):void");
    }

    public void x(int i6) {
        if (i6 == 16 || i6 == 24 || i6 == 32) {
            this.f13671s = Integer.valueOf(i6);
            return;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(i6)}));
    }

    public void y() {
        this.f13673u = 16;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0040, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean z(com.google.android.gms.internal.ads.C3 r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.Object r0 = r3.f13671s     // Catch:{ all -> 0x0021 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = r4.b()     // Catch:{ all -> 0x0021 }
            boolean r0 = r0.containsKey(r1)     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0042
            java.lang.Object r0 = r3.f13671s     // Catch:{ all -> 0x0021 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x0021 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0021 }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x0021 }
            if (r0 != 0) goto L_0x0023
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0021 }
            r0.<init>()     // Catch:{ all -> 0x0021 }
            goto L_0x0023
        L_0x0021:
            r4 = move-exception
            goto L_0x0063
        L_0x0023:
            java.lang.String r2 = "waiting-for-response"
            r4.d(r2)     // Catch:{ all -> 0x0021 }
            r0.add(r4)     // Catch:{ all -> 0x0021 }
            java.lang.Object r4 = r3.f13671s     // Catch:{ all -> 0x0021 }
            java.util.HashMap r4 = (java.util.HashMap) r4     // Catch:{ all -> 0x0021 }
            r4.put(r1, r0)     // Catch:{ all -> 0x0021 }
            boolean r4 = com.google.android.gms.internal.ads.I3.f10252a     // Catch:{ all -> 0x0021 }
            if (r4 == 0) goto L_0x003f
            java.lang.Object[] r4 = new java.lang.Object[]{r1}     // Catch:{ all -> 0x0021 }
            java.lang.String r0 = "Request for cacheKey=%s is in flight, putting on hold."
            com.google.android.gms.internal.ads.I3.a(r0, r4)     // Catch:{ all -> 0x0021 }
        L_0x003f:
            monitor-exit(r3)
            r4 = 1
            return r4
        L_0x0042:
            java.lang.Object r0 = r3.f13671s     // Catch:{ all -> 0x0021 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x0021 }
            r2 = 0
            r0.put(r1, r2)     // Catch:{ all -> 0x0021 }
            java.lang.Object r0 = r4.f9085v     // Catch:{ all -> 0x0021 }
            monitor-enter(r0)     // Catch:{ all -> 0x0021 }
            r4.f9079B = r3     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            boolean r4 = com.google.android.gms.internal.ads.I3.f10252a     // Catch:{ all -> 0x0021 }
            if (r4 == 0) goto L_0x005d
            java.lang.Object[] r4 = new java.lang.Object[]{r1}     // Catch:{ all -> 0x0021 }
            java.lang.String r0 = "new request, sending to network %s"
            com.google.android.gms.internal.ads.I3.a(r0, r4)     // Catch:{ all -> 0x0021 }
        L_0x005d:
            monitor-exit(r3)
            r4 = 0
            return r4
        L_0x0060:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0060 }
            throw r4     // Catch:{ all -> 0x0021 }
        L_0x0063:
            monitor-exit(r3)     // Catch:{ all -> 0x0021 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0986cd.z(com.google.android.gms.internal.ads.C3):boolean");
    }

    public C0986cd(Context context, ExecutorService executorService, C0044k0 k0Var, Ls ls) {
        this.f13670r = 24;
        this.f13671s = context;
        this.f13672t = executorService;
        this.f13673u = k0Var;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m29k(Object obj) {
        C1684sa saVar = (C1684sa) obj;
        F.m("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.f13672t;
        C0731Fd fd = (C0731Fd) this.f13673u;
        L1.c cVar = (L1.c) this.f13674v;
        C1553pa paVar = (C1553pa) this.f13671s;
        try {
            K k5 = m.f2706B.f2710c;
            String uuid = UUID.randomUUID().toString();
            C1808v9.f17177o.a(uuid, new C1948ya(cVar, paVar, fd));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", uuid);
            jSONObject.put("args", ((C1816va) cVar.f2659c).p(obj2));
            saVar.k((String) cVar.f2661e, jSONObject);
        } catch (Exception e4) {
            fd.c(e4);
            j.g("Unable to invokeJavascript", e4);
            paVar.l();
        } catch (Throwable th) {
            paVar.l();
            throw th;
        }
    }

    public C0986cd(Context context, C2399a aVar, H h6, C1118fd fdVar) {
        this.f13670r = 0;
        this.f13671s = aVar;
        C1505oD a6 = C1505oD.a(context);
        C1505oD a7 = C1505oD.a(h6);
        this.f13672t = C1417mD.b(new C0863Yc(a6, a7, 0));
        C1505oD a8 = C1505oD.a(aVar);
        C1417mD b6 = C1417mD.b(new C0897ad(a8, a7, C1505oD.a(fdVar), 0));
        this.f13673u = b6;
        this.f13674v = C1417mD.b(new C0863Yc(a6, new C0942bd(a8, b6), 1));
    }

    public C0986cd(View view, C0767Ke ke, C0769Kg kg, C1744tq tqVar) {
        this.f13670r = 17;
        this.f13672t = view;
        this.f13674v = ke;
        this.f13671s = kg;
        this.f13673u = tqVar;
    }

    public C0986cd(C1558pf pfVar, K.h hVar) {
        C1558pf pfVar2 = pfVar;
        K.h hVar2 = hVar;
        this.f13670r = 16;
        this.f13674v = pfVar2;
        this.f13671s = hVar2;
        this.f13672t = C1417mD.b(new C1126fl(pfVar2.f15898p, 25));
        Gp gp = new Gp(1, hVar2);
        Gp gp2 = new Gp(2, hVar2);
        Gp gp3 = new Gp(4, hVar2);
        C1338kf kfVar = pfVar2.f15883g;
        C1417mD mDVar = pfVar2.f15877d;
        new x(kfVar, mDVar, (C1636rD) gp, (C1636rD) gp2, (C1636rD) gp3, 17);
        new C1294jf(kfVar, 27);
        Gp gp4 = new Gp(0, hVar2);
        new C0712Cf(24, gp4);
        new C1382lf(mDVar, kfVar, 7);
        Gp gp5 = new Gp(3, hVar2);
        Gp gp6 = new Gp(6, hVar2);
        C1417mD mDVar2 = pfVar2.f15860O;
        Gp gp7 = gp4;
        C1417mD mDVar3 = mDVar;
        new Sk(mDVar2, gp5, gp3, gp7, mDVar3, gp6, gp6);
        new C1524op(gp7, mDVar2, mDVar, 1);
        Gp gp8 = new Gp(5, hVar2);
        C1417mD b6 = C1417mD.b(Ih.f10304R);
        C1417mD b7 = C1417mD.b(C1554pb.f15813v);
        C1417mD b8 = C1417mD.b(C1766uB.f16892n);
        C1417mD b9 = C1417mD.b(C1554pb.f15814w);
        int i6 = C1549pD.f15769b;
        LinkedHashMap F6 = C7.F(4);
        C1350kr krVar = C1350kr.GMS_SIGNALS;
        I7.n("provider", b6);
        F6.put(krVar, b6);
        C1350kr krVar2 = C1350kr.BUILD_URL;
        I7.n("provider", b7);
        F6.put(krVar2, b7);
        C1350kr krVar3 = C1350kr.HTTP;
        I7.n("provider", b8);
        F6.put(krVar3, b8);
        C1350kr krVar4 = C1350kr.PRE_PROCESS;
        I7.n("provider", b9);
        F6.put(krVar4, b9);
        C1417mD b10 = C1417mD.b(new C0897ad(gp8, pfVar2.f15883g, new C1373lD(F6), 11));
        int i7 = C1680sD.f16435c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b10);
        this.f13673u = C1417mD.b(new Go(pfVar2.f15877d, new C1735th(new C1680sD(list, arrayList), 24), 17));
    }

    public C0986cd(C1903xG xGVar, boolean[] zArr) {
        this.f13670r = 27;
        this.f13671s = xGVar;
        this.f13672t = zArr;
        int i6 = xGVar.f17567a;
        this.f13673u = new boolean[i6];
        this.f13674v = new boolean[i6];
    }

    public /* synthetic */ C0986cd(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f13670r = i6;
        this.f13671s = obj;
        this.f13672t = obj2;
        this.f13673u = obj3;
        this.f13674v = obj4;
    }

    public /* synthetic */ C0986cd(Object obj, Object obj2, Object obj3, Object obj4, int i6, boolean z3) {
        this.f13670r = i6;
        this.f13674v = obj;
        this.f13671s = obj2;
        this.f13672t = obj3;
        this.f13673u = obj4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x004e, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x004e, code lost:
        r0 = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0986cd(android.util.JsonReader r9, com.google.android.gms.internal.ads.C1423mc r10) {
        /*
            r8 = this;
            r0 = 22
            r8.f13670r = r0
            r8.<init>()
            r8.f13674v = r10
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10026f2
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x002a
            if (r10 == 0) goto L_0x002a
            android.os.Bundle r0 = r10.f15204D
            if (r0 == 0) goto L_0x002a
            L1.m r1 = L1.m.f2706B
            m2.a r1 = r1.j
            java.lang.String r2 = "server-response-parse-start"
            A.d.p(r1, r0, r2)
        L_0x002a:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.beginObject()
            r2 = 0
            r3 = r2
        L_0x0036:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x010c
            java.lang.String r4 = r9.nextName()
            java.lang.String r5 = "responses"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x00bb
            r9.beginArray()
            r9.beginObject()
        L_0x004e:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x00b3
            java.lang.String r4 = r9.nextName()
            java.lang.String r5 = "ad_configs"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x007b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.beginArray()
        L_0x0068:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x0077
            com.google.android.gms.internal.ads.sq r4 = new com.google.android.gms.internal.ads.sq
            r4.<init>(r9)
            r0.add(r4)
            goto L_0x0068
        L_0x0077:
            r9.endArray()
            goto L_0x004e
        L_0x007b:
            java.lang.String r5 = "common"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x00af
            com.google.android.gms.internal.ads.uq r3 = new com.google.android.gms.internal.ads.uq
            r3.<init>(r9)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10033g2
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x004e
            if (r10 == 0) goto L_0x004e
            android.os.Bundle r4 = r10.f15204D
            if (r4 == 0) goto L_0x004e
            long r5 = r3.f17093s
            java.lang.String r7 = "normalize-ad-response-start"
            r4.putLong(r7, r5)
            long r5 = r3.f17094t
            java.lang.String r7 = "normalize-ad-response-end"
            r4.putLong(r7, r5)
            goto L_0x004e
        L_0x00af:
            r9.skipValue()
            goto L_0x004e
        L_0x00b3:
            r9.endObject()
            r9.endArray()
            goto L_0x0036
        L_0x00bb:
            java.lang.String r5 = "actions"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0036
            r9.beginArray()
        L_0x00c6:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x0107
            r9.beginObject()
            r4 = r2
            r5 = r4
        L_0x00d1:
            boolean r6 = r9.hasNext()
            if (r6 == 0) goto L_0x00f9
            java.lang.String r6 = r9.nextName()
            java.lang.String r7 = "name"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L_0x00e8
            java.lang.String r4 = r9.nextString()
            goto L_0x00d1
        L_0x00e8:
            java.lang.String r7 = "info"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x00f5
            org.json.JSONObject r5 = com.google.android.gms.internal.measurement.C2051g2.C(r9)
            goto L_0x00d1
        L_0x00f5:
            r9.skipValue()
            goto L_0x00d1
        L_0x00f9:
            if (r4 == 0) goto L_0x0103
            com.google.android.gms.internal.ads.xq r6 = new com.google.android.gms.internal.ads.xq
            r6.<init>(r4, r5)
            r1.add(r6)
        L_0x0103:
            r9.endObject()
            goto L_0x00c6
        L_0x0107:
            r9.endArray()
            goto L_0x0036
        L_0x010c:
            r8.f13673u = r1
            r8.f13671s = r0
            if (r3 != 0) goto L_0x0123
            com.google.android.gms.internal.ads.uq r3 = new com.google.android.gms.internal.ads.uq
            android.util.JsonReader r9 = new android.util.JsonReader
            java.io.StringReader r10 = new java.io.StringReader
            java.lang.String r0 = "{}"
            r10.<init>(r0)
            r9.<init>(r10)
            r3.<init>(r9)
        L_0x0123:
            r8.f13672t = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0986cd.<init>(android.util.JsonReader, com.google.android.gms.internal.ads.mc):void");
    }

    private final void v(Throwable th) {
    }

    public C0986cd(C1670s3 s3Var, PriorityBlockingQueue priorityBlockingQueue, X4 x42) {
        this.f13670r = 13;
        this.f13671s = new HashMap();
        this.f13674v = x42;
        this.f13672t = s3Var;
        this.f13673u = priorityBlockingQueue;
    }

    public C0986cd(C0960bv bvVar, Xi xi, Cq cq, Cq cq2) {
        Object obj;
        this.f13670r = 23;
        if (bvVar != null) {
            obj = Mu.p(bvVar);
        } else {
            Ku ku = Mu.f10874s;
            obj = C0960bv.f13573v;
        }
        this.f13671s = obj;
        this.f13672t = xi;
        this.f13673u = cq;
        this.f13674v = cq2;
    }

    public C0986cd(C2929t tVar, L l5, M m6) {
        this.f13670r = 9;
        n5.h.e("scope", tVar);
        this.f13671s = tVar;
        this.f13672t = m6;
        this.f13673u = E1.a(Integer.MAX_VALUE, (z5.a) null, 6);
        this.f13674v = new Q3.A(4);
        W w6 = (W) tVar.e().B(x5.r.f23050s);
        if (w6 != null) {
            w6.t(new f0(0, l5, this));
        }
    }

    public C0986cd(int i6) {
        this.f13670r = i6;
        switch (i6) {
            case 4:
                this.f13671s = new s.j(0);
                this.f13672t = new SparseArray();
                this.f13673u = new s.g();
                this.f13674v = new s.j(0);
                return;
            case 5:
                d2 d2Var = d2.f4097s;
                this.f13672t = X1.n();
                this.f13673u = X1.n();
                this.f13674v = X1.n();
                this.f13671s = d2Var;
                return;
            case 12:
                this.f13671s = new C1128fn();
                this.f13672t = new C1128fn();
                this.f13673u = new C1012d2();
                return;
            case Build.API_LEVELS.API_25 /*25*/:
                this.f13671s = null;
                this.f13672t = null;
                this.f13673u = null;
                this.f13674v = null;
                return;
            case Build.API_LEVELS.API_26 /*26*/:
                this.f13671s = null;
                this.f13672t = null;
                this.f13673u = null;
                this.f13674v = Mw.f10889y;
                return;
            case Build.API_LEVELS.API_28 /*28*/:
                C2112t tVar = new C2112t(0);
                this.f13671s = tVar;
                D0 d02 = new D0((D0) null, tVar);
                this.f13673u = d02;
                this.f13672t = d02.i();
                C2135x2 x2Var = new C2135x2(1);
                this.f13674v = x2Var;
                d02.k("require", new q4(x2Var));
                ((HashMap) x2Var.f18634r).put("internal.platform", C2054h0.f18449a);
                d02.k("runtime.counter", new C2048g(Double.valueOf(0.0d)));
                return;
            default:
                this.f13672t = new ArrayDeque();
                this.f13673u = new ArrayDeque();
                this.f13674v = new ArrayDeque();
                return;
        }
    }

    public C0986cd(ExecutorService executorService) {
        this.f13670r = 29;
        this.f13673u = new Handler(Looper.getMainLooper());
        this.f13674v = new V0(3, this);
        h1.k kVar = new h1.k(executorService);
        this.f13671s = kVar;
        this.f13672t = C2931v.j(kVar);
    }
}
