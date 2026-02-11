package u3;

import A.d;
import A3.e;
import D0.b;
import G2.h;
import H2.l;
import L1.k;
import P1.C0344m;
import android.app.Activity;
import android.content.Context;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Handler;
import android.util.Log;
import h.C2315a;
import io.flutter.plugins.googlemobileads.usermessagingplatform.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v.C2716d;
import v.C2717e;
import v.C2718f;
import v1.C2751d;
import w1.C2765b;
import w2.C2777i;
import w2.C2782n;
import w2.C2783o;
import w2.H;
import w2.I;
import w2.u;
import w2.v;
import z4.C2956a;
import z4.C2960e;
import z4.C2966k;

/* renamed from: u3.i  reason: case insensitive filesystem */
public class C2694i implements h, b, C2765b, l, I, C2966k {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21743r;

    /* renamed from: s  reason: collision with root package name */
    public Object f21744s;

    /* renamed from: t  reason: collision with root package name */
    public Object f21745t;

    public /* synthetic */ C2694i(int i6, Object obj, Object obj2) {
        this.f21743r = i6;
        this.f21745t = obj;
        this.f21744s = obj2;
    }

    public Object a() {
        Handler handler = u.f22251a;
        v.c(handler);
        return new C2782n((C2783o) ((H) this.f21744s).a(), handler, ((k) this.f21745t).t());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0099, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x009a, code lost:
        r2.f21745t = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x009c, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00b9, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00ba, code lost:
        r2.f21745t = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00bc, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00be, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00bf, code lost:
        if (r4 != false) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00c2, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00dc, code lost:
        throw new java.lang.IllegalStateException("Unable to open database '" + r9 + "'. Was a proper path / name used in Room's database builder?", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00dd, code lost:
        r1.unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00e0, code lost:
        throw r9;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:36:0x008c, B:39:0x0093, B:56:0x00b3] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public D0.a b(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "fileName"
            n5.h.e(r0, r9)
            java.lang.Object r0 = r8.f21745t
            P1.m r0 = (P1.C0344m) r0
            r0.getClass()
            java.lang.String r1 = ":memory:"
            boolean r2 = r9.equals(r1)
            if (r2 != 0) goto L_0x0025
            java.lang.Object r2 = r0.f4574c
            v0.a r2 = (v0.C2731a) r2
            android.content.Context r2 = r2.f21992a
            java.io.File r9 = r2.getDatabasePath(r9)
            java.lang.String r9 = r9.getAbsolutePath()
            n5.h.b(r9)
        L_0x0025:
            w0.a r2 = new w0.a
            boolean r3 = r0.f4572a
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0039
            boolean r3 = r0.f4573b
            if (r3 != 0) goto L_0x0039
            boolean r1 = r9.equals(r1)
            if (r1 != 0) goto L_0x0039
            r1 = r4
            goto L_0x003a
        L_0x0039:
            r1 = r5
        L_0x003a:
            r2.<init>(r9, r1)
            java.util.concurrent.locks.ReentrantLock r1 = r2.f22139a
            r1.lock()
            u3.i r2 = r2.f22140b
            if (r2 == 0) goto L_0x004e
            r2.h()     // Catch:{ all -> 0x004a }
            goto L_0x004e
        L_0x004a:
            r0 = move-exception
            r4 = r5
            goto L_0x00bf
        L_0x004e:
            r3 = 0
            boolean r6 = r0.f4573b     // Catch:{ all -> 0x00a9 }
            if (r6 != 0) goto L_0x00a1
            java.lang.Object r6 = r8.f21744s     // Catch:{ all -> 0x00a9 }
            D0.b r6 = (D0.b) r6     // Catch:{ all -> 0x00a9 }
            D0.a r6 = r6.b(r9)     // Catch:{ all -> 0x00a9 }
            boolean r7 = r0.f4572a     // Catch:{ all -> 0x00a9 }
            if (r7 != 0) goto L_0x006b
            r0.f4573b = r4     // Catch:{ all -> 0x0067 }
            P1.C0344m.a(r0, r6)     // Catch:{ all -> 0x0067 }
            r0.f4573b = r5     // Catch:{ all -> 0x00a9 }
            goto L_0x008a
        L_0x0067:
            r6 = move-exception
            r0.f4573b = r5     // Catch:{ all -> 0x00a9 }
            throw r6     // Catch:{ all -> 0x00a9 }
        L_0x006b:
            java.lang.Object r5 = r0.f4574c     // Catch:{ all -> 0x00a9 }
            v0.a r5 = (v0.C2731a) r5     // Catch:{ all -> 0x00a9 }
            v0.x r5 = r5.f21998g     // Catch:{ all -> 0x00a9 }
            v0.x r7 = v0.x.f22085t     // Catch:{ all -> 0x00a9 }
            if (r5 != r7) goto L_0x007b
            java.lang.String r5 = "PRAGMA synchronous = NORMAL"
            com.google.android.gms.internal.measurement.C2051g2.j(r6, r5)     // Catch:{ all -> 0x00a9 }
            goto L_0x0080
        L_0x007b:
            java.lang.String r5 = "PRAGMA synchronous = FULL"
            com.google.android.gms.internal.measurement.C2051g2.j(r6, r5)     // Catch:{ all -> 0x00a9 }
        L_0x0080:
            P1.C0344m.b(r6)     // Catch:{ all -> 0x00a9 }
            java.lang.Object r0 = r0.f4575d     // Catch:{ all -> 0x00a9 }
            X.g r0 = (X.g) r0     // Catch:{ all -> 0x00a9 }
            r0.d(r6)     // Catch:{ all -> 0x00a9 }
        L_0x008a:
            if (r2 == 0) goto L_0x009d
            java.lang.Object r0 = r2.f21745t     // Catch:{ all -> 0x00be }
            java.nio.channels.FileChannel r0 = (java.nio.channels.FileChannel) r0     // Catch:{ all -> 0x00be }
            if (r0 != 0) goto L_0x0093
            goto L_0x009d
        L_0x0093:
            r0.close()     // Catch:{ all -> 0x0099 }
            r2.f21745t = r3     // Catch:{ all -> 0x00be }
            goto L_0x009d
        L_0x0099:
            r0 = move-exception
            r2.f21745t = r3     // Catch:{ all -> 0x00be }
            throw r0     // Catch:{ all -> 0x00be }
        L_0x009d:
            r1.unlock()
            return r6
        L_0x00a1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00a9 }
            java.lang.String r5 = "Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?"
            r0.<init>(r5)     // Catch:{ all -> 0x00a9 }
            throw r0     // Catch:{ all -> 0x00a9 }
        L_0x00a9:
            r0 = move-exception
            if (r2 == 0) goto L_0x00bd
            java.lang.Object r5 = r2.f21745t     // Catch:{ all -> 0x00be }
            java.nio.channels.FileChannel r5 = (java.nio.channels.FileChannel) r5     // Catch:{ all -> 0x00be }
            if (r5 != 0) goto L_0x00b3
            goto L_0x00bd
        L_0x00b3:
            r5.close()     // Catch:{ all -> 0x00b9 }
            r2.f21745t = r3     // Catch:{ all -> 0x00be }
            goto L_0x00bd
        L_0x00b9:
            r0 = move-exception
            r2.f21745t = r3     // Catch:{ all -> 0x00be }
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00bd:
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00be:
            r0 = move-exception
        L_0x00bf:
            if (r4 == 0) goto L_0x00c4
            throw r0     // Catch:{ all -> 0x00c2 }
        L_0x00c2:
            r9 = move-exception
            goto L_0x00dd
        L_0x00c4:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00c2 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c2 }
            java.lang.String r4 = "Unable to open database '"
            r3.<init>(r4)     // Catch:{ all -> 0x00c2 }
            r3.append(r9)     // Catch:{ all -> 0x00c2 }
            java.lang.String r9 = "'. Was a proper path / name used in Room's database builder?"
            r3.append(r9)     // Catch:{ all -> 0x00c2 }
            java.lang.String r9 = r3.toString()     // Catch:{ all -> 0x00c2 }
            r2.<init>(r9, r0)     // Catch:{ all -> 0x00c2 }
            throw r2     // Catch:{ all -> 0x00c2 }
        L_0x00dd:
            r1.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2694i.b(java.lang.String):D0.a");
    }

    public void c(Object obj) {
        BiometricPrompt.AuthenticationResult a6 = C2956a.a(obj);
        C2966k kVar = (C2966k) this.f21744s;
        try {
            C2960e eVar = (C2960e) this.f21745t;
            eVar.f23170d = eVar.f23171e.d(eVar.f23168b, a6.getCryptoObject().getCipher());
            Log.d("FlutterSecureStorage", "Biometric authentication succeeded");
        } catch (Exception e4) {
            Log.e("FlutterSecureStorage", "Failed to initialize storage cipher after authentication", e4);
            kVar.e(e4);
        }
        kVar.c((Object) null);
    }

    public boolean d() {
        synchronized (this) {
            if (((AtomicBoolean) this.f21745t).get()) {
                return false;
            }
            ((AtomicInteger) this.f21744s).incrementAndGet();
            return true;
        }
    }

    public void e(Exception exc) {
        ((C2966k) this.f21744s).e(exc);
    }

    public void f() {
        String str = (String) this.f21744s;
        try {
            e eVar = (e) this.f21745t;
            eVar.getClass();
            new File((File) eVar.f291t, str).createNewFile();
        } catch (IOException e4) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e4);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.datatransport.cct.CctBackendFactory g(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = "."
            java.lang.String r1 = "Could not instantiate "
            java.lang.Object r2 = r14.f21745t
            java.util.Map r2 = (java.util.Map) r2
            r3 = 0
            r4 = 0
            java.lang.String r5 = "BackendRegistry"
            if (r2 != 0) goto L_0x0099
            java.lang.Object r2 = r14.f21744s
            android.content.Context r2 = (android.content.Context) r2
            android.content.pm.PackageManager r6 = r2.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0037 }
            if (r6 != 0) goto L_0x001f
            java.lang.String r2 = "Context has no PackageManager."
            android.util.Log.w(r5, r2)     // Catch:{ NameNotFoundException -> 0x0037 }
        L_0x001d:
            r2 = r4
            goto L_0x003d
        L_0x001f:
            android.content.ComponentName r7 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x0037 }
            java.lang.Class<com.google.android.datatransport.runtime.backends.TransportBackendDiscovery> r8 = com.google.android.datatransport.runtime.backends.TransportBackendDiscovery.class
            r7.<init>(r2, r8)     // Catch:{ NameNotFoundException -> 0x0037 }
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ServiceInfo r2 = r6.getServiceInfo(r7, r2)     // Catch:{ NameNotFoundException -> 0x0037 }
            if (r2 != 0) goto L_0x0034
            java.lang.String r2 = "TransportBackendDiscovery has no service info."
            android.util.Log.w(r5, r2)     // Catch:{ NameNotFoundException -> 0x0037 }
            goto L_0x001d
        L_0x0034:
            android.os.Bundle r2 = r2.metaData     // Catch:{ NameNotFoundException -> 0x0037 }
            goto L_0x003d
        L_0x0037:
            java.lang.String r2 = "Application info not found."
            android.util.Log.w(r5, r2)
            goto L_0x001d
        L_0x003d:
            if (r2 != 0) goto L_0x0047
            java.lang.String r2 = "Could not retrieve metadata, returning empty list of transport backends."
            android.util.Log.w(r5, r2)
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            goto L_0x0097
        L_0x0047:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.util.Set r7 = r2.keySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x0054:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0096
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r2.get(r8)
            boolean r10 = r9 instanceof java.lang.String
            if (r10 == 0) goto L_0x0054
            java.lang.String r10 = "backend:"
            boolean r10 = r8.startsWith(r10)
            if (r10 == 0) goto L_0x0054
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = ","
            r11 = -1
            java.lang.String[] r9 = r9.split(r10, r11)
            int r10 = r9.length
            r11 = r3
        L_0x007b:
            if (r11 >= r10) goto L_0x0054
            r12 = r9[r11]
            java.lang.String r12 = r12.trim()
            boolean r13 = r12.isEmpty()
            if (r13 == 0) goto L_0x008a
            goto L_0x0093
        L_0x008a:
            r13 = 8
            java.lang.String r13 = r8.substring(r13)
            r6.put(r12, r13)
        L_0x0093:
            int r11 = r11 + 1
            goto L_0x007b
        L_0x0096:
            r2 = r6
        L_0x0097:
            r14.f21745t = r2
        L_0x0099:
            java.lang.Object r2 = r14.f21745t
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r15 = r2.get(r15)
            java.lang.String r15 = (java.lang.String) r15
            if (r15 != 0) goto L_0x00a6
            return r4
        L_0x00a6:
            java.lang.Class r2 = java.lang.Class.forName(r15)     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            java.lang.Class<com.google.android.datatransport.cct.CctBackendFactory> r6 = com.google.android.datatransport.cct.CctBackendFactory.class
            java.lang.Class r2 = r2.asSubclass(r6)     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r6)     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            com.google.android.datatransport.cct.CctBackendFactory r2 = (com.google.android.datatransport.cct.CctBackendFactory) r2     // Catch:{ ClassNotFoundException -> 0x00c7, IllegalAccessException -> 0x00c5, InstantiationException -> 0x00c3, NoSuchMethodException -> 0x00c1, InvocationTargetException -> 0x00bf }
            return r2
        L_0x00bf:
            r0 = move-exception
            goto L_0x00c9
        L_0x00c1:
            r0 = move-exception
            goto L_0x00d1
        L_0x00c3:
            r2 = move-exception
            goto L_0x00d9
        L_0x00c5:
            r2 = move-exception
            goto L_0x00ec
        L_0x00c7:
            r0 = move-exception
            goto L_0x00ff
        L_0x00c9:
            java.lang.String r15 = r1.concat(r15)
            android.util.Log.w(r5, r15, r0)
            goto L_0x0115
        L_0x00d1:
            java.lang.String r15 = r1.concat(r15)
            android.util.Log.w(r5, r15, r0)
            goto L_0x0115
        L_0x00d9:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r3.append(r15)
            r3.append(r0)
            java.lang.String r15 = r3.toString()
            android.util.Log.w(r5, r15, r2)
            goto L_0x0115
        L_0x00ec:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r3.append(r15)
            r3.append(r0)
            java.lang.String r15 = r3.toString()
            android.util.Log.w(r5, r15, r2)
            goto L_0x0115
        L_0x00ff:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Class "
            r1.<init>(r2)
            r1.append(r15)
            java.lang.String r15 = " is not found."
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            android.util.Log.w(r5, r15, r0)
        L_0x0115:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2694i.g(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public Object get() {
        return new v1.e((Context) ((C2315a) this.f21744s).f19637r, (C2751d) ((B1.e) this.f21745t).get());
    }

    public void h() {
        String str = (String) this.f21744s;
        if (((FileChannel) this.f21745t) == null) {
            try {
                File file = new File(str);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                this.f21745t = channel;
                if (channel != null) {
                    channel.lock();
                }
            } catch (Throwable th) {
                FileChannel fileChannel = (FileChannel) this.f21745t;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                this.f21745t = null;
                throw new IllegalStateException(d.k("Unable to lock file: '", str, "'."), th);
            }
        }
    }

    public void i() {
        synchronized (this) {
            ((AtomicInteger) this.f21744s).decrementAndGet();
            if (((AtomicInteger) this.f21744s).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [C3.f, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v7, types: [java.lang.Object, com.google.android.gms.internal.measurement.D0] */
    /* JADX WARNING: type inference failed for: r6v4, types: [w2.q, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C3.f j(android.app.Activity r9, H2.i r10) {
        /*
            r8 = this;
            H2.b r0 = r10.f2159b
            java.lang.Object r1 = r8.f21744s
            android.app.Application r1 = (android.app.Application) r1
            if (r0 != 0) goto L_0x0011
            H2.a r0 = new H2.a
            r0.<init>((android.content.Context) r1)
            H2.b r0 = r0.b()
        L_0x0011:
            C3.f r2 = new C3.f
            r2.<init>()
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            r2.f1684e = r3
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r2.f1688i = r3
            r3 = 0
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            r5 = 3
            if (r4 != 0) goto L_0x0028
            r4 = r3
            goto L_0x004a
        L_0x0028:
            android.content.pm.PackageManager r4 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0039 }
            java.lang.String r6 = r1.getPackageName()     // Catch:{ NameNotFoundException -> 0x0039 }
            r7 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r6, r7)     // Catch:{ NameNotFoundException -> 0x0039 }
            android.os.Bundle r4 = r4.metaData     // Catch:{ NameNotFoundException -> 0x0039 }
            goto L_0x003a
        L_0x0039:
            r4 = r3
        L_0x003a:
            if (r4 == 0) goto L_0x0043
            java.lang.String r6 = "com.google.android.gms.ads.APPLICATION_ID"
            java.lang.String r4 = r4.getString(r6)
            goto L_0x0044
        L_0x0043:
            r4 = r3
        L_0x0044:
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 != 0) goto L_0x01b7
        L_0x004a:
            r2.f1680a = r4
            boolean r4 = r0.f2154a
            r6 = 2
            r7 = 1
            if (r4 != 0) goto L_0x0055
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L_0x0083
        L_0x0055:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r0 = r0.f2155b
            if (r0 == r7) goto L_0x0078
            if (r0 == r6) goto L_0x0072
            if (r0 == r5) goto L_0x006c
            r5 = 4
            if (r0 == r5) goto L_0x0066
            goto L_0x007d
        L_0x0066:
            w2.p r0 = w2.C2784p.f22235t
            r4.add(r0)
            goto L_0x007d
        L_0x006c:
            w2.p r0 = w2.C2784p.f22234s
            r4.add(r0)
            goto L_0x007d
        L_0x0072:
            w2.p r0 = w2.C2784p.f22236u
            r4.add(r0)
            goto L_0x007d
        L_0x0078:
            w2.p r0 = w2.C2784p.f22233r
            r4.add(r0)
        L_0x007d:
            w2.p r0 = w2.C2784p.f22237v
            r4.add(r0)
            r0 = r4
        L_0x0083:
            r2.f1688i = r0
            java.lang.Object r0 = r8.f21745t
            w2.e r0 = (w2.C2773e) r0
            java.util.HashMap r0 = r0.a()
            r2.f1684e = r0
            boolean r10 = r10.f2158a
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r2.f1683d = r10
            java.util.Locale r10 = java.util.Locale.getDefault()
            java.lang.String r10 = r10.toLanguageTag()
            r2.f1682c = r10
            H2.a r10 = new H2.a
            r0 = 9
            r4 = 0
            r10.<init>((int) r0, (byte) r4)
            r10.f2151b = r7
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r10.f2153d = r4
            java.lang.String r4 = android.os.Build.MODEL
            r10.f2152c = r4
            r10.f2151b = r6
            r2.f1681b = r10
            android.content.res.Resources r10 = r1.getResources()
            android.content.res.Configuration r10 = r10.getConfiguration()
            android.content.res.Resources r4 = r1.getResources()
            r4.getConfiguration()
            com.google.android.gms.internal.measurement.D0 r4 = new com.google.android.gms.internal.measurement.D0
            r4.<init>()
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            r4.f18115u = r5
            int r6 = r10.screenWidthDp
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.f18112r = r6
            int r10 = r10.screenHeightDp
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r4.f18113s = r10
            android.content.res.Resources r10 = r1.getResources()
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            float r10 = r10.density
            double r6 = (double) r10
            java.lang.Double r10 = java.lang.Double.valueOf(r6)
            r4.f18114t = r10
            r10 = 28
            if (r0 >= r10) goto L_0x00fa
            goto L_0x0164
        L_0x00fa:
            if (r9 != 0) goto L_0x00fe
            r9 = r3
            goto L_0x0102
        L_0x00fe:
            android.view.Window r9 = r9.getWindow()
        L_0x0102:
            if (r9 != 0) goto L_0x0106
            r9 = r3
            goto L_0x010a
        L_0x0106:
            android.view.View r9 = r9.getDecorView()
        L_0x010a:
            if (r9 != 0) goto L_0x010e
            r9 = r3
            goto L_0x0112
        L_0x010e:
            android.view.WindowInsets r9 = r9.getRootWindowInsets()
        L_0x0112:
            if (r9 != 0) goto L_0x0116
            r9 = r3
            goto L_0x011a
        L_0x0116:
            android.view.DisplayCutout r9 = r9.getDisplayCutout()
        L_0x011a:
            if (r9 != 0) goto L_0x011d
            goto L_0x0164
        L_0x011d:
            r9.getSafeInsetBottom()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r9 = r9.getBoundingRects()
            java.util.Iterator r9 = r9.iterator()
        L_0x012d:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0164
            java.lang.Object r0 = r9.next()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            if (r0 == 0) goto L_0x012d
            w2.q r6 = new w2.q
            r6.<init>()
            int r7 = r0.left
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.f22240b = r7
            int r7 = r0.right
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.f22241c = r7
            int r7 = r0.top
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.f22239a = r7
            int r0 = r0.bottom
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.f22242d = r0
            r5.add(r6)
            goto L_0x012d
        L_0x0164:
            r4.f18115u = r5
            r2.f1685f = r4
            android.content.pm.PackageManager r9 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0176 }
            java.lang.String r0 = r1.getPackageName()     // Catch:{ NameNotFoundException -> 0x0176 }
            r4 = 0
            android.content.pm.PackageInfo r9 = r9.getPackageInfo(r0, r4)     // Catch:{ NameNotFoundException -> 0x0176 }
            goto L_0x0177
        L_0x0176:
            r9 = r3
        L_0x0177:
            Y0.V r0 = new Y0.V
            r4 = 21
            r5 = 0
            r0.<init>((int) r4, (boolean) r5)
            java.lang.String r4 = r1.getPackageName()
            r0.f6797s = r4
            android.content.pm.PackageManager r4 = r1.getPackageManager()
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            java.lang.CharSequence r1 = r4.getApplicationLabel(r1)
            if (r1 == 0) goto L_0x0197
            java.lang.String r3 = r1.toString()
        L_0x0197:
            r0.f6798t = r3
            if (r9 == 0) goto L_0x01ad
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r10) goto L_0x01a4
            long r9 = r9.getLongVersionCode()
            goto L_0x01a7
        L_0x01a4:
            int r9 = r9.versionCode
            long r9 = (long) r9
        L_0x01a7:
            java.lang.String r9 = java.lang.Long.toString(r9)
            r0.f6799u = r9
        L_0x01ad:
            r2.f1686g = r0
            p1.c r9 = new p1.c
            r9.<init>()
            r2.f1687h = r9
            return r2
        L_0x01b7:
            w2.L r9 = new w2.L
            java.lang.String r10 = "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">"
            r9.<init>(r5, r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2694i.j(android.app.Activity, H2.i):C3.f");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public G2.i m(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            r1 = 0
            java.lang.String r2 = "FirebaseCrashlytics"
            int r3 = r5.f21743r
            switch(r3) {
                case 0: goto L_0x00bd;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r3 = r6.booleanValue()
            java.lang.Object r4 = r5.f21745t
            u3.l r4 = (u3.C2697l) r4
            if (r3 != 0) goto L_0x0083
            boolean r6 = android.util.Log.isLoggable(r2, r0)
            if (r6 == 0) goto L_0x0020
            java.lang.String r6 = "Deleting cached crash reports..."
            android.util.Log.v(r2, r6, r1)
        L_0x0020:
            A3.b r6 = u3.C2697l.f21754t
            A3.e r0 = r4.f21762g
            java.lang.Object r0 = r0.f291t
            java.io.File r0 = (java.io.File) r0
            java.io.File[] r6 = r0.listFiles(r6)
            java.util.List r6 = A3.e.l(r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x0034:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0044
            java.lang.Object r0 = r6.next()
            java.io.File r0 = (java.io.File) r0
            r0.delete()
            goto L_0x0034
        L_0x0044:
            A3.e r6 = r4.f21767m
            java.lang.Object r6 = r6.f290s
            A3.c r6 = (A3.c) r6
            A3.e r6 = r6.f285b
            java.lang.Object r0 = r6.f293v
            java.io.File r0 = (java.io.File) r0
            java.io.File[] r0 = r0.listFiles()
            java.util.List r0 = A3.e.l(r0)
            A3.c.a(r0)
            java.lang.Object r0 = r6.f294w
            java.io.File r0 = (java.io.File) r0
            java.io.File[] r0 = r0.listFiles()
            java.util.List r0 = A3.e.l(r0)
            A3.c.a(r0)
            java.lang.Object r6 = r6.f295x
            java.io.File r6 = (java.io.File) r6
            java.io.File[] r6 = r6.listFiles()
            java.util.List r6 = A3.e.l(r6)
            A3.c.a(r6)
            G2.j r6 = r4.f21772r
            r6.d(r1)
            G2.r r6 = W5.b.p(r1)
            goto L_0x00b1
        L_0x0083:
            r0 = 3
            boolean r0 = android.util.Log.isLoggable(r2, r0)
            if (r0 == 0) goto L_0x008f
            java.lang.String r0 = "Sending cached crash reports..."
            android.util.Log.d(r2, r0, r1)
        L_0x008f:
            boolean r6 = r6.booleanValue()
            u3.u r0 = r4.f21757b
            if (r6 == 0) goto L_0x00b2
            java.lang.Object r6 = r0.f21822g
            G2.j r6 = (G2.j) r6
            r6.d(r1)
            v3.c r6 = r4.f21760e
            v3.b r6 = r6.f22114a
            W1.l r0 = new W1.l
            r1 = 19
            r0.<init>((int) r1, (java.lang.Object) r5)
            java.lang.Object r1 = r5.f21744s
            G2.r r1 = (G2.r) r1
            G2.i r6 = r1.n(r6, r0)
        L_0x00b1:
            return r6
        L_0x00b2:
            r0.getClass()
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "An invalid data collection token was used."
            r6.<init>(r0)
            throw r6
        L_0x00bd:
            C3.d r6 = (C3.d) r6
            if (r6 != 0) goto L_0x00cb
            java.lang.String r6 = "Received null app settings, cannot send reports at crash time."
            android.util.Log.w(r2, r6, r1)
            G2.r r6 = W5.b.p(r1)
            goto L_0x00f8
        L_0x00cb:
            java.lang.Object r6 = r5.f21745t
            u3.j r6 = (u3.C2695j) r6
            u3.l r2 = r6.f21751f
            G2.r r3 = u3.C2697l.a(r2)
            A3.e r4 = r2.f21767m
            v3.c r2 = r2.f21760e
            v3.b r2 = r2.f22114a
            boolean r6 = r6.f21750e
            if (r6 == 0) goto L_0x00e4
            java.lang.Object r6 = r5.f21744s
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
        L_0x00e4:
            G2.r r6 = r4.m(r2, r1)
            G2.i[] r0 = new G2.i[r0]
            r1 = 0
            r0[r1] = r3
            r1 = 1
            r0[r1] = r6
            java.util.List r6 = java.util.Arrays.asList(r0)
            G2.r r6 = W5.b.C(r6)
        L_0x00f8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C2694i.m(java.lang.Object):G2.i");
    }

    public void onConsentFormLoadSuccess(H2.d dVar) {
        ((C2777i) dVar).a((Activity) this.f21744s, (a) this.f21745t);
    }

    public String toString() {
        switch (this.f21743r) {
            case 4:
                String str = "[ ";
                if (((C2718f) this.f21744s) != null) {
                    for (int i6 = 0; i6 < 9; i6++) {
                        StringBuilder c2 = C2717e.c(str);
                        c2.append(((C2718f) this.f21744s).f21907y[i6]);
                        c2.append(" ");
                        str = c2.toString();
                    }
                }
                return str + "] " + ((C2718f) this.f21744s);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C2694i(Object obj, Object obj2, int i6, boolean z3) {
        this.f21743r = i6;
        this.f21744s = obj;
        this.f21745t = obj2;
    }

    public C2694i() {
        this.f21743r = 3;
        this.f21744s = new AtomicInteger();
        this.f21745t = new AtomicInteger();
    }

    public C2694i(String str) {
        this.f21743r = 11;
        this.f21744s = str.concat(".lck");
    }

    public C2694i(e.v vVar) {
        this.f21743r = 10;
        this.f21744s = new AtomicInteger(0);
        this.f21745t = new AtomicBoolean(false);
    }

    public C2694i(C2716d dVar) {
        this.f21743r = 4;
        this.f21745t = dVar;
    }

    public C2694i(C0344m mVar, b bVar) {
        this.f21743r = 5;
        n5.h.e("actual", bVar);
        this.f21745t = mVar;
        this.f21744s = bVar;
    }

    public C2694i(Context context) {
        this.f21743r = 7;
        this.f21745t = null;
        this.f21744s = context;
    }
}
