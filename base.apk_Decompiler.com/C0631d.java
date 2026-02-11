package b4;

import B2.B;
import G2.r;
import H2.a;
import L5.m;
import V4.i;
import W5.b;
import a4.C0501b;
import android.net.TrafficStats;
import android.util.Log;
import c4.C0683a;
import com.google.android.gms.internal.ads.C1285jD;
import d4.C2234b;
import d4.c;
import d4.d;
import f3.C2274g;
import i2.y;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import o3.l;
import p3.j;
import v.C2717e;

/* renamed from: b4.d  reason: case insensitive filesystem */
public final class C0631d implements e {

    /* renamed from: m  reason: collision with root package name */
    public static final Object f8447m = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final C2274g f8448a;

    /* renamed from: b  reason: collision with root package name */
    public final c f8449b;

    /* renamed from: c  reason: collision with root package name */
    public final i f8450c;

    /* renamed from: d  reason: collision with root package name */
    public final k f8451d;

    /* renamed from: e  reason: collision with root package name */
    public final l f8452e;

    /* renamed from: f  reason: collision with root package name */
    public final i f8453f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f8454g;

    /* renamed from: h  reason: collision with root package name */
    public final ExecutorService f8455h;

    /* renamed from: i  reason: collision with root package name */
    public final j f8456i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public final HashSet f8457k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f8458l;

