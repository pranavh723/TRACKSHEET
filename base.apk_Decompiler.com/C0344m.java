package P1;

import D0.a;
import E0.c;
import E0.d;
import L1.m;
import M1.r;
import Q1.j;
import X.g;
import Y0.C0466i;
import Y0.C0467j;
import Z0.C0479a;
import Z4.l;
import Z4.t;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Bl;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.measurement.C2051g2;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import n5.h;
import org.json.JSONException;
import org.json.JSONObject;
import u3.C2694i;
import v0.C2731a;
import v0.x;
import x0.b;
import y0.C2939b;
import y0.C2940c;

/* renamed from: P1.m  reason: case insensitive filesystem */
public final class C0344m {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4572a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4573b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4574c;

    /* renamed from: d  reason: collision with root package name */
    public Object f4575d;

    /* renamed from: e  reason: collision with root package name */
    public Object f4576e;

    /* renamed from: f  reason: collision with root package name */
    public Object f4577f;

    /* renamed from: g  reason: collision with root package name */
    public Object f4578g;

    public C0344m() {
        this.f4574c = new Object();
        this.f4575d = "";
        this.f4576e = "";
        this.f4572a = false;
        this.f4573b = false;
        this.f4577f = "";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008e, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008f, code lost:
        com.google.android.gms.internal.measurement.M1.d(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0092, code lost:
        throw r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(P1.C0344m r4, D0.a r5) {
        /*
            java.lang.String r0 = "PRAGMA user_version = "
            java.lang.Object r1 = r4.f4574c
            v0.a r1 = (v0.C2731a) r1
            v0.x r1 = r1.f21998g
            v0.x r2 = v0.x.f22085t
            if (r1 != r2) goto L_0x0012
            java.lang.String r1 = "PRAGMA journal_mode = WAL"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r1)
            goto L_0x0017
        L_0x0012:
            java.lang.String r1 = "PRAGMA journal_mode = TRUNCATE"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r1)
        L_0x0017:
            java.lang.Object r1 = r4.f4574c
            v0.a r1 = (v0.C2731a) r1
            v0.x r1 = r1.f21998g
            if (r1 != r2) goto L_0x0025
            java.lang.String r1 = "PRAGMA synchronous = NORMAL"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r1)
            goto L_0x002a
        L_0x0025:
            java.lang.String r1 = "PRAGMA synchronous = FULL"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r1)
        L_0x002a:
            b(r5)
            java.lang.String r1 = "PRAGMA user_version"
            D0.c r1 = r5.V(r1)
            r1.O()     // Catch:{ all -> 0x008c }
            r2 = 0
            long r2 = r1.E(r2)     // Catch:{ all -> 0x008c }
            int r2 = (int) r2
            r1.close()
            java.lang.Object r1 = r4.f4575d
            X.g r1 = (X.g) r1
            int r3 = r1.f6576a
            if (r2 == r3) goto L_0x0088
            java.lang.String r3 = "BEGIN EXCLUSIVE TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r3)
            int r1 = r1.f6576a
            if (r2 != 0) goto L_0x0056
            r4.d(r5)     // Catch:{ all -> 0x0054 }
            goto L_0x0059
        L_0x0054:
            r0 = move-exception
            goto L_0x006b
        L_0x0056:
            r4.e(r5, r2, r1)     // Catch:{ all -> 0x0054 }
        L_0x0059:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0054 }
            r2.<init>(r0)     // Catch:{ all -> 0x0054 }
            r2.append(r1)     // Catch:{ all -> 0x0054 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0054 }
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r0)     // Catch:{ all -> 0x0054 }
            Y4.l r0 = Y4.l.f6971a     // Catch:{ all -> 0x0054 }
            goto L_0x006f
        L_0x006b:
            Y4.h r0 = w4.C2801C.o(r0)
        L_0x006f:
            boolean r1 = r0 instanceof Y4.h
            if (r1 != 0) goto L_0x007b
            r1 = r0
            Y4.l r1 = (Y4.l) r1
            java.lang.String r1 = "END TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r1)
        L_0x007b:
            java.lang.Throwable r0 = Y4.i.a(r0)
            if (r0 != 0) goto L_0x0082
            goto L_0x0088
        L_0x0082:
            java.lang.String r4 = "ROLLBACK TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r4)
            throw r0
        L_0x0088:
            r4.f(r5)
            return
        L_0x008c:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x008e }
        L_0x008e:
            r5 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r1, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.C0344m.a(P1.m, D0.a):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        com.google.android.gms.internal.measurement.M1.d(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        r1 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(D0.a r5) {
        /*
            java.lang.String r0 = "PRAGMA busy_timeout"
            D0.c r0 = r5.V(r0)
            r0.O()     // Catch:{ all -> 0x001d }
            r1 = 0
            long r1 = r0.E(r1)     // Catch:{ all -> 0x001d }
            r0.close()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x001c
            java.lang.String r0 = "PRAGMA busy_timeout = 3000"
            com.google.android.gms.internal.measurement.C2051g2.j(r5, r0)
        L_0x001c:
            return
        L_0x001d:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x001f }
        L_0x001f:
            r1 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r0, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.C0344m.b(D0.a):void");
    }

    public static void l(Context context, String str, boolean z3, boolean z6) {
        if (!(context instanceof Activity)) {
            j.h("Can not create dialog without Activity Context");
        } else {
            K.f4520l.post(new C0343l(context, str, z3, z6));
        }
    }

    public static final String q(Context context, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", m.f2706B.f2710c.x(context, str2));
        new u(context);
        s a6 = u.a(0, str, hashMap, (byte[]) null);
        try {
            D7 d7 = H7.K4;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return (String) a6.f9630r.get((long) ((Integer) r.f3035d.f3038c.a(d7)).intValue(), timeUnit);
        } catch (TimeoutException e4) {
            j.g("Timeout while retrieving a response from: ".concat(String.valueOf(str)), e4);
            a6.cancel(true);
            return null;
        } catch (InterruptedException e6) {
            j.g("Interrupted while retrieving a response from: ".concat(String.valueOf(str)), e6);
            a6.cancel(true);
            return null;
        } catch (Exception e7) {
            j.g("Error retrieving a response from: ".concat(String.valueOf(str)), e7);
            return null;
        }
    }

    public d c() {
        C2939b bVar;
        C2940c cVar;
        b bVar2 = (b) this.f4577f;
        if (bVar2 instanceof C2939b) {
            bVar = (C2939b) bVar2;
        } else {
            bVar = null;
        }
        if (bVar == null || (cVar = bVar.f23117r) == null) {
            return null;
        }
        return (d) cVar.f23118r;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007e, code lost:
        com.google.android.gms.internal.measurement.M1.d(r0, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0081, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(D0.a r8) {
        /*
            r7 = this;
            java.lang.String r0 = "connection"
            n5.h.e(r0, r8)
            java.lang.String r0 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            D0.c r0 = r8.V(r0)
            boolean r1 = r0.O()     // Catch:{ all -> 0x001e }
            r2 = 0
            if (r1 == 0) goto L_0x0020
            long r3 = r0.E(r2)     // Catch:{ all -> 0x001e }
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0020
            r2 = 1
            goto L_0x0020
        L_0x001e:
            r8 = move-exception
            goto L_0x007c
        L_0x0020:
            r0.close()
            java.lang.Object r0 = r7.f4575d
            X.g r0 = (X.g) r0
            r0.a(r8)
            if (r2 != 0) goto L_0x004f
            i2.L r1 = r0.g(r8)
            boolean r2 = r1.f19836a
            if (r2 == 0) goto L_0x0035
            goto L_0x004f
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.String r1 = r1.f19837b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x004f:
            r7.g(r8)
            r0.c(r8)
            java.lang.Object r0 = r7.f4576e
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x005d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x007b
            java.lang.Object r1 = r0.next()
            Z0.a r1 = (Z0.C0479a) r1
            r1.getClass()
            boolean r1 = r8 instanceof y0.C2938a
            if (r1 == 0) goto L_0x005d
            r1 = r8
            y0.a r1 = (y0.C2938a) r1
            java.lang.String r2 = "db"
            E0.a r1 = r1.f23116r
            n5.h.e(r2, r1)
            goto L_0x005d
        L_0x007b:
            return
        L_0x007c:
            throw r8     // Catch:{ all -> 0x007d }
        L_0x007d:
            r1 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r0, r8)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.C0344m.d(D0.a):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:103:0x009b, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0089, code lost:
        r6 = r7.get(java.lang.Integer.valueOf(r10));
        n5.h.b(r6);
        r5.add(r6);
        r7 = true;
        r6 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009d, code lost:
        r1 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x009d A[EDGE_INSN: B:99:0x009d->B:33:0x009d ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(D0.a r13, int r14, int r15) {
        /*
            r12 = this;
            java.lang.String r0 = "connection"
            n5.h.e(r0, r13)
            java.lang.Object r0 = r12.f4574c
            v0.a r0 = (v0.C2731a) r0
            Y0.j r1 = r0.f21995d
            java.lang.String r2 = "<this>"
            n5.h.e(r2, r1)
            r2 = 1
            r3 = 0
            if (r14 != r15) goto L_0x0018
            Z4.t r1 = Z4.t.f7150r
            goto L_0x00a0
        L_0x0018:
            if (r15 <= r14) goto L_0x001c
            r4 = r2
            goto L_0x001d
        L_0x001c:
            r4 = r3
        L_0x001d:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = r14
        L_0x0023:
            if (r4 == 0) goto L_0x0028
            if (r6 >= r15) goto L_0x009f
            goto L_0x002a
        L_0x0028:
            if (r6 <= r15) goto L_0x009f
        L_0x002a:
            java.util.LinkedHashMap r7 = r1.f6835a
            r8 = 0
            if (r4 == 0) goto L_0x0047
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object r7 = r7.get(r9)
            java.util.TreeMap r7 = (java.util.TreeMap) r7
            if (r7 != 0) goto L_0x003d
        L_0x003b:
            r10 = r8
            goto L_0x005d
        L_0x003d:
            java.util.NavigableSet r9 = r7.descendingKeySet()
            Y4.g r10 = new Y4.g
            r10.<init>(r7, r9)
            goto L_0x005d
        L_0x0047:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object r7 = r7.get(r9)
            java.util.TreeMap r7 = (java.util.TreeMap) r7
            if (r7 != 0) goto L_0x0054
            goto L_0x003b
        L_0x0054:
            java.util.Set r9 = r7.keySet()
            Y4.g r10 = new Y4.g
            r10.<init>(r7, r9)
        L_0x005d:
            if (r10 != 0) goto L_0x0060
            goto L_0x009d
        L_0x0060:
            java.lang.Object r7 = r10.f6963r
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r9 = r10.f6964s
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x006c:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x009a
            java.lang.Object r10 = r9.next()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r4 == 0) goto L_0x0085
            int r11 = r6 + 1
            if (r11 > r10) goto L_0x006c
            if (r10 > r15) goto L_0x006c
            goto L_0x0089
        L_0x0085:
            if (r15 > r10) goto L_0x006c
            if (r10 >= r6) goto L_0x006c
        L_0x0089:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r6 = r7.get(r6)
            n5.h.b(r6)
            r5.add(r6)
            r7 = r2
            r6 = r10
            goto L_0x009b
        L_0x009a:
            r7 = r3
        L_0x009b:
            if (r7 != 0) goto L_0x0023
        L_0x009d:
            r1 = r8
            goto L_0x00a0
        L_0x009f:
            r1 = r5
        L_0x00a0:
            java.lang.Object r4 = r12.f4575d
            X.g r4 = (X.g) r4
            if (r1 == 0) goto L_0x00e6
            r4.f(r13)
            java.util.Iterator r14 = r1.iterator()
        L_0x00ad:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x00bd
            java.lang.Object r15 = r14.next()
            z0.a r15 = (z0.C2950a) r15
            r15.a(r13)
            goto L_0x00ad
        L_0x00bd:
            i2.L r14 = r4.g(r13)
            boolean r15 = r14.f19836a
            if (r15 == 0) goto L_0x00cc
            r4.e(r13)
            r12.g(r13)
            return
        L_0x00cc:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "Migration didn't properly handle: "
            r15.<init>(r0)
            java.lang.String r14 = r14.f19837b
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L_0x00e6:
            java.lang.String r1 = "<this>"
            n5.h.e(r1, r0)
            r1 = 0
            if (r14 <= r15) goto L_0x00f3
            boolean r5 = r0.f22002l
            if (r5 == 0) goto L_0x00f3
            goto L_0x0106
        L_0x00f3:
            boolean r5 = r0.f22001k
            if (r5 == 0) goto L_0x0106
            java.util.Set r5 = r0.f22003m
            if (r5 == 0) goto L_0x0105
            java.lang.Integer r6 = java.lang.Integer.valueOf(r14)
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L_0x0106
        L_0x0105:
            r1 = 1
        L_0x0106:
            if (r1 != 0) goto L_0x01cc
            boolean r14 = r0.f22009s
            if (r14 == 0) goto L_0x019f
            java.lang.String r14 = "SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'"
            D0.c r14 = r13.V(r14)
            a5.c r15 = new a5.c     // Catch:{ all -> 0x014b }
            r0 = 10
            r15.<init>(r0)     // Catch:{ all -> 0x014b }
        L_0x0119:
            boolean r0 = r14.O()     // Catch:{ all -> 0x014b }
            if (r0 == 0) goto L_0x014d
            java.lang.String r0 = r14.j(r3)     // Catch:{ all -> 0x014b }
            java.lang.String r1 = "sqlite_"
            boolean r1 = v5.m.T(r0, r1, r3)     // Catch:{ all -> 0x014b }
            if (r1 != 0) goto L_0x0119
            java.lang.String r1 = "android_metadata"
            boolean r1 = r0.equals(r1)     // Catch:{ all -> 0x014b }
            if (r1 == 0) goto L_0x0134
            goto L_0x0119
        L_0x0134:
            java.lang.String r1 = r14.j(r2)     // Catch:{ all -> 0x014b }
            java.lang.String r5 = "view"
            boolean r1 = n5.h.a(r1, r5)     // Catch:{ all -> 0x014b }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x014b }
            Y4.g r5 = new Y4.g     // Catch:{ all -> 0x014b }
            r5.<init>(r0, r1)     // Catch:{ all -> 0x014b }
            r15.add(r5)     // Catch:{ all -> 0x014b }
            goto L_0x0119
        L_0x014b:
            r13 = move-exception
            goto L_0x0199
        L_0x014d:
            a5.c r15 = android.support.v4.media.session.b.a(r15)     // Catch:{ all -> 0x014b }
            r14.close()
            java.util.ListIterator r14 = r15.listIterator(r3)
        L_0x0158:
            r15 = r14
            a5.a r15 = (a5.C0502a) r15
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x01a2
            java.lang.Object r15 = r15.next()
            Y4.g r15 = (Y4.g) r15
            java.lang.Object r0 = r15.f6963r
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r15 = r15.f6964s
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L_0x0187
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r1 = "DROP VIEW IF EXISTS "
            r15.<init>(r1)
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            com.google.android.gms.internal.measurement.C2051g2.j(r13, r15)
            goto L_0x0158
        L_0x0187:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r1 = "DROP TABLE IF EXISTS "
            r15.<init>(r1)
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            com.google.android.gms.internal.measurement.C2051g2.j(r13, r15)
            goto L_0x0158
        L_0x0199:
            throw r13     // Catch:{ all -> 0x019a }
        L_0x019a:
            r15 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r14, r13)
            throw r15
        L_0x019f:
            r4.b(r13)
        L_0x01a2:
            java.lang.Object r14 = r12.f4576e
            java.util.List r14 = (java.util.List) r14
            java.util.Iterator r14 = r14.iterator()
        L_0x01aa:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x01c8
            java.lang.Object r15 = r14.next()
            Z0.a r15 = (Z0.C0479a) r15
            r15.getClass()
            boolean r15 = r13 instanceof y0.C2938a
            if (r15 == 0) goto L_0x01aa
            r15 = r13
            y0.a r15 = (y0.C2938a) r15
            java.lang.String r0 = "db"
            E0.a r15 = r15.f23116r
            n5.h.e(r0, r15)
            goto L_0x01aa
        L_0x01c8:
            r4.a(r13)
            return
        L_0x01cc:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "A migration from "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r14 = " to "
            r0.append(r14)
            r0.append(r15)
            java.lang.String r14 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions."
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.C0344m.e(D0.a, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0080, code lost:
        com.google.android.gms.internal.measurement.M1.d(r0, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0083, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0141, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0142, code lost:
        com.google.android.gms.internal.measurement.M1.d(r1, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0145, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(D0.a r10) {
        /*
            r9 = this;
            java.lang.String r0 = "connection"
            n5.h.e(r0, r10)
            java.lang.String r0 = "Pre-packaged database has an invalid schema: "
            java.lang.String r1 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'"
            D0.c r1 = r10.V(r1)
            boolean r2 = r1.O()     // Catch:{ all -> 0x0021 }
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0024
            long r5 = r1.E(r4)     // Catch:{ all -> 0x0021 }
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0024
            r2 = r3
            goto L_0x0025
        L_0x0021:
            r10 = move-exception
            goto L_0x0140
        L_0x0024:
            r2 = r4
        L_0x0025:
            r1.close()
            java.lang.Object r1 = r9.f4575d
            X.g r1 = (X.g) r1
            if (r2 == 0) goto L_0x0084
            java.lang.String r0 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            D0.c r0 = r10.V(r0)
            boolean r2 = r0.O()     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x0041
            java.lang.String r2 = r0.j(r4)     // Catch:{ all -> 0x003f }
            goto L_0x0042
        L_0x003f:
            r10 = move-exception
            goto L_0x007e
        L_0x0041:
            r2 = 0
        L_0x0042:
            r0.close()
            java.lang.Object r0 = r1.f6577b
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00ca
            java.lang.Object r0 = r1.f6578c
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x005a
            goto L_0x00ca
        L_0x005a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            r0.<init>(r3)
            java.lang.Object r1 = r1.f6577b
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r1 = ", found: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L_0x007e:
            throw r10     // Catch:{ all -> 0x007f }
        L_0x007f:
            r1 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r0, r10)
            throw r1
        L_0x0084:
            java.lang.String r2 = "BEGIN EXCLUSIVE TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r10, r2)
            i2.L r2 = r1.g(r10)     // Catch:{ all -> 0x009a }
            boolean r4 = r2.f19836a     // Catch:{ all -> 0x009a }
            if (r4 == 0) goto L_0x009c
            r1.e(r10)     // Catch:{ all -> 0x009a }
            r9.g(r10)     // Catch:{ all -> 0x009a }
            Y4.l r0 = Y4.l.f6971a     // Catch:{ all -> 0x009a }
            goto L_0x00b8
        L_0x009a:
            r0 = move-exception
            goto L_0x00b4
        L_0x009c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x009a }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x009a }
            r5.<init>(r0)     // Catch:{ all -> 0x009a }
            java.lang.String r0 = r2.f19837b     // Catch:{ all -> 0x009a }
            r5.append(r0)     // Catch:{ all -> 0x009a }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x009a }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x009a }
            r4.<init>(r0)     // Catch:{ all -> 0x009a }
            throw r4     // Catch:{ all -> 0x009a }
        L_0x00b4:
            Y4.h r0 = w4.C2801C.o(r0)
        L_0x00b8:
            boolean r2 = r0 instanceof Y4.h
            if (r2 != 0) goto L_0x00c4
            r2 = r0
            Y4.l r2 = (Y4.l) r2
            java.lang.String r2 = "END TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r10, r2)
        L_0x00c4:
            java.lang.Throwable r0 = Y4.i.a(r0)
            if (r0 != 0) goto L_0x013a
        L_0x00ca:
            r1.d(r10)
            java.lang.Object r0 = r9.f4576e
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x00d5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0137
            java.lang.Object r1 = r0.next()
            Z0.a r1 = (Z0.C0479a) r1
            r1.getClass()
            boolean r2 = r10 instanceof y0.C2938a
            if (r2 == 0) goto L_0x00d5
            r2 = r10
            y0.a r2 = (y0.C2938a) r2
            E0.a r2 = r2.f23116r
            int r4 = r1.f7029a
            switch(r4) {
                case 0: goto L_0x00ff;
                default: goto L_0x00f2;
            }
        L_0x00f2:
            java.lang.String r4 = "db"
            n5.h.e(r4, r2)
            java.lang.Object r1 = r1.f7030b
            Z4.a r1 = (Z4.a) r1
            r1.d(r2)
            goto L_0x00d5
        L_0x00ff:
            java.lang.String r4 = "db"
            n5.h.e(r4, r2)
            r2.i()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0132 }
            java.lang.String r5 = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < "
            r4.<init>(r5)     // Catch:{ all -> 0x0132 }
            java.lang.Object r1 = r1.f7030b     // Catch:{ all -> 0x0132 }
            Y0.C r1 = (Y0.C) r1     // Catch:{ all -> 0x0132 }
            r1.getClass()     // Catch:{ all -> 0x0132 }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0132 }
            long r7 = Z0.p.f7079a     // Catch:{ all -> 0x0132 }
            long r5 = r5 - r7
            r4.append(r5)     // Catch:{ all -> 0x0132 }
            java.lang.String r1 = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))"
            r4.append(r1)     // Catch:{ all -> 0x0132 }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x0132 }
            r2.m(r1)     // Catch:{ all -> 0x0132 }
            r2.J()     // Catch:{ all -> 0x0132 }
            r2.h()
            goto L_0x00d5
        L_0x0132:
            r10 = move-exception
            r2.h()
            throw r10
        L_0x0137:
            r9.f4572a = r3
            return
        L_0x013a:
            java.lang.String r1 = "ROLLBACK TRANSACTION"
            com.google.android.gms.internal.measurement.C2051g2.j(r10, r1)
            throw r0
        L_0x0140:
            throw r10     // Catch:{ all -> 0x0141 }
        L_0x0141:
            r0 = move-exception
            com.google.android.gms.internal.measurement.M1.d(r1, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.C0344m.f(D0.a):void");
    }

    public void g(a aVar) {
        C2051g2.j(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        String str = (String) ((g) this.f4575d).f6577b;
        h.e("hash", str);
        C2051g2.j(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')");
    }

    public void h(Context context) {
        Cl cl;
        if (((Boolean) r.f3035d.f3038c.a(H7.V8)).booleanValue() && (cl = (Cl) this.f4578g) != null) {
            cl.d(new C0342k(this, context), Bl.f9002u);
        }
    }

    public void i(Context context, String str, String str2) {
        K k5 = m.f2706B.f2710c;
        K.q(context, r(context, (String) r.f3035d.f3038c.a(H7.f9867G4), str, str2));
    }

    public void j(Context context, String str, String str2, String str3) {
        Uri.Builder buildUpon = r(context, (String) r.f3035d.f3038c.a(H7.f9885J4), str3, str).buildUpon();
        buildUpon.appendQueryParameter("debugData", str2);
        K k5 = m.f2706B.f2710c;
        new x(context, str, buildUpon.build().toString(), (C2940c) null).q();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
        if (r4 != false) goto L_0x0034;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043 A[Catch:{ all -> 0x0047 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f4574c
            monitor-enter(r0)
            r3.f4573b = r4     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.V8     // Catch:{ all -> 0x0047 }
            M1.r r2 = M1.r.f3035d     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ all -> 0x0047 }
            java.lang.Object r1 = r2.a(r1)     // Catch:{ all -> 0x0047 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0047 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0049
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g     // Catch:{ all -> 0x0047 }
            P1.H r1 = r1.d()     // Catch:{ all -> 0x0047 }
            r1.r(r4)     // Catch:{ all -> 0x0047 }
            java.lang.Object r1 = r3.f4578g     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.Cl r1 = (com.google.android.gms.internal.ads.Cl) r1     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0049
            boolean r2 = r1.f9212u     // Catch:{ all -> 0x0047 }
            if (r2 != 0) goto L_0x0032
            if (r4 == 0) goto L_0x003d
            r1.h()     // Catch:{ all -> 0x0047 }
            goto L_0x0034
        L_0x0032:
            if (r4 == 0) goto L_0x003d
        L_0x0034:
            boolean r4 = r1.f9210s     // Catch:{ all -> 0x0047 }
            if (r4 == 0) goto L_0x0039
            goto L_0x003d
        L_0x0039:
            r1.m()     // Catch:{ all -> 0x0047 }
            goto L_0x0049
        L_0x003d:
            boolean r4 = r1.f()     // Catch:{ all -> 0x0047 }
            if (r4 != 0) goto L_0x0049
            r1.l()     // Catch:{ all -> 0x0047 }
            goto L_0x0049
        L_0x0047:
            r4 = move-exception
            goto L_0x004b
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            return
        L_0x004b:
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.C0344m.k(boolean):void");
    }

    public boolean m(Context context, String str, String str2) {
        D7 d7 = H7.f9878I4;
        r rVar = r.f3035d;
        String q6 = q(context, r(context, (String) rVar.f3038c.a(d7), str, str2).toString(), str2);
        if (TextUtils.isEmpty(q6)) {
            j.d("Not linked for debug signals.");
            return false;
        }
        try {
            boolean equals = "1".equals(new JSONObject(q6.trim()).optString("debug_mode"));
            k(equals);
            if (((Boolean) rVar.f3038c.a(H7.V8)).booleanValue()) {
                H d6 = m.f2706B.f2714g.d();
                if (true != equals) {
                    str = "";
                }
                d6.q(str);
            }
            return equals;
        } catch (JSONException e4) {
            j.j("Fail to get debug mode response json.", e4);
            return false;
        }
    }

    public boolean n() {
        boolean z3;
        synchronized (this.f4574c) {
            z3 = this.f4573b;
        }
        return z3;
    }

    public boolean o() {
        boolean z3;
        synchronized (this.f4574c) {
            z3 = this.f4572a;
        }
        return z3;
    }

    public boolean p(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !o()) {
            return false;
        }
        j.d("Sending troubleshooting signals to the server.");
        j(context, str, str2, str3);
        return true;
    }

    public Uri r(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f4574c) {
            if (TextUtils.isEmpty((String) this.f4575d)) {
                K k5 = m.f2706B.f2710c;
                try {
                    FileInputStream openFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    m2.b.e(openFileInput, byteArrayOutputStream, true);
                    str5 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (IOException unused) {
                    j.d("Error reading from internal storage.");
                    str5 = "";
                }
                this.f4575d = str5;
                if (TextUtils.isEmpty(str5)) {
                    K k6 = m.f2706B.f2710c;
                    String uuid = UUID.randomUUID().toString();
                    this.f4575d = uuid;
                    try {
                        FileOutputStream openFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        openFileOutput.write(uuid.getBytes("UTF-8"));
                        openFileOutput.close();
                    } catch (Exception e4) {
                        j.g("Error writing to file in internal storage.", e4);
                    }
                }
            }
            str4 = (String) this.f4575d;
        }
        buildUpon.appendQueryParameter("linkedDeviceId", str4);
        buildUpon.appendQueryParameter("adSlotPath", str2);
        buildUpon.appendQueryParameter("afmaVersion", str3);
        return buildUpon.build();
    }

    public C0344m(C2731a aVar, g gVar) {
        x0.h hVar;
        int i6;
        this.f4574c = aVar;
        this.f4575d = gVar;
        Object obj = aVar.f21996e;
        this.f4576e = obj == null ? t.f7150r : obj;
        boolean z3 = true;
        x xVar = aVar.f21998g;
        String str = aVar.f21993b;
        D0.b bVar = aVar.f22010t;
        if (bVar == null) {
            c cVar = aVar.f21994c;
            if (cVar != null) {
                Context context = aVar.f21992a;
                h.e("context", context);
                this.f4577f = new C2939b(new C2940c(cVar.f(new E0.b(context, str, new K.h(this, gVar.f6576a), false, false))));
            } else {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
        } else {
            if (str == null) {
                hVar = new x0.h(new C2694i(this, bVar));
            } else {
                C2694i iVar = new C2694i(this, bVar);
                int ordinal = xVar.ordinal();
                if (ordinal == 1) {
                    i6 = 1;
                } else if (ordinal == 2) {
                    i6 = 4;
                } else {
                    throw new IllegalStateException(("Can't get max number of reader for journal mode '" + xVar + '\'').toString());
                }
                int ordinal2 = xVar.ordinal();
                if (ordinal2 == 1 || ordinal2 == 2) {
                    hVar = new x0.h(iVar, str, i6);
                } else {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + xVar + '\'').toString());
                }
            }
            this.f4577f = hVar;
        }
        z3 = xVar != x.f22085t ? false : z3;
        d c2 = c();
        if (c2 != null) {
            c2.setWriteAheadLoggingEnabled(z3);
        }
    }

    public C0344m(C2731a aVar, C0466i iVar) {
        C2731a aVar2 = aVar;
        this.f4574c = aVar2;
        this.f4575d = new g(-1, "", "");
        List list = t.f7150r;
        List list2 = aVar2.f21996e;
        this.f4576e = list2 == null ? list : list2;
        ArrayList e02 = l.e0(new C0479a(new Z4.a(3, (Object) this)), list2 != null ? list2 : list);
        Context context = aVar2.f21992a;
        h.e("context", context);
        C0467j jVar = aVar2.f21995d;
        h.e("migrationContainer", jVar);
        x xVar = aVar2.f21998g;
        Executor executor = aVar2.f21999h;
        h.e("queryExecutor", executor);
        Executor executor2 = aVar2.f22000i;
        h.e("transactionExecutor", executor2);
        List list3 = aVar2.f22007q;
        h.e("typeConverters", list3);
        List list4 = aVar2.f22008r;
        h.e("autoMigrationSpecs", list4);
        C0466i iVar2 = iVar;
        iVar2.d(new C2731a(context, aVar2.f21993b, aVar2.f21994c, jVar, e02, aVar2.f21997f, xVar, executor, executor2, aVar2.j, aVar2.f22001k, aVar2.f22002l, aVar2.f22003m, aVar2.f22004n, aVar2.f22005o, aVar2.f22006p, list3, list4, aVar2.f22009s, aVar2.f22010t, aVar2.f22011u));
        throw null;
    }
}
