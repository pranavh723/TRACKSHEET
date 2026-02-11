package u3;

import A.d;
import A3.b;
import A3.c;
import A3.e;
import B2.C0044k0;
import C3.f;
import G2.j;
import G2.r;
import L5.l;
import Q3.q;
import V4.i;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import n.C2477s;
import q3.C2606a;
import r3.C2622a;
import v3.C2756c;
import w2.C2770b;
import w3.C2788d;
import w3.C2789e;
import w3.C2790f;
import w3.C2797m;
import x3.C2854B;
import x3.C2862J;
import x3.C2863K;
import x3.C2893l0;
import x3.C2895m0;
import x3.C2897n0;
import x3.C2899o0;
import x3.O0;
import y3.C2946a;

/* renamed from: u3.l  reason: case insensitive filesystem */
public final class C2697l {

    /* renamed from: t  reason: collision with root package name */
    public static final b f21754t = new b(3);

    /* renamed from: u  reason: collision with root package name */
    public static final Charset f21755u = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final Context f21756a;

    /* renamed from: b  reason: collision with root package name */
    public final u f21757b;

    /* renamed from: c  reason: collision with root package name */
    public final C2694i f21758c;

    /* renamed from: d  reason: collision with root package name */
    public final e f21759d;

    /* renamed from: e  reason: collision with root package name */
    public final C2756c f21760e;

    /* renamed from: f  reason: collision with root package name */
    public final x f21761f;

    /* renamed from: g  reason: collision with root package name */
    public final e f21762g;

    /* renamed from: h  reason: collision with root package name */
    public final C2770b f21763h;

    /* renamed from: i  reason: collision with root package name */
    public final C2790f f21764i;
    public final C2622a j;

    /* renamed from: k  reason: collision with root package name */
    public final C2606a f21765k;

    /* renamed from: l  reason: collision with root package name */
    public final C2693h f21766l;

    /* renamed from: m  reason: collision with root package name */
    public final e f21767m;

    /* renamed from: n  reason: collision with root package name */
    public t f21768n;

    /* renamed from: o  reason: collision with root package name */
    public f f21769o = null;

    /* renamed from: p  reason: collision with root package name */
    public final j f21770p = new j();

    /* renamed from: q  reason: collision with root package name */
    public final j f21771q = new j();

    /* renamed from: r  reason: collision with root package name */
    public final j f21772r = new j();

    /* renamed from: s  reason: collision with root package name */
    public final AtomicBoolean f21773s = new AtomicBoolean(false);

    public C2697l(Context context, x xVar, u uVar, e eVar, C2694i iVar, C2770b bVar, e eVar2, C2790f fVar, e eVar3, C2622a aVar, C2606a aVar2, C2693h hVar, C2756c cVar) {
        this.f21756a = context;
        this.f21761f = xVar;
        this.f21757b = uVar;
        this.f21762g = eVar;
        this.f21758c = iVar;
        this.f21763h = bVar;
        this.f21759d = eVar2;
        this.f21764i = fVar;
        this.j = aVar;
        this.f21765k = aVar2;
        this.f21766l = hVar;
        this.f21767m = eVar3;
        this.f21760e = cVar;
    }

