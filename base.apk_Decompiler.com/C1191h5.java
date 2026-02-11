package com.google.android.gms.internal.ads;

import J1.b;
import M1.r;
import O4.C0262d;
import android.content.Context;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import dalvik.system.DexClassLoader;
import f2.f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.h5  reason: case insensitive filesystem */
public final class C1191h5 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14368a;

    /* renamed from: b  reason: collision with root package name */
    public ExecutorService f14369b;

    /* renamed from: c  reason: collision with root package name */
    public DexClassLoader f14370c;

    /* renamed from: d  reason: collision with root package name */
    public C1712t1 f14371d;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f14372e;

    /* renamed from: f  reason: collision with root package name */
    public volatile b f14373f = null;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14374g;

    /* renamed from: h  reason: collision with root package name */
    public volatile C1627r4 f14375h = null;

    /* renamed from: i  reason: collision with root package name */
    public Future f14376i = null;
    public X4 j;

    /* renamed from: k  reason: collision with root package name */
    public Q4 f14377k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f14378l;

    /* renamed from: m  reason: collision with root package name */
    public final HashMap f14379m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f14380n;

    /* renamed from: o  reason: collision with root package name */
    public final C1015d5 f14381o;

    public C1191h5(Context context) {
        boolean z3 = false;
        this.f14378l = false;
        this.f14380n = false;
        Context applicationContext = context.getApplicationContext();
        this.f14374g = applicationContext != null ? true : z3;
        context = applicationContext != null ? applicationContext : context;
        this.f14368a = context;
        this.f14379m = new HashMap();
        if (this.f14381o == null) {
            this.f14381o = new C1015d5(context);
        }
    }

    public static C1191h5 c(Context context, boolean z3, X4 x42) {
        boolean z6;
        File cacheDir;
        File file;
        boolean z7;
        C1191h5 h5Var = new C1191h5(context);
        Context context2 = h5Var.f14368a;
        try {
            ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(new C1103f5());
            h5Var.f14369b = newCachedThreadPool;
            if (z3) {
                newCachedThreadPool.submit(new C1147g5(h5Var, 0));
            }
            h5Var.f14369b.execute(new C1147g5(h5Var, 1));
            try {
                f fVar = f.f19415b;
                fVar.getClass();
                f.a(context2);
                if (fVar.c(context2, f.f19414a) == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                h5Var.f14378l = z7;
            } catch (Throwable unused) {
            }
            if (x42 != null) {
                h5Var.j = x42;
            } else if (h5Var.f14378l) {
                h5Var.f14376i = h5Var.f14369b.submit(new C0262d((Object) h5Var, 0, 3));
            }
            char[] cArr = C1277j5.f14660a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                if (((Boolean) r.f3035d.f3038c.a(H7.f10089p3)).booleanValue()) {
                    throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");
                }
            }
            h5Var.f14371d = new C1712t1(2);
            byte[] decode = Base64.decode("MWAiRDeVF6UfoWYe6LlMfSer8Q54SxkytcvJAKQdKpk=", 2);
            if (decode.length == 0) {
                throw new IllegalArgumentException("Unable to decode ".concat("MWAiRDeVF6UfoWYe6LlMfSer8Q54SxkytcvJAKQdKpk="));
            } else if (decode.length == 32) {
                ByteBuffer wrap = ByteBuffer.wrap(decode, 4, 16);
                byte[] bArr = new byte[16];
                wrap.get(bArr);
                for (int i6 = 0; i6 < 16; i6++) {
                    bArr[i6] = (byte) (bArr[i6] ^ 68);
                }
                h5Var.f14372e = bArr;
                cacheDir = context2.getCacheDir();
                if (cacheDir == null) {
                    cacheDir = context2.getDir("dex", 0);
                    if (cacheDir == null) {
                        throw new Exception();
                    }
                }
                file = new File(String.format("%s/%s.jar", new Object[]{cacheDir, "1731536186208"}));
                if (!file.exists()) {
                    C1712t1 t1Var = h5Var.f14371d;
                    byte[] bArr2 = h5Var.f14372e;
                    t1Var.getClass();
                    byte[] x6 = C1712t1.x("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", bArr2);
                    file.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    if (Build.VERSION.SDK_INT >= 33) {
                        file.setReadOnly();
                    }
                    fileOutputStream.write(x6, 0, x6.length);
                    fileOutputStream.close();
                }
                h5Var.g(cacheDir);
                h5Var.f14370c = new DexClassLoader(file.getAbsolutePath(), cacheDir.getAbsolutePath(), (String) null, context2.getClassLoader());
                h(file);
                h5Var.f(cacheDir);
                h(new File(String.format("%s/%s.dex", new Object[]{cacheDir, "1731536186208"})));
                h5Var.f14377k = new Q4(h5Var);
                h5Var.f14380n = true;
                return h5Var;
            } else {
                throw new Exception();
            }
        } catch (SecurityException e4) {
            throw new Exception(e4);
        } catch (FileNotFoundException e6) {
            throw new Exception(e6);
        } catch (IOException e7) {
            throw new Exception(e7);
        } catch (Y4 e8) {
            throw new Exception(e8);
        } catch (NullPointerException e9) {
            throw new Exception(e9);
        } catch (IllegalArgumentException e10) {
            throw new Exception(e10);
        } catch (Y4 e11) {
            throw new Exception(e11);
        } catch (C0970c5 unused2) {
        } catch (Throwable th) {
            h(file);
            h5Var.f(cacheDir);
            h(new File(String.format("%s/%s.dex", new Object[]{cacheDir, "1731536186208"})));
            throw th;
        }
    }

    public static final void h(File file) {
        if (!file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Log.d("h5", "File " + absolutePath + " not found. No need for deletion");
            return;
        }
        file.delete();
    }

    public final int a() {
        if (this.f14377k == null) {
            return Integer.MIN_VALUE;
        }
        ConditionVariable conditionVariable = Q4.f11478c;
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (Q4.f11480e == null) {
                synchronized (Q4.class) {
                    if (Q4.f11480e == null) {
                        Q4.f11480e = new Random();
                    }
                }
            }
            return Q4.f11480e.nextInt();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final C1627r4 b() {
        X4 x42 = this.j;
        if (x42 == null) {
            return this.f14375h;
        }
        Gw gw = (Gw) x42.f12678s;
        if (gw == null || !gw.isDone()) {
            return C1627r4.k0();
        }
        try {
            return (C1627r4) ((Gw) this.j.f12678s).get();
        } catch (InterruptedException | ExecutionException unused) {
            return C1627r4.k0();
        }
    }

    public final Method d(String str, String str2) {
        C1936y5 y5Var = (C1936y5) this.f14379m.get(new Pair(str, str2));
        if (y5Var == null) {
            return null;
        }
        if (y5Var.f17705d != null) {
            return y5Var.f17705d;
        }
        try {
            if (!y5Var.f17707f.await(2, TimeUnit.SECONDS)) {
                return null;
            }
            return y5Var.f17705d;
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public final void e(String str, String str2, Class... clsArr) {
        Pair pair = new Pair(str, str2);
        HashMap hashMap = this.f14379m;
        if (!hashMap.containsKey(pair)) {
            hashMap.put(pair, new C1936y5(this, str, str2, clsArr));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:19|20|21|22|23|24|25|27) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x00bf */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d6 A[SYNTHETIC, Splitter:B:39:0x00d6] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00db A[SYNTHETIC, Splitter:B:43:0x00db] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00e5 A[SYNTHETIC, Splitter:B:51:0x00e5] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ea A[SYNTHETIC, Splitter:B:55:0x00ea] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.io.File r10) {
        /*
            r9 = this;
            java.lang.String r0 = "test"
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "1731536186208"
            java.lang.Object[] r3 = new java.lang.Object[]{r10, r2}
            java.lang.String r4 = "%s/%s.tmp"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r1.<init>(r3)
            boolean r3 = r1.exists()
            if (r3 == 0) goto L_0x001b
            goto L_0x00f0
        L_0x001b:
            java.io.File r3 = new java.io.File
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r2}
            java.lang.String r4 = "%s/%s.dex"
            java.lang.String r10 = java.lang.String.format(r4, r10)
            r3.<init>(r10)
            boolean r10 = r3.exists()
            if (r10 == 0) goto L_0x00f0
            long r4 = r3.length()
            r6 = 0
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 <= 0) goto L_0x00f0
            int r10 = (int) r4
            byte[] r10 = new byte[r10]
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e2, all -> 0x00d1 }
            r5.<init>(r3)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e2, all -> 0x00d1 }
            int r6 = r5.read(r10)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            if (r6 > 0) goto L_0x0050
            r5.close()     // Catch:{ IOException -> 0x004c }
        L_0x004c:
            h(r3)
            return
        L_0x0050:
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r6.print(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r6.print(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            java.io.PrintStream r6 = java.lang.System.out     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r6.print(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.t4 r0 = com.google.android.gms.internal.ads.C1759u4.w()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            java.lang.String r6 = android.os.Build.VERSION.SDK     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            byte[] r6 = r6.getBytes()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.hB r7 = com.google.android.gms.internal.ads.C1283jB.f14671s     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            int r7 = r6.length     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r8 = 0
            com.google.android.gms.internal.ads.hB r6 = com.google.android.gms.internal.ads.C1283jB.v(r6, r8, r7)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r0.h(r6)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            byte[] r2 = r2.getBytes()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            int r6 = r2.length     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.hB r2 = com.google.android.gms.internal.ads.C1283jB.v(r2, r8, r6)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r0.i(r2)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.t1 r2 = r9.f14371d     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            byte[] r6 = r9.f14372e     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r2.getClass()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            java.lang.String r10 = com.google.android.gms.internal.ads.C1712t1.s(r6, r10)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            byte[] r10 = r10.getBytes()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            int r2 = r10.length     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.hB r2 = com.google.android.gms.internal.ads.C1283jB.v(r10, r8, r2)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r0.f(r2)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            byte[] r10 = com.google.android.gms.internal.ads.G4.c(r10)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            int r2 = r10.length     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.hB r10 = com.google.android.gms.internal.ads.C1283jB.v(r10, r8, r2)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r0.g(r10)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r1.createNewFile()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            r10.<init>(r1)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00cf, all -> 0x00cb }
            com.google.android.gms.internal.ads.yB r0 = r0.b()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00c9, all -> 0x00c6 }
            com.google.android.gms.internal.ads.u4 r0 = (com.google.android.gms.internal.ads.C1759u4) r0     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00c9, all -> 0x00c6 }
            byte[] r0 = r0.d()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00c9, all -> 0x00c6 }
            int r1 = r0.length     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00c9, all -> 0x00c6 }
            r10.write(r0, r8, r1)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00c9, all -> 0x00c6 }
            r10.close()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00c9, all -> 0x00c6 }
            r5.close()     // Catch:{ IOException -> 0x00bf }
        L_0x00bf:
            r10.close()     // Catch:{ IOException -> 0x00c2 }
        L_0x00c2:
            h(r3)
            return
        L_0x00c6:
            r0 = move-exception
        L_0x00c7:
            r4 = r5
            goto L_0x00d4
        L_0x00c9:
            r4 = r5
            goto L_0x00e3
        L_0x00cb:
            r10 = move-exception
            r0 = r10
            r10 = r4
            goto L_0x00c7
        L_0x00cf:
            r10 = r4
            goto L_0x00c9
        L_0x00d1:
            r10 = move-exception
            r0 = r10
            r10 = r4
        L_0x00d4:
            if (r4 == 0) goto L_0x00d9
            r4.close()     // Catch:{ IOException -> 0x00d9 }
        L_0x00d9:
            if (r10 == 0) goto L_0x00de
            r10.close()     // Catch:{ IOException -> 0x00de }
        L_0x00de:
            h(r3)
            throw r0
        L_0x00e2:
            r10 = r4
        L_0x00e3:
            if (r4 == 0) goto L_0x00e8
            r4.close()     // Catch:{ IOException -> 0x00e8 }
        L_0x00e8:
            if (r10 == 0) goto L_0x00ed
            r10.close()     // Catch:{ IOException -> 0x00ed }
        L_0x00ed:
            h(r3)
        L_0x00f0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1191h5.f(java.io.File):void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:31|32|33|34|35|36|37|71) */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e6, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x00d1 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:46:0x00e0 */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[ExcHandler: Y4 | IOException | NoSuchAlgorithmException (unused java.lang.Throwable), SYNTHETIC, Splitter:B:13:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00eb A[SYNTHETIC, Splitter:B:53:0x00eb] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00f0 A[SYNTHETIC, Splitter:B:57:0x00f0] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00f7 A[SYNTHETIC, Splitter:B:64:0x00f7] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00fc A[SYNTHETIC, Splitter:B:68:0x00fc] */
    /* JADX WARNING: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.io.File r8) {
        /*
            r7 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "1731536186208"
            java.lang.Object[] r2 = new java.lang.Object[]{r8, r1}
            java.lang.String r3 = "%s/%s.tmp"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L_0x0019
            goto L_0x00ff
        L_0x0019:
            java.io.File r2 = new java.io.File
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r1}
            java.lang.String r3 = "%s/%s.dex"
            java.lang.String r8 = java.lang.String.format(r3, r8)
            r2.<init>(r8)
            boolean r8 = r2.exists()
            if (r8 != 0) goto L_0x00ff
            r8 = 0
            long r3 = r0.length()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00f4, all -> 0x003d }
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 > 0) goto L_0x0040
            h(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00f4, all -> 0x003d }
            return
        L_0x003d:
            r0 = move-exception
            goto L_0x00e8
        L_0x0040:
            int r3 = (int) r3     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00f4, all -> 0x003d }
            byte[] r3 = new byte[r3]     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00f4, all -> 0x003d }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00f4, all -> 0x003d }
            r4.<init>(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00f4, all -> 0x003d }
            int r5 = r4.read(r3)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            if (r5 > 0) goto L_0x005f
            java.lang.String r1 = "h5"
            java.lang.String r2 = "Cannot read the cache data."
            android.util.Log.d(r1, r2)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            h(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
        L_0x0058:
            r4.close()     // Catch:{ IOException -> 0x00ff }
            return
        L_0x005c:
            r0 = move-exception
            goto L_0x00e4
        L_0x005f:
            com.google.android.gms.internal.ads.rB r5 = com.google.android.gms.internal.ads.C1634rB.a()     // Catch:{ NullPointerException -> 0x00e0, Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, Y4 | IOException | NoSuchAlgorithmException -> 0x00e6 }
            com.google.android.gms.internal.ads.u4 r3 = com.google.android.gms.internal.ads.C1759u4.x(r3, r5)     // Catch:{ NullPointerException -> 0x00e0, Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, Y4 | IOException | NoSuchAlgorithmException -> 0x00e6 }
            java.lang.String r5 = new java.lang.String     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            com.google.android.gms.internal.ads.jB r6 = r3.B()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r6 = r6.b()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            r5.<init>(r6)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            boolean r1 = r1.equals(r5)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            if (r1 == 0) goto L_0x00db
            com.google.android.gms.internal.ads.jB r1 = r3.z()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r1 = r1.b()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            com.google.android.gms.internal.ads.jB r5 = r3.y()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r5 = r5.b()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r5 = com.google.android.gms.internal.ads.G4.c(r5)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            boolean r1 = java.util.Arrays.equals(r1, r5)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            if (r1 == 0) goto L_0x00db
            com.google.android.gms.internal.ads.jB r1 = r3.A()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r1 = r1.b()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            java.lang.String r5 = android.os.Build.VERSION.SDK     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r5 = r5.getBytes()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            boolean r1 = java.util.Arrays.equals(r1, r5)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            if (r1 != 0) goto L_0x00a9
            goto L_0x00db
        L_0x00a9:
            com.google.android.gms.internal.ads.t1 r0 = r7.f14371d     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r1 = r7.f14372e     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            java.lang.String r5 = new java.lang.String     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            com.google.android.gms.internal.ads.jB r3 = r3.y()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r3 = r3.b()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            r5.<init>(r3)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            r0.getClass()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            byte[] r0 = com.google.android.gms.internal.ads.C1712t1.x(r5, r1)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            r2.createNewFile()     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            r1.<init>(r2)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            int r8 = r0.length     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00d9, all -> 0x00d5 }
            r2 = 0
            r1.write(r0, r2, r8)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00d9, all -> 0x00d5 }
            r4.close()     // Catch:{ IOException -> 0x00d1 }
        L_0x00d1:
            r1.close()     // Catch:{ IOException -> 0x00d4 }
        L_0x00d4:
            return
        L_0x00d5:
            r8 = move-exception
            r0 = r8
        L_0x00d7:
            r8 = r4
            goto L_0x00e9
        L_0x00d9:
            r8 = r4
            goto L_0x00f5
        L_0x00db:
            h(r0)     // Catch:{ Y4 | IOException | NoSuchAlgorithmException -> 0x00e6, all -> 0x005c }
            goto L_0x0058
        L_0x00e0:
            r4.close()     // Catch:{ IOException -> 0x00ff }
            goto L_0x00ff
        L_0x00e4:
            r1 = r8
            goto L_0x00d7
        L_0x00e6:
            r1 = r8
            goto L_0x00d9
        L_0x00e8:
            r1 = r8
        L_0x00e9:
            if (r8 == 0) goto L_0x00ee
            r8.close()     // Catch:{ IOException -> 0x00ee }
        L_0x00ee:
            if (r1 == 0) goto L_0x00f3
            r1.close()     // Catch:{ IOException -> 0x00f3 }
        L_0x00f3:
            throw r0
        L_0x00f4:
            r1 = r8
        L_0x00f5:
            if (r8 == 0) goto L_0x00fa
            r8.close()     // Catch:{ IOException -> 0x00fa }
        L_0x00fa:
            if (r1 == 0) goto L_0x00ff
            r1.close()     // Catch:{ IOException -> 0x00ff }
        L_0x00ff:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1191h5.g(java.io.File):void");
    }
}
