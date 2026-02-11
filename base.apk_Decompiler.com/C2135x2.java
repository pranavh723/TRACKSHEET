package com.google.android.gms.internal.measurement;

import J2.a;
import J2.f;
import J2.h;
import J2.k;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import s.e;
import s.j;

/* renamed from: com.google.android.gms.internal.measurement.x2  reason: case insensitive filesystem */
public final class C2135x2 implements k, B2 {

    /* renamed from: s  reason: collision with root package name */
    public static final C2056h2 f18633s = new C2056h2(3);

    /* renamed from: r  reason: collision with root package name */
    public final Object f18634r;

    public /* synthetic */ C2135x2(Object obj) {
        this.f18634r = obj;
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [s.j] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f18634r
            com.google.android.gms.internal.measurement.I1 r0 = (com.google.android.gms.internal.measurement.I1) r0
            android.content.ContentResolver r1 = r0.f18152a
            android.net.Uri r3 = r0.f18153b
            android.content.ContentProviderClient r2 = r1.acquireUnstableContentProviderClient(r3)
            java.lang.String r1 = "ConfigurationContentLdr"
            if (r2 != 0) goto L_0x0018
            java.lang.String r0 = "Unable to acquire ContentProviderClient, using default values"
            android.util.Log.w(r1, r0)
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
        L_0x0018:
            java.lang.String[] r4 = com.google.android.gms.internal.measurement.I1.f18151i     // Catch:{ RemoteException -> 0x0042 }
            r7 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r3 = r2.query(r3, r4, r5, r6, r7)     // Catch:{ RemoteException -> 0x0042 }
            if (r3 != 0) goto L_0x0031
            java.lang.String r0 = "ContentProvider query returned null cursor, using default values"
            android.util.Log.w(r1, r0)     // Catch:{ all -> 0x002e }
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x002e }
            r2.release()
            return r0
        L_0x002e:
            r0 = move-exception
            r4 = r0
            goto L_0x0084
        L_0x0031:
            int r0 = r3.getCount()     // Catch:{ all -> 0x002e }
            if (r0 != 0) goto L_0x0044
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x002e }
            r3.close()     // Catch:{ RemoteException -> 0x0042 }
            r2.release()
            return r0
        L_0x0040:
            r0 = move-exception
            goto L_0x009a
        L_0x0042:
            r0 = move-exception
            goto L_0x008f
        L_0x0044:
            r4 = 256(0x100, float:3.59E-43)
            if (r0 > r4) goto L_0x004e
            s.e r4 = new s.e     // Catch:{ all -> 0x002e }
            r4.<init>((int) r0)     // Catch:{ all -> 0x002e }
            goto L_0x0055
        L_0x004e:
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ all -> 0x002e }
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r0, r5)     // Catch:{ all -> 0x002e }
        L_0x0055:
            boolean r0 = r3.moveToNext()     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x0069
            r0 = 0
            java.lang.String r0 = r3.getString(r0)     // Catch:{ all -> 0x002e }
            r5 = 1
            java.lang.String r5 = r3.getString(r5)     // Catch:{ all -> 0x002e }
            r4.put(r0, r5)     // Catch:{ all -> 0x002e }
            goto L_0x0055
        L_0x0069:
            boolean r0 = r3.isAfterLast()     // Catch:{ all -> 0x002e }
            if (r0 != 0) goto L_0x007d
            java.lang.String r0 = "Cursor read incomplete (ContentProvider dead?), using default values"
            android.util.Log.w(r1, r0)     // Catch:{ all -> 0x002e }
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x002e }
            r3.close()     // Catch:{ RemoteException -> 0x0042 }
            r2.release()
            return r0
        L_0x007d:
            r3.close()     // Catch:{ RemoteException -> 0x0042 }
            r2.release()
            return r4
        L_0x0084:
            if (r3 == 0) goto L_0x008e
            r3.close()     // Catch:{ all -> 0x008a }
            goto L_0x008e
        L_0x008a:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch:{ RemoteException -> 0x0042 }
        L_0x008e:
            throw r4     // Catch:{ RemoteException -> 0x0042 }
        L_0x008f:
            java.lang.String r3 = "ContentProvider query failed, using default values"
            android.util.Log.w(r1, r3, r0)     // Catch:{ all -> 0x0040 }
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x0040 }
            r2.release()
            return r0
        L_0x009a:
            r2.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2135x2.a():java.lang.Object");
    }

    public void b(int i6, Object obj, K2 k22) {
        V1 v12 = (V1) obj;
        C2026b2 b2Var = (C2026b2) this.f18634r;
        b2Var.Y((i6 << 3) | 2);
        b2Var.Y(v12.b(k22));
        k22.g(v12, b2Var.f18328a);
    }

    public boolean c(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (((B2[]) this.f18634r)[i6].c(cls)) {
                return true;
            }
        }
        return false;
    }

    public void d(int i6, Object obj, K2 k22) {
        C2026b2 b2Var = (C2026b2) this.f18634r;
        b2Var.P(i6, 3);
        k22.g((V1) obj, b2Var.f18328a);
        b2Var.P(i6, 4);
    }

    public J2 f(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            B2 b22 = ((B2[]) this.f18634r)[i6];
            if (b22.c(cls)) {
                return b22.f(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public Object get() {
        f fVar;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        f fVar2;
        BufferedReader bufferedReader;
        Throwable th;
        File file;
        Object obj = Q1.f18208g;
        Context context = (Context) this.f18634r;
        f fVar3 = M1.f18178a;
        if (fVar3 != null) {
            return fVar3;
        }
        synchronized (M1.class) {
            try {
                fVar = M1.f18178a;
                if (fVar == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    e eVar = P1.f18207a;
                    if (!str.equals("eng")) {
                        if (str.equals("userdebug")) {
                        }
                        fVar = a.f2500r;
                        M1.f18178a = fVar;
                    }
                    if (!str2.contains("dev-keys")) {
                        if (str2.contains("test-keys")) {
                        }
                        fVar = a.f2500r;
                        M1.f18178a = fVar;
                    }
                    if (!context.isDeviceProtectedStorage()) {
                        context = context.createDeviceProtectedStorageContext();
                    }
                    Context context2 = context;
                    allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    StrictMode.allowThreadDiskWrites();
                    char c2 = 0;
                    try {
                        File file2 = new File(context2.getDir("phenotype_hermetic", 0), "overrides.txt");
                        if (file2.exists()) {
                            fVar2 = new h(file2);
                        } else {
                            fVar2 = a.f2500r;
                        }
                    } catch (RuntimeException e4) {
                        Log.e("HermeticFileOverrides", "no data dir", e4);
                        fVar2 = a.f2500r;
                    }
                    if (fVar2.b()) {
                        File file3 = (File) fVar2.a();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file3)));
                            j jVar = new j(0);
                            HashMap hashMap = new HashMap();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                String[] split = readLine.split(" ", 3);
                                if (split.length != 3) {
                                    StringBuilder sb = new StringBuilder(readLine.length() + 9);
                                    sb.append("Invalid: ");
                                    sb.append(readLine);
                                    Log.e("HermeticFileOverrides", sb.toString());
                                } else {
                                    String str3 = new String(split[c2]);
                                    String decode = Uri.decode(new String(split[1]));
                                    String str4 = (String) hashMap.get(split[2]);
                                    if (str4 == null) {
                                        String str5 = new String(split[2]);
                                        String decode2 = Uri.decode(str5);
                                        file = file3;
                                        if (decode2.length() < 1024 || decode2 == str5) {
                                            hashMap.put(str5, decode2);
                                        }
                                        str4 = decode2;
                                    } else {
                                        file = file3;
                                    }
                                    j jVar2 = (j) jVar.get(str3);
                                    if (jVar2 == null) {
                                        c2 = 0;
                                        jVar2 = new j(0);
                                        jVar.put(str3, jVar2);
                                    } else {
                                        c2 = 0;
                                    }
                                    jVar2.put(decode, str4);
                                    file3 = file;
                                }
                            }
                            String obj2 = file3.toString();
                            String packageName = context2.getPackageName();
                            StringBuilder sb2 = new StringBuilder(obj2.length() + 28 + String.valueOf(packageName).length());
                            sb2.append("Parsed ");
                            sb2.append(obj2);
                            sb2.append(" for Android package ");
                            sb2.append(packageName);
                            Log.w("HermeticFileOverrides", sb2.toString());
                            J1 j12 = new J1(jVar);
                            bufferedReader.close();
                            fVar = new h(j12);
                        } catch (IOException e6) {
                            throw new RuntimeException(e6);
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    } else {
                        fVar = a.f2500r;
                    }
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    M1.f18178a = fVar;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return fVar;
        throw th;
    }

    public C2135x2(int i6) {
        switch (i6) {
            case 1:
                this.f18634r = new HashMap();
                return;
            default:
                H2 h22 = H2.f18146c;
                C2135x2 x2Var = new C2135x2((Object) new B2[]{C2056h2.f18450s, f18633s});
                Charset charset = C2101q2.f18518a;
                this.f18634r = x2Var;
                return;
        }
    }

    public C2135x2(C2026b2 b2Var) {
        Charset charset = C2101q2.f18518a;
        this.f18634r = b2Var;
        b2Var.f18328a = this;
    }
}