    static {
        new AtomicInteger(1);
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [b4.i, java.lang.Object] */
    public C0631d(C2274g gVar, C0501b bVar, ExecutorService executorService, j jVar) {
        gVar.a();
        c cVar = new c(gVar.f19463a, bVar);
        i iVar = new i(gVar);
        if (B.f551C == null) {
            B.f551C = new B(27);
        }
        B b6 = B.f551C;
        if (k.f8466d == null) {
            k.f8466d = new k(b6);
        }
        k kVar = k.f8466d;
        l lVar = new l(new C0629b(0, gVar));
        ? obj = new Object();
        this.f8454g = new Object();
        this.f8457k = new HashSet();
        this.f8458l = new ArrayList();
        this.f8448a = gVar;
        this.f8449b = cVar;
        this.f8450c = iVar;
        this.f8451d = kVar;
        this.f8452e = lVar;
        this.f8453f = obj;
        this.f8455h = executorService;
        this.f8456i = jVar;
    }

    public final void a() {
        i b6;
        C0683a D5;
        synchronized (f8447m) {
            try {
                C2274g gVar = this.f8448a;
                gVar.a();
                b6 = i.b(gVar.f19463a);
                D5 = this.f8450c.D();
                int i6 = D5.f8556b;
                boolean z3 = true;
                if (i6 != 2) {
                    if (i6 != 1) {
                        z3 = false;
                    }
                }
                if (z3) {
                    String f6 = f(D5);
                    i iVar = this.f8450c;
                    m a6 = D5.a();
                    a6.f2832c = f6;
                    a6.f2831b = 3;
                    D5 = a6.h();
                    iVar.A(D5);
                }
                if (b6 != null) {
                    b6.E();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i(D5);
        this.f8456i.execute(new C0630c(this, 2));
    }

    public final C0683a b(C0683a aVar) {
        boolean z3;
        C2234b f6;
        C0683a aVar2 = aVar;
        C2274g gVar = this.f8448a;
        gVar.a();
        String str = gVar.f19465c.f19477a;
        String str2 = aVar2.f8555a;
        C2274g gVar2 = this.f8448a;
        gVar2.a();
        String str3 = gVar2.f19465c.f19483g;
        String str4 = aVar2.f8558d;
        c cVar = this.f8449b;
        d dVar = cVar.f19215c;
        if (dVar.a()) {
            URL a6 = c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
            int i6 = 0;
            while (i6 <= 1) {
                TrafficStats.setThreadStatsTag(32771);
                HttpURLConnection c2 = cVar.c(a6, str);
                try {
                    c2.setRequestMethod("POST");
                    c2.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    c2.setDoOutput(true);
                    c.h(c2);
                    int responseCode = c2.getResponseCode();
                    dVar.b(responseCode);
                    if (responseCode < 200 || responseCode >= 300) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        f6 = c.f(c2);
                    } else {
                        c.b(c2, (String) null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            a a7 = C2234b.a();
                            a7.f2151b = 3;
                            f6 = a7.c();
                        } else if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                a a8 = C2234b.a();
                                a8.f2151b = 2;
                                f6 = a8.c();
                            }
                            c2.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i6++;
                        } else {
                            throw new C1285jD("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    }
                    c2.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    int d6 = C2717e.d(f6.f19210c);
                    if (d6 == 0) {
                        k kVar = this.f8451d;
                        kVar.getClass();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        kVar.f8467a.getClass();
                        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                        m a9 = aVar2.a();
                        a9.f2833d = f6.f19208a;
                        a9.f2835f = Long.valueOf(f6.f19209b);
                        a9.f2836g = Long.valueOf(seconds);
                        return a9.h();
                    } else if (d6 == 1) {
                        m a10 = aVar2.a();
                        a10.f2837h = "BAD CONFIG";
                        a10.f2831b = 5;
                        return a10.h();
                    } else if (d6 == 2) {
                        synchronized (this) {
                            this.j = null;
                        }
                        m a11 = aVar2.a();
                        a11.f2831b = 2;
                        return a11.h();
                    } else {
                        throw new C1285jD("Firebase Installations Service is unavailable. Please try again later.");
                    }
                } catch (IOException | AssertionError unused) {
                } catch (Throwable th) {
                    c2.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
            throw new C1285jD("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new C1285jD("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final r c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return b.p(str);
        }
        G2.j jVar = new G2.j();
        h hVar = new h(jVar);
        synchronized (this.f8454g) {
            this.f8458l.add(hVar);
        }
        r rVar = jVar.f2110a;
        this.f8455h.execute(new C0630c(this, 0));
        return rVar;
    }

    public final r d() {
        e();
        G2.j jVar = new G2.j();
        g gVar = new g(this.f8451d, jVar);
        synchronized (this.f8454g) {
            this.f8458l.add(gVar);
        }
        this.f8455h.execute(new C0630c(this, 1));
        return jVar.f2110a;
    }

    public final void e() {
        C2274g gVar = this.f8448a;
        gVar.a();
        y.f(gVar.f19465c.f19478b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        y.f(gVar.f19465c.f19483g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        y.f(gVar.f19465c.f19477a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        String str = gVar.f19465c.f19478b;
        Pattern pattern = k.f8465c;
        y.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        gVar.a();
        y.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", k.f8465c.matcher(gVar.f19465c.f19477a).matches());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
        if ("[DEFAULT]".equals(r0.f19464b) != false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String f(c4.C0683a r6) {
        /*
            r5 = this;
            f3.g r0 = r5.f8448a
            r0.a()
            java.lang.String r0 = r0.f19464b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x001e
            f3.g r0 = r5.f8448a
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f19464b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x005c
        L_0x001e:
            r0 = 1
            int r6 = r6.f8556b
            if (r6 != r0) goto L_0x005c
            o3.l r6 = r5.f8452e
            java.lang.Object r6 = r6.get()
            c4.b r6 = (c4.b) r6
            android.content.SharedPreferences r0 = r6.f8563a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f8563a     // Catch:{ all -> 0x003f }
            monitor-enter(r1)     // Catch:{ all -> 0x003f }
            android.content.SharedPreferences r2 = r6.f8563a     // Catch:{ all -> 0x0057 }
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch:{ all -> 0x0057 }
            monitor-exit(r1)     // Catch:{ all -> 0x0057 }
            if (r2 == 0) goto L_0x0041
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            goto L_0x0046
        L_0x003f:
            r6 = move-exception
            goto L_0x005a
        L_0x0041:
            java.lang.String r2 = r6.a()     // Catch:{ all -> 0x003f }
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
        L_0x0046:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L_0x0056
            b4.i r6 = r5.f8453f
            r6.getClass()
            java.lang.String r6 = b4.i.a()
            return r6
        L_0x0056:
            return r2
        L_0x0057:
            r6 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0057 }
            throw r6     // Catch:{ all -> 0x003f }
        L_0x005a:
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            throw r6
        L_0x005c:
            b4.i r6 = r5.f8453f
            r6.getClass()
            java.lang.String r6 = b4.i.a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0631d.f(c4.a):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:18|19|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0050, code lost:
        if (r9.startsWith("{") == false) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r5 = new org.json.JSONObject(r9).getString("token");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005e, code lost:
        r5 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x018d, code lost:
        r15.disconnect();
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0193, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x005f */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c8 A[Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }, ExcHandler: all (r0v3 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }]), Splitter:B:34:0x00ba] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final c4.C0683a g(c4.C0683a r23) {
        /*
            r22 = this;
            r1 = r22
            r0 = r23
            java.lang.String r2 = r0.f8555a
            r3 = 4
            r5 = 0
            if (r2 == 0) goto L_0x006a
            int r2 = r2.length()
            r6 = 11
            if (r2 != r6) goto L_0x006a
            o3.l r2 = r1.f8452e
            java.lang.Object r2 = r2.get()
            c4.b r2 = (c4.b) r2
            android.content.SharedPreferences r6 = r2.f8563a
            monitor-enter(r6)
            java.lang.String[] r7 = c4.b.f8562c     // Catch:{ all -> 0x0061 }
            r8 = 0
        L_0x0020:
            if (r8 >= r3) goto L_0x0066
            r9 = r7[r8]     // Catch:{ all -> 0x0061 }
            java.lang.String r10 = r2.f8564b     // Catch:{ all -> 0x0061 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            java.lang.String r12 = "|T|"
            r11.<init>(r12)     // Catch:{ all -> 0x0061 }
            r11.append(r10)     // Catch:{ all -> 0x0061 }
            java.lang.String r10 = "|"
            r11.append(r10)     // Catch:{ all -> 0x0061 }
            r11.append(r9)     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = r11.toString()     // Catch:{ all -> 0x0061 }
            android.content.SharedPreferences r10 = r2.f8563a     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = r10.getString(r9, r5)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x0063
            boolean r10 = r9.isEmpty()     // Catch:{ all -> 0x0061 }
            if (r10 != 0) goto L_0x0063
            java.lang.String r2 = "{"
            boolean r2 = r9.startsWith(r2)     // Catch:{ all -> 0x0061 }
            if (r2 == 0) goto L_0x005e
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005f }
            r2.<init>(r9)     // Catch:{ JSONException -> 0x005f }
            java.lang.String r7 = "token"
            java.lang.String r5 = r2.getString(r7)     // Catch:{ JSONException -> 0x005f }
            goto L_0x005f
        L_0x005e:
            r5 = r9
        L_0x005f:
            monitor-exit(r6)     // Catch:{ all -> 0x0061 }
            goto L_0x006a
        L_0x0061:
            r0 = move-exception
            goto L_0x0068
        L_0x0063:
            int r8 = r8 + 1
            goto L_0x0020
        L_0x0066:
            monitor-exit(r6)     // Catch:{ all -> 0x0061 }
            goto L_0x006a
        L_0x0068:
            monitor-exit(r6)     // Catch:{ all -> 0x0061 }
            throw r0
        L_0x006a:
            d4.c r2 = r1.f8449b
            f3.g r6 = r1.f8448a
            r6.a()
            f3.j r6 = r6.f19465c
            java.lang.String r6 = r6.f19477a
            java.lang.String r7 = r0.f8555a
            f3.g r8 = r1.f8448a
            r8.a()
            f3.j r8 = r8.f19465c
            java.lang.String r8 = r8.f19483g
            f3.g r9 = r1.f8448a
            r9.a()
            f3.j r9 = r9.f19465c
            java.lang.String r9 = r9.f19478b
            d4.d r10 = r2.f19215c
            boolean r11 = r10.a()
            java.lang.String r12 = "Firebase Installations Service is unavailable. Please try again later."
            if (r11 == 0) goto L_0x01a4
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r13 = "projects/"
            r11.<init>(r13)
            r11.append(r8)
            java.lang.String r13 = "/installations"
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            java.net.URL r11 = d4.c.a(r11)
            r13 = 0
        L_0x00ab:
            r14 = 1
            if (r13 > r14) goto L_0x019e
            r15 = 32769(0x8001, float:4.5919E-41)
            android.net.TrafficStats.setThreadStatsTag(r15)
            java.net.HttpURLConnection r15 = r2.c(r11, r6)
            java.lang.String r4 = "POST"
            r15.setRequestMethod(r4)     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            r15.setDoOutput(r14)     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            if (r5 == 0) goto L_0x00cb
            java.lang.String r4 = "x-goog-fis-android-iid-migration-auth"
            r15.addRequestProperty(r4, r5)     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            goto L_0x00cb
        L_0x00c8:
            r0 = move-exception
            goto L_0x018d
        L_0x00cb:
            d4.c.g(r15, r7, r9)     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            int r4 = r15.getResponseCode()     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            r10.b(r4)     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            r3 = 200(0xc8, float:2.8E-43)
            if (r4 < r3) goto L_0x00df
            r3 = 300(0x12c, float:4.2E-43)
            if (r4 >= r3) goto L_0x00df
            r3 = r14
            goto L_0x00e0
        L_0x00df:
            r3 = 0
        L_0x00e0:
            if (r3 == 0) goto L_0x00f0
            d4.a r2 = d4.c.e(r15)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto L_0x0126
        L_0x00ed:
            r3 = 4
            goto L_0x0194
        L_0x00f0:
            d4.c.b(r15, r9, r6, r8)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r3 = 429(0x1ad, float:6.01E-43)
            if (r4 == r3) goto L_0x0184
            r3 = 500(0x1f4, float:7.0E-43)
            if (r4 < r3) goto L_0x0108
            r3 = 600(0x258, float:8.41E-43)
            if (r4 >= r3) goto L_0x0108
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            r3 = 4
            goto L_0x019a
        L_0x0108:
            java.lang.String r3 = "Firebase-Installations"
            java.lang.String r4 = "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase."
            android.util.Log.e(r3, r4)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            d4.a r16 = new d4.a     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r20 = 0
            r19 = 0
            r21 = 2
            r18 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21)     // Catch:{ IOException | AssertionError -> 0x00ed, all -> 0x00c8 }
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            r2 = r16
        L_0x0126:
            int r3 = r2.f19207e
            int r3 = v.C2717e.d(r3)
            if (r3 == 0) goto L_0x0148
            if (r3 != r14) goto L_0x0140
            L5.m r0 = r0.a()
            java.lang.String r2 = "BAD CONFIG"
            r0.f2837h = r2
            r2 = 5
            r0.f2831b = r2
            c4.a r0 = r0.h()
            return r0
        L_0x0140:
            b4.f r0 = new b4.f
            java.lang.String r2 = "Firebase Installations Service is unavailable. Please try again later."
            r0.<init>(r2)
            throw r0
        L_0x0148:
            java.lang.String r3 = r2.f19204b
            java.lang.String r4 = r2.f19205c
            b4.k r5 = r1.f8451d
            r5.getClass()
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            B2.B r5 = r5.f8467a
            r5.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            long r5 = r6.toSeconds(r7)
            d4.b r2 = r2.f19206d
            java.lang.String r7 = r2.f19208a
            long r8 = r2.f19209b
            L5.m r0 = r0.a()
            r0.f2832c = r3
            r3 = 4
            r0.f2831b = r3
            r0.f2833d = r7
            r0.f2834e = r4
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r0.f2835f = r2
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r0.f2836g = r2
            c4.a r0 = r0.h()
            return r0
        L_0x0184:
            r3 = 4
            b4.f r4 = new b4.f     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            java.lang.String r14 = "Firebase servers have received too many requests from this client in a short period of time. Please try again later."
            r4.<init>(r14)     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
            throw r4     // Catch:{ IOException | AssertionError -> 0x0194, all -> 0x00c8 }
        L_0x018d:
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            throw r0
        L_0x0194:
            r15.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
        L_0x019a:
            int r13 = r13 + 1
            goto L_0x00ab
        L_0x019e:
            b4.f r0 = new b4.f
            r0.<init>(r12)
            throw r0
        L_0x01a4:
            b4.f r0 = new b4.f
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0631d.g(c4.a):c4.a");
    }

    public final void h(Exception exc) {
        synchronized (this.f8454g) {
            try {
                Iterator it = this.f8458l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } finally {
            }
        }
    }

    public final void i(C0683a aVar) {
        synchronized (this.f8454g) {
            try {
                Iterator it = this.f8458l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).b(aVar)) {
                        it.remove();
                    }
                }
            } finally {
            }
        }
    }
}
