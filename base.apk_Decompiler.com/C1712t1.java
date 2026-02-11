package com.google.android.gms.internal.ads;

import C3.f;
import L1.m;
import Q1.j;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.internal.measurement.L1;
import com.google.firebase.messaging.u;
import i2.C2338b;
import i2.C2339c;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.t1  reason: case insensitive filesystem */
public final class C1712t1 implements C0876a0, QB, C0959bu, A, F, K, J1, Q1, DB, C0738Gd {

    /* renamed from: A  reason: collision with root package name */
    public static final byte[] f16678A = {-110, -13, -34, 70, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, 58, 55, -29, -108, 95, 83};

    /* renamed from: B  reason: collision with root package name */
    public static final C1712t1 f16679B = new C1712t1(5);

    /* renamed from: C  reason: collision with root package name */
    public static final C1712t1 f16680C = new C1712t1(6);

    /* renamed from: D  reason: collision with root package name */
    public static final C1712t1 f16681D = new C1712t1(8);
    public static final C1712t1 E = new C1712t1(9);

    /* renamed from: s  reason: collision with root package name */
    public static final C1712t1 f16682s = new C1712t1(0);

    /* renamed from: t  reason: collision with root package name */
    public static final C1712t1 f16683t = new C1712t1(0);

    /* renamed from: u  reason: collision with root package name */
    public static final C1712t1 f16684u = new C1712t1(1);

    /* renamed from: v  reason: collision with root package name */
    public static Cipher f16685v;

    /* renamed from: w  reason: collision with root package name */
    public static final Object f16686w = new Object();

    /* renamed from: x  reason: collision with root package name */
    public static final Object f16687x = new Object();

    /* renamed from: y  reason: collision with root package name */
    public static final C1712t1 f16688y = new C1712t1(3);

    /* renamed from: z  reason: collision with root package name */
    public static final byte[] f16689z = {61, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, -64, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, -62, 63, 50, 108, -113, -103, 74};

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16690r;