    public static r a(C2697l lVar) {
        r rVar;
        lVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : e.l(((File) lVar.f21762g.f291t).listFiles(f21754t))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", (Throwable) null);
                    rVar = W5.b.p((Object) null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", (Throwable) null);
                    }
                    rVar = W5.b.g(new ScheduledThreadPoolExecutor(1), new C2696k(lVar, parseLong));
                }
                arrayList.add(rVar);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), (Throwable) null);
            }
            file.delete();
        }
        return W5.b.C(arrayList);
    }

    /* JADX WARNING: type inference failed for: r9v14, types: [x3.C, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v53, types: [java.lang.Object, x3.O] */
    /* JADX WARNING: type inference failed for: r3v6, types: [x3.C, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0172, code lost:
        r7 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x03ae  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x03b6  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0408  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0454  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0462  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x048c  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x04c8  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x04d4 A[LOOP:3: B:153:0x04d4->B:158:0x04f1, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x050b  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x0758  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0172 A[EDGE_INSN: B:285:0x0172->B:53:0x0172 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0162  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0197 A[SYNTHETIC, Splitter:B:61:0x0197] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01da  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r33, C3.f r34, boolean r35) {
        /*
            r32 = this;
            r1 = r32
            r2 = r33
            v3.C2756c.a()
            java.util.ArrayList r3 = new java.util.ArrayList
            A3.e r4 = r1.f21767m
            java.lang.Object r0 = r4.f290s
            A3.c r0 = (A3.c) r0
            java.util.NavigableSet r0 = r0.c()
            r3.<init>(r0)
            int r0 = r3.size()
            java.lang.String r5 = "FirebaseCrashlytics"
            r6 = 0
            r7 = 2
            if (r0 > r2) goto L_0x002c
            boolean r0 = android.util.Log.isLoggable(r5, r7)
            if (r0 == 0) goto L_0x0770
            java.lang.String r0 = "No open sessions to be closed."
            android.util.Log.v(r5, r0, r6)
            return
        L_0x002c:
            java.lang.Object r0 = r3.get(r2)
            r8 = r0
            java.lang.String r8 = (java.lang.String) r8
            r11 = 1
            r12 = 3
            r13 = 0
            if (r35 == 0) goto L_0x03f2
            C3.d r0 = r34.b()
            C3.b r0 = r0.f1673b
            boolean r0 = r0.f1668b
            if (r0 == 0) goto L_0x03f2
            int r0 = android.os.Build.VERSION.SDK_INT
            r14 = 30
            if (r0 < r14) goto L_0x03d9
            android.content.Context r0 = r1.f21756a
            java.lang.String r14 = "activity"
            java.lang.Object r0 = r0.getSystemService(r14)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r14 = r0.getHistoricalProcessExitReasons((java.lang.String) null, 0, 0)
            int r0 = r14.size()
            if (r0 == 0) goto L_0x03be
            w3.f r15 = new w3.f
            A3.e r0 = r1.f21762g
            r15.<init>(r0)
            r16 = 4
            p1.a r10 = w3.C2790f.f22278t
            r15.f22280s = r10
            if (r8 != 0) goto L_0x006e
            r17 = 8
            goto L_0x007d
        L_0x006e:
            java.lang.String r10 = "userlog"
            java.io.File r10 = r0.f(r8, r10)
            r17 = 8
            w3.m r9 = new w3.m
            r9.<init>(r10)
            r15.f22280s = r9
        L_0x007d:
            w3.h r9 = new w3.h
            r9.<init>(r0)
            A3.e r10 = new A3.e
            v3.c r7 = r1.f21760e
            r10.<init>(r8, r0, r7)
            java.lang.Object r7 = r10.f292u
            B2.k0 r7 = (B2.C0044k0) r7
            java.lang.Object r7 = r7.f1197s
            java.util.concurrent.atomic.AtomicMarkableReference r7 = (java.util.concurrent.atomic.AtomicMarkableReference) r7
            java.lang.Object r7 = r7.getReference()
            w3.e r7 = (w3.C2789e) r7
            java.util.Map r6 = r9.c(r8, r13)
            r7.c(r6)
            java.lang.Object r6 = r10.f293v
            B2.k0 r6 = (B2.C0044k0) r6
            java.lang.Object r6 = r6.f1197s
            java.util.concurrent.atomic.AtomicMarkableReference r6 = (java.util.concurrent.atomic.AtomicMarkableReference) r6
            java.lang.Object r6 = r6.getReference()
            w3.e r6 = (w3.C2789e) r6
            java.util.Map r7 = r9.c(r8, r11)
            r6.c(r7)
            java.lang.Object r6 = r10.f295x
            java.util.concurrent.atomic.AtomicMarkableReference r6 = (java.util.concurrent.atomic.AtomicMarkableReference) r6
            java.lang.String r7 = r9.d(r8)
            r6.set(r7, r13)
            java.lang.String r6 = "Failed to close rollouts state file."
            java.lang.String r7 = "Loaded rollouts state:\n"
            java.lang.String r9 = "rollouts-state"
            java.io.File r9 = r0.f(r8, r9)
            boolean r0 = r9.exists()
            if (r0 == 0) goto L_0x00d8
            long r20 = r9.length()
            r22 = 0
            int r0 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r0 != 0) goto L_0x00db
        L_0x00d8:
            r21 = r11
            goto L_0x012d
        L_0x00db:
            java.io.FileInputStream r13 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0117, all -> 0x0114 }
            r13.<init>(r9)     // Catch:{ Exception -> 0x0117, all -> 0x0114 }
            java.lang.String r0 = u3.C2691f.i(r13)     // Catch:{ Exception -> 0x0110 }
            java.util.ArrayList r0 = w3.C2792h.b(r0)     // Catch:{ Exception -> 0x0110 }
            r21 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x010e }
            r11.<init>(r7)     // Catch:{ Exception -> 0x010e }
            r11.append(r0)     // Catch:{ Exception -> 0x010e }
            java.lang.String r7 = "\nfor session "
            r11.append(r7)     // Catch:{ Exception -> 0x010e }
            r11.append(r8)     // Catch:{ Exception -> 0x010e }
            java.lang.String r7 = r11.toString()     // Catch:{ Exception -> 0x010e }
            boolean r11 = android.util.Log.isLoggable(r5, r12)     // Catch:{ Exception -> 0x010e }
            if (r11 == 0) goto L_0x0108
            r11 = 0
            android.util.Log.d(r5, r7, r11)     // Catch:{ Exception -> 0x010e }
        L_0x0108:
            u3.C2691f.b(r13, r6)
            goto L_0x0140
        L_0x010c:
            r0 = move-exception
            goto L_0x0129
        L_0x010e:
            r0 = move-exception
            goto L_0x011b
        L_0x0110:
            r0 = move-exception
            r21 = r11
            goto L_0x011b
        L_0x0114:
            r0 = move-exception
            r13 = 0
            goto L_0x0129
        L_0x0117:
            r0 = move-exception
            r21 = r11
            r13 = 0
        L_0x011b:
            java.lang.String r7 = "Error deserializing rollouts state."
            android.util.Log.w(r5, r7, r0)     // Catch:{ all -> 0x010c }
            w3.C2792h.f(r9)     // Catch:{ all -> 0x010c }
            u3.C2691f.b(r13, r6)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L_0x0140
        L_0x0129:
            u3.C2691f.b(r13, r6)
            throw r0
        L_0x012d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "The file has a length of zero for session: "
            r0.<init>(r6)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            w3.C2792h.g(r9, r0)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
        L_0x0140:
            java.lang.Object r6 = r10.f294w
            L5.l r6 = (L5.l) r6
            r6.c(r0)
            java.lang.Object r0 = r4.f290s
            r6 = r0
            A3.c r6 = (A3.c) r6
            A3.e r0 = r6.f285b
            java.lang.String r7 = "start-time"
            java.io.File r0 = r0.f(r8, r7)
            long r22 = r0.lastModified()
            java.util.Iterator r0 = r14.iterator()
        L_0x015c:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L_0x0172
            java.lang.Object r7 = r0.next()
            android.app.ApplicationExitInfo r7 = com.google.android.gms.internal.ads.C1086ep.f(r7)
            long r13 = r7.getTimestamp()
            int r9 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r9 >= 0) goto L_0x0174
        L_0x0172:
            r7 = 0
            goto L_0x017c
        L_0x0174:
            int r9 = r7.getReason()
            r11 = 6
            if (r9 == r11) goto L_0x017c
            goto L_0x015c
        L_0x017c:
            if (r7 != 0) goto L_0x0197
            java.lang.String r0 = "No relevant ApplicationExitInfo occurred during session: "
            java.lang.String r0 = A.d.j(r0, r8)
            r6 = 2
            boolean r7 = android.util.Log.isLoggable(r5, r6)
            if (r7 == 0) goto L_0x018f
            r11 = 0
            android.util.Log.v(r5, r0, r11)
        L_0x018f:
            r31 = r3
            r30 = r4
            r4 = r21
            goto L_0x038c
        L_0x0197:
            java.io.InputStream r0 = r7.getTraceInputStream()     // Catch:{ IOException -> 0x01a2 }
            if (r0 == 0) goto L_0x01c1
            java.lang.String r0 = A3.e.d(r0)     // Catch:{ IOException -> 0x01a2 }
            goto L_0x01c2
        L_0x01a2:
            r0 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Could not get input trace in application exit info: "
            r9.<init>(r11)
            java.lang.String r11 = r7.toString()
            r9.append(r11)
            java.lang.String r11 = " Error: "
            r9.append(r11)
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r11 = 0
            android.util.Log.w(r5, r0, r11)
        L_0x01c1:
            r0 = 0
        L_0x01c2:
            x3.C r9 = new x3.C
            r9.<init>()
            int r11 = r7.getImportance()
            r9.f22648d = r11
            byte r11 = r9.j
            r11 = r11 | 4
            byte r11 = (byte) r11
            r9.j = r11
            java.lang.String r11 = r7.getProcessName()
            if (r11 == 0) goto L_0x03b6
            r9.f22646b = r11
            int r11 = r7.getReason()
            r9.f22647c = r11
            byte r11 = r9.j
            r18 = 2
            r11 = r11 | 2
            byte r11 = (byte) r11
            r9.j = r11
            long r13 = r7.getTimestamp()
            r9.f22651g = r13
            byte r11 = r9.j
            r11 = r11 | 32
            byte r11 = (byte) r11
            r9.j = r11
            int r11 = r7.getPid()
            r9.f22645a = r11
            byte r11 = r9.j
            r11 = r11 | 1
            byte r11 = (byte) r11
            r9.j = r11
            long r13 = r7.getPss()
            r9.f22649e = r13
            byte r11 = r9.j
            r11 = r11 | 8
            byte r11 = (byte) r11
            r9.j = r11
            long r13 = r7.getRss()
            r9.f22650f = r13
            byte r7 = r9.j
            r7 = r7 | 16
            byte r7 = (byte) r7
            r9.j = r7
            r9.f22652h = r0
            x3.D r0 = r9.a()
            java.lang.Object r7 = r4.f289r
            u3.s r7 = (u3.s) r7
            android.content.Context r9 = r7.f21806a
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            int r9 = r9.orientation
            x3.O r11 = new x3.O
            r11.<init>()
            java.lang.String r13 = "anr"
            r11.f22720b = r13
            long r13 = r0.f22660g
            r11.f22719a = r13
            byte r12 = r11.f22725g
            r12 = r12 | 1
            byte r12 = (byte) r12
            r11.f22725g = r12
            C3.f r12 = r7.f21810e
            C3.d r12 = r12.b()
            C3.b r12 = r12.f1673b
            boolean r12 = r12.f1669c
            if (r12 == 0) goto L_0x02c4
            w2.b r12 = r7.f21808c
            java.lang.Object r2 = r12.f22183t
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r2 = r2.size()
            if (r2 <= 0) goto L_0x02c4
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r12 = r12.f22183t
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x026e:
            boolean r22 = r12.hasNext()
            if (r22 == 0) goto L_0x02b9
            java.lang.Object r22 = r12.next()
            r29 = r9
            r9 = r22
            u3.c r9 = (u3.C2688c) r9
            r34 = r12
            java.lang.String r12 = r9.f21726a
            if (r12 == 0) goto L_0x02b1
            r30 = r4
            java.lang.String r4 = r9.f21727b
            if (r4 == 0) goto L_0x02a9
            java.lang.String r9 = r9.f21728c
            if (r9 == 0) goto L_0x02a1
            r31 = r3
            x3.E r3 = new x3.E
            r3.<init>(r4, r12, r9)
            r2.add(r3)
            r12 = r34
            r9 = r29
            r4 = r30
            r3 = r31
            goto L_0x026e
        L_0x02a1:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r2 = "Null buildId"
            r0.<init>(r2)
            throw r0
        L_0x02a9:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r2 = "Null arch"
            r0.<init>(r2)
            throw r0
        L_0x02b1:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r2 = "Null libraryName"
            r0.<init>(r2)
            throw r0
        L_0x02b9:
            r31 = r3
            r30 = r4
            r29 = r9
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            goto L_0x02cb
        L_0x02c4:
            r31 = r3
            r30 = r4
            r29 = r9
            r2 = 0
        L_0x02cb:
            x3.C r3 = new x3.C
            r3.<init>()
            int r4 = r0.f22657d
            r3.f22648d = r4
            byte r4 = r3.j
            r4 = r4 | 4
            byte r4 = (byte) r4
            r3.j = r4
            java.lang.String r9 = r0.f22655b
            if (r9 == 0) goto L_0x03ae
            r3.f22646b = r9
            int r9 = r0.f22656c
            r3.f22647c = r9
            r18 = 2
            r4 = r4 | 2
            byte r4 = (byte) r4
            r3.f22651g = r13
            r4 = r4 | 32
            byte r4 = (byte) r4
            int r9 = r0.f22654a
            r3.f22645a = r9
            r4 = r4 | 1
            byte r4 = (byte) r4
            long r12 = r0.f22658e
            r3.f22649e = r12
            r4 = r4 | 8
            byte r4 = (byte) r4
            long r12 = r0.f22659f
            r3.f22650f = r12
            r4 = r4 | 16
            byte r4 = (byte) r4
            r3.j = r4
            java.lang.String r0 = r0.f22661h
            r3.f22652h = r0
            r3.f22653i = r2
            x3.D r0 = r3.a()
            r2 = 100
            int r3 = r0.f22657d
            if (r3 == r2) goto L_0x0319
            r2 = r21
            goto L_0x031a
        L_0x0319:
            r2 = 0
        L_0x031a:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.c r3 = r3.C2624c.f21270b
            java.lang.String r4 = "processName"
            java.lang.String r9 = r0.f22655b
            n5.h.e(r4, r9)
            int r4 = r0.f22657d
            int r12 = r0.f22654a
            r13 = r17
            x3.a0 r3 = r3.C2624c.a(r3, r9, r12, r4, r13)
            r4 = r21
            byte r9 = (byte) r4
            x3.V r26 = u3.s.e()
            java.util.List r27 = r7.a()
            if (r27 == 0) goto L_0x03a6
            x3.S r22 = new x3.S
            r24 = 0
            r23 = 0
            r25 = r0
            r22.<init>(r23, r24, r25, r26, r27)
            r4 = 1
            if (r9 != r4) goto L_0x038e
            r23 = r22
            x3.Q r22 = new x3.Q
            r25 = 0
            r28 = 0
            r24 = 0
            r26 = r2
            r27 = r3
            r22.<init>(r23, r24, r25, r26, r27, r28, r29)
            r2 = r22
            r0 = r29
            r11.f22721c = r2
            x3.c0 r0 = r7.b(r0)
            r11.f22722d = r0
            x3.P r0 = r11.a()
            java.lang.String r2 = "Persisting anr for session "
            java.lang.String r2 = A.d.j(r2, r8)
            r3 = 3
            boolean r4 = android.util.Log.isLoggable(r5, r3)
            if (r4 == 0) goto L_0x037e
            r11 = 0
            android.util.Log.d(r5, r2, r11)
        L_0x037e:
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            x3.P r0 = A3.e.a(r0, r15, r10, r2)
            x3.K0 r0 = A3.e.b(r0, r10)
            r4 = 1
            r6.d(r0, r8, r4)
        L_0x038c:
            r6 = 2
            goto L_0x03d7
        L_0x038e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r9 != 0) goto L_0x039a
            java.lang.String r2 = " uiOrientation"
            r0.append(r2)
        L_0x039a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Missing required properties:"
            java.lang.String r0 = n.C2477s.f(r3, r0)
            r2.<init>(r0)
            throw r2
        L_0x03a6:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r2 = "Null binaries"
            r0.<init>(r2)
            throw r0
        L_0x03ae:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r2 = "Null processName"
            r0.<init>(r2)
            throw r0
        L_0x03b6:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r2 = "Null processName"
            r0.<init>(r2)
            throw r0
        L_0x03be:
            r31 = r3
            r30 = r4
            r4 = r11
            r16 = 4
            java.lang.String r0 = "No ApplicationExitInfo available. Session: "
            java.lang.String r0 = A.d.j(r0, r8)
            r6 = 2
            boolean r2 = android.util.Log.isLoggable(r5, r6)
            if (r2 == 0) goto L_0x03d7
            r11 = 0
            android.util.Log.v(r5, r0, r11)
            goto L_0x0406
        L_0x03d7:
            r11 = 0
            goto L_0x0406
        L_0x03d9:
            r31 = r3
            r30 = r4
            r4 = r11
            r16 = 4
            r11 = r6
            r6 = r7
            java.lang.String r2 = "ANR feature enabled, but device is API "
            java.lang.String r0 = n.C2477s.c(r0, r2)
            boolean r2 = android.util.Log.isLoggable(r5, r6)
            if (r2 == 0) goto L_0x0406
            android.util.Log.v(r5, r0, r11)
            goto L_0x0406
        L_0x03f2:
            r31 = r3
            r30 = r4
            r4 = r11
            r16 = 4
            r11 = r6
            r6 = r7
            boolean r0 = android.util.Log.isLoggable(r5, r6)
            if (r0 == 0) goto L_0x0406
            java.lang.String r0 = "ANR feature disabled."
            android.util.Log.v(r5, r0, r11)
        L_0x0406:
            if (r35 == 0) goto L_0x0451
            r3.a r0 = r1.j
            boolean r2 = r0.c(r8)
            if (r2 == 0) goto L_0x0451
            java.lang.String r2 = "Finalizing native report for session "
            java.lang.String r2 = A.d.j(r2, r8)
            r6 = 2
            boolean r3 = android.util.Log.isLoggable(r5, r6)
            if (r3 == 0) goto L_0x0421
            r11 = 0
            android.util.Log.v(r5, r2, r11)
        L_0x0421:
            r3.c r0 = r0.a(r8)
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "No minidump data found for session "
            r0.<init>(r2)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r11 = 0
            android.util.Log.w(r5, r0, r11)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "No Tombstones data found for session "
            r0.<init>(r2)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r5, r0, r11)
            java.lang.String r0 = "No native core present"
            android.util.Log.w(r5, r0, r11)
            goto L_0x0452
        L_0x0451:
            r11 = 0
        L_0x0452:
            if (r33 == 0) goto L_0x0462
            r3 = r31
            r2 = 0
            java.lang.Object r0 = r3.get(r2)
            r19 = r0
            java.lang.String r19 = (java.lang.String) r19
            r0 = r19
            goto L_0x0469
        L_0x0462:
            r2 = 0
            u3.h r0 = r1.f21766l
            r0.a(r11)
            r0 = 0
        L_0x0469:
            long r6 = java.lang.System.currentTimeMillis()
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            r3 = r30
            java.lang.Object r3 = r3.f290s
            A3.c r3 = (A3.c) r3
            A3.e r8 = r3.f285b
            java.lang.String r9 = ".com.google.firebase.crashlytics"
            r8.c(r9)
            java.lang.String r9 = ".com.google.firebase.crashlytics-ndk"
            r8.c(r9)
            java.lang.Object r9 = r8.f289r
            java.lang.String r9 = (java.lang.String) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L_0x04c2
            java.lang.String r9 = ".com.google.firebase.crashlytics.files.v1"
            r8.c(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = ".com.google.firebase.crashlytics.files.v2"
            r9.<init>(r10)
            java.lang.String r10 = java.io.File.pathSeparator
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.Object r10 = r8.f290s
            java.io.File r10 = (java.io.File) r10
            boolean r11 = r10.exists()
            if (r11 == 0) goto L_0x04c2
            A3.d r11 = new A3.d
            r11.<init>(r9)
            java.lang.String[] r9 = r10.list(r11)
            if (r9 == 0) goto L_0x04c2
            int r10 = r9.length
            r11 = r2
        L_0x04b8:
            if (r11 >= r10) goto L_0x04c2
            r12 = r9[r11]
            r8.c(r12)
            int r11 = r11 + 1
            goto L_0x04b8
        L_0x04c2:
            java.util.NavigableSet r9 = r3.c()
            if (r0 == 0) goto L_0x04cb
            r9.remove(r0)
        L_0x04cb:
            int r0 = r9.size()
            r13 = 8
            if (r0 > r13) goto L_0x04d4
            goto L_0x0501
        L_0x04d4:
            int r0 = r9.size()
            if (r0 <= r13) goto L_0x0501
            java.lang.Object r0 = r9.last()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r10 = "Removing session over cap: "
            java.lang.String r10 = A.d.j(r10, r0)
            r11 = 3
            boolean r12 = android.util.Log.isLoggable(r5, r11)
            if (r12 == 0) goto L_0x04f1
            r11 = 0
            android.util.Log.d(r5, r10, r11)
        L_0x04f1:
            java.io.File r10 = new java.io.File
            java.lang.Object r11 = r8.f292u
            java.io.File r11 = (java.io.File) r11
            r10.<init>(r11, r0)
            A3.e.k(r10)
            r9.remove(r0)
            goto L_0x04d4
        L_0x0501:
            java.util.Iterator r9 = r9.iterator()
        L_0x0505:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0744
            java.lang.Object r0 = r9.next()
            r10 = r0
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r0 = "Finalizing report for session "
            java.lang.String r0 = A.d.j(r0, r10)
            r11 = 2
            boolean r12 = android.util.Log.isLoggable(r5, r11)
            if (r12 == 0) goto L_0x0523
            r11 = 0
            android.util.Log.v(r5, r0, r11)
        L_0x0523:
            A3.b r0 = A3.c.f283i
            java.io.File r11 = new java.io.File
            java.lang.Object r12 = r8.f292u
            java.io.File r12 = (java.io.File) r12
            r11.<init>(r12, r10)
            r11.mkdirs()
            java.io.File[] r0 = r11.listFiles(r0)
            java.util.List r0 = A3.e.l(r0)
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x0558
            java.lang.String r0 = "Session "
            java.lang.String r11 = " has no events."
            java.lang.String r0 = A.d.k(r0, r10, r11)
            r11 = 2
            boolean r12 = android.util.Log.isLoggable(r5, r11)
            if (r12 == 0) goto L_0x0552
            r11 = 0
            android.util.Log.v(r5, r0, r11)
        L_0x0552:
            r11 = 3
            r15 = 0
            r18 = 2
            goto L_0x072e
        L_0x0558:
            java.util.Collections.sort(r0)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r12 = r0.iterator()
            r13 = r2
        L_0x0565:
            boolean r0 = r12.hasNext()
            y3.a r14 = A3.c.f281g
            if (r0 == 0) goto L_0x05d3
            java.lang.Object r0 = r12.next()
            r15 = r0
            java.io.File r15 = (java.io.File) r15
            java.lang.String r0 = A3.c.e(r15)     // Catch:{ IOException -> 0x05a8 }
            r14.getClass()     // Catch:{ IOException -> 0x05a8 }
            android.util.JsonReader r14 = new android.util.JsonReader     // Catch:{ IllegalStateException -> 0x05ad }
            java.io.StringReader r2 = new java.io.StringReader     // Catch:{ IllegalStateException -> 0x05ad }
            r2.<init>(r0)     // Catch:{ IllegalStateException -> 0x05ad }
            r14.<init>(r2)     // Catch:{ IllegalStateException -> 0x05ad }
            x3.P r0 = y3.C2946a.e(r14)     // Catch:{ all -> 0x05af }
            r14.close()     // Catch:{ IllegalStateException -> 0x05ad }
            r11.add(r0)     // Catch:{ IOException -> 0x05a8 }
            if (r13 != 0) goto L_0x05aa
            java.lang.String r0 = r15.getName()     // Catch:{ IOException -> 0x05a8 }
            java.lang.String r2 = "event"
            boolean r2 = r0.startsWith(r2)     // Catch:{ IOException -> 0x05a8 }
            if (r2 == 0) goto L_0x05a6
            java.lang.String r2 = "_"
            boolean r0 = r0.endsWith(r2)     // Catch:{ IOException -> 0x05a8 }
            if (r0 == 0) goto L_0x05a6
            goto L_0x05aa
        L_0x05a6:
            r0 = 0
            goto L_0x05ab
        L_0x05a8:
            r0 = move-exception
            goto L_0x05c0
        L_0x05aa:
            r0 = r4
        L_0x05ab:
            r13 = r0
            goto L_0x05d1
        L_0x05ad:
            r0 = move-exception
            goto L_0x05ba
        L_0x05af:
            r0 = move-exception
            r2 = r0
            r14.close()     // Catch:{ all -> 0x05b5 }
            goto L_0x05b9
        L_0x05b5:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch:{ IllegalStateException -> 0x05ad }
        L_0x05b9:
            throw r2     // Catch:{ IllegalStateException -> 0x05ad }
        L_0x05ba:
            java.io.IOException r2 = new java.io.IOException     // Catch:{ IOException -> 0x05a8 }
            r2.<init>(r0)     // Catch:{ IOException -> 0x05a8 }
            throw r2     // Catch:{ IOException -> 0x05a8 }
        L_0x05c0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r14 = "Could not add event to report for "
            r2.<init>(r14)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r5, r2, r0)
        L_0x05d1:
            r2 = 0
            goto L_0x0565
        L_0x05d3:
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L_0x05ed
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not parse event files for session "
            r0.<init>(r2)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            r11 = 0
            android.util.Log.w(r5, r0, r11)
            goto L_0x0552
        L_0x05ed:
            w3.h r0 = new w3.h
            r0.<init>(r8)
            java.lang.String r0 = r0.d(r10)
            u3.h r2 = r3.f287d
            u3.g r2 = r2.f21742b
            monitor-enter(r2)
            java.lang.String r12 = r2.f21739b     // Catch:{ all -> 0x0607 }
            boolean r12 = java.util.Objects.equals(r12, r10)     // Catch:{ all -> 0x0607 }
            if (r12 == 0) goto L_0x060a
            java.lang.String r12 = r2.f21740c     // Catch:{ all -> 0x0607 }
            monitor-exit(r2)
            goto L_0x0646
        L_0x0607:
            r0 = move-exception
            goto L_0x0742
        L_0x060a:
            A3.e r12 = r2.f21738a     // Catch:{ all -> 0x0607 }
            A3.b r15 = u3.C2692g.f21736d     // Catch:{ all -> 0x0607 }
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x0607 }
            java.lang.Object r12 = r12.f292u     // Catch:{ all -> 0x0607 }
            java.io.File r12 = (java.io.File) r12     // Catch:{ all -> 0x0607 }
            r4.<init>(r12, r10)     // Catch:{ all -> 0x0607 }
            r4.mkdirs()     // Catch:{ all -> 0x0607 }
            java.io.File[] r4 = r4.listFiles(r15)     // Catch:{ all -> 0x0607 }
            java.util.List r4 = A3.e.l(r4)     // Catch:{ all -> 0x0607 }
            boolean r12 = r4.isEmpty()     // Catch:{ all -> 0x0607 }
            if (r12 == 0) goto L_0x0632
            java.lang.String r4 = "FirebaseCrashlytics"
            java.lang.String r12 = "Unable to read App Quality Sessions session id."
            r15 = 0
            android.util.Log.w(r4, r12, r15)     // Catch:{ all -> 0x0607 }
            r4 = 0
            goto L_0x0644
        L_0x0632:
            A3.a r12 = u3.C2692g.f21737e     // Catch:{ all -> 0x0607 }
            java.lang.Object r4 = java.util.Collections.min(r4, r12)     // Catch:{ all -> 0x0607 }
            java.io.File r4 = (java.io.File) r4     // Catch:{ all -> 0x0607 }
            java.lang.String r4 = r4.getName()     // Catch:{ all -> 0x0607 }
            r12 = r16
            java.lang.String r4 = r4.substring(r12)     // Catch:{ all -> 0x0607 }
        L_0x0644:
            monitor-exit(r2)
            r12 = r4
        L_0x0646:
            java.lang.String r2 = "report"
            java.io.File r2 = r8.f(r10, r2)
            java.lang.String r4 = "appQualitySessionId: "
            java.lang.String r15 = A3.c.e(r2)     // Catch:{ IOException -> 0x0718 }
            r14.getClass()     // Catch:{ IOException -> 0x0718 }
            x3.B r14 = y3.C2946a.i(r15)     // Catch:{ IOException -> 0x0718 }
            x3.A r15 = r14.a()     // Catch:{ IOException -> 0x0718 }
            x3.J r14 = r14.f22642k     // Catch:{ IOException -> 0x0718 }
            if (r14 == 0) goto L_0x068b
            x3.I r14 = r14.a()     // Catch:{ IOException -> 0x0686 }
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ IOException -> 0x0686 }
            r14.f22676e = r1     // Catch:{ IOException -> 0x0686 }
            r14.f22677f = r13     // Catch:{ IOException -> 0x0686 }
            byte r1 = r14.f22683m     // Catch:{ IOException -> 0x0686 }
            r18 = 2
            r1 = r1 | 2
            byte r1 = (byte) r1
            r14.f22683m = r1     // Catch:{ IOException -> 0x070a }
            if (r0 == 0) goto L_0x067f
            x3.k0 r1 = new x3.k0     // Catch:{ IOException -> 0x070a }
            r1.<init>(r0)     // Catch:{ IOException -> 0x070a }
            r14.f22679h = r1     // Catch:{ IOException -> 0x070a }
        L_0x067f:
            x3.J r0 = r14.a()     // Catch:{ IOException -> 0x070a }
            r15.j = r0     // Catch:{ IOException -> 0x070a }
            goto L_0x068d
        L_0x0686:
            r0 = move-exception
            r18 = 2
            goto L_0x070b
        L_0x068b:
            r18 = 2
        L_0x068d:
            x3.B r0 = r15.a()     // Catch:{ IOException -> 0x070a }
            x3.A r1 = r0.a()     // Catch:{ IOException -> 0x070a }
            r1.f22628g = r12     // Catch:{ IOException -> 0x070a }
            x3.J r0 = r0.f22642k     // Catch:{ IOException -> 0x070a }
            if (r0 == 0) goto L_0x06a7
            x3.I r0 = r0.a()     // Catch:{ IOException -> 0x070a }
            r0.f22674c = r12     // Catch:{ IOException -> 0x070a }
            x3.J r0 = r0.a()     // Catch:{ IOException -> 0x070a }
            r1.j = r0     // Catch:{ IOException -> 0x070a }
        L_0x06a7:
            x3.B r0 = r1.a()     // Catch:{ IOException -> 0x070a }
            x3.J r1 = r0.f22642k     // Catch:{ IOException -> 0x070a }
            if (r1 == 0) goto L_0x070e
            x3.A r0 = r0.a()     // Catch:{ IOException -> 0x070a }
            x3.I r1 = r1.a()     // Catch:{ IOException -> 0x070a }
            r1.f22681k = r11     // Catch:{ IOException -> 0x070a }
            x3.J r1 = r1.a()     // Catch:{ IOException -> 0x070a }
            r0.j = r1     // Catch:{ IOException -> 0x070a }
            x3.B r0 = r0.a()     // Catch:{ IOException -> 0x070a }
            x3.J r1 = r0.f22642k     // Catch:{ IOException -> 0x070a }
            if (r1 != 0) goto L_0x06ca
            r11 = 3
            r15 = 0
            goto L_0x072e
        L_0x06ca:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x070a }
            r11.<init>(r4)     // Catch:{ IOException -> 0x070a }
            r11.append(r12)     // Catch:{ IOException -> 0x070a }
            java.lang.String r4 = r11.toString()     // Catch:{ IOException -> 0x070a }
            r11 = 3
            boolean r12 = android.util.Log.isLoggable(r5, r11)     // Catch:{ IOException -> 0x0708 }
            if (r12 == 0) goto L_0x06e2
            r15 = 0
            android.util.Log.d(r5, r4, r15)     // Catch:{ IOException -> 0x0706 }
            goto L_0x06e3
        L_0x06e2:
            r15 = 0
        L_0x06e3:
            if (r13 == 0) goto L_0x06f1
            java.lang.String r1 = r1.f22685b     // Catch:{ IOException -> 0x0706 }
            java.io.File r4 = new java.io.File     // Catch:{ IOException -> 0x0706 }
            java.lang.Object r12 = r8.f294w     // Catch:{ IOException -> 0x0706 }
            java.io.File r12 = (java.io.File) r12     // Catch:{ IOException -> 0x0706 }
            r4.<init>(r12, r1)     // Catch:{ IOException -> 0x0706 }
            goto L_0x06fc
        L_0x06f1:
            java.lang.String r1 = r1.f22685b     // Catch:{ IOException -> 0x0706 }
            java.io.File r4 = new java.io.File     // Catch:{ IOException -> 0x0706 }
            java.lang.Object r12 = r8.f293v     // Catch:{ IOException -> 0x0706 }
            java.io.File r12 = (java.io.File) r12     // Catch:{ IOException -> 0x0706 }
            r4.<init>(r12, r1)     // Catch:{ IOException -> 0x0706 }
        L_0x06fc:
            N0.h r1 = y3.C2946a.f23135a     // Catch:{ IOException -> 0x0706 }
            java.lang.String r0 = r1.g(r0)     // Catch:{ IOException -> 0x0706 }
            A3.c.f(r4, r0)     // Catch:{ IOException -> 0x0706 }
            goto L_0x072e
        L_0x0706:
            r0 = move-exception
            goto L_0x071d
        L_0x0708:
            r0 = move-exception
            goto L_0x070c
        L_0x070a:
            r0 = move-exception
        L_0x070b:
            r11 = 3
        L_0x070c:
            r15 = 0
            goto L_0x071d
        L_0x070e:
            r11 = 3
            r15 = 0
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x0706 }
            java.lang.String r1 = "Reports without sessions cannot have events added to them."
            r0.<init>(r1)     // Catch:{ IOException -> 0x0706 }
            throw r0     // Catch:{ IOException -> 0x0706 }
        L_0x0718:
            r0 = move-exception
            r11 = 3
            r15 = 0
            r18 = 2
        L_0x071d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Could not synthesize final report file for "
            r1.<init>(r4)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.w(r5, r1, r0)
        L_0x072e:
            java.io.File r0 = new java.io.File
            java.lang.Object r1 = r8.f292u
            java.io.File r1 = (java.io.File) r1
            r0.<init>(r1, r10)
            A3.e.k(r0)
            r1 = r32
            r2 = 0
            r4 = 1
            r16 = 4
            goto L_0x0505
        L_0x0742:
            monitor-exit(r2)     // Catch:{ all -> 0x0607 }
            throw r0
        L_0x0744:
            C3.f r0 = r3.f286c
            C3.d r0 = r0.b()
            C3.c r0 = r0.f1672a
            java.util.ArrayList r0 = r3.b()
            int r1 = r0.size()
            r12 = 4
            if (r1 > r12) goto L_0x0758
            goto L_0x0770
        L_0x0758:
            java.util.List r0 = r0.subList(r12, r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x0760:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0770
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            r1.delete()
            goto L_0x0760
        L_0x0770:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2697l.b(boolean, C3.f, boolean):void");
    }

    /* JADX WARNING: type inference failed for: r5v7, types: [x3.A, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r13v6, types: [x3.I, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v17, types: [x3.i0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v0, types: [java.lang.Object, x3.M] */
    public final void c(String str, Boolean bool) {
        int i6;
        String str2;
        String str3;
        String str4;
        int i7;
        OutputStreamWriter outputStreamWriter;
        Throwable th;
        Integer num;
        Map unmodifiableMap;
        String str5 = str;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String j5 = d.j("Opening a new session with ID ", str5);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", j5, (Throwable) null);
        }
        Locale locale = Locale.US;
        x xVar = this.f21761f;
        C2770b bVar = this.f21763h;
        String str6 = xVar.f21832c;
        String str7 = (String) bVar.f22186w;
        String str8 = xVar.c().f21723a;
        if (((String) bVar.f22184u) != null) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        C2895m0 m0Var = new C2895m0(str6, str7, (String) bVar.f22187x, str8, C2477s.a(i6), (i) bVar.f22188y);
        String str9 = Build.VERSION.RELEASE;
        String str10 = Build.VERSION.CODENAME;
        C2899o0 o0Var = new C2899o0(C2691f.g());
        Context context = this.f21756a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        C2690e eVar = C2690e.f21732r;
        String str11 = Build.CPU_ABI;
        boolean isEmpty = TextUtils.isEmpty(str11);
        C2690e eVar2 = C2690e.f21732r;
        if (!isEmpty) {
            C2690e eVar3 = (C2690e) C2690e.f21733s.get(str11.toLowerCase(locale));
            if (eVar3 != null) {
                eVar2 = eVar3;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", (Throwable) null);
        }
        int ordinal = eVar2.ordinal();
        String str12 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a6 = C2691f.a(context);
        boolean f6 = C2691f.f();
        int c2 = C2691f.c();
        String str13 = Build.MANUFACTURER;
        String str14 = Build.PRODUCT;
        this.j.d(str5, currentTimeMillis, new C2893l0(m0Var, o0Var, new C2897n0(ordinal, availableProcessors, a6, blockCount, f6, c2)));
        if (!bool.booleanValue() || str5 == null) {
            str4 = str10;
            str3 = str13;
            str2 = str14;
            i7 = 4;
        } else {
            String str15 = str13;
            e eVar4 = this.f21759d;
            synchronized (((String) eVar4.f289r)) {
                eVar4.f289r = str5;
                C2789e eVar5 = (C2789e) ((AtomicMarkableReference) ((C0044k0) eVar4.f292u).f1197s).getReference();
                synchronized (eVar5) {
                    unmodifiableMap = Collections.unmodifiableMap(new HashMap(eVar5.f22275a));
                }
                str3 = str15;
                Map map = unmodifiableMap;
                str4 = str10;
                str2 = str14;
                i7 = 4;
                ((C2756c) eVar4.f291t).f22115b.a(new q(eVar4, str5, map, ((l) eVar4.f294w).a(), 10));
            }
        }
        C2790f fVar = this.f21764i;
        ((C2788d) fVar.f22280s).a();
        fVar.f22280s = C2790f.f22278t;
        if (str5 != null) {
            fVar.f22280s = new C2797m(((e) fVar.f22279r).f(str5, "userlog"));
        }
        this.f21766l.a(str5);
        e eVar6 = this.f21767m;
        s sVar = (s) eVar6.f289r;
        Charset charset = O0.f22726a;
        ? obj = new Object();
        obj.f22622a = "19.4.4";
        C2770b bVar2 = sVar.f21808c;
        String str16 = (String) bVar2.f22181r;
        if (str16 != null) {
            obj.f22623b = str16;
            x xVar2 = sVar.f21807b;
            String str17 = xVar2.c().f21723a;
            if (str17 != null) {
                obj.f22625d = str17;
                obj.f22626e = xVar2.c().f21724b;
                obj.f22627f = xVar2.c().f21725c;
                String str18 = (String) bVar2.f22186w;
                if (str18 != null) {
                    obj.f22629h = str18;
                    String str19 = (String) bVar2.f22187x;
                    if (str19 != null) {
                        obj.f22630i = str19;
                        obj.f22624c = i7;
                        int i8 = i7;
                        obj.f22633m = (byte) (obj.f22633m | 1);
                        ? obj2 = new Object();
                        obj2.f22677f = false;
                        obj2.f22675d = currentTimeMillis;
                        obj2.f22683m = (byte) (((byte) (obj2.f22683m | 2)) | 1);
                        if (str5 != null) {
                            obj2.f22673b = str5;
                            String str20 = s.f21805g;
                            if (str20 != null) {
                                obj2.f22672a = str20;
                                String str21 = xVar2.f21832c;
                                if (str21 != null) {
                                    String str22 = xVar2.c().f21723a;
                                    i iVar = (i) bVar2.f22188y;
                                    if (((Z1.e) iVar.f6148t) == null) {
                                        iVar.f6148t = new Z1.e(iVar);
                                    }
                                    Z1.e eVar7 = (Z1.e) iVar.f6148t;
                                    String str23 = eVar7.f7115a;
                                    if (eVar7 == null) {
                                        iVar.f6148t = new Z1.e(iVar);
                                    }
                                    obj2.f22678g = new C2863K(str21, str18, str19, str22, str23, ((Z1.e) iVar.f6148t).f7116b);
                                    ? obj3 = new Object();
                                    obj3.f22858a = 3;
                                    obj3.f22862e = (byte) (obj3.f22862e | 1);
                                    if (str9 != null) {
                                        obj3.f22859b = str9;
                                        String str24 = str4;
                                        if (str24 != null) {
                                            obj3.f22860c = str24;
                                            obj3.f22861d = C2691f.g();
                                            obj3.f22862e = (byte) (obj3.f22862e | 2);
                                            obj2.f22680i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i9 = 7;
                                            if (!TextUtils.isEmpty(str11) && (num = (Integer) s.f21804f.get(str11.toLowerCase(locale))) != null) {
                                                i9 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a7 = C2691f.a(sVar.f21806a);
                                            long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
                                            boolean f7 = C2691f.f();
                                            int c6 = C2691f.c();
                                            ? obj4 = new Object();
                                            obj4.f22701a = i9;
                                            byte b6 = (byte) (obj4.j | 1);
                                            obj4.j = b6;
                                            if (str12 != null) {
                                                obj4.f22702b = str12;
                                                obj4.f22703c = availableProcessors2;
                                                obj4.f22704d = a7;
                                                obj4.f22705e = blockCount2;
                                                obj4.f22706f = f7;
                                                obj4.f22707g = c6;
                                                obj4.j = (byte) (((byte) (((byte) (((byte) (((byte) (b6 | 2)) | 4)) | 8)) | 16)) | 32);
                                                String str25 = str3;
                                                if (str25 != null) {
                                                    obj4.f22708h = str25;
                                                    String str26 = str2;
                                                    if (str26 != null) {
                                                        obj4.f22709i = str26;
                                                        obj2.j = obj4.a();
                                                        obj2.f22682l = 3;
                                                        obj2.f22683m = (byte) (obj2.f22683m | 4);
                                                        obj.j = obj2.a();
                                                        C2854B a8 = obj.a();
                                                        e eVar8 = ((c) eVar6.f290s).f285b;
                                                        C2862J j6 = a8.f22642k;
                                                        if (j6 != null) {
                                                            String str27 = j6.f22685b;
                                                            try {
                                                                c.f281g.getClass();
                                                                c.f(eVar8.f(str27, "report"), C2946a.f23135a.g(a8));
                                                                File f8 = eVar8.f(str27, "start-time");
                                                                long j7 = j6.f22687d;
                                                                outputStreamWriter = new OutputStreamWriter(new FileOutputStream(f8), c.f279e);
                                                                outputStreamWriter.write("");
                                                                f8.setLastModified(j7 * 1000);
                                                                outputStreamWriter.close();
                                                                return;
                                                            } catch (IOException e4) {
                                                                String j8 = d.j("Could not persist report for session ", str27);
                                                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                    Log.d("FirebaseCrashlytics", j8, e4);
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (Throwable th2) {
                                                                th.addSuppressed(th2);
                                                            }
                                                        } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                            Log.d("FirebaseCrashlytics", "Could not get session for report", (Throwable) null);
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    } else {
                                                        throw new NullPointerException("Null modelClass");
                                                    }
                                                } else {
                                                    throw new NullPointerException("Null manufacturer");
                                                }
                                            } else {
                                                throw new NullPointerException("Null model");
                                            }
                                        } else {
                                            throw new NullPointerException("Null buildVersion");
                                        }
                                    } else {
                                        throw new NullPointerException("Null version");
                                    }
                                } else {
                                    throw new NullPointerException("Null identifier");
                                }
                            } else {
                                throw new NullPointerException("Null generator");
                            }
                        } else {
                            throw new NullPointerException("Null identifier");
                        }
                    } else {
                        throw new NullPointerException("Null displayVersion");
                    }
                } else {
                    throw new NullPointerException("Null buildVersion");
                }
            } else {
                throw new NullPointerException("Null installationUuid");
            }
        } else {
            throw new NullPointerException("Null gmpAppId");
        }
        throw th;
    }

    public final boolean d(f fVar) {
        boolean z3;
        C2756c.a();
        t tVar = this.f21768n;
        if (tVar == null || !tVar.f21815e.get()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", (Throwable) null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", (Throwable) null);
        }
        try {
            b(true, fVar, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", (Throwable) null);
            }
            return true;
        } catch (Exception e4) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e4);
            return false;
        }
    }

    public final String e() {
        NavigableSet c2 = ((c) this.f21767m.f290s).c();
        if (!c2.isEmpty()) {
            return (String) c2.first();
        }
        return null;
    }

    public final String f() {
        String str;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Context context = this.f21756a;
        int d6 = C2691f.d(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (d6 == 0) {
            str = null;
        } else {
            str = context.getResources().getString(d6);
        }
        if (str != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", (Throwable) null);
            }
            return Base64.encodeToString(str.getBytes(f21755u), 0);
        }
        ClassLoader classLoader = C2697l.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", (Throwable) null);
            inputStream = null;
        } else {
            inputStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (inputStream != null) {
            try {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Read version control info from file", (Throwable) null);
                }
                byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        inputStream.close();
                        return encodeToString;
                    }
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            if (inputStream != null) {
                inputStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", (Throwable) null);
            return null;
        }
        throw th;
    }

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
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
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
    public final synchronized void g(C3.f r12, java.lang.Thread r13, java.lang.Throwable r14, boolean r15) {
        /*
            r11 = this;
            java.lang.String r0 = "Handling uncaught exception \""
            monitor-enter(r11)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0076 }
            r1.<init>(r0)     // Catch:{ all -> 0x0076 }
            r1.append(r14)     // Catch:{ all -> 0x0076 }
            java.lang.String r0 = "\" from thread "
            r1.append(r0)     // Catch:{ all -> 0x0076 }
            java.lang.String r0 = r13.getName()     // Catch:{ all -> 0x0076 }
            r1.append(r0)     // Catch:{ all -> 0x0076 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0076 }
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 3
            boolean r1 = android.util.Log.isLoggable(r1, r2)     // Catch:{ all -> 0x0076 }
            r2 = 0
            if (r1 == 0) goto L_0x002f
            java.lang.String r1 = "FirebaseCrashlytics"
            android.util.Log.d(r1, r0, r2)     // Catch:{ all -> 0x002b }
            goto L_0x002f
        L_0x002b:
            r0 = move-exception
            r12 = r0
            r4 = r11
            goto L_0x0079
        L_0x002f:
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0076 }
            v3.c r0 = r11.f21760e     // Catch:{ all -> 0x0076 }
            v3.b r0 = r0.f22114a     // Catch:{ all -> 0x0076 }
            u3.j r3 = new u3.j     // Catch:{ all -> 0x0076 }
            r4 = r11
            r9 = r12
            r8 = r13
            r7 = r14
            r10 = r15
            r3.<init>(r4, r5, r7, r8, r9, r10)     // Catch:{ all -> 0x005c }
            java.lang.Object r12 = r0.f22112s     // Catch:{ all -> 0x005c }
            monitor-enter(r12)     // Catch:{ all -> 0x005c }
            G2.i r13 = r0.f22113t     // Catch:{ all -> 0x0072 }
            java.util.concurrent.ExecutorService r14 = r0.f22111r     // Catch:{ all -> 0x0072 }
            o3.a r15 = new o3.a     // Catch:{ all -> 0x0072 }
            r1 = 8
            r15.<init>(r1, r3)     // Catch:{ all -> 0x0072 }
            G2.i r13 = r13.g(r14, r15)     // Catch:{ all -> 0x0072 }
            r0.f22113t = r13     // Catch:{ all -> 0x0072 }
            monitor-exit(r12)     // Catch:{ all -> 0x0072 }
            if (r10 != 0) goto L_0x0070
            u3.y.a(r13)     // Catch:{ TimeoutException -> 0x0069, Exception -> 0x005f }
            goto L_0x0070
        L_0x005c:
            r0 = move-exception
        L_0x005d:
            r12 = r0
            goto L_0x0079
        L_0x005f:
            r0 = move-exception
            r12 = r0
            java.lang.String r13 = "Error handling uncaught exception"
            java.lang.String r14 = "FirebaseCrashlytics"
            android.util.Log.e(r14, r13, r12)     // Catch:{ all -> 0x005c }
            goto L_0x0070
        L_0x0069:
            java.lang.String r12 = "Cannot send reports. Timed out while fetching settings."
            java.lang.String r13 = "FirebaseCrashlytics"
            android.util.Log.e(r13, r12, r2)     // Catch:{ all -> 0x005c }
        L_0x0070:
            monitor-exit(r11)
            return
        L_0x0072:
            r0 = move-exception
            r13 = r0
            monitor-exit(r12)     // Catch:{ all -> 0x0072 }
            throw r13     // Catch:{ all -> 0x005c }
        L_0x0076:
            r0 = move-exception
            r4 = r11
            goto L_0x005d
        L_0x0079:
            monitor-exit(r11)     // Catch:{ all -> 0x005c }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2697l.g(C3.f, java.lang.Thread, java.lang.Throwable, boolean):void");
    }

    public final void h() {
        try {
            String f6 = f();
            if (f6 != null) {
                i("com.crashlytics.version-control-info", f6);
                Log.i("FirebaseCrashlytics", "Saved version control info", (Throwable) null);
            }
        } catch (IOException e4) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e4);
        }
    }

    public final void i(String str, String str2) {
        try {
            ((C0044k0) this.f21759d.f293v).i(str, str2);
        } catch (IllegalArgumentException e4) {
            Context context = this.f21756a;
            if (context == null || (context.getApplicationInfo().flags & 2) == 0) {
                Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", (Throwable) null);
                return;
            }
            throw e4;
        }
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 131 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(G2.r r7) {
        /*
            r6 = this;
            A3.e r0 = r6.f21767m
            java.lang.Object r0 = r0.f290s
            A3.c r0 = (A3.c) r0
            A3.e r0 = r0.f285b
            java.lang.Object r1 = r0.f293v
            java.io.File r1 = (java.io.File) r1
            java.io.File[] r1 = r1.listFiles()
            java.util.List r1 = A3.e.l(r1)
            boolean r1 = r1.isEmpty()
            G2.j r2 = r6.f21770p
            java.lang.String r3 = "FirebaseCrashlytics"
            r4 = 0
            if (r1 == 0) goto L_0x0056
            java.lang.Object r1 = r0.f294w
            java.io.File r1 = (java.io.File) r1
            java.io.File[] r1 = r1.listFiles()
            java.util.List r1 = A3.e.l(r1)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0056
            java.lang.Object r0 = r0.f295x
            java.io.File r0 = (java.io.File) r0
            java.io.File[] r0 = r0.listFiles()
            java.util.List r0 = A3.e.l(r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0044
            goto L_0x0056
        L_0x0044:
            r7 = 2
            boolean r7 = android.util.Log.isLoggable(r3, r7)
            if (r7 == 0) goto L_0x0050
            java.lang.String r7 = "No crash reports are available to be sent."
            android.util.Log.v(r3, r7, r4)
        L_0x0050:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r2.d(r7)
            return
        L_0x0056:
            r3.c r0 = r3.C2624c.f21269a
            java.lang.String r1 = "Crash reports are available to be sent."
            r0.f(r1)
            u3.u r1 = r6.f21757b
            boolean r5 = r1.g()
            if (r5 == 0) goto L_0x007d
            r0 = 3
            boolean r0 = android.util.Log.isLoggable(r3, r0)
            if (r0 == 0) goto L_0x0071
            java.lang.String r0 = "Automatic data collection is enabled. Allowing upload."
            android.util.Log.d(r3, r0, r4)
        L_0x0071:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.d(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G2.r r0 = W5.b.p(r0)
            goto L_0x00ad
        L_0x007d:
            java.lang.String r3 = "Automatic data collection is disabled."
            r0.c(r3)
            java.lang.String r3 = "Notifying that unsent reports are available."
            r0.f(r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.d(r3)
            java.lang.Object r2 = r1.f21820e
            monitor-enter(r2)
            java.lang.Object r1 = r1.f21821f     // Catch:{ all -> 0x00bd }
            G2.j r1 = (G2.j) r1     // Catch:{ all -> 0x00bd }
            G2.r r1 = r1.f2110a     // Catch:{ all -> 0x00bd }
            monitor-exit(r2)     // Catch:{ all -> 0x00bd }
            q2.g r2 = new q2.g
            r3 = 7
            r2.<init>(r3)
            G2.i r1 = r1.p(r2)
            java.lang.String r2 = "Waiting for send/deleteUnsentReports to be called."
            r0.c(r2)
            G2.j r0 = r6.f21771q
            G2.r r0 = r0.f2110a
            G2.r r0 = v3.C2754a.a(r1, r0)
        L_0x00ad:
            v3.c r1 = r6.f21760e
            v3.b r1 = r1.f22114a
            u3.i r2 = new u3.i
            r3 = 1
            r2.<init>(r3, r6, r7)
            r0.n(r1, r2)
            return
        L_0x00bb:
            monitor-exit(r2)     // Catch:{ all -> 0x00bd }
            throw r7
        L_0x00bd:
            r7 = move-exception
            goto L_0x00bb
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2697l.j(G2.r):void");
    }
}
