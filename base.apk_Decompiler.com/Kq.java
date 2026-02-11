package com.google.android.gms.internal.ads;

import A.d;
import B2.H0;
import F1.C0117b;
import F1.u;
import L1.m;
import M1.C0153n;
import M1.Y;
import M1.Z;
import M1.b1;
import M1.r;
import N2.c;
import P1.K;
import Q1.a;
import Q3.L;
import S1.h;
import S1.j;
import S1.l;
import V1.b;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.internal.measurement.L1;
import i2.C2338b;
import i2.y;
import io.flutter.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class Kq implements O1, C0924b3, C2338b, h, j, l, C1385li, b, C1220hr, Zp, C1531ow {

    /* renamed from: v  reason: collision with root package name */
    public static Kq f10594v;

    /* renamed from: w  reason: collision with root package name */
    public static final C1319k3 f10595w = new C1319k3(-9223372036854775807L, 2);

    /* renamed from: x  reason: collision with root package name */
    public static final C1319k3 f10596x = new C1319k3(-9223372036854775807L, 3);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10597r;

    /* renamed from: s  reason: collision with root package name */
    public Object f10598s;

    /* renamed from: t  reason: collision with root package name */
    public Object f10599t;

    /* renamed from: u  reason: collision with root package name */
    public Object f10600u;

    public /* synthetic */ Kq(int i6, Object obj, Object obj2) {
        this.f10597r = i6;
        this.f10598s = obj;
        this.f10599t = obj2;
    }

    public static final Kq q(Rw rw) {
        byte b6;
        byte b7;
        Integer num;
        char c2 = 1;
        L1 l12 = new L1(12);
        Nw nw = new Nw(rw);
        C1712t1 t1Var = C1712t1.f16679B;
        nw.f11168c = t1Var;
        nw.f11166a = true;
        ArrayList arrayList = (ArrayList) l12.f18173s;
        Iterator it = arrayList.iterator();
        while (true) {
            b6 = 0;
            if (!it.hasNext()) {
                break;
            }
            ((Nw) it.next()).f11166a = false;
        }
        arrayList.add(nw);
        if (!l12.f18172r) {
            l12.f18172r = true;
            C1590qA y2 = C1721tA.y();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int i6 = 0;
            while (i6 < arrayList.size() - 1) {
                int i7 = i6 + 1;
                if (((Nw) arrayList.get(i6)).f11168c != t1Var || ((Nw) arrayList.get(i7)).f11168c == t1Var) {
                    i6 = i7;
                } else {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it2 = arrayList.iterator();
            Integer num2 = null;
            while (it2.hasNext()) {
                Nw nw2 = (Nw) it2.next();
                nw2.getClass();
                C1712t1 t1Var2 = nw2.f11168c;
                if (t1Var2 != null) {
                    int i8 = 3;
                    if (t1Var2 == t1Var) {
                        b7 = b6;
                        while (true) {
                            if (b7 != 0 && !hashSet.contains(Integer.valueOf(b7))) {
                                break;
                            }
                            int i9 = C0963bz.f13576a;
                            b7 = b6;
                            while (b7 == 0) {
                                byte[] bArr = new byte[4];
                                ((SecureRandom) Vy.f12490a.get()).nextBytes(bArr);
                                b7 = (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[b6] & 255) << 24) | ((bArr[c2] & 255) << 16);
                            }
                        }
                    } else {
                        b7 = b6;
                    }
                    Integer valueOf = Integer.valueOf(b7);
                    if (!hashSet.contains(valueOf)) {
                        hashSet.add(valueOf);
                        Rw rw2 = nw2.f11167b;
                        if (c2 != rw2.a()) {
                            num = null;
                        } else {
                            num = valueOf;
                        }
                        I7 a6 = C1928xy.f17670b.a(rw2, num);
                        Mw mw = Mw.f10884t;
                        Ow ow = new Ow(a6);
                        Ty ty = (Ty) Dy.f9403b.c(a6);
                        Integer num3 = ty.f12061f;
                        if (num3 == null || num3.intValue() == b7) {
                            if (!mw.equals(mw)) {
                                if (Mw.f10885u.equals(mw)) {
                                    i8 = 4;
                                } else if (Mw.f10886v.equals(mw)) {
                                    i8 = 5;
                                } else {
                                    throw new IllegalStateException("Unknown key status");
                                }
                            }
                            C1633rA y6 = C1677sA.y();
                            C1326kA w6 = C1414mA.w();
                            w6.d();
                            C1712t1 t1Var3 = t1Var;
                            C1414mA.C((C1414mA) w6.f17338s, ty.f12056a);
                            w6.d();
                            C1414mA.D((C1414mA) w6.f17338s, ty.f12058c);
                            w6.d();
                            C1414mA.B((C1414mA) w6.f17338s, ty.f12059d);
                            y6.d();
                            C1677sA.A((C1677sA) y6.f17338s, (C1414mA) w6.b());
                            y6.d();
                            C1677sA.F((C1677sA) y6.f17338s, i8);
                            y6.d();
                            ((C1677sA) y6.f17338s).zzf = b7;
                            y6.d();
                            ((C1677sA) y6.f17338s).zzg = ty.f12060e.a();
                            y2.d();
                            C1721tA.C((C1721tA) y2.f17338s, (C1677sA) y6.b());
                            if (nw2.f11166a) {
                                if (num2 == null) {
                                    num2 = valueOf;
                                } else {
                                    throw new GeneralSecurityException("Two primaries were set");
                                }
                            }
                            arrayList2.add(ow);
                            t1Var = t1Var3;
                            c2 = 1;
                            b6 = 0;
                        } else {
                            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                        }
                    } else {
                        throw new GeneralSecurityException(d.h(b7, "Id ", " is used twice in the keyset"));
                    }
                } else {
                    throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                }
            }
            if (num2 != null) {
                int intValue = num2.intValue();
                y2.d();
                ((C1721tA) y2.f17338s).zzc = intValue;
                C1721tA tAVar = (C1721tA) y2.b();
                if (tAVar.w() > 0) {
                    return new Kq(28, tAVar, arrayList2, (C1796uy) l12.f18174t, false);
                }
                throw new GeneralSecurityException("empty keyset");
            }
            throw new GeneralSecurityException("No primary was set");
        }
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }

    public static String s(Context context) {
        FileInputStream fileInputStream;
        File file = new File(context.getPackageResourcePath());
        if (!file.exists() || !file.canRead()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[16384];
            MessageDigest instance = MessageDigest.getInstance("SHA256");
            for (int read = fileInputStream.read(bArr); read != -1; read = fileInputStream.read(bArr)) {
                instance.update(bArr, 0, read);
            }
            C1837vv d6 = C1837vv.f17312d.d();
            byte[] digest = instance.digest();
            String g6 = d6.g(digest.length, digest);
            fileInputStream.close();
            return g6;
        } catch (IOException | UnsupportedOperationException | NoSuchAlgorithmException unused) {
            return "";
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static Kq u(Context context) {
        synchronized (Kq.class) {
            try {
                Kq kq = f10594v;
                if (kq != null) {
                    return kq;
                }
                Context applicationContext = context.getApplicationContext();
                long longValue = ((Long) C1324k8.f14795b.p()).longValue();
                Z z3 = null;
                if (longValue > 0 && longValue <= 250915000) {
                    z3 = Y.asInterface((IBinder) applicationContext.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{applicationContext}));
                }
                Kq kq2 = new Kq(applicationContext, z3);
                f10594v = kq2;
                return kq2;
            } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e4) {
                Q1.j.g("Failed to retrieve lite SDK info.", e4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long A(int i6) {
        boolean z3;
        boolean z6 = false;
        if (i6 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        long[] jArr = (long[]) this.f10600u;
        if (i6 < jArr.length) {
            z6 = true;
        }
        C7.V(z6);
        return jArr[i6];
    }

    public Wq B() {
        Dq c2 = ((C1472nh) this.f10599t).c();
        Tq tq = (Tq) ((Kq) this.f10598s).f10599t;
        C1555pc a6 = new C1511oc(tq.f12025r).a();
        return new Wq(c2.f9374d, c2.f9376f, a6.j, tq.f12031x, c2.j);
    }

    public void C() {
        if (((Boolean) r.f3035d.f3038c.a(H7.a6)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            Tq tq = (Tq) this.f10599t;
            sb.append(tq.f12027t);
            sb.append(" PoolCollection");
            StringBuilder sb2 = new StringBuilder("\n\tPool does not exist: ");
            Rq rq = (Rq) this.f10600u;
            sb2.append(rq.f11680d);
            sb2.append("\n\tNew pools created: ");
            sb2.append(rq.f11678b);
            sb2.append("\n\tPools removed: ");
            sb2.append(rq.f11679c);
            sb2.append("\n\tEntries added: ");
            sb2.append(rq.f11682f);
            sb2.append("\n\tNo entries retrieved: ");
            sb2.append(rq.f11681e);
            sb2.append("\n");
            sb.append(sb2.toString());
            int i6 = 0;
            for (Map.Entry entry : ((ConcurrentHashMap) this.f10598s).entrySet()) {
                i6++;
                sb.append(i6);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((Vq) entry.getKey()).hashCode());
                sb.append("    ");
                int i7 = 0;
                while (true) {
                    Pq pq = (Pq) entry.getValue();
                    pq.a();
                    if (i7 >= pq.f11428a.size()) {
                        break;
                    }
                    sb.append("[O]");
                    i7++;
                }
                Pq pq2 = (Pq) entry.getValue();
                pq2.a();
                for (int size = pq2.f11428a.size(); size < tq.f12029v; size++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                StringBuilder sb3 = new StringBuilder("Created: ");
                C1088er erVar = ((Pq) entry.getValue()).f11431d;
                sb3.append(erVar.f14047a);
                sb3.append(" Last accessed: ");
                sb3.append(erVar.f14049c);
                sb3.append(" Accesses: ");
                sb3.append(erVar.f14050d);
                sb3.append("\nEntries retrieved: Valid: ");
                sb3.append(erVar.f14051e);
                sb3.append(" Stale: ");
                sb3.append(erVar.f14052f);
                sb.append(sb3.toString());
                sb.append("\n");
            }
            while (i6 < tq.f12028u) {
                i6++;
                sb.append(i6);
                sb.append(".\n");
            }
            Q1.j.d(sb.toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D(com.google.android.gms.internal.ads.C0756Ja r4) {
        /*
            r3 = this;
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1324k8.f14794a
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r1 = r3.f10600u
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1
            r2 = 0
            if (r0 == 0) goto L_0x0037
            java.lang.Object r0 = r3.f10599t
            M1.Z r0 = (M1.Z) r0
            if (r0 != 0) goto L_0x001b
        L_0x0019:
            r0 = r2
            goto L_0x001f
        L_0x001b:
            com.google.android.gms.internal.ads.Ja r0 = r0.getAdapterCreator()     // Catch:{ RemoteException -> 0x0019 }
        L_0x001f:
            if (r0 == 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r0 = r4
        L_0x0023:
            boolean r4 = r1.compareAndSet(r2, r0)
            if (r4 == 0) goto L_0x002a
            goto L_0x004a
        L_0x002a:
            java.lang.Object r4 = r1.get()
            if (r4 == 0) goto L_0x0023
            java.lang.Object r4 = r1.get()
            if (r4 == 0) goto L_0x0023
            goto L_0x004a
        L_0x0037:
            boolean r0 = r1.compareAndSet(r2, r4)
            if (r0 == 0) goto L_0x003e
            goto L_0x004a
        L_0x003e:
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L_0x0037
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L_0x0037
        L_0x004a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Kq.D(com.google.android.gms.internal.ads.Ja):void");
    }

    public C1443mw E(C1423mc mcVar, C1215hm hmVar, C1215hm hmVar2, C1093ew ewVar) {
        c cVar;
        String str = mcVar.f15208u;
        K k5 = m.f2706B.f2710c;
        boolean d6 = K.d(str);
        C0710Cd cd = (C0710Cd) this.f10598s;
        if (d6) {
            cVar = C7.o0(new Ll(1));
        } else {
            cVar = C7.j0(hmVar.E(mcVar), ExecutionException.class, new C0789Nf(6), cd);
        }
        return C7.j0(C7.E0(C7.E0(C1443mw.r(cVar), new C0789Nf(5), cd), ewVar, cd), C1127fm.class, new L1.c((Object) this, (Object) hmVar2, (Object) mcVar, (Object) ewVar, 3), cd);
    }

    public void R() {
        synchronized (((L1) this.f10600u).f18174t) {
            try {
                L1 l12 = (L1) this.f10600u;
                if (!l12.f18172r) {
                    l12.f18172r = true;
                    C1629r6 r6Var = (C1629r6) l12.f18173s;
                    if (r6Var != null) {
                        try {
                            c a6 = C0724Ed.f9481a.a(new H0(this, r6Var, (C1673s6) this.f10598s, (C1761u6) this.f10599t, 22));
                            C1761u6 u6Var = (C1761u6) this.f10599t;
                            u6Var.f9630r.a(new C1575pw(u6Var, a6, 5, false), C0724Ed.f9487g);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public int a() {
        return ((long[]) this.f10600u).length;
    }

    public void b(C1567po poVar, K k5, u uVar) {
        this.f10599t = poVar;
        uVar.h();
        uVar.i();
        C0965c0 r6 = k5.r(uVar.f1950c, 5);
        this.f10600u = r6;
        r6.f((WG) this.f10598s);
    }

    /* JADX INFO: finally extract failed */
    public void c(C1128fn fnVar) {
        long d6;
        long j;
        long j5;
        C7.I((C1567po) this.f10599t);
        int i6 = So.f11890a;
        C1567po poVar = (C1567po) this.f10599t;
        synchronized (poVar) {
            try {
                long j6 = poVar.f15978c;
                if (j6 != -9223372036854775807L) {
                    d6 = j6 + poVar.f15977b;
                } else {
                    d6 = poVar.d();
                }
                j = d6;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C1567po poVar2 = (C1567po) this.f10599t;
        synchronized (poVar2) {
            try {
                j5 = poVar2.f15977b;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        if (j != -9223372036854775807L && j5 != -9223372036854775807L) {
            WG wg = (WG) this.f10598s;
            if (j5 != wg.f12558r) {
                C1947yG yGVar = new C1947yG(wg);
                yGVar.f17746q = j5;
                WG wg2 = new WG(yGVar);
                this.f10598s = wg2;
                ((C0965c0) this.f10600u).f(wg2);
            }
            int o6 = fnVar.o();
            ((C0965c0) this.f10600u).d(o6, fnVar);
            ((C0965c0) this.f10600u).e(j, 1, o6, 0, (C0921b0) null);
        }
    }

    public /* bridge */ /* synthetic */ c d(C0841Vb vb, Yp yp) {
        return n(vb, yp, (C1472nh) null);
    }

    public void e() {
        y.d("#008 Must be called on the main UI thread.");
        Q1.j.d("Adapter called onAdFailedToLoad with error 0.");
        try {
            ((C0791Oa) this.f10598s).w(0);
        } catch (RemoteException e4) {
            Q1.j.k("#007 Could not call remote method.", e4);
        }
    }

    public ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            List list = (List) this.f10598s;
            if (i7 >= list.size()) {
                break;
            }
            int i8 = i7 + i7;
            long[] jArr = (long[]) this.f10599t;
            if (jArr[i8] <= j && j < jArr[i8 + 1]) {
                C1801v2 v2Var = (C1801v2) list.get(i7);
                C1515og ogVar = v2Var.f17151a;
                if (ogVar.f15679e == -3.4028235E38f) {
                    arrayList2.add(v2Var);
                } else {
                    arrayList.add(ogVar);
                }
            }
            i7++;
        }
        Collections.sort(arrayList2, new C1845w2(1));
        while (i6 < arrayList2.size()) {
            C1515og ogVar2 = ((C1801v2) arrayList2.get(i6)).f17151a;
            int i9 = ogVar2.f15687n;
            float f6 = ogVar2.f15688o;
            arrayList.add(new C1515og(ogVar2.f15675a, ogVar2.f15676b, ogVar2.f15677c, ogVar2.f15678d, (float) (-1 - i6), 1, ogVar2.f15681g, ogVar2.f15682h, ogVar2.f15683i, ogVar2.f15685l, ogVar2.f15686m, ogVar2.j, ogVar2.f15684k, i9, f6));
            i6++;
        }
        return arrayList;
    }

    public void g(C0117b bVar) {
        y.d("#008 Must be called on the main UI thread.");
        Q1.j.d("Adapter called onAdFailedToLoad with error. ErrorCode: " + bVar.f1913a + ". ErrorMessage: " + bVar.f1914b + ". ErrorDomain: " + bVar.f1915c);
        try {
            ((C0791Oa) this.f10598s).J0(bVar.b());
        } catch (RemoteException e4) {
            Q1.j.k("#007 Could not call remote method.", e4);
        }
    }

    public /* bridge */ /* synthetic */ Object h() {
        return null;
    }

    public void i(C0117b bVar) {
        y.d("#008 Must be called on the main UI thread.");
        Q1.j.d("Adapter called onAdFailedToLoad with error. ErrorCode: " + bVar.f1913a + ". ErrorMessage: " + bVar.f1914b + ". ErrorDomain: " + bVar.f1915c);
        try {
            ((C0791Oa) this.f10598s).J0(bVar.b());
        } catch (RemoteException e4) {
            Q1.j.k("#007 Could not call remote method.", e4);
        }
    }

    public void j(C0117b bVar) {
        y.d("#008 Must be called on the main UI thread.");
        Q1.j.d("Adapter called onAdFailedToLoad with error. ErrorCode: " + bVar.f1913a + ". ErrorMessage: " + bVar.f1914b + ". ErrorDomain: " + bVar.f1915c);
        try {
            ((C0791Oa) this.f10598s).J0(bVar.b());
        } catch (RemoteException e4) {
            Q1.j.k("#007 Could not call remote method.", e4);
        }
    }

    public Object k(Object obj) {
        C2004zm zmVar = (C2004zm) this.f10598s;
        zmVar.getClass();
        zmVar.f18061s.execute(new C1710t((Object) (SQLiteDatabase) obj, (Object) (String) this.f10600u, (Object) (Q1.m) this.f10599t, 5));
        return null;
    }

    public ArrayList l() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f10599t).iterator();
        while (it.hasNext()) {
            String str = (String) r.f3035d.f3038c.a((D7) it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        I7.J(arrayList2, new J3(4, (Object) "", "gad:dynamite_module:experiment_id"));
        I7.J(arrayList2, Ih.f10331p);
        I7.J(arrayList2, Ih.f10332q);
        I7.J(arrayList2, Ih.f10333r);
        I7.J(arrayList2, Ih.f10334s);
        I7.J(arrayList2, Ih.f10335t);
        I7.J(arrayList2, Ih.f10296J);
        I7.J(arrayList2, Ih.f10336u);
        I7.J(arrayList2, Ih.f10290B);
        I7.J(arrayList2, Ih.f10291C);
        I7.J(arrayList2, Ih.f10292D);
        I7.J(arrayList2, Ih.E);
        I7.J(arrayList2, Ih.f10293F);
        I7.J(arrayList2, Ih.f10294G);
        I7.J(arrayList2, Ih.f10295H);
        I7.J(arrayList2, Ih.I);
        I7.J(arrayList2, Ih.f10337v);
        I7.J(arrayList2, Ih.f10338w);
        I7.J(arrayList2, Ih.f10339x);
        I7.J(arrayList2, Ih.f10340y);
        I7.J(arrayList2, Ih.f10341z);
        I7.J(arrayList2, Ih.f10289A);
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(com.google.android.gms.internal.ads.C1788uq r3, com.google.android.gms.internal.ads.C1700sq r4, int r5, com.google.android.gms.internal.ads.Sm r6, long r7) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f10600u
            com.google.android.gms.internal.ads.Yk r0 = (com.google.android.gms.internal.ads.Yk) r0
            com.google.android.gms.internal.ads.Vb r0 = r0.a()
            java.lang.String r1 = "gqi"
            java.lang.String r3 = r3.f17077b
            r0.l(r1, r3)
            r0.n(r4)
            java.lang.String r3 = "action"
            java.lang.String r1 = "adapter_status"
            r0.l(r3, r1)
            java.lang.String r3 = "adapter_l"
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r0.l(r3, r7)
            java.lang.String r3 = "sc"
            java.lang.String r5 = java.lang.Integer.toString(r5)
            r0.l(r3, r5)
            r3 = 0
            if (r6 == 0) goto L_0x0061
            M1.w0 r5 = r6.f11887s
            int r5 = r5.f3040r
            java.lang.String r5 = java.lang.Integer.toString(r5)
            java.lang.String r7 = "arec"
            r0.l(r7, r5)
            java.lang.String r5 = r6.getMessage()
            java.lang.Object r6 = r2.f10598s
            com.google.android.gms.internal.ads.Iq r6 = (com.google.android.gms.internal.ads.Iq) r6
            java.util.regex.Pattern r6 = r6.f10363a
            if (r6 == 0) goto L_0x0059
            if (r5 != 0) goto L_0x004a
            goto L_0x0059
        L_0x004a:
            java.util.regex.Matcher r5 = r6.matcher(r5)
            boolean r6 = r5.find()
            if (r6 == 0) goto L_0x0059
            java.lang.String r5 = r5.group()
            goto L_0x005a
        L_0x0059:
            r5 = r3
        L_0x005a:
            if (r5 == 0) goto L_0x0061
            java.lang.String r6 = "areec"
            r0.l(r6, r5)
        L_0x0061:
            java.util.List r4 = r4.f16630t
            java.util.Iterator r4 = r4.iterator()
        L_0x0067:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x007e
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r2.f10599t
            com.google.android.gms.internal.ads.Jk r6 = (com.google.android.gms.internal.ads.Jk) r6
            com.google.android.gms.internal.ads.Ik r5 = r6.a(r5)
            if (r5 == 0) goto L_0x0067
            r3 = r5
        L_0x007e:
            if (r3 == 0) goto L_0x00a1
            java.lang.String r4 = "ancn"
            java.lang.String r5 = r3.f10342a
            r0.l(r4, r5)
            com.google.android.gms.internal.ads.sb r4 = r3.f10343b
            if (r4 == 0) goto L_0x0094
            java.lang.String r5 = "adapter_v"
            java.lang.String r4 = r4.toString()
            r0.l(r5, r4)
        L_0x0094:
            com.google.android.gms.internal.ads.sb r3 = r3.f10344c
            if (r3 == 0) goto L_0x00a1
            java.lang.String r4 = "adapter_sv"
            java.lang.String r3 = r3.toString()
            r0.l(r4, r3)
        L_0x00a1:
            r0.s()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Kq.m(com.google.android.gms.internal.ads.uq, com.google.android.gms.internal.ads.sq, int, com.google.android.gms.internal.ads.Sm, long):void");
    }

    public c n(C0841Vb vb, Yp yp, C1472nh nhVar) {
        c cVar;
        c cVar2;
        Kq kq = (Kq) this.f10598s;
        C1838vw vwVar = (C1838vw) this.f10599t;
        Kq kq2 = new Kq(kq, nhVar, vwVar);
        Vp vp = (Vp) kq2.f10600u;
        if (vp == null) {
            if (!((Boolean) C1588q8.f16050a.p()).booleanValue()) {
                Vp vp2 = new Vp((C1423mc) null, kq2.B());
                kq2.f10600u = vp2;
                cVar2 = C7.t0(vp2);
            } else {
                C0846Vg e4 = nhVar.e();
                C1350kr krVar = C1350kr.GET_CACHE_KEY;
                C1306jr a6 = e4.f12439c.a(e4.f12445i.b(), krVar).o(new C0693Aa(3, e4, (Tq) kq.f10599t)).a();
                a6.a(new C1575pw(0, a6, new Sn(14, e4)), e4.j);
                cVar2 = C7.a0(C7.C0(C1443mw.r(a6), new Up(kq2, 1), vwVar), C1127fm.class, new Up(kq2, 0), vwVar);
            }
            cVar = C7.C0(cVar2, new C1537p1(16), vwVar);
        } else {
            cVar = C7.t0(vp);
        }
        return C7.a0(C7.E0(C1443mw.r(cVar), new C0693Aa(13, this, nhVar), vwVar), Exception.class, new C1537p1(15), vwVar);
    }

    public C1788uq o() {
        return (C1788uq) ((C1964yq) this.f10598s).f17901b.f13672t;
    }

    public void onNativeAdLoaded(NativeAd nativeAd) {
        ((Jl) this.f10598s).c4((String) this.f10599t, (String) this.f10600u, nativeAd);
    }

    public /* bridge */ /* synthetic */ void p(Object obj) {
        boolean z3;
        if (((Q1.l) obj) == Q1.l.f5042r) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1570pr prVar = (C1570pr) this.f10598s;
        prVar.f0(z3);
        C1745tr trVar = (C1745tr) this.f10599t;
        if (trVar == null) {
            ((Qr) this.f10600u).f11563f.b(prVar.m());
            return;
        }
        trVar.a(prVar);
        trVar.h();
    }

    public ArrayList r() {
        ArrayList l5 = l();
        Iterator it = ((ArrayList) this.f10600u).iterator();
        while (it.hasNext()) {
            String str = (String) r.f3035d.f3038c.a((D7) it.next());
            if (!TextUtils.isEmpty(str)) {
                l5.add(str);
            }
        }
        ArrayList arrayList = new ArrayList();
        I7.J(arrayList, C1554pb.f15806o);
        l5.addAll(arrayList);
        return l5;
    }

    public void t(Throwable th) {
        C1570pr prVar = (C1570pr) this.f10598s;
        prVar.f0(false);
        C1745tr trVar = (C1745tr) this.f10599t;
        if (trVar == null) {
            ((Qr) this.f10600u).f11563f.b(prVar.m());
            return;
        }
        trVar.a(prVar);
        trVar.h();
    }

    public String toString() {
        switch (this.f10597r) {
            case Build.API_LEVELS.API_27 /*27*/:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f10598s);
                sb.append('{');
                C0956br brVar = (C0956br) ((C0956br) this.f10599t).f13569t;
                String str = "";
                while (brVar != null) {
                    Object obj = brVar.f13568s;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append(deepToString, 1, deepToString.length() - 1);
                    }
                    brVar = (C0956br) brVar.f13569t;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case Build.API_LEVELS.API_28 /*28*/:
                int i6 = Ww.f12654a;
                C1765uA w6 = C1897xA.w();
                C1721tA tAVar = (C1721tA) this.f10598s;
                int x6 = tAVar.x();
                w6.d();
                ((C1897xA) w6.f17338s).zzc = x6;
                for (C1677sA sAVar : tAVar.B()) {
                    C1809vA w7 = C1853wA.w();
                    String A2 = sAVar.x().A();
                    w7.d();
                    C1853wA.z((C1853wA) w7.f17338s, A2);
                    int E = sAVar.E();
                    w7.d();
                    C1853wA.A((C1853wA) w7.f17338s, E);
                    HA z3 = sAVar.z();
                    w7.d();
                    ((C1853wA) w7.f17338s).zzf = z3.a();
                    int w8 = sAVar.w();
                    w7.d();
                    ((C1853wA) w7.f17338s).zze = w8;
                    w6.d();
                    C1897xA.x((C1897xA) w6.f17338s, (C1853wA) w7.b());
                }
                return ((C1897xA) w6.b()).toString();
            default:
                return super.toString();
        }
    }

    public C1488nx v() {
        C1701sr srVar;
        C0932bB bBVar;
        C1620qx qxVar = (C1620qx) this.f10598s;
        if (qxVar == null || (srVar = (C1701sr) this.f10599t) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (qxVar.f16185a != ((C0932bB) srVar.f16645s).f13419a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (qxVar.a() && ((Integer) this.f10600u) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (((C1620qx) this.f10598s).a() || ((Integer) this.f10600u) == null) {
            C1576px pxVar = ((C1620qx) this.f10598s).f16187c;
            if (pxVar == C1576px.f16006v) {
                bBVar = Ey.f9554a;
            } else if (pxVar == C1576px.f16005u) {
                bBVar = Ey.a(((Integer) this.f10600u).intValue());
            } else if (pxVar == C1576px.f16004t) {
                bBVar = Ey.b(((Integer) this.f10600u).intValue());
            } else {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(((C1620qx) this.f10598s).f16187c)));
            }
            return new C1488nx((C1620qx) this.f10598s, (C1701sr) this.f10599t, bBVar, (Integer) this.f10600u);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }

    public Object w(C1701sr srVar) {
        boolean z3;
        C1701sr srVar2 = srVar;
        if (srVar2 != null) {
            HashMap hashMap = ((Qy) srVar2.f16645s).f11578b;
            Class<Iw> cls = Iw.class;
            if (hashMap.containsKey(cls)) {
                Class a6 = ((Sy) hashMap.get(cls)).a();
                int i6 = Ww.f12654a;
                C1721tA tAVar = (C1721tA) this.f10598s;
                int x6 = tAVar.x();
                boolean z6 = true;
                int i7 = 0;
                boolean z7 = false;
                for (C1677sA sAVar : tAVar.B()) {
                    if (sAVar.E() == 3) {
                        if (!sAVar.D()) {
                            throw new GeneralSecurityException(String.format("key %d has no key data", new Object[]{Integer.valueOf(sAVar.w())}));
                        } else if (sAVar.z() == HA.UNKNOWN_PREFIX) {
                            throw new GeneralSecurityException(String.format("key %d has unknown prefix", new Object[]{Integer.valueOf(sAVar.w())}));
                        } else if (sAVar.E() != 2) {
                            if (sAVar.w() == x6) {
                                if (!z7) {
                                    z7 = true;
                                } else {
                                    throw new GeneralSecurityException("keyset contains multiple primary keys");
                                }
                            }
                            if (sAVar.x().x() != 4) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            z6 &= z3;
                            i7++;
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown status", new Object[]{Integer.valueOf(sAVar.w())}));
                        }
                    }
                }
                if (i7 == 0) {
                    throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
                } else if (z7 || z6) {
                    C0153n nVar = new C0153n(a6);
                    if (((HashMap) nVar.f3023t) != null) {
                        nVar.f3026w = (C1796uy) this.f10600u;
                        int i8 = 0;
                        while (true) {
                            List list = (List) this.f10599t;
                            int size = list.size();
                            Qy qy = (Qy) srVar2.f16645s;
                            if (i8 < size) {
                                C1677sA z8 = tAVar.z(i8);
                                if (z8.E() == 3) {
                                    Ow ow = (Ow) list.get(i8);
                                    if (ow != null) {
                                        I7 i72 = ow.f11268a;
                                        try {
                                            Object a7 = qy.a(i72, a6);
                                            if (z8.w() == tAVar.x()) {
                                                nVar.v(a7, i72, z8, true);
                                            } else {
                                                nVar.v(a7, i72, z8, false);
                                            }
                                        } catch (GeneralSecurityException e4) {
                                            throw new GeneralSecurityException(d.l("Unable to get primitive ", a6.toString(), " for key of type ", z8.x().A(), ", see https://developers.google.com/tink/faq/registration_errors"), e4);
                                        }
                                    } else {
                                        throw new GeneralSecurityException("Key parsing of key with index " + i8 + " and type_url " + z8.x().A() + " failed, unable to get primitive");
                                    }
                                }
                                i8++;
                            } else {
                                HashMap hashMap2 = (HashMap) nVar.f3023t;
                                if (hashMap2 != null) {
                                    Class cls2 = (Class) nVar.f3022s;
                                    com.google.firebase.messaging.u uVar = new com.google.firebase.messaging.u(hashMap2, (ArrayList) nVar.f3024u, (Ry) nVar.f3025v, (C1796uy) nVar.f3026w, cls2);
                                    Class cls3 = cls2;
                                    nVar.f3023t = null;
                                    HashMap hashMap3 = qy.f11578b;
                                    if (hashMap3.containsKey(cls)) {
                                        Sy sy = (Sy) hashMap3.get(cls);
                                        if (cls3.equals(sy.a()) && sy.a().equals(cls3)) {
                                            return sy.b(uVar);
                                        }
                                        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
                                    }
                                    throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
                                }
                                throw new IllegalStateException("build cannot be called twice");
                            }
                        }
                    } else {
                        throw new IllegalStateException("setAnnotations cannot be called after build");
                    }
                } else {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
            } else {
                throw new GeneralSecurityException(d.k("No input primitive class for ", cls.toString(), " available"));
            }
        } else {
            throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
        }
    }

    public synchronized void x(b1 b1Var, int i6) {
        this.f10600u = null;
        C1479no noVar = new C1479no(i6);
        X4 x42 = new X4(28, (Object) this);
        ((C1498o6) this.f10598s).g(b1Var, (String) this.f10599t, noVar, x42);
    }

    public void y(K k5, u uVar) {
        int i6 = 0;
        while (true) {
            C0965c0[] c0VarArr = (C0965c0[]) this.f10599t;
            if (i6 < c0VarArr.length) {
                uVar.h();
                uVar.i();
                C0965c0 r6 = k5.r(uVar.f1950c, 3);
                WG wg = (WG) ((List) this.f10598s).get(i6);
                String str = wg.f12553m;
                boolean z3 = true;
                if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                    z3 = false;
                }
                C7.c0("Invalid closed caption MIME type provided: ".concat(String.valueOf(str)), z3);
                String str2 = wg.f12542a;
                if (str2 == null) {
                    uVar.i();
                    str2 = (String) uVar.f1952e;
                }
                C1947yG yGVar = new C1947yG();
                yGVar.f17731a = str2;
                yGVar.a("video/mp2t");
                yGVar.d(str);
                yGVar.f17735e = wg.f12546e;
                yGVar.f17734d = wg.f12545d;
                yGVar.f17729G = wg.f12539H;
                yGVar.f17744o = wg.f12556p;
                r6.f(new WG(yGVar));
                c0VarArr[i6] = r6;
                i6++;
            } else {
                return;
            }
        }
    }

    public synchronized void z(Vq vq, Uq uq) {
        try {
            Pq pq = (Pq) ((ConcurrentHashMap) this.f10598s).get(vq);
            m.f2706B.j.getClass();
            uq.f12304d = System.currentTimeMillis();
            if (pq == null) {
                Tq tq = (Tq) this.f10599t;
                Pq pq2 = new Pq(tq.f12029v, tq.f12030w * 1000);
                if (((ConcurrentHashMap) this.f10598s).size() == ((Tq) this.f10599t).f12028u) {
                    int i6 = ((Tq) this.f10599t).f12024A;
                    int i7 = i6 - 1;
                    Vq vq2 = null;
                    if (i6 != 0) {
                        long j = Long.MAX_VALUE;
                        if (i7 == 0) {
                            for (Map.Entry entry : ((ConcurrentHashMap) this.f10598s).entrySet()) {
                                if (((Pq) entry.getValue()).f11431d.f14047a < j) {
                                    j = ((Pq) entry.getValue()).f11431d.f14047a;
                                    vq2 = (Vq) entry.getKey();
                                }
                            }
                            if (vq2 != null) {
                                ((ConcurrentHashMap) this.f10598s).remove(vq2);
                            }
                        } else if (i7 == 1) {
                            for (Map.Entry entry2 : ((ConcurrentHashMap) this.f10598s).entrySet()) {
                                if (((Pq) entry2.getValue()).f11431d.f14049c < j) {
                                    j = ((Pq) entry2.getValue()).f11431d.f14049c;
                                    vq2 = (Vq) entry2.getKey();
                                }
                            }
                            if (vq2 != null) {
                                ((ConcurrentHashMap) this.f10598s).remove(vq2);
                            }
                        } else if (i7 == 2) {
                            int i8 = Integer.MAX_VALUE;
                            for (Map.Entry entry3 : ((ConcurrentHashMap) this.f10598s).entrySet()) {
                                if (((Pq) entry3.getValue()).f11431d.f14050d < i8) {
                                    i8 = ((Pq) entry3.getValue()).f11431d.f14050d;
                                    vq2 = (Vq) entry3.getKey();
                                }
                            }
                            if (vq2 != null) {
                                ((ConcurrentHashMap) this.f10598s).remove(vq2);
                            }
                        }
                        Rq rq = (Rq) this.f10600u;
                        rq.f11679c++;
                        rq.f11677a.f11557s = true;
                    } else {
                        throw null;
                    }
                }
                ((ConcurrentHashMap) this.f10598s).put(vq, pq2);
                Rq rq2 = (Rq) this.f10600u;
                rq2.f11678b++;
                rq2.f11677a.f11556r = true;
                pq = pq2;
            }
            C1088er erVar = pq.f11431d;
            erVar.getClass();
            m.f2706B.j.getClass();
            erVar.f14049c = System.currentTimeMillis();
            erVar.f14050d++;
            pq.a();
            LinkedList linkedList = pq.f11428a;
            if (linkedList.size() != pq.f11429b) {
                linkedList.add(uq);
            }
            Rq rq3 = (Rq) this.f10600u;
            rq3.f11682f++;
            Qq qq = rq3.f11677a;
            Qq a6 = qq.clone();
            qq.f11556r = false;
            qq.f11557s = false;
            C1044dr drVar = pq.f11431d.f14048b;
            C1044dr a7 = drVar.clone();
            drVar.f13939r = false;
            drVar.f13940s = 0;
            Y6 w6 = C1017d7.w();
            W6 z3 = X6.z();
            z3.d();
            X6.w((X6) z3.f17338s);
            C0928b7 z6 = C0972c7.z();
            boolean z7 = a6.f11556r;
            z6.d();
            C0972c7.w((C0972c7) z6.f17338s, z7);
            boolean z8 = a6.f11557s;
            z6.d();
            C0972c7.x((C0972c7) z6.f17338s, z8);
            int i9 = a7.f13940s;
            z6.d();
            C0972c7.y((C0972c7) z6.f17338s, i9);
            z3.d();
            X6.y((X6) z3.f17338s, (C0972c7) z6.b());
            w6.d();
            C1017d7.x((C1017d7) w6.f17338s, (X6) z3.b());
            uq.f12301a.e().f12442f.M((C1017d7) w6.b());
            C();
        } finally {
            while (true) {
            }
        }
    }

    public /* synthetic */ Kq(int i6, Object obj, Object obj2, Object obj3, boolean z3) {
        this.f10597r = i6;
        this.f10598s = obj;
        this.f10599t = obj2;
        this.f10600u = obj3;
    }

    public Kq(Context context, a aVar, C1937y6 y6Var, C0841Vb vb) {
        this.f10597r = 17;
        this.f10598s = context;
        this.f10600u = aVar;
        this.f10599t = y6Var;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m13k(Object obj) {
        ((C1779uh) obj).B((C1642rc) this.f10598s, (String) this.f10599t, (String) this.f10600u);
    }

    public Kq(C0791Oa oa) {
        this.f10597r = 9;
        this.f10598s = oa;
    }

    public Kq(C0812Ra ra, C0805Qa qa, C0826Ta ta) {
        this.f10597r = 13;
        this.f10599t = ra;
        this.f10600u = qa;
        this.f10598s = ta;
    }

    public Kq(C1964yq yqVar, C1700sq sqVar, String str) {
        this.f10597r = 10;
        this.f10598s = yqVar;
        this.f10599t = sqVar;
        this.f10600u = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public Kq(Kq kq, C1472nh nhVar, C1838vw vwVar) {
        this.f10597r = 23;
        this.f10598s = kq;
        this.f10599t = nhVar;
    }

    public Kq(Kq kq, C1838vw vwVar) {
        this.f10597r = 22;
        this.f10600u = new Fi(20, (byte) 0);
        this.f10598s = kq;
        this.f10599t = vwVar;
    }

    public /* synthetic */ Kq(Object obj, Object obj2, Object obj3, int i6) {
        this.f10597r = i6;
        this.f10598s = obj2;
        this.f10599t = obj3;
        this.f10600u = obj;
    }

    public Kq(int i6) {
        this.f10597r = i6;
        switch (i6) {
            case 7:
                this.f10598s = new ArrayList();
                this.f10599t = new ArrayList();
                this.f10600u = new ArrayList();
                return;
            case Build.API_LEVELS.API_26 /*26*/:
                this.f10599t = new ArrayDeque();
                this.f10600u = null;
                this.f10598s = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
                return;
            case Build.API_LEVELS.API_29 /*29*/:
                this.f10598s = null;
                this.f10599t = null;
                this.f10600u = null;
                return;
            default:
                int i7 = So.f11890a;
                this.f10598s = new C0703Bd(Executors.newSingleThreadExecutor(new C1074ed("ExoPlayer:Loader:ProgressiveMediaPeriod")), new C1945yE(19));
                return;
        }
    }

    public Kq(Context context, Z z3) {
        this.f10597r = 0;
        this.f10600u = new AtomicReference();
        this.f10598s = context;
        this.f10599t = z3;
    }

    public Kq(Context context, Executor executor, C1102f4 f4Var, X4 x42) {
        this.f10597r = 5;
        this.f10599t = x42;
        this.f10600u = f4Var;
        Gw gw = new Gw(new E4(0, this, context));
        executor.execute(gw);
        this.f10598s = gw;
    }

    public Kq(C1737tj tjVar, Yk yk) {
        this.f10597r = 21;
        this.f10598s = tjVar;
        C1217ho hoVar = new C1217ho(yk);
        this.f10599t = hoVar;
        this.f10600u = new C1391lo(hoVar, tjVar.f16766e);
    }

    public Kq(Tq tq) {
        this.f10597r = 24;
        this.f10598s = new ConcurrentHashMap(tq.f12029v);
        this.f10599t = tq;
        this.f10600u = new Rq();
    }

    public Kq(C1721tA tAVar, List list) {
        this.f10597r = 28;
        this.f10598s = tAVar;
        this.f10599t = list;
        this.f10600u = C1796uy.f17117b;
    }

    public Kq(String str, int i6) {
        this.f10597r = i6;
        switch (i6) {
            case Build.API_LEVELS.API_27 /*27*/:
                C0956br brVar = new C0956br(4);
                this.f10599t = brVar;
                this.f10600u = brVar;
                this.f10598s = str;
                return;
            default:
                C1947yG yGVar = new C1947yG();
                yGVar.a("video/mp2t");
                yGVar.d(str);
                this.f10598s = new WG(yGVar);
                return;
        }
    }

    public void O(int i6) {
    }

    public Kq(ArrayList arrayList) {
        this.f10597r = 2;
        this.f10598s = Collections.unmodifiableList(new ArrayList(arrayList));
        int size = arrayList.size();
        this.f10599t = new long[(size + size)];
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            C1801v2 v2Var = (C1801v2) arrayList.get(i6);
            long[] jArr = (long[]) this.f10599t;
            int i7 = i6 + i6;
            jArr[i7] = v2Var.f17152b;
            jArr[i7 + 1] = v2Var.f17153c;
        }
        long[] jArr2 = (long[]) this.f10599t;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f10600u = copyOf;
        Arrays.sort(copyOf);
    }

    public Kq(List list) {
        this.f10597r = 4;
        this.f10598s = list;
        this.f10599t = new C0965c0[list.size()];
        this.f10600u = new L(new C1528ot(4, (Object) this));
    }
}