    public /* synthetic */ C1712t1(int i6) {
        this.f16690r = i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static W3.g m(com.google.android.gms.internal.ads.C3 r8, java.util.Map r9) {
        /*
            java.lang.String r0 = "Content-Type"
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r1.putAll(r9)
            java.util.Map r9 = r8.c()
            r1.putAll(r9)
            java.net.URL r9 = new java.net.URL
            java.lang.String r2 = r8.f9083t
            r9.<init>(r2)
            java.net.URLConnection r2 = r9.openConnection()
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2
            boolean r3 = java.net.HttpURLConnection.getFollowRedirects()
            r2.setInstanceFollowRedirects(r3)
            N.o r3 = r8.f9080C
            int r3 = r3.f3327b
            r2.setConnectTimeout(r3)
            r2.setReadTimeout(r3)
            r3 = 0
            r2.setUseCaches(r3)
            r4 = 1
            r2.setDoInput(r4)
            java.lang.String r9 = r9.getProtocol()
            java.lang.String r5 = "https"
            r5.equals(r9)
            java.lang.String r9 = "application/x-www-form-urlencoded; charset=UTF-8"
            java.util.Set r5 = r1.keySet()     // Catch:{ all -> 0x00d7 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x00d7 }
        L_0x004a:
            boolean r6 = r5.hasNext()     // Catch:{ all -> 0x00d7 }
            if (r6 == 0) goto L_0x0060
            java.lang.Object r6 = r5.next()     // Catch:{ all -> 0x00d7 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x00d7 }
            java.lang.Object r7 = r1.get(r6)     // Catch:{ all -> 0x00d7 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x00d7 }
            r2.setRequestProperty(r6, r7)     // Catch:{ all -> 0x00d7 }
            goto L_0x004a
        L_0x0060:
            int r1 = r8.f9082s     // Catch:{ all -> 0x00d7 }
            if (r1 == 0) goto L_0x008f
            java.lang.String r1 = "POST"
            r2.setRequestMethod(r1)     // Catch:{ all -> 0x00d7 }
            byte[] r8 = r8.k()     // Catch:{ all -> 0x00d7 }
            if (r8 == 0) goto L_0x0094
            r2.setDoOutput(r4)     // Catch:{ all -> 0x00d7 }
            java.util.Map r1 = r2.getRequestProperties()     // Catch:{ all -> 0x00d7 }
            boolean r1 = r1.containsKey(r0)     // Catch:{ all -> 0x00d7 }
            if (r1 != 0) goto L_0x007f
            r2.setRequestProperty(r0, r9)     // Catch:{ all -> 0x00d7 }
        L_0x007f:
            java.io.DataOutputStream r9 = new java.io.DataOutputStream     // Catch:{ all -> 0x00d7 }
            java.io.OutputStream r0 = r2.getOutputStream()     // Catch:{ all -> 0x00d7 }
            r9.<init>(r0)     // Catch:{ all -> 0x00d7 }
            r9.write(r8)     // Catch:{ all -> 0x00d7 }
            r9.close()     // Catch:{ all -> 0x00d7 }
            goto L_0x0094
        L_0x008f:
            java.lang.String r8 = "GET"
            r2.setRequestMethod(r8)     // Catch:{ all -> 0x00d7 }
        L_0x0094:
            int r8 = r2.getResponseCode()     // Catch:{ all -> 0x00d7 }
            r9 = -1
            if (r8 == r9) goto L_0x00d9
            r0 = 100
            if (r8 < r0) goto L_0x00a3
            r0 = 200(0xc8, float:2.8E-43)
            if (r8 < r0) goto L_0x00c5
        L_0x00a3:
            r0 = 204(0xcc, float:2.86E-43)
            if (r8 == r0) goto L_0x00c5
            r0 = 304(0x130, float:4.26E-43)
            if (r8 == r0) goto L_0x00c5
            W3.g r9 = new W3.g     // Catch:{ all -> 0x00c2 }
            java.util.Map r0 = r2.getHeaderFields()     // Catch:{ all -> 0x00c2 }
            java.util.ArrayList r0 = w(r0)     // Catch:{ all -> 0x00c2 }
            int r1 = r2.getContentLength()     // Catch:{ all -> 0x00c2 }
            com.google.android.gms.internal.ads.P3 r3 = new com.google.android.gms.internal.ads.P3     // Catch:{ all -> 0x00c2 }
            r3.<init>(r2)     // Catch:{ all -> 0x00c2 }
            r9.<init>((int) r8, (java.util.ArrayList) r0, (int) r1, (com.google.android.gms.internal.ads.P3) r3)     // Catch:{ all -> 0x00c2 }
            return r9
        L_0x00c2:
            r8 = move-exception
            r3 = r4
            goto L_0x00e1
        L_0x00c5:
            W3.g r0 = new W3.g     // Catch:{ all -> 0x00d7 }
            java.util.Map r1 = r2.getHeaderFields()     // Catch:{ all -> 0x00d7 }
            java.util.ArrayList r1 = w(r1)     // Catch:{ all -> 0x00d7 }
            r4 = 0
            r0.<init>((int) r8, (java.util.ArrayList) r1, (int) r9, (com.google.android.gms.internal.ads.P3) r4)     // Catch:{ all -> 0x00d7 }
            r2.disconnect()
            return r0
        L_0x00d7:
            r8 = move-exception
            goto L_0x00e1
        L_0x00d9:
            java.io.IOException r8 = new java.io.IOException     // Catch:{ all -> 0x00d7 }
            java.lang.String r9 = "Could not retrieve response code from HttpUrlConnection."
            r8.<init>(r9)     // Catch:{ all -> 0x00d7 }
            throw r8     // Catch:{ all -> 0x00d7 }
        L_0x00e1:
            if (r3 != 0) goto L_0x00e6
            r2.disconnect()
        L_0x00e6:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1712t1.m(com.google.android.gms.internal.ads.C3, java.util.Map):W3.g");
    }

    public static final SharedPreferences n(Context context) {
        try {
            return context.getSharedPreferences("google_ads_flags", 0);
        } catch (IllegalStateException e4) {
            j.j("", e4);
            return null;
        }
    }

    public static final C1761u6 o(Context context, C1673s6 s6Var) {
        L1 l12 = new L1(context, 8);
        C1761u6 u6Var = new C1761u6(l12);
        Kq kq = new Kq((Object) l12, (Object) s6Var, (Object) u6Var, 6);
        C0841Vb vb = new C0841Vb(l12, u6Var, 7, false);
        synchronized (l12.f18174t) {
            C1629r6 r6Var = new C1629r6(context, m.f2706B.f2725s.f(), (C2338b) kq, (C2339c) vb);
            l12.f18173s = r6Var;
            r6Var.n();
        }
        return u6Var;
    }

    public static /* bridge */ C1198hC p(Object obj) {
        C1942yB yBVar = (C1942yB) obj;
        C1198hC hCVar = yBVar.zzt;
        if (hCVar != C1198hC.f14393f) {
            return hCVar;
        }
        C1198hC b6 = C1198hC.b();
        yBVar.zzt = b6;
        return b6;
    }

    public static String s(byte[] bArr, byte[] bArr2) {
        byte[] doFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f16686w) {
                y().init(1, secretKeySpec, (SecureRandom) null);
                doFinal = y().doFinal(bArr2);
                iv = y().getIV();
            }
            int length2 = doFinal.length + iv.length;
            ByteBuffer allocate = ByteBuffer.allocate(length2);
            allocate.put(iv).put(doFinal);
            allocate.flip();
            byte[] bArr3 = new byte[length2];
            allocate.get(bArr3);
            return Base64.encodeToString(bArr3, 2);
        } catch (NoSuchAlgorithmException e4) {
            throw new Exception(e4);
        } catch (InvalidKeyException e6) {
            throw new Exception(e6);
        } catch (IllegalBlockSizeException e7) {
            throw new Exception(e7);
        } catch (NoSuchPaddingException e8) {
            throw new Exception(e8);
        } catch (BadPaddingException e9) {
            throw new Exception(e9);
        }
    }

