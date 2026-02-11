package o3;

import B1.f;
import G2.a;
import G2.i;
import K3.d;
import N0.h;
import Y0.V;
import a4.C0500a;
import a4.C0501b;
import android.support.v4.media.session.b;
import android.util.Log;
import com.google.android.gms.internal.ads.S1;
import com.google.android.gms.internal.measurement.D0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import m4.C2401a;
import o4.C2520N;
import o4.C2521O;
import o4.C2549l;
import r1.e;
import r3.C2622a;
import r3.C2623b;
import r3.C2624c;
import s1.C2642b;
import t1.m;
import t1.u;
import u3.C2686a;
import u3.C2695j;
import v5.C2760a;

/* renamed from: o3.a  reason: case insensitive filesystem */
public final /* synthetic */ class C2504a implements d, e, C0500a, a {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20865r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f20866s;

    public /* synthetic */ C2504a(int i6, Object obj) {
        this.f20865r = i6;
        this.f20866s = obj;
    }

    public S1 a(V v6) {
        OutputStream outputStream;
        Throwable th;
        GZIPOutputStream gZIPOutputStream;
        Throwable th2;
        Throwable th3;
        InputStream inputStream;
        Throwable th4;
        V v7 = v6;
        C2642b bVar = (C2642b) this.f20866s;
        String v8 = b.v("CctTransportBackend");
        boolean isLoggable = Log.isLoggable(v8, 4);
        URL url = (URL) v7.f6797s;
        if (isLoggable) {
            Log.i(v8, String.format("Making request to: %s", new Object[]{url}));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(bVar.f21354g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) v7.f6799u;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            outputStream = httpURLConnection.getOutputStream();
            gZIPOutputStream = new GZIPOutputStream(outputStream);
            h hVar = bVar.f21348a;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
            d dVar = (d) hVar.f3354r;
            HashMap hashMap = dVar.f2608a;
            HashMap hashMap2 = dVar.f2609b;
            K3.e eVar = new K3.e(bufferedWriter, hashMap, hashMap2, dVar.f2610c, dVar.f2611d);
            eVar.h((m) v7.f6798t);
            eVar.j();
            eVar.f2613b.flush();
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Integer valueOf = Integer.valueOf(responseCode);
            String v9 = b.v("CctTransportBackend");
            if (Log.isLoggable(v9, 4)) {
                Log.i(v9, String.format("Status Code: %d", new Object[]{valueOf}));
            }
            b.n("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
            b.n("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
            if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                return new S1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0);
            }
            if (responseCode != 200) {
                return new S1(responseCode, (URL) null, 0);
            }
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                    inputStream = new GZIPInputStream(inputStream2);
                } else {
                    inputStream = inputStream2;
                }
                S1 s12 = new S1(responseCode, (URL) null, u.a(new BufferedReader(new InputStreamReader(inputStream))).f21516a);
                if (inputStream != null) {
                    inputStream.close();
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                return s12;
            } catch (Throwable th5) {
                th3.addSuppressed(th5);
            }
            throw th;
            throw th3;
            throw th2;
            throw th4;
        } catch (ConnectException | UnknownHostException e4) {
            b.o("CctTransportBackend", "Couldn't open connection, returning with 500", e4);
            return new S1(500, (URL) null, 0);
        } catch (I3.b | IOException e6) {
            b.o("CctTransportBackend", "Couldn't encode request, returning with 400", e6);
            return new S1(400, (URL) null, 0);
        } catch (Throwable th6) {
            th.addSuppressed(th6);
        }
    }

    public Object apply(Object obj) {
        ((C2549l) this.f20866s).getClass();
        String g6 = C2521O.f20954b.g((C2520N) obj);
        n5.h.d("SessionEvents.SESSION_EVENT_ENCODER.encode(value)", g6);
        Log.d("EventGDTLogger", "Session Event Type: SESSION_START");
        byte[] bytes = g6.getBytes(C2760a.f22122a);
        n5.h.d("getBytes(...)", bytes);
        return bytes;
    }

    public void b(C0501b bVar) {
        switch (this.f20865r) {
            case 3:
                C2622a aVar = (C2622a) this.f20866s;
                aVar.getClass();
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", (Throwable) null);
                }
                aVar.f21267b.set((C2622a) bVar.get());
                return;
            default:
                D0 d02 = ((j4.m) ((C2401a) bVar.get())).a().f20244k;
                C2623b bVar2 = (C2623b) this.f20866s;
                ((Set) d02.f18115u).add(bVar2);
                i b6 = ((k4.b) d02.f18112r).b();
                b6.e((Executor) d02.f18114t, new f(d02, b6, bVar2, 15));
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Registering RemoteConfig Rollouts subscriber", (Throwable) null);
                    return;
                }
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [u3.u, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v10, types: [p1.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v20, types: [C3.f, java.lang.Object] */
    /* JADX WARNING: CFG modification limit reached, blocks count: 283 */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x04d3  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x04e5  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x060b A[Catch:{ Exception -> 0x063b }] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0643  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x06d2  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0398 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x02ab A[Catch:{ NameNotFoundException -> 0x06be }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x02b6 A[Catch:{ NameNotFoundException -> 0x06be }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x02c1 A[Catch:{ NameNotFoundException -> 0x06be }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0355  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x035d  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0366  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x037c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g(o3.r r50) {
        /*
            r49 = this;
            r1 = r49
            r0 = r50
            r5 = 0
            int r9 = r1.f20865r
            switch(r9) {
                case 0: goto L_0x06f3;
                default: goto L_0x000a;
            }
        L_0x000a:
            int r9 = com.google.firebase.crashlytics.CrashlyticsRegistrar.f18778d
            java.lang.Object r9 = r1.f20866s
            com.google.firebase.crashlytics.CrashlyticsRegistrar r9 = (com.google.firebase.crashlytics.CrashlyticsRegistrar) r9
            r9.getClass()
            long r10 = java.lang.System.currentTimeMillis()
            java.lang.Class<f3.g> r12 = f3.C2274g.class
            java.lang.Object r12 = r0.get(r12)
            r14 = r12
            f3.g r14 = (f3.C2274g) r14
            java.lang.Class<b4.e> r12 = b4.e.class
            java.lang.Object r12 = r0.get(r12)
            b4.e r12 = (b4.e) r12
            java.lang.Class<r3.a> r13 = r3.C2622a.class
            o3.n r13 = r0.e(r13)
            java.lang.Class<j3.b> r15 = j3.b.class
            o3.n r15 = r0.e(r15)
            java.lang.Class<m4.a> r2 = m4.C2401a.class
            o3.n r2 = r0.e(r2)
            o3.p r3 = r9.f18779a
            java.lang.Object r3 = r0.f(r3)
            java.util.concurrent.ExecutorService r3 = (java.util.concurrent.ExecutorService) r3
            o3.p r4 = r9.f18780b
            java.lang.Object r4 = r0.f(r4)
            java.util.concurrent.ExecutorService r4 = (java.util.concurrent.ExecutorService) r4
            o3.p r9 = r9.f18781c
            java.lang.Object r0 = r0.f(r9)
            java.util.concurrent.ExecutorService r0 = (java.util.concurrent.ExecutorService) r0
            r14.a()
            android.content.Context r9 = r14.f19463a
            java.lang.String r6 = r9.getPackageName()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Initializing Firebase Crashlytics 19.4.4 for "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "FirebaseCrashlytics"
            android.util.Log.i(r8, r7, r5)
            v3.c r7 = new v3.c
            r7.<init>(r3, r4)
            A3.e r3 = new A3.e
            r3.<init>(r9)
            u3.u r4 = new u3.u
            r4.<init>()
            java.lang.Object r5 = new java.lang.Object
            r5.<init>()
            r4.f21820e = r5
            r23 = r7
            G2.j r7 = new G2.j
            r7.<init>()
            r4.f21821f = r7
            r7 = 0
            r4.f21816a = r7
            r4.f21817b = r7
            G2.j r7 = new G2.j
            r7.<init>()
            r4.f21822g = r7
            r14.a()
            android.content.Context r7 = r14.f19463a
            r4.f21819d = r14
            r27 = r10
            java.lang.String r10 = "com.google.firebase.crashlytics"
            r11 = 0
            android.content.SharedPreferences r10 = r7.getSharedPreferences(r10, r11)
            r4.f21818c = r10
            java.lang.String r11 = "firebase_crashlytics_collection_enabled"
            boolean r16 = r10.contains(r11)
            if (r16 == 0) goto L_0x00c2
            r16 = r14
            r14 = 0
            r4.f21817b = r14
            r14 = 1
            boolean r10 = r10.getBoolean(r11, r14)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            goto L_0x00c5
        L_0x00c2:
            r16 = r14
            r10 = 0
        L_0x00c5:
            if (r10 != 0) goto L_0x00cb
            java.lang.Boolean r10 = r4.f(r7)
        L_0x00cb:
            r4.f21823h = r10
            monitor-enter(r5)
            boolean r7 = r4.g()     // Catch:{ all -> 0x00e0 }
            if (r7 == 0) goto L_0x00e3
            java.lang.Object r7 = r4.f21821f     // Catch:{ all -> 0x00e0 }
            G2.j r7 = (G2.j) r7     // Catch:{ all -> 0x00e0 }
            r10 = 0
            r7.d(r10)     // Catch:{ all -> 0x00e0 }
            r14 = 1
            r4.f21816a = r14     // Catch:{ all -> 0x00e0 }
            goto L_0x00e3
        L_0x00e0:
            r0 = move-exception
            goto L_0x06f1
        L_0x00e3:
            monitor-exit(r5)     // Catch:{ all -> 0x00e0 }
            u3.x r5 = new u3.x
            r5.<init>(r9, r6, r12, r4)
            r3.a r6 = new r3.a
            r6.<init>(r13)
            X.f r7 = new X.f
            r7.<init>((o3.n) r15)
            u3.h r10 = new u3.h
            r10.<init>(r4, r3)
            p4.c r11 = p4.C2588c.f21171a
            p4.d r11 = p4.C2589d.f21173r
            p4.c r12 = p4.C2588c.f21171a
            p4.a r12 = p4.C2588c.a(r11)
            u3.h r13 = r12.f21161b
            java.lang.String r14 = "Subscriber "
            java.lang.String r15 = "SessionsDependencies"
            if (r13 == 0) goto L_0x011f
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r14)
            r12.append(r11)
            java.lang.String r11 = " already registered."
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            android.util.Log.d(r15, r11)
            goto L_0x013b
        L_0x011f:
            r12.f21161b = r10
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r14)
            r13.append(r11)
            java.lang.String r11 = " registered."
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            android.util.Log.d(r15, r11)
            F5.e r11 = r12.f21160a
            r12 = 0
            r11.a(r12)
        L_0x013b:
            Q3.A r11 = new Q3.A
            r12 = 18
            r11.<init>((int) r12, (java.lang.Object) r2)
            u3.r r13 = new u3.r
            q3.a r2 = new q3.a
            r2.<init>(r7)
            q3.a r12 = new q3.a
            r12.<init>(r7)
            r18 = r2
            r20 = r3
            r17 = r4
            r15 = r5
            r21 = r10
            r22 = r11
            r19 = r12
            r14 = r16
            r16 = r6
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r5 = r13
            r4 = r17
            r3 = r20
            r2 = r23
            v3.c r6 = r5.f21803p
            r14.a()
            f3.j r7 = r14.f19465c
            java.lang.String r11 = r7.f19478b
            java.lang.String r7 = "com.google.firebase.crashlytics.mapping_file_id"
            java.lang.String r10 = "string"
            int r7 = u3.C2691f.d(r9, r7, r10)
            if (r7 != 0) goto L_0x0182
            java.lang.String r7 = "com.crashlytics.android.build_id"
            int r7 = u3.C2691f.d(r9, r7, r10)
        L_0x0182:
            if (r7 == 0) goto L_0x018d
            android.content.res.Resources r10 = r9.getResources()
            java.lang.String r7 = r10.getString(r7)
            goto L_0x018e
        L_0x018d:
            r7 = 0
        L_0x018e:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.String r12 = "com.google.firebase.crashlytics.build_ids_lib"
            java.lang.String r13 = "array"
            int r12 = u3.C2691f.d(r9, r12, r13)
            java.lang.String r14 = "com.google.firebase.crashlytics.build_ids_arch"
            int r14 = u3.C2691f.d(r9, r14, r13)
            r30 = r11
            java.lang.String r11 = "com.google.firebase.crashlytics.build_ids_build_id"
            int r11 = u3.C2691f.d(r9, r11, r13)
            if (r12 == 0) goto L_0x01af
            if (r14 == 0) goto L_0x01af
            if (r11 != 0) goto L_0x01b5
        L_0x01af:
            r20 = r6
            r16 = r15
            goto L_0x0223
        L_0x01b5:
            android.content.res.Resources r13 = r9.getResources()
            java.lang.String[] r12 = r13.getStringArray(r12)
            android.content.res.Resources r13 = r9.getResources()
            java.lang.String[] r13 = r13.getStringArray(r14)
            android.content.res.Resources r14 = r9.getResources()
            java.lang.String[] r11 = r14.getStringArray(r11)
            int r14 = r12.length
            r16 = r15
            int r15 = r11.length
            if (r14 != r15) goto L_0x01d7
            int r14 = r13.length
            int r15 = r11.length
            if (r14 == r15) goto L_0x01da
        L_0x01d7:
            r20 = r6
            goto L_0x01fe
        L_0x01da:
            r14 = 0
        L_0x01db:
            int r15 = r11.length
            if (r14 >= r15) goto L_0x01f9
            u3.c r15 = new u3.c
            r17 = r14
            r14 = r12[r17]
            r1 = r13[r17]
            r20 = r6
            r6 = r11[r17]
            r15.<init>(r14, r1, r6)
            r10.add(r15)
            r24 = 1
            int r14 = r17 + 1
            r1 = r49
            r6 = r20
            goto L_0x01db
        L_0x01f9:
            r20 = r6
        L_0x01fb:
            r6 = 3
        L_0x01fc:
            r12 = 0
            goto L_0x0244
        L_0x01fe:
            int r1 = r12.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r6 = r13.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r11 = r11.length
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r6, r11}
            java.lang.String r6 = "Lengths did not match: %d %d %d"
            java.lang.String r1 = java.lang.String.format(r6, r1)
            r6 = 3
            boolean r11 = android.util.Log.isLoggable(r8, r6)
            if (r11 == 0) goto L_0x01fb
            r12 = 0
            android.util.Log.d(r8, r1, r12)
            goto L_0x01fb
        L_0x0223:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r6, r11}
            java.lang.String r6 = "Could not find resources: %d %d %d"
            java.lang.String r1 = java.lang.String.format(r6, r1)
            r6 = 3
            boolean r11 = android.util.Log.isLoggable(r8, r6)
            if (r11 == 0) goto L_0x01fc
            r12 = 0
            android.util.Log.d(r8, r1, r12)
        L_0x0244:
            java.lang.String r1 = "Mapping file ID is: "
            java.lang.String r1 = A.d.j(r1, r7)
            boolean r11 = android.util.Log.isLoggable(r8, r6)
            if (r11 == 0) goto L_0x0253
            android.util.Log.d(r8, r1, r12)
        L_0x0253:
            java.util.Iterator r1 = r10.iterator()
        L_0x0257:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x028c
            java.lang.Object r6 = r1.next()
            u3.c r6 = (u3.C2688c) r6
            java.lang.String r11 = r6.f21726a
            java.lang.String r12 = "Build id for "
            java.lang.String r13 = " on "
            java.lang.StringBuilder r11 = androidx.fragment.app.C0564w.n(r12, r11, r13)
            java.lang.String r12 = r6.f21727b
            r11.append(r12)
            java.lang.String r12 = ": "
            r11.append(r12)
            java.lang.String r6 = r6.f21728c
            r11.append(r6)
            java.lang.String r6 = r11.toString()
            r11 = 3
            boolean r12 = android.util.Log.isLoggable(r8, r11)
            if (r12 == 0) goto L_0x0257
            r12 = 0
            android.util.Log.d(r8, r6, r12)
            goto L_0x0257
        L_0x028c:
            r11 = 3
            V4.i r1 = new V4.i
            r6 = 27
            r1.<init>((android.content.Context) r9, (int) r6)
            java.lang.String r6 = r9.getPackageName()     // Catch:{ NameNotFoundException -> 0x06be }
            java.lang.String r33 = r16.d()     // Catch:{ NameNotFoundException -> 0x06be }
            android.content.pm.PackageManager r12 = r9.getPackageManager()     // Catch:{ NameNotFoundException -> 0x06be }
            r14 = 0
            android.content.pm.PackageInfo r12 = r12.getPackageInfo(r6, r14)     // Catch:{ NameNotFoundException -> 0x06be }
            int r13 = android.os.Build.VERSION.SDK_INT     // Catch:{ NameNotFoundException -> 0x06be }
            r14 = 28
            if (r13 < r14) goto L_0x02b6
            long r13 = r12.getLongVersionCode()     // Catch:{ NameNotFoundException -> 0x06be }
            java.lang.String r13 = java.lang.Long.toString(r13)     // Catch:{ NameNotFoundException -> 0x06be }
        L_0x02b3:
            r18 = r13
            goto L_0x02bd
        L_0x02b6:
            int r13 = r12.versionCode     // Catch:{ NameNotFoundException -> 0x06be }
            java.lang.String r13 = java.lang.Integer.toString(r13)     // Catch:{ NameNotFoundException -> 0x06be }
            goto L_0x02b3
        L_0x02bd:
            java.lang.String r12 = r12.versionName     // Catch:{ NameNotFoundException -> 0x06be }
            if (r12 != 0) goto L_0x02c3
            java.lang.String r12 = "0.0"
        L_0x02c3:
            r17 = r12
            w2.b r29 = new w2.b     // Catch:{ NameNotFoundException -> 0x06be }
            r37 = r1
            r34 = r6
            r31 = r7
            r32 = r10
            r36 = r17
            r35 = r18
            r29.<init>(r30, r31, r32, r33, r34, r35, r36, r37)     // Catch:{ NameNotFoundException -> 0x06be }
            r7 = r29
            r1 = r30
            r6 = r33
            r13 = r35
            r12 = r36
            java.lang.String r10 = "Installer package name is: "
            java.lang.String r6 = A.d.j(r10, r6)
            r10 = 2
            boolean r14 = android.util.Log.isLoggable(r8, r10)
            if (r14 == 0) goto L_0x02f1
            r10 = 0
            android.util.Log.v(r8, r6, r10)
        L_0x02f1:
            p1.c r6 = new p1.c
            r6.<init>()
            java.lang.String r10 = r16.d()
            p1.a r14 = new p1.a
            r15 = 8
            r14.<init>(r15)
            i4.c r15 = new i4.c
            r11 = 6
            r15.<init>((int) r11, (java.lang.Object) r14)
            i4.c r11 = new i4.c
            r11.<init>((A3.e) r3)
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r3 = "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/"
            r17 = r10
            java.lang.String r10 = "/settings"
            java.lang.String r3 = A.d.k(r3, r1, r10)
            C3.a r10 = new C3.a
            r10.<init>((java.lang.String) r3, (p1.C2572c) r6)
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r6 = u3.x.f21829h
            r18 = r10
            java.lang.String r10 = ""
            java.lang.String r3 = r3.replaceAll(r6, r10)
            java.lang.String r10 = android.os.Build.MODEL
            r19 = r11
            java.lang.String r11 = ""
            java.lang.String r10 = r10.replaceAll(r6, r11)
            java.lang.String r11 = "/"
            java.lang.String r3 = n.C2477s.e(r3, r11, r10)
            java.lang.String r10 = android.os.Build.VERSION.INCREMENTAL
            java.lang.String r11 = ""
            java.lang.String r10 = r10.replaceAll(r6, r11)
            java.lang.String r11 = android.os.Build.VERSION.RELEASE
            r21 = r3
            java.lang.String r3 = ""
            java.lang.String r3 = r11.replaceAll(r6, r3)
            java.lang.String r6 = "com.google.firebase.crashlytics.mapping_file_id"
            java.lang.String r11 = "string"
            int r6 = u3.C2691f.d(r9, r6, r11)
            if (r6 != 0) goto L_0x035b
            java.lang.String r6 = "com.crashlytics.android.build_id"
            int r6 = u3.C2691f.d(r9, r6, r11)
        L_0x035b:
            if (r6 == 0) goto L_0x0366
            android.content.res.Resources r11 = r9.getResources()
            java.lang.String r6 = r11.getString(r6)
            goto L_0x0367
        L_0x0366:
            r6 = 0
        L_0x0367:
            java.lang.String[] r6 = new java.lang.String[]{r6, r1, r12, r13}
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r30 = r1
            r22 = r3
            r1 = 0
        L_0x0375:
            java.lang.String r3 = ""
            r23 = r6
            r6 = 4
            if (r1 >= r6) goto L_0x0398
            r6 = r23[r1]
            r29 = r1
            if (r6 == 0) goto L_0x0391
            java.lang.String r1 = "-"
            java.lang.String r1 = r6.replace(r1, r3)
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r1 = r1.toLowerCase(r3)
            r11.add(r1)
        L_0x0391:
            r24 = 1
            int r1 = r29 + 1
            r6 = r23
            goto L_0x0375
        L_0x0398:
            java.util.Collections.sort(r11)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.Iterator r6 = r11.iterator()
        L_0x03a4:
            boolean r11 = r6.hasNext()
            if (r11 == 0) goto L_0x03b4
            java.lang.Object r11 = r6.next()
            java.lang.String r11 = (java.lang.String) r11
            r1.append(r11)
            goto L_0x03a4
        L_0x03b4:
            java.lang.String r1 = r1.toString()
            int r6 = r1.length()
            if (r6 <= 0) goto L_0x03ca
            java.lang.String r1 = u3.C2691f.h(r1)
            r48 = r16
            r16 = r1
            r1 = r15
            r15 = r48
            goto L_0x03cf
        L_0x03ca:
            r1 = r15
            r15 = r16
            r16 = 0
        L_0x03cf:
            if (r17 == 0) goto L_0x03d6
            r6 = 4
        L_0x03d2:
            r35 = r13
            r13 = r10
            goto L_0x03d8
        L_0x03d6:
            r6 = 1
            goto L_0x03d2
        L_0x03d8:
            C3.h r10 = new C3.h
            int r6 = n.C2477s.a(r6)
            r29 = r7
            r17 = r12
            r7 = r19
            r12 = r21
            r11 = r30
            r19 = r6
            r21 = r8
            r8 = r18
            r18 = r35
            r6 = r1
            r1 = r14
            r14 = r22
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            C3.f r11 = new C3.f
            r11.<init>()
            java.util.concurrent.atomic.AtomicReference r12 = new java.util.concurrent.atomic.AtomicReference
            r12.<init>()
            r11.f1687h = r12
            java.util.concurrent.atomic.AtomicReference r13 = new java.util.concurrent.atomic.AtomicReference
            G2.j r14 = new G2.j
            r14.<init>()
            r13.<init>(r14)
            r11.f1688i = r13
            r11.f1680a = r9
            r11.f1681b = r10
            r11.f1683d = r1
            r11.f1682c = r6
            r11.f1684e = r7
            r11.f1685f = r8
            r11.f1686g = r4
            C3.d r1 = B2.B.g(r1)
            r12.set(r1)
            java.lang.Object r1 = r11.f1680a
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r4 = "com.google.firebase.crashlytics"
            r14 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r4, r14)
            java.lang.String r4 = "existing_instance_identifier"
            java.lang.String r1 = r1.getString(r4, r3)
            java.lang.Object r3 = r11.f1681b
            C3.h r3 = (C3.h) r3
            java.lang.String r3 = r3.f1694f
            boolean r1 = r1.equals(r3)
            java.lang.Object r3 = r11.f1688i
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            java.lang.Object r4 = r11.f1687h
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
            if (r1 == 0) goto L_0x0463
            r14 = 1
            C3.d r1 = r11.a(r14)
            if (r1 == 0) goto L_0x0463
            r4.set(r1)
            java.lang.Object r2 = r3.get()
            G2.j r2 = (G2.j) r2
            r2.d(r1)
            r26 = 0
            G2.r r1 = W5.b.p(r26)
            goto L_0x049b
        L_0x0463:
            r6 = 3
            C3.d r1 = r11.a(r6)
            if (r1 == 0) goto L_0x0476
            r4.set(r1)
            java.lang.Object r3 = r3.get()
            G2.j r3 = (G2.j) r3
            r3.d(r1)
        L_0x0476:
            java.lang.Object r1 = r11.f1686g
            u3.u r1 = (u3.u) r1
            java.lang.Object r3 = r1.f21822g
            G2.j r3 = (G2.j) r3
            G2.r r3 = r3.f2110a
            java.lang.Object r4 = r1.f21820e
            monitor-enter(r4)
            java.lang.Object r1 = r1.f21821f     // Catch:{ all -> 0x06bc }
            G2.j r1 = (G2.j) r1     // Catch:{ all -> 0x06bc }
            G2.r r1 = r1.f2110a     // Catch:{ all -> 0x06bc }
            monitor-exit(r4)     // Catch:{ all -> 0x06bc }
            G2.r r1 = v3.C2754a.a(r3, r1)
            A.j r3 = new A.j
            r4 = 6
            r14 = 0
            r3.<init>(r11, r2, r4, r14)
            v3.b r2 = r2.f22114a
            G2.i r1 = r1.n(r2, r3)
        L_0x049b:
            p3.h r2 = new p3.h
            r14 = 1
            r2.<init>(r14)
            r1.d(r0, r2)
            A3.e r0 = r5.j
            android.content.Context r1 = r5.f21789a
            if (r1 == 0) goto L_0x04d0
            android.content.res.Resources r2 = r1.getResources()
            if (r2 == 0) goto L_0x04d0
            java.lang.String r3 = "bool"
            java.lang.String r4 = "com.crashlytics.RequireBuildId"
            int r3 = u3.C2691f.d(r1, r4, r3)
            if (r3 <= 0) goto L_0x04bf
            boolean r14 = r2.getBoolean(r3)
            goto L_0x04d1
        L_0x04bf:
            java.lang.String r2 = "string"
            int r2 = u3.C2691f.d(r1, r4, r2)
            if (r2 <= 0) goto L_0x04d0
            java.lang.String r2 = r1.getString(r2)
            boolean r14 = java.lang.Boolean.parseBoolean(r2)
            goto L_0x04d1
        L_0x04d0:
            r14 = 1
        L_0x04d1:
            if (r14 != 0) goto L_0x04e5
            r2 = r21
            r10 = 2
            boolean r3 = android.util.Log.isLoggable(r2, r10)
            if (r3 == 0) goto L_0x04e2
            java.lang.String r3 = "Configured not to require a build ID."
            r12 = 0
            android.util.Log.v(r2, r3, r12)
        L_0x04e2:
            r7 = r29
            goto L_0x04f3
        L_0x04e5:
            r2 = r21
            r7 = r29
            java.lang.Object r3 = r7.f22182s
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0663
        L_0x04f3:
            u3.d r3 = new u3.d
            r3.<init>()
            java.lang.String r3 = r3.f21731a
            u3.i r4 = new u3.i     // Catch:{ Exception -> 0x063b }
            java.lang.String r6 = "crash_marker"
            r10 = 2
            r14 = 0
            r4.<init>(r6, r0, r10, r14)     // Catch:{ Exception -> 0x063b }
            r5.f21794f = r4     // Catch:{ Exception -> 0x063b }
            u3.i r4 = new u3.i     // Catch:{ Exception -> 0x063b }
            java.lang.String r6 = "initialization_marker"
            r4.<init>(r6, r0, r10, r14)     // Catch:{ Exception -> 0x063b }
            r5.f21793e = r4     // Catch:{ Exception -> 0x063b }
            A3.e r4 = new A3.e     // Catch:{ Exception -> 0x063b }
            r6 = r20
            r4.<init>(r3, r0, r6)     // Catch:{ Exception -> 0x063b }
            w3.f r8 = new w3.f     // Catch:{ Exception -> 0x063b }
            r8.<init>(r0)     // Catch:{ Exception -> 0x063b }
            A.j r0 = new A.j     // Catch:{ Exception -> 0x063b }
            B2.D r9 = new B2.D     // Catch:{ Exception -> 0x063b }
            r10 = 11
            r9.<init>((int) r10)     // Catch:{ Exception -> 0x063b }
            r14 = 1
            D3.a[] r10 = new D3.a[r14]     // Catch:{ Exception -> 0x063b }
            r25 = 0
            r10[r25] = r9     // Catch:{ Exception -> 0x063b }
            r0.<init>((D3.a[]) r10)     // Catch:{ Exception -> 0x063b }
            Q3.A r9 = r5.f21802o     // Catch:{ Exception -> 0x063b }
            r9.getClass()     // Catch:{ Exception -> 0x063b }
            r3.b r10 = new r3.b     // Catch:{ Exception -> 0x063b }
            r10.<init>(r4)     // Catch:{ Exception -> 0x063b }
            o3.a r12 = new o3.a     // Catch:{ Exception -> 0x063b }
            r13 = 4
            r12.<init>(r13, r10)     // Catch:{ Exception -> 0x063b }
            java.lang.Object r9 = r9.f5106s     // Catch:{ Exception -> 0x063b }
            o3.n r9 = (o3.n) r9     // Catch:{ Exception -> 0x063b }
            r9.a(r12)     // Catch:{ Exception -> 0x063b }
            android.content.Context r9 = r5.f21789a     // Catch:{ Exception -> 0x063b }
            u3.x r10 = r5.f21797i     // Catch:{ Exception -> 0x063b }
            A3.e r12 = r5.j     // Catch:{ Exception -> 0x063b }
            u3.i r13 = r5.f21791c     // Catch:{ Exception -> 0x063b }
            u3.h r14 = r5.f21800m     // Catch:{ Exception -> 0x063b }
            v3.c r15 = r5.f21803p     // Catch:{ Exception -> 0x063b }
            r40 = r0
            r39 = r4
            r37 = r7
            r38 = r8
            r34 = r9
            r35 = r10
            r41 = r11
            r36 = r12
            r42 = r13
            r43 = r14
            r44 = r15
            A3.e r43 = A3.e.e(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)     // Catch:{ Exception -> 0x063b }
            r29 = r37
            r42 = r38
            r0 = r41
            u3.l r34 = new u3.l     // Catch:{ Exception -> 0x063b }
            android.content.Context r4 = r5.f21789a     // Catch:{ Exception -> 0x063b }
            u3.x r7 = r5.f21797i     // Catch:{ Exception -> 0x063b }
            u3.u r8 = r5.f21790b     // Catch:{ Exception -> 0x063b }
            A3.e r9 = r5.j     // Catch:{ Exception -> 0x063b }
            u3.i r10 = r5.f21794f     // Catch:{ Exception -> 0x063b }
            r3.a r11 = r5.f21801n     // Catch:{ Exception -> 0x063b }
            q3.a r12 = r5.f21799l     // Catch:{ Exception -> 0x063b }
            u3.h r13 = r5.f21800m     // Catch:{ Exception -> 0x063b }
            v3.c r14 = r5.f21803p     // Catch:{ Exception -> 0x063b }
            r35 = r4
            r36 = r7
            r37 = r8
            r38 = r9
            r44 = r11
            r45 = r12
            r46 = r13
            r47 = r14
            r40 = r29
            r41 = r39
            r39 = r10
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47)     // Catch:{ Exception -> 0x063b }
            r4 = r34
            r5.f21796h = r4     // Catch:{ Exception -> 0x063b }
            u3.i r4 = r5.f21793e     // Catch:{ Exception -> 0x063b }
            java.lang.Object r7 = r4.f21744s     // Catch:{ Exception -> 0x063b }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x063b }
            java.lang.Object r4 = r4.f21745t     // Catch:{ Exception -> 0x063b }
            A3.e r4 = (A3.e) r4     // Catch:{ Exception -> 0x063b }
            r4.getClass()     // Catch:{ Exception -> 0x063b }
            java.io.File r8 = new java.io.File     // Catch:{ Exception -> 0x063b }
            java.lang.Object r4 = r4.f291t     // Catch:{ Exception -> 0x063b }
            java.io.File r4 = (java.io.File) r4     // Catch:{ Exception -> 0x063b }
            r8.<init>(r4, r7)     // Catch:{ Exception -> 0x063b }
            boolean r4 = r8.exists()     // Catch:{ Exception -> 0x063b }
            v3.b r7 = r6.f22114a     // Catch:{ Exception -> 0x063b }
            java.util.concurrent.ExecutorService r7 = r7.f22111r     // Catch:{ Exception -> 0x063b }
            C3.e r8 = new C3.e     // Catch:{ Exception -> 0x063b }
            r15 = 8
            r8.<init>(r15, r5)     // Catch:{ Exception -> 0x063b }
            java.util.concurrent.Future r7 = r7.submit(r8)     // Catch:{ Exception -> 0x063b }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ Exception -> 0x05dd }
            r9 = 3
            java.lang.Object r7 = r7.get(r9, r8)     // Catch:{ Exception -> 0x05dd }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ Exception -> 0x05dd }
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x063b }
            boolean r7 = r8.equals(r7)     // Catch:{ Exception -> 0x063b }
            r5.f21795g = r7     // Catch:{ Exception -> 0x063b }
            goto L_0x05e0
        L_0x05dd:
            r14 = 0
            r5.f21795g = r14     // Catch:{ Exception -> 0x063b }
        L_0x05e0:
            u3.l r7 = r5.f21796h     // Catch:{ Exception -> 0x063b }
            java.lang.Thread$UncaughtExceptionHandler r8 = java.lang.Thread.getDefaultUncaughtExceptionHandler()     // Catch:{ Exception -> 0x063b }
            r7.f21769o = r0     // Catch:{ Exception -> 0x063b }
            v3.c r9 = r7.f21760e     // Catch:{ Exception -> 0x063b }
            v3.b r9 = r9.f22114a     // Catch:{ Exception -> 0x063b }
            io.flutter.plugins.firebase.firebaseremoteconfig.b r10 = new io.flutter.plugins.firebase.firebaseremoteconfig.b     // Catch:{ Exception -> 0x063b }
            r11 = 10
            r10.<init>(r11, r7, r3)     // Catch:{ Exception -> 0x063b }
            r9.a(r10)     // Catch:{ Exception -> 0x063b }
            Q3.A r3 = new Q3.A     // Catch:{ Exception -> 0x063b }
            r9 = 24
            r3.<init>((int) r9, (java.lang.Object) r7)     // Catch:{ Exception -> 0x063b }
            u3.t r9 = new u3.t     // Catch:{ Exception -> 0x063b }
            r3.a r10 = r7.j     // Catch:{ Exception -> 0x063b }
            r9.<init>(r3, r0, r8, r10)     // Catch:{ Exception -> 0x063b }
            r7.f21768n = r9     // Catch:{ Exception -> 0x063b }
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r9)     // Catch:{ Exception -> 0x063b }
            if (r4 == 0) goto L_0x0628
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            int r3 = r1.checkCallingOrSelfPermission(r3)     // Catch:{ Exception -> 0x063b }
            if (r3 != 0) goto L_0x062a
            java.lang.String r3 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r3)     // Catch:{ Exception -> 0x063b }
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch:{ Exception -> 0x063b }
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch:{ Exception -> 0x063b }
            if (r1 == 0) goto L_0x0628
            boolean r1 = r1.isConnectedOrConnecting()     // Catch:{ Exception -> 0x063b }
            if (r1 == 0) goto L_0x0628
            goto L_0x062a
        L_0x0628:
            r11 = 3
            goto L_0x063d
        L_0x062a:
            java.lang.String r1 = "Crashlytics did not finish previous background initialization. Initializing synchronously."
            r6 = 3
            boolean r3 = android.util.Log.isLoggable(r2, r6)     // Catch:{ Exception -> 0x063b }
            if (r3 == 0) goto L_0x0637
            r12 = 0
            android.util.Log.d(r2, r1, r12)     // Catch:{ Exception -> 0x063b }
        L_0x0637:
            r5.b(r0)     // Catch:{ Exception -> 0x063b }
            goto L_0x065d
        L_0x063b:
            r0 = move-exception
            goto L_0x0655
        L_0x063d:
            boolean r1 = android.util.Log.isLoggable(r2, r11)
            if (r1 == 0) goto L_0x0649
            java.lang.String r1 = "Successfully configured exception handler."
            r12 = 0
            android.util.Log.d(r2, r1, r12)
        L_0x0649:
            u3.m r1 = new u3.m
            r14 = 0
            r1.<init>(r5, r0, r14)
            v3.b r0 = r6.f22114a
            r0.a(r1)
            goto L_0x065d
        L_0x0655:
            java.lang.String r1 = "Crashlytics was not started due to an exception during initialization"
            android.util.Log.e(r2, r1, r0)
            r12 = 0
            r5.f21796h = r12
        L_0x065d:
            q3.b r10 = new q3.b
            r10.<init>(r5)
            goto L_0x06c6
        L_0x0663:
            java.lang.String r0 = "."
            android.util.Log.e(r2, r0)
            java.lang.String r1 = ".     |  | "
            android.util.Log.e(r2, r1)
            java.lang.String r1 = ".     |  |"
            android.util.Log.e(r2, r1)
            android.util.Log.e(r2, r1)
            java.lang.String r3 = ".   \\ |  | /"
            android.util.Log.e(r2, r3)
            java.lang.String r3 = ".    \\    /"
            android.util.Log.e(r2, r3)
            java.lang.String r3 = ".     \\  /"
            android.util.Log.e(r2, r3)
            java.lang.String r3 = ".      \\/"
            android.util.Log.e(r2, r3)
            android.util.Log.e(r2, r0)
            java.lang.String r3 = "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin"
            android.util.Log.e(r2, r3)
            android.util.Log.e(r2, r0)
            java.lang.String r4 = ".      /\\"
            android.util.Log.e(r2, r4)
            java.lang.String r4 = ".     /  \\"
            android.util.Log.e(r2, r4)
            java.lang.String r4 = ".    /    \\"
            android.util.Log.e(r2, r4)
            java.lang.String r4 = ".   / |  | \\"
            android.util.Log.e(r2, r4)
            android.util.Log.e(r2, r1)
            android.util.Log.e(r2, r1)
            android.util.Log.e(r2, r1)
            android.util.Log.e(r2, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L_0x06ba:
            monitor-exit(r4)     // Catch:{ all -> 0x06bc }
            throw r0
        L_0x06bc:
            r0 = move-exception
            goto L_0x06ba
        L_0x06be:
            r0 = move-exception
            r2 = r8
            java.lang.String r1 = "Error retrieving app package info."
            android.util.Log.e(r2, r1, r0)
            r10 = 0
        L_0x06c6:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r27
            r3 = 16
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x06f0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Initializing Crashlytics blocked main for "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = " ms"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r6 = 3
            boolean r1 = android.util.Log.isLoggable(r2, r6)
            if (r1 == 0) goto L_0x06f0
            r12 = 0
            android.util.Log.d(r2, r0, r12)
        L_0x06f0:
            return r10
        L_0x06f1:
            monitor-exit(r5)     // Catch:{ all -> 0x00e0 }
            throw r0
        L_0x06f3:
            java.lang.Object r0 = r1.f20866s
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.C2504a.g(o3.r):java.lang.Object");
    }

    public Object i(i iVar) {
        boolean z3;
        switch (this.f20865r) {
            case 6:
                ((A3.e) this.f20866s).getClass();
                if (iVar.m()) {
                    C2686a aVar = (C2686a) iVar.i();
                    C2624c cVar = C2624c.f21269a;
                    cVar.c("Crashlytics report successfully enqueued to DataTransport: " + aVar.f21721b);
                    File file = aVar.f21722c;
                    if (file.delete()) {
                        cVar.c("Deleted report file: " + file.getPath());
                    } else {
                        cVar.g("Crashlytics could not delete report file: " + file.getPath(), (Exception) null);
                    }
                    z3 = true;
                } else {
                    Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", iVar.h());
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 7:
                ((CountDownLatch) this.f20866s).countDown();
                return null;
            case 8:
                return (i) ((C2695j) this.f20866s).call();
            default:
                ((Runnable) this.f20866s).run();
                return W5.b.p((Object) null);
        }
    }
}