    public static final void u(f fVar, u uVar) {
        File externalStorageDirectory;
        Context context = (Context) uVar.f18910u;
        if (context != null) {
            String str = (String) uVar.f18911v;
            if (!TextUtils.isEmpty(str)) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) uVar.f18909t;
                fVar.f1680a = context;
                fVar.f1685f = str;
                fVar.f1684e = (String) uVar.f18908s;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                fVar.f1687h = atomicBoolean;
                atomicBoolean.set(((Boolean) C1106f8.f14114c.p()).booleanValue());
                if (((AtomicBoolean) fVar.f1687h).get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
                    fVar.f1688i = new File(new File(externalStorageDirectory, "sdk_csi_data.txt").getPath());
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ((LinkedHashMap) fVar.f1682c).put((String) entry.getKey(), (String) entry.getValue());
                }
                C0724Ed.f9481a.execute(new O4(8, (Object) fVar));
                HashMap hashMap = (HashMap) fVar.f1683d;
                K7 k7 = K7.f10520c;
                hashMap.put("action", k7);
                hashMap.put("ad_format", k7);
                hashMap.put("e", K7.f10521d);
                return;
            }
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
    }

    public static boolean v(File file) {
        try {
            X509Certificate[][] j = Ih.j(file.getAbsolutePath());
            if (j.length == 1) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(j[0][0].getEncoded());
                if (Arrays.equals(f16689z, digest) || (!"user".equals(Build.TYPE) && Arrays.equals(f16678A, digest))) {
                    return true;
                }
                return false;
            }
            throw new GeneralSecurityException("APK has more than one signature.");
        } catch (C1495o3 e4) {
            throw new GeneralSecurityException("Package is not signed", e4);
        } catch (IOException | RuntimeException e6) {
            throw new GeneralSecurityException("Failed to verify signatures", e6);
        }
    }

    public static ArrayList w(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String v3Var : (List) entry.getValue()) {
                    arrayList.add(new C1802v3((String) entry.getKey(), v3Var));
                }
            }
        }
        return arrayList;
    }

    public static byte[] x(String str, byte[] bArr) {
        byte[] doFinal;
        int length = bArr.length;
        try {
            byte[] decode = Base64.decode(str, 2);
            if (decode.length == 0) {
                if (str.length() > 0) {
                    throw new IllegalArgumentException("Unable to decode ".concat(str));
                }
            }
            int length2 = decode.length;
            if (length2 > 16) {
                ByteBuffer allocate = ByteBuffer.allocate(length2);
                allocate.put(decode);
                allocate.flip();
                byte[] bArr2 = new byte[16];
                byte[] bArr3 = new byte[(length2 - 16)];
                allocate.get(bArr2);
                allocate.get(bArr3);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                synchronized (f16686w) {
                    y().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                    doFinal = y().doFinal(bArr3);
                }
                return doFinal;
            }
            throw new Exception();
        } catch (NoSuchAlgorithmException e4) {
            throw new Exception(e4);
        } catch (InvalidKeyException e6) {
            throw new Exception(e6);
        } catch (IllegalBlockSizeException e7) {
            throw new Exception(e7);
        } catch (NoSuchPaddingException e8) {
            throw new Exception(e8);
        } catch (BadPaddingException e9) {
            throw new Exception(e9);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new Exception(e10);
        } catch (IllegalArgumentException e11) {
            throw new Exception(e11);
        }
    }

    public static final Cipher y() {
        Cipher cipher;
        synchronized (f16687x) {
            try {
                if (f16685v == null) {
                    f16685v = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f16685v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x004b A[LOOP:0: B:21:0x004b->B:24:0x0058, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean z(int r8, androidx.datastore.preferences.protobuf.C0521k r9, java.lang.Object r10) {
        /*
            int r0 = r9.f7729b
            int r1 = r0 >>> 3
            r0 = r0 & 7
            r2 = 1
            r3 = 0
            r4 = 3
            java.lang.Object r5 = r9.f7732e
            androidx.datastore.preferences.protobuf.j r5 = (androidx.datastore.preferences.protobuf.C0520j) r5
            if (r0 == 0) goto L_0x00a0
            if (r0 == r2) goto L_0x008c
            r6 = 2
            if (r0 == r6) goto L_0x007c
            java.lang.String r6 = "Protocol message end-group tag did not match expected tag."
            if (r0 == r4) goto L_0x0041
            r7 = 4
            if (r0 == r7) goto L_0x0038
            r8 = 5
            if (r0 != r8) goto L_0x0032
            r9.H0(r8)
            int r9 = r5.N()
            int r0 = r1 << 3
            com.google.android.gms.internal.ads.hC r10 = (com.google.android.gms.internal.ads.C1198hC) r10
            r8 = r8 | r0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.c(r8, r9)
            return r2
        L_0x0032:
            com.google.android.gms.internal.ads.HB r8 = new com.google.android.gms.internal.ads.HB
            r8.<init>()
            throw r8
        L_0x0038:
            if (r8 == 0) goto L_0x003b
            return r3
        L_0x003b:
            com.google.android.gms.internal.ads.IB r8 = new com.google.android.gms.internal.ads.IB
            r8.<init>(r6)
            throw r8
        L_0x0041:
            com.google.android.gms.internal.ads.hC r0 = com.google.android.gms.internal.ads.C1198hC.b()
            int r1 = r1 << r4
            int r8 = r8 + r2
            r5 = 100
            if (r8 >= r5) goto L_0x0074
        L_0x004b:
            int r5 = r9.L0()
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r7) goto L_0x005a
            boolean r5 = z(r8, r9, r0)
            if (r5 != 0) goto L_0x004b
        L_0x005a:
            r8 = r1 | 4
            int r9 = r9.f7729b
            if (r8 != r9) goto L_0x006e
            boolean r8 = r0.f14398e
            if (r8 == 0) goto L_0x0066
            r0.f14398e = r3
        L_0x0066:
            com.google.android.gms.internal.ads.hC r10 = (com.google.android.gms.internal.ads.C1198hC) r10
            r8 = r1 | 3
            r10.c(r8, r0)
            return r2
        L_0x006e:
            com.google.android.gms.internal.ads.IB r8 = new com.google.android.gms.internal.ads.IB
            r8.<init>(r6)
            throw r8
        L_0x0074:
            com.google.android.gms.internal.ads.IB r8 = new com.google.android.gms.internal.ads.IB
            java.lang.String r9 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r8.<init>(r9)
            throw r8
        L_0x007c:
            r9.H0(r6)
            com.google.android.gms.internal.ads.hB r8 = r5.Y()
            int r9 = r1 << 3
            com.google.android.gms.internal.ads.hC r10 = (com.google.android.gms.internal.ads.C1198hC) r10
            r9 = r9 | r6
            r10.c(r9, r8)
            return r2
        L_0x008c:
            r9.H0(r2)
            long r8 = r5.T()
            int r0 = r1 << 3
            com.google.android.gms.internal.ads.hC r10 = (com.google.android.gms.internal.ads.C1198hC) r10
            r0 = r0 | r2
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r10.c(r0, r8)
            return r2
        L_0x00a0:
            r9.H0(r3)
            long r8 = r5.U()
            com.google.android.gms.internal.ads.hC r10 = (com.google.android.gms.internal.ads.C1198hC) r10
            int r0 = r1 << 3
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r10.c(r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1712t1.z(int, androidx.datastore.preferences.protobuf.k, java.lang.Object):boolean");
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m34a() {
    }

    public W b() {
        return new M(-9223372036854775807L, 0);
    }

    public C0888aC c(Class cls) {
        Class<C1942yB> cls2 = C1942yB.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (C0888aC) C1942yB.m(cls.asSubclass(cls2)).s(3, (C1942yB) null);
            } catch (Exception e4) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e4);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int e(com.google.android.gms.internal.ads.WG r4) {
        /*
            r3 = this;
            int r0 = r3.f16690r
            switch(r0) {
                case 20: goto L_0x0007;
                default: goto L_0x0005;
            }
        L_0x0005:
            r4 = 1
            return r4
        L_0x0007:
            java.lang.String r4 = r4.f12553m
            if (r4 == 0) goto L_0x0077
            int r0 = r4.hashCode()
            r1 = 1
            r2 = 2
            switch(r0) {
                case -1351681404: goto L_0x0066;
                case -1248334819: goto L_0x005c;
                case -1026075066: goto L_0x0052;
                case -1004728940: goto L_0x0048;
                case 691401887: goto L_0x003e;
                case 822864842: goto L_0x0034;
                case 1157994102: goto L_0x002a;
                case 1668750253: goto L_0x0020;
                case 1693976202: goto L_0x0015;
                default: goto L_0x0014;
            }
        L_0x0014:
            goto L_0x0070
        L_0x0015:
            java.lang.String r0 = "application/ttml+xml"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 8
            goto L_0x0071
        L_0x0020:
            java.lang.String r0 = "application/x-subrip"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 3
            goto L_0x0071
        L_0x002a:
            java.lang.String r0 = "application/vobsub"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 6
            goto L_0x0071
        L_0x0034:
            java.lang.String r0 = "text/x-ssa"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 0
            goto L_0x0071
        L_0x003e:
            java.lang.String r0 = "application/x-quicktime-tx3g"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 4
            goto L_0x0071
        L_0x0048:
            java.lang.String r0 = "text/vtt"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = r1
            goto L_0x0071
        L_0x0052:
            java.lang.String r0 = "application/x-mp4-vtt"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = r2
            goto L_0x0071
        L_0x005c:
            java.lang.String r0 = "application/pgs"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 5
            goto L_0x0071
        L_0x0066:
            java.lang.String r0 = "application/dvbsubs"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0070
            r0 = 7
            goto L_0x0071
        L_0x0070:
            r0 = -1
        L_0x0071:
            switch(r0) {
                case 0: goto L_0x0076;
                case 1: goto L_0x0076;
                case 2: goto L_0x0075;
                case 3: goto L_0x0076;
                case 4: goto L_0x0075;
                case 5: goto L_0x0075;
                case 6: goto L_0x0075;
                case 7: goto L_0x0075;
                case 8: goto L_0x0076;
                default: goto L_0x0074;
            }
        L_0x0074:
            goto L_0x0077
        L_0x0075:
            r1 = r2
        L_0x0076:
            return r1
        L_0x0077:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported MIME type: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1712t1.e(com.google.android.gms.internal.ads.WG):int");
    }

    public boolean f(Class cls) {
        return C1942yB.class.isAssignableFrom(cls);
    }

    public long h(E e4) {
        return -1;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.R1 i(com.google.android.gms.internal.ads.WG r3) {
        /*
            r2 = this;
            int r0 = r2.f16690r
            switch(r0) {
                case 20: goto L_0x000d;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "This SubtitleParser.Factory doesn't support any formats."
            r3.<init>(r0)
            throw r3
        L_0x000d:
            java.lang.String r0 = r3.f12553m
            if (r0 == 0) goto L_0x00b7
            int r1 = r0.hashCode()
            switch(r1) {
                case -1351681404: goto L_0x006a;
                case -1248334819: goto L_0x0060;
                case -1026075066: goto L_0x0056;
                case -1004728940: goto L_0x004c;
                case 691401887: goto L_0x0042;
                case 822864842: goto L_0x0038;
                case 1157994102: goto L_0x002e;
                case 1668750253: goto L_0x0024;
                case 1693976202: goto L_0x0019;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x0074
        L_0x0019:
            java.lang.String r1 = "application/ttml+xml"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 8
            goto L_0x0075
        L_0x0024:
            java.lang.String r1 = "application/x-subrip"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 3
            goto L_0x0075
        L_0x002e:
            java.lang.String r1 = "application/vobsub"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 6
            goto L_0x0075
        L_0x0038:
            java.lang.String r1 = "text/x-ssa"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 0
            goto L_0x0075
        L_0x0042:
            java.lang.String r1 = "application/x-quicktime-tx3g"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 4
            goto L_0x0075
        L_0x004c:
            java.lang.String r1 = "text/vtt"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 1
            goto L_0x0075
        L_0x0056:
            java.lang.String r1 = "application/x-mp4-vtt"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 2
            goto L_0x0075
        L_0x0060:
            java.lang.String r1 = "application/pgs"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 5
            goto L_0x0075
        L_0x006a:
            java.lang.String r1 = "application/dvbsubs"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 7
            goto L_0x0075
        L_0x0074:
            r1 = -1
        L_0x0075:
            java.util.List r3 = r3.f12556p
            switch(r1) {
                case 0: goto L_0x00b0;
                case 1: goto L_0x00a9;
                case 2: goto L_0x00a2;
                case 3: goto L_0x009c;
                case 4: goto L_0x0096;
                case 5: goto L_0x008e;
                case 6: goto L_0x0088;
                case 7: goto L_0x0081;
                case 8: goto L_0x007b;
                default: goto L_0x007a;
            }
        L_0x007a:
            goto L_0x00b7
        L_0x007b:
            com.google.android.gms.internal.ads.o2 r3 = new com.google.android.gms.internal.ads.o2
            r3.<init>()
            goto L_0x00b6
        L_0x0081:
            com.google.android.gms.internal.ads.c2 r0 = new com.google.android.gms.internal.ads.c2
            r0.<init>(r3)
        L_0x0086:
            r3 = r0
            goto L_0x00b6
        L_0x0088:
            com.google.firebase.messaging.u r0 = new com.google.firebase.messaging.u
            r0.<init>((java.util.List) r3)
            goto L_0x0086
        L_0x008e:
            com.google.android.gms.internal.ads.cd r3 = new com.google.android.gms.internal.ads.cd
            r0 = 12
            r3.<init>((int) r0)
            goto L_0x00b6
        L_0x0096:
            com.google.android.gms.internal.ads.r2 r0 = new com.google.android.gms.internal.ads.r2
            r0.<init>(r3)
            goto L_0x0086
        L_0x009c:
            com.google.android.gms.internal.ads.j2 r3 = new com.google.android.gms.internal.ads.j2
            r3.<init>()
            goto L_0x00b6
        L_0x00a2:
            com.google.android.gms.internal.ads.S r3 = new com.google.android.gms.internal.ads.S
            r0 = 1
            r3.<init>(r0)
            goto L_0x00b6
        L_0x00a9:
            com.google.android.gms.internal.ads.Xi r3 = new com.google.android.gms.internal.ads.Xi
            r0 = 3
            r3.<init>((int) r0)
            goto L_0x00b6
        L_0x00b0:
            com.google.android.gms.internal.ads.f2 r0 = new com.google.android.gms.internal.ads.f2
            r0.<init>(r3)
            goto L_0x0086
        L_0x00b6:
            return r3
        L_0x00b7:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported MIME type: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1712t1.i(com.google.android.gms.internal.ads.WG):com.google.android.gms.internal.ads.R1");
    }

    public boolean j(WG wg) {
        switch (this.f16690r) {
            case 20:
                String str = wg.f12553m;
                if (Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml")) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    public void q() {
        switch (this.f16690r) {
            case 14:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    public C0965c0 r(int i6, int i7) {
        switch (this.f16690r) {
            case 14:
                throw new UnsupportedOperationException();
            default:
                return new H();
        }
    }

    public void t(W w6) {
        switch (this.f16690r) {
            case 14:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    public C1712t1(C1712t1 t1Var) {
        this.f16690r = 23;
    }

    public Object a() {
        int i6 = C1185h.f14348a;
        try {
            Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            Object invoke = cls.getMethod("build", new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]);
            if (invoke != null) {
                return (C0717Dd) invoke;
            }
            throw null;
        } catch (Exception e4) {
            throw new IllegalStateException(e4);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public Constructor m33a() {
        Class<I> cls = I.class;
        switch (this.f16690r) {
            case 12:
                int[] iArr = G.f9689t;
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke((Object) null, new Object[0]))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(cls).getConstructor(new Class[]{Integer.TYPE});
                }
                return null;
            default:
                int[] iArr2 = G.f9689t;
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(cls).getConstructor(new Class[0]);
        }
    }

    private final void k() {
    }

    private final void l(W w6) {
    }

    public void d(long j) {
    }

    public long g(long j) {
        return j;
    }
}
