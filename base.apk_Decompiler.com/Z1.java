package B2;

import N0.h;
import N3.W;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.C2045f1;
import com.google.android.gms.internal.measurement.C2050g1;
import com.google.android.gms.internal.measurement.C2060i1;
import com.google.android.gms.internal.measurement.C2065j1;
import com.google.android.gms.internal.measurement.C2080m1;
import com.google.android.gms.internal.measurement.C2085n1;
import com.google.android.gms.internal.measurement.C2087n3;
import com.google.android.gms.internal.measurement.C2090o1;
import com.google.android.gms.internal.measurement.C2092o3;
import com.google.android.gms.internal.measurement.C2110s2;
import com.google.android.gms.internal.measurement.C2124v1;
import com.google.android.gms.internal.measurement.C2129w1;
import com.google.android.gms.internal.measurement.C2134x1;
import com.google.android.gms.internal.measurement.E0;
import com.google.android.gms.internal.measurement.F0;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.Q0;
import com.google.android.gms.internal.measurement.T0;
import com.google.android.gms.internal.measurement.U;
import i2.y;
import i4.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.C2399a;
import o2.C2503b;
import s2.e;

public final class Z1 implements L0 {

    /* renamed from: b0  reason: collision with root package name */
    public static volatile Z1 f921b0;

    /* renamed from: A  reason: collision with root package name */
    public final W1 f922A;

    /* renamed from: B  reason: collision with root package name */
    public C0053n0 f923B;

    /* renamed from: C  reason: collision with root package name */
    public final C0088z0 f924C;

    /* renamed from: D  reason: collision with root package name */
    public final AtomicBoolean f925D = new AtomicBoolean(false);
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public long f926F;

    /* renamed from: G  reason: collision with root package name */
    public ArrayList f927G;

    /* renamed from: H  reason: collision with root package name */
    public final LinkedList f928H = new LinkedList();
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public int f929J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f930K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f931L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f932M;

    /* renamed from: N  reason: collision with root package name */
    public FileLock f933N;

    /* renamed from: O  reason: collision with root package name */
    public FileChannel f934O;

    /* renamed from: P  reason: collision with root package name */
    public ArrayList f935P;

    /* renamed from: Q  reason: collision with root package name */
    public ArrayList f936Q;

    /* renamed from: R  reason: collision with root package name */
    public long f937R;

    /* renamed from: S  reason: collision with root package name */
    public final HashMap f938S;

    /* renamed from: T  reason: collision with root package name */
    public final HashMap f939T;
    public final HashMap U;

    /* renamed from: V  reason: collision with root package name */
    public final HashMap f940V = new HashMap();

    /* renamed from: W  reason: collision with root package name */
    public C0057o1 f941W;

    /* renamed from: X  reason: collision with root package name */
    public String f942X;

    /* renamed from: Y  reason: collision with root package name */
    public I1 f943Y;

    /* renamed from: Z  reason: collision with root package name */
    public long f944Z;

    /* renamed from: a0  reason: collision with root package name */
    public final c f945a0 = new c(this);

    /* renamed from: r  reason: collision with root package name */
    public final C0064r0 f946r;

    /* renamed from: s  reason: collision with root package name */
    public final C0023d0 f947s;

    /* renamed from: t  reason: collision with root package name */
    public C0055o f948t;

    /* renamed from: u  reason: collision with root package name */
    public C0032g0 f949u;

    /* renamed from: v  reason: collision with root package name */
    public P1 f950v;

    /* renamed from: w  reason: collision with root package name */
    public C0019c f951w;

    /* renamed from: x  reason: collision with root package name */
    public final C0023d0 f952x;

    /* renamed from: y  reason: collision with root package name */
    public C0023d0 f953y;

    /* renamed from: z  reason: collision with root package name */
    public E1 f954z;

    /* JADX WARNING: type inference failed for: r0v7, types: [B2.W1, B2.Q1] */
    public Z1(a2 a2Var) {
        this.f924C = C0088z0.r(a2Var.f967a, (U) null, (Long) null);
        this.f937R = -1;
        this.f922A = new Q1(this);
        C0023d0 d0Var = new C0023d0(this, 2);
        d0Var.t();
        this.f952x = d0Var;
        C0023d0 d0Var2 = new C0023d0(this, 0);
        d0Var2.t();
        this.f947s = d0Var2;
        C0064r0 r0Var = new C0064r0(this);
        r0Var.t();
        this.f946r = r0Var;
        this.f938S = new HashMap();
        this.f939T = new HashMap();
        this.U = new HashMap();
        c().A(new C0026e0(this, a2Var));
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [B2.a2, java.lang.Object] */
    public static Z1 B(Service service) {
        y.h(service);
        y.h(service.getApplicationContext());
        if (f921b0 == null) {
            synchronized (Z1.class) {
                try {
                    if (f921b0 == null) {
                        ? obj = new Object();
                        y.h(service);
                        Context applicationContext = service.getApplicationContext();
                        y.h(applicationContext);
                        obj.f967a = applicationContext;
                        f921b0 = new Z1(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f921b0;
    }

    public static final void C(C2045f1 f1Var, String str) {
        List h6 = f1Var.h();
        for (int i6 = 0; i6 < h6.size(); i6++) {
            if (str.equals(((C2065j1) h6.get(i6)).q())) {
                f1Var.b();
                ((C2050g1) f1Var.f18457s).E(i6);
                return;
            }
        }
    }

    public static String K(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (!((List) entry.getValue()).isEmpty()) {
                    return (String) ((List) entry.getValue()).get(0);
                }
                return null;
            }
        }
        return null;
    }

    public static final boolean Q(h2 h2Var) {
        if (!TextUtils.isEmpty(h2Var.f1143s)) {
            return true;
        }
        return false;
    }

    public static final void R(C2085n1 n1Var) {
        n1Var.b();
        ((C2090o1) n1Var.f18457s).h0(Long.MAX_VALUE);
        n1Var.b();
        ((C2090o1) n1Var.f18457s).i0(Long.MIN_VALUE);
        for (int i6 = 0; i6 < n1Var.V(); i6++) {
            C2050g1 T12 = ((C2090o1) n1Var.f18457s).T1(i6);
            if (T12.u() < ((C2090o1) n1Var.f18457s).a2()) {
                long u6 = T12.u();
                n1Var.b();
                ((C2090o1) n1Var.f18457s).h0(u6);
            }
            if (T12.u() > ((C2090o1) n1Var.f18457s).c2()) {
                long u7 = T12.u();
                n1Var.b();
                ((C2090o1) n1Var.f18457s).i0(u7);
            }
        }
    }

    public static final void S(U1 u12) {
        if (u12 == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!u12.f863u) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(u12.getClass())));
        }
    }

    public static final Boolean T(h2 h2Var) {
        Boolean bool = h2Var.f1128G;
        String str = h2Var.f1140T;
        if (!TextUtils.isEmpty(str)) {
            int ordinal = ((M0) h.w(str).f3354r).ordinal();
            if (ordinal == 0 || ordinal == 1) {
                return null;
            }
            if (ordinal == 2) {
                return Boolean.TRUE;
            }
            if (ordinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    public static final void c0(C2045f1 f1Var, int i6, String str) {
        List h6 = f1Var.h();
        int i7 = 0;
        while (i7 < h6.size()) {
            if (!"_err".equals(((C2065j1) h6.get(i7)).q())) {
                i7++;
            } else {
                return;
            }
        }
        C2060i1 B6 = C2065j1.B();
        B6.h("_err");
        B6.j((long) i6);
        C2060i1 B7 = C2065j1.B();
        B7.h("_ev");
        B7.i(str);
        f1Var.j((C2065j1) B6.e());
        f1Var.j((C2065j1) B7.e());
    }

    public final void A() {
        c().r();
        k0();
        if (!this.E) {
            this.E = true;
            c().r();
            FileLock fileLock = this.f933N;
            C0088z0 z0Var = this.f924C;
            if (fileLock == null || !fileLock.isValid()) {
                ((C0088z0) this.f948t.f768s).getClass();
                try {
                    FileChannel channel = new RandomAccessFile(new File(new File(z0Var.f1409r.getFilesDir(), "google_app_measurement.db").getPath()), "rw").getChannel();
                    this.f934O = channel;
                    FileLock tryLock = channel.tryLock();
                    this.f933N = tryLock;
                    if (tryLock != null) {
                        a().f906F.f("Storage concurrent access okay");
                    } else {
                        a().f910x.f("Storage concurrent data access panic");
                        return;
                    }
                } catch (FileNotFoundException e4) {
                    a().f910x.g("Failed to acquire storage lock", e4);
                    return;
                } catch (IOException e6) {
                    a().f910x.g("Failed to access storage lock file", e6);
                    return;
                } catch (OverlappingFileLockException e7) {
                    a().f902A.g("Storage lock already acquired", e7);
                    return;
                }
            } else {
                a().f906F.f("Storage concurrent access okay");
            }
            FileChannel fileChannel = this.f934O;
            c().r();
            int i6 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                a().f910x.f("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i6 = allocate.getInt();
                    } else if (read != -1) {
                        a().f902A.g("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e8) {
                    a().f910x.g("Failed to read from channel", e8);
                }
            }
            P q6 = z0Var.q();
            q6.s();
            int i7 = q6.f812w;
            c().r();
            if (i6 > i7) {
                Z a6 = a();
                a6.f910x.h(Integer.valueOf(i6), Integer.valueOf(i7), "Panic: can't downgrade version. Previous, current version");
            } else if (i6 < i7) {
                FileChannel fileChannel2 = this.f934O;
                c().r();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    a().f910x.f("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(i7);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            a().f910x.g("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        Z a7 = a();
                        a7.f906F.h(Integer.valueOf(i6), Integer.valueOf(i7), "Storage version upgraded. Previous, current version");
                        return;
                    } catch (IOException e9) {
                        a().f910x.g("Failed to write to channel", e9);
                    }
                }
                Z a8 = a();
                a8.f910x.h(Integer.valueOf(i6), Integer.valueOf(i7), "Storage version upgrade failed. Previous, current version");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int D(java.lang.String r6, i4.c r7) {
        /*
            r5 = this;
            B2.r0 r0 = r5.f946r
            com.google.android.gms.internal.measurement.F0 r1 = r0.M(r6)
            B2.O0 r2 = B2.O0.AD_PERSONALIZATION
            r3 = 1
            if (r1 != 0) goto L_0x0011
            B2.i r6 = B2.C0037i.FAILSAFE
            r7.n(r2, r6)
            return r3
        L_0x0011:
            B2.o r1 = r5.f948t
            S(r1)
            B2.f0 r1 = r1.v0(r6)
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = r1.s()
            N0.h r1 = N0.h.w(r1)
            B2.M0 r4 = B2.M0.POLICY
            java.lang.Object r1 = r1.f3354r
            B2.M0 r1 = (B2.M0) r1
            if (r1 != r4) goto L_0x003e
            B2.M0 r1 = r0.v(r6, r2)
            B2.M0 r4 = B2.M0.UNINITIALIZED
            if (r1 == r4) goto L_0x003e
            B2.i r6 = B2.C0037i.REMOTE_ENFORCED_DEFAULT
            r7.n(r2, r6)
            B2.M0 r6 = B2.M0.GRANTED
            if (r1 != r6) goto L_0x004b
            goto L_0x0049
        L_0x003e:
            B2.i r1 = B2.C0037i.REMOTE_DEFAULT
            r7.n(r2, r1)
            boolean r6 = r0.L(r6, r2)
            if (r6 == 0) goto L_0x004b
        L_0x0049:
            r6 = 0
            return r6
        L_0x004b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.D(java.lang.String, i4.c):int");
    }

    public final HashMap E(C2050g1 g1Var) {
        Serializable G6;
        HashMap hashMap = new HashMap();
        i0();
        HashMap hashMap2 = new HashMap();
        for (C2065j1 j1Var : g1Var.p()) {
            if (j1Var.q().startsWith("gad_") && (G6 = C0023d0.G(j1Var)) != null) {
                hashMap2.put(j1Var.q(), G6);
            }
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            hashMap.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return hashMap;
    }

    public final void F() {
        c().r();
        if (!this.f928H.isEmpty()) {
            if (this.f943Y == null) {
                this.f943Y = new I1(this, (L0) this.f924C);
            }
            if (this.f943Y.f1284c == 0) {
                e().getClass();
                long max = Math.max(0, ((long) ((Integer) H.f650B0.a((Object) null)).intValue()) - (SystemClock.elapsedRealtime() - this.f944Z));
                Z a6 = a();
                a6.f906F.g("Scheduling notify next app runnable, delay in ms", Long.valueOf(max));
                if (this.f943Y == null) {
                    this.f943Y = new I1(this, (L0) this.f924C);
                }
                this.f943Y.b(max);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:284:0x0955, code lost:
        if (((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).G0() < r1.d0().z(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), B2.H.f725l0)) goto L_0x0ae1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0957, code lost:
        r8 = r1.d0().z(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), B2.H.f750y0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x0969, code lost:
        r9 = r1.f928H;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0971, code lost:
        if (r8 <= 0) goto L_0x0a49;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:?, code lost:
        r18 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x0997, code lost:
        if (r1.f0().x0(r1.g(), ((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), false, false, false, true).f1194g <= ((long) r8)) goto L_0x09b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0999, code lost:
        r1 = com.google.android.gms.internal.measurement.C2065j1.B();
        r1.h("_tnr");
        r1.j(1);
        r6.j((com.google.android.gms.internal.measurement.C2065j1) r1.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x09c4, code lost:
        if (d0().B(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), B2.H.f679R0) == false) goto L_0x09e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x09c6, code lost:
        r1 = j0().i0();
        r2 = com.google.android.gms.internal.measurement.C2065j1.B();
        r2.h("_tu");
        r2.i(r1);
        r6.j((com.google.android.gms.internal.measurement.C2065j1) r2.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x09e2, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x09e3, code lost:
        r2 = com.google.android.gms.internal.measurement.C2065j1.B();
        r2.h("_tr");
        r2.j(1);
        r6.j((com.google.android.gms.internal.measurement.C2065j1) r2.e());
        r1 = i0().S(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), r7, r6, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0a08, code lost:
        if (r1 == null) goto L_0x0ae3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0a0a, code lost:
        a().y().h(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), r1.f800r, "Generated trigger URI. appId, uri");
        f0().X(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0a3a, code lost:
        if (r9.contains(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p()) != false) goto L_0x0ae3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0a3c, code lost:
        r9.add(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0a49, code lost:
        r18 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x0a5d, code lost:
        if (d0().B(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), B2.H.f679R0) == false) goto L_0x0a7b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x0a5f, code lost:
        r1 = j0().i0();
        r2 = com.google.android.gms.internal.measurement.C2065j1.B();
        r2.h("_tu");
        r2.i(r1);
        r6.j((com.google.android.gms.internal.measurement.C2065j1) r2.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x0a7b, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x0a7c, code lost:
        r2 = com.google.android.gms.internal.measurement.C2065j1.B();
        r2.h("_tr");
        r2.j(1);
        r6.j((com.google.android.gms.internal.measurement.C2065j1) r2.e());
        r1 = i0().S(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), r7, r6, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x0aa1, code lost:
        if (r1 == null) goto L_0x0ae3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x0aa3, code lost:
        a().y().h(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), r1.f800r, "Generated trigger URI. appId, uri");
        f0().X(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p(), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0ad3, code lost:
        if (r9.contains(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p()) != false) goto L_0x0ae3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x0ad5, code lost:
        r9.add(((com.google.android.gms.internal.measurement.C2090o1) r14.f1171s).p());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x0ae1, code lost:
        r18 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x0ae3, code lost:
        r7.W(r4, (com.google.android.gms.internal.measurement.C2050g1) r6.e());
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x03c2 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x03e9 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x03f9 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0418 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0433 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x04fd A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0541 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x059a A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x06bd A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:357:0x0c68 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:368:0x0caf A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:371:0x0cd7 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:470:0x02c7 A[EDGE_INSN: B:470:0x02c7->B:86:0x02c7 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x01a2 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0225 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x025d A[SYNTHETIC, Splitter:B:78:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02f7 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0354 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0358 A[Catch:{ NumberFormatException -> 0x0c28, all -> 0x011b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean G(java.lang.String r48, long r49) {
        /*
            r47 = this;
            r1 = r47
            r0 = -1
            java.lang.String r3 = "1"
            java.lang.String r4 = "_ai"
            java.lang.String r5 = "purchase"
            java.lang.String r6 = "items"
            B2.o r7 = r1.f0()
            r7.f0()
            B2.j0 r14 = new B2.j0     // Catch:{ all -> 0x011b }
            r14.<init>(r1)     // Catch:{ all -> 0x011b }
            B2.o r8 = r1.f0()     // Catch:{ all -> 0x011b }
            long r12 = r1.f937R     // Catch:{ all -> 0x011b }
            r9 = r48
            r10 = r49
            r8.d0(r9, r10, r12, r14)     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r14.f1173u     // Catch:{ all -> 0x011b }
            java.util.ArrayList r7 = (java.util.ArrayList) r7     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x0030
            boolean r7 = r7.isEmpty()     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x0033
        L_0x0030:
            r4 = 0
            goto L_0x1006
        L_0x0033:
            java.lang.Object r7 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r7 = (com.google.android.gms.internal.measurement.C2090o1) r7     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r7 = r7.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.n1 r7 = (com.google.android.gms.internal.measurement.C2085n1) r7     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r9 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9     // Catch:{ all -> 0x011b }
            r9.a0()     // Catch:{ all -> 0x011b }
            r2 = r0
            r9 = r2
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 1
        L_0x0052:
            java.lang.Object r8 = r14.f1173u     // Catch:{ all -> 0x011b }
            java.util.ArrayList r8 = (java.util.ArrayList) r8     // Catch:{ all -> 0x011b }
            int r8 = r8.size()     // Catch:{ all -> 0x011b }
            r50 = r11
            java.lang.String r11 = "_et"
            r18 = r12
            java.lang.String r12 = "_fr"
            r19 = r15
            java.lang.String r15 = "_e"
            r20 = r13
            B2.z0 r13 = r1.f924C
            r21 = r13
            java.lang.String r13 = "_c"
            r22 = r6
            r23 = r7
            if (r10 >= r8) goto L_0x06e5
            java.lang.Object r8 = r14.f1173u     // Catch:{ all -> 0x011b }
            java.util.ArrayList r8 = (java.util.ArrayList) r8     // Catch:{ all -> 0x011b }
            java.lang.Object r8 = r8.get(r10)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r8 = (com.google.android.gms.internal.measurement.C2050g1) r8     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r8 = r8.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r8 = (com.google.android.gms.internal.measurement.C2045f1) r8     // Catch:{ all -> 0x011b }
            B2.r0 r6 = r1.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r7 = (com.google.android.gms.internal.measurement.C2090o1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.p()     // Catch:{ all -> 0x011b }
            r26 = r10
            java.lang.String r10 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.G(r7, r10)     // Catch:{ all -> 0x011b }
            java.lang.String r7 = "_err"
            if (r6 == 0) goto L_0x0134
            B2.Z r6 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r6 = r6.w()     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "Dropping blocked raw event. appId"
            java.lang.Object r11 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r11 = (com.google.android.gms.internal.measurement.C2090o1) r11     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r11.p()     // Catch:{ all -> 0x011b }
            B2.Y r11 = B2.Z.z(r11)     // Catch:{ all -> 0x011b }
            B2.T r12 = r21.m()     // Catch:{ all -> 0x011b }
            java.lang.String r13 = r8.l()     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r12.a(r13)     // Catch:{ all -> 0x011b }
            r6.h(r11, r12, r10)     // Catch:{ all -> 0x011b }
            B2.r0 r6 = r1.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            java.lang.String r11 = "measurement.upload.blacklist_internal"
            java.lang.String r6 = r6.b(r10, r11)     // Catch:{ all -> 0x011b }
            boolean r6 = r3.equals(r6)     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x011e
            B2.r0 r6 = r1.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            java.lang.String r11 = "measurement.upload.blacklist_public"
            java.lang.String r6 = r6.b(r10, r11)     // Catch:{ all -> 0x011b }
            boolean r6 = r3.equals(r6)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x00f4
            goto L_0x011e
        L_0x00f4:
            java.lang.String r6 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r6 = r7.equals(r6)     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x011e
            r1.j0()     // Catch:{ all -> 0x011b }
            i4.c r6 = r1.f945a0     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r7 = (com.google.android.gms.internal.measurement.C2090o1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r28 = r7.p()     // Catch:{ all -> 0x011b }
            java.lang.String r30 = "_ev"
            java.lang.String r31 = r8.l()     // Catch:{ all -> 0x011b }
            r32 = 0
            r29 = 11
            r27 = r6
            B2.f2.H(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x011b }
            goto L_0x011e
        L_0x011b:
            r0 = move-exception
            goto L_0x1016
        L_0x011e:
            r11 = r50
            r27 = r3
            r30 = r4
            r31 = r5
            r15 = r19
            r10 = r22
            r7 = r23
            r4 = r26
        L_0x012e:
            r12 = r18
            r13 = r20
            goto L_0x06d9
        L_0x0134:
            java.lang.String r6 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r10 = r6.equals(r5)     // Catch:{ all -> 0x011b }
            r27 = r3
            java.lang.String r3 = "ecommerce_purchase"
            r28 = r10
            java.lang.String r10 = "_iap"
            if (r28 != 0) goto L_0x0156
            boolean r28 = r6.equals(r10)     // Catch:{ all -> 0x011b }
            if (r28 != 0) goto L_0x0156
            boolean r6 = r6.equals(r3)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0153
            goto L_0x0156
        L_0x0153:
            r28 = r9
            goto L_0x0190
        L_0x0156:
            com.google.android.gms.internal.measurement.i1 r6 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r28 = r9
            java.lang.String r9 = "_ct"
            r6.h(r9)     // Catch:{ all -> 0x011b }
            if (r18 != 0) goto L_0x0180
            java.lang.Object r9 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.p()     // Catch:{ all -> 0x011b }
            boolean r18 = r1.P(r9, r5)     // Catch:{ all -> 0x011b }
            if (r18 == 0) goto L_0x0180
            boolean r10 = r1.P(r9, r10)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0180
            boolean r3 = r1.P(r9, r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0180
            java.lang.String r3 = "new"
            goto L_0x0182
        L_0x0180:
            java.lang.String r3 = "returning"
        L_0x0182:
            r6.i(r3)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C2065j1) r3     // Catch:{ all -> 0x011b }
            r8.j(r3)     // Catch:{ all -> 0x011b }
            r18 = r17
        L_0x0190:
            java.lang.String r3 = r8.l()     // Catch:{ all -> 0x011b }
            java.lang.String[] r6 = B2.Q0.f827c     // Catch:{ all -> 0x011b }
            java.lang.String[] r9 = B2.Q0.f825a     // Catch:{ all -> 0x011b }
            java.lang.String r6 = B2.Q0.g(r4, r6, r9)     // Catch:{ all -> 0x011b }
            boolean r3 = r3.equals(r6)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x020f
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            r3.F(r4)     // Catch:{ all -> 0x011b }
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.y()     // Catch:{ all -> 0x011b }
            java.lang.String r6 = "Renaming ad_impression to _ai"
            r3.f(r6)     // Catch:{ all -> 0x011b }
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.B()     // Catch:{ all -> 0x011b }
            r6 = 5
            boolean r3 = android.util.Log.isLoggable(r3, r6)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x020f
            r3 = 0
        L_0x01c9:
            com.google.android.gms.internal.measurement.j2 r6 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r6 = (com.google.android.gms.internal.measurement.C2050g1) r6     // Catch:{ all -> 0x011b }
            int r6 = r6.q()     // Catch:{ all -> 0x011b }
            if (r3 >= r6) goto L_0x020f
            java.lang.String r6 = "ad_platform"
            com.google.android.gms.internal.measurement.j1 r9 = r8.i(r3)     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.equals(r9)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x020c
            com.google.android.gms.internal.measurement.j1 r6 = r8.i(r3)     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.s()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x020c
            java.lang.String r6 = "admob"
            com.google.android.gms.internal.measurement.j1 r9 = r8.i(r3)     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.s()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.equalsIgnoreCase(r9)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x020c
            B2.Z r6 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r6 = r6.f904C     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "AdMob ad impression logged from app. Potentially duplicative."
            r6.f(r9)     // Catch:{ all -> 0x011b }
        L_0x020c:
            int r3 = r3 + 1
            goto L_0x01c9
        L_0x020f:
            B2.r0 r3 = r1.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r3.H(r6, r9)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x0241
            r1.i0()     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r8.l()     // Catch:{ all -> 0x011b }
            i2.y.e(r6)     // Catch:{ all -> 0x011b }
            int r9 = r6.hashCode()     // Catch:{ all -> 0x011b }
            r10 = 95027(0x17333, float:1.33161E-40)
            if (r9 == r10) goto L_0x0239
            goto L_0x0247
        L_0x0239:
            java.lang.String r9 = "_ui"
            boolean r6 = r6.equals(r9)
            if (r6 == 0) goto L_0x0247
        L_0x0241:
            r29 = r3
            r6 = 0
            r9 = 0
            r10 = 0
            goto L_0x024f
        L_0x0247:
            r30 = r4
            r31 = r5
            r29 = 0
            goto L_0x0431
        L_0x024f:
            com.google.android.gms.internal.measurement.j2 r3 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            int r3 = r3.q()     // Catch:{ all -> 0x011b }
            r30 = r4
            java.lang.String r4 = "_r"
            if (r6 >= r3) goto L_0x02c7
            com.google.android.gms.internal.measurement.j1 r3 = r8.i(r6)     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.q()     // Catch:{ all -> 0x011b }
            boolean r3 = r13.equals(r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x028f
            com.google.android.gms.internal.measurement.j1 r3 = r8.i(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r3 = r3.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C2060i1) r3     // Catch:{ all -> 0x011b }
            r31 = r5
            r4 = 1
            r3.j(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r3.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C2065j1) r3     // Catch:{ all -> 0x011b }
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r4 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r4 = (com.google.android.gms.internal.measurement.C2050g1) r4     // Catch:{ all -> 0x011b }
            r4.A(r6, r3)     // Catch:{ all -> 0x011b }
            r9 = r17
            goto L_0x02c0
        L_0x028f:
            r31 = r5
            com.google.android.gms.internal.measurement.j1 r3 = r8.i(r6)     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.q()     // Catch:{ all -> 0x011b }
            boolean r3 = r4.equals(r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x02c0
            com.google.android.gms.internal.measurement.j1 r3 = r8.i(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r3 = r3.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C2060i1) r3     // Catch:{ all -> 0x011b }
            r4 = 1
            r3.j(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r3.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C2065j1) r3     // Catch:{ all -> 0x011b }
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r4 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r4 = (com.google.android.gms.internal.measurement.C2050g1) r4     // Catch:{ all -> 0x011b }
            r4.A(r6, r3)     // Catch:{ all -> 0x011b }
            r10 = r17
        L_0x02c0:
            int r6 = r6 + 1
            r4 = r30
            r5 = r31
            goto L_0x024f
        L_0x02c7:
            r31 = r5
            if (r9 != 0) goto L_0x02f5
            if (r29 == 0) goto L_0x02f5
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.y()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Marking event as conversion"
            B2.T r6 = r21.m()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r8.l()     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.a(r9)     // Catch:{ all -> 0x011b }
            r3.g(r5, r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r3 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r3.h(r13)     // Catch:{ all -> 0x011b }
            r5 = 1
            r3.j(r5)     // Catch:{ all -> 0x011b }
            r8.k(r3)     // Catch:{ all -> 0x011b }
        L_0x02f5:
            if (r10 != 0) goto L_0x031f
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.y()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Marking event as real-time"
            B2.T r6 = r21.m()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r8.l()     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.a(r9)     // Catch:{ all -> 0x011b }
            r3.g(r5, r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r3 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r3.h(r4)     // Catch:{ all -> 0x011b }
            r5 = 1
            r3.j(r5)     // Catch:{ all -> 0x011b }
            r8.k(r3)     // Catch:{ all -> 0x011b }
        L_0x031f:
            B2.o r32 = r1.f0()     // Catch:{ all -> 0x011b }
            long r33 = r1.g()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r35 = r3.p()     // Catch:{ all -> 0x011b }
            r36 = 0
            r37 = 1
            r38 = 0
            r39 = 0
            B2.k r3 = r32.x0(r33, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x011b }
            long r5 = r3.f1192e     // Catch:{ all -> 0x011b }
            B2.h r3 = r1.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r9 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.p()     // Catch:{ all -> 0x011b }
            B2.G r10 = B2.H.f731p     // Catch:{ all -> 0x011b }
            int r3 = r3.z(r9, r10)     // Catch:{ all -> 0x011b }
            long r9 = (long) r3     // Catch:{ all -> 0x011b }
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 <= 0) goto L_0x0358
            C(r8, r4)     // Catch:{ all -> 0x011b }
            goto L_0x035a
        L_0x0358:
            r20 = r17
        L_0x035a:
            java.lang.String r3 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r3 = B2.f2.o0(r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0431
            if (r29 == 0) goto L_0x0431
            B2.o r32 = r1.f0()     // Catch:{ all -> 0x011b }
            long r33 = r1.g()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r35 = r3.p()     // Catch:{ all -> 0x011b }
            r36 = 1
            r37 = 0
            r38 = 0
            r39 = 0
            B2.k r3 = r32.x0(r33, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x011b }
            long r3 = r3.f1190c     // Catch:{ all -> 0x011b }
            B2.h r5 = r1.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            B2.G r9 = B2.H.f729o     // Catch:{ all -> 0x011b }
            int r5 = r5.z(r6, r9)     // Catch:{ all -> 0x011b }
            long r5 = (long) r5     // Catch:{ all -> 0x011b }
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x0431
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.w()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Too many conversions. Not logging as conversion. appId"
            java.lang.Object r5 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            B2.Y r5 = B2.Z.z(r5)     // Catch:{ all -> 0x011b }
            r3.g(r4, r5)     // Catch:{ all -> 0x011b }
            r6 = r0
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x03b8:
            com.google.android.gms.internal.measurement.j2 r9 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r9 = (com.google.android.gms.internal.measurement.C2050g1) r9     // Catch:{ all -> 0x011b }
            int r9 = r9.q()     // Catch:{ all -> 0x011b }
            if (r4 >= r9) goto L_0x03e7
            com.google.android.gms.internal.measurement.j1 r9 = r8.i(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r10 = r13.equals(r10)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x03d8
            com.google.android.gms.internal.measurement.i2 r3 = r9.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C2060i1) r3     // Catch:{ all -> 0x011b }
            r6 = r4
            goto L_0x03e4
        L_0x03d8:
            java.lang.String r9 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r9 = r7.equals(r9)     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x03e4
            r5 = r17
        L_0x03e4:
            int r4 = r4 + 1
            goto L_0x03b8
        L_0x03e7:
            if (r5 == 0) goto L_0x03f7
            if (r3 == 0) goto L_0x03f6
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            r3.E(r6)     // Catch:{ all -> 0x011b }
            goto L_0x0431
        L_0x03f6:
            r3 = 0
        L_0x03f7:
            if (r3 == 0) goto L_0x0418
            com.google.android.gms.internal.measurement.i2 r3 = r3.clone()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C2060i1) r3     // Catch:{ all -> 0x011b }
            r3.h(r7)     // Catch:{ all -> 0x011b }
            r4 = 10
            r3.j(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r3.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C2065j1) r3     // Catch:{ all -> 0x011b }
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r4 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r4 = (com.google.android.gms.internal.measurement.C2050g1) r4     // Catch:{ all -> 0x011b }
            r4.A(r6, r3)     // Catch:{ all -> 0x011b }
            goto L_0x0431
        L_0x0418:
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.v()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Did not find conversion parameter. appId"
            java.lang.Object r5 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            B2.Y r5 = B2.Z.z(r5)     // Catch:{ all -> 0x011b }
            r3.g(r4, r5)     // Catch:{ all -> 0x011b }
        L_0x0431:
            if (r29 == 0) goto L_0x04f1
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x011b }
            java.util.List r4 = r8.h()     // Catch:{ all -> 0x011b }
            r3.<init>(r4)     // Catch:{ all -> 0x011b }
            r5 = r0
            r6 = r5
            r4 = 0
        L_0x043f:
            int r7 = r3.size()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "currency"
            java.lang.String r10 = "value"
            if (r4 >= r7) goto L_0x046f
            java.lang.Object r7 = r3.get(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r7 = (com.google.android.gms.internal.measurement.C2065j1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.q()     // Catch:{ all -> 0x011b }
            boolean r7 = r10.equals(r7)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x045b
            r5 = r4
            goto L_0x046c
        L_0x045b:
            java.lang.Object r7 = r3.get(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r7 = (com.google.android.gms.internal.measurement.C2065j1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.q()     // Catch:{ all -> 0x011b }
            boolean r7 = r9.equals(r7)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x046c
            r6 = r4
        L_0x046c:
            int r4 = r4 + 1
            goto L_0x043f
        L_0x046f:
            if (r5 != r0) goto L_0x0473
            goto L_0x04f1
        L_0x0473:
            java.lang.Object r4 = r3.get(r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r4 = (com.google.android.gms.internal.measurement.C2065j1) r4     // Catch:{ all -> 0x011b }
            boolean r4 = r4.t()     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x04a9
            java.lang.Object r4 = r3.get(r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r4 = (com.google.android.gms.internal.measurement.C2065j1) r4     // Catch:{ all -> 0x011b }
            boolean r4 = r4.x()     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x04a9
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.f904C     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Value must be specified with a numeric type."
            r3.f(r4)     // Catch:{ all -> 0x011b }
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            r3.E(r5)     // Catch:{ all -> 0x011b }
            C(r8, r13)     // Catch:{ all -> 0x011b }
            r3 = 18
            c0(r8, r3, r10)     // Catch:{ all -> 0x011b }
            goto L_0x04f1
        L_0x04a9:
            if (r6 != r0) goto L_0x04ac
            goto L_0x04d4
        L_0x04ac:
            java.lang.Object r3 = r3.get(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C2065j1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.s()     // Catch:{ all -> 0x011b }
            int r4 = r3.length()     // Catch:{ all -> 0x011b }
            r6 = 3
            if (r4 != r6) goto L_0x04d4
            r4 = 0
        L_0x04be:
            int r6 = r3.length()     // Catch:{ all -> 0x011b }
            if (r4 >= r6) goto L_0x04f1
            int r6 = r3.codePointAt(r4)     // Catch:{ all -> 0x011b }
            boolean r7 = java.lang.Character.isLetter(r6)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x04d4
            int r6 = java.lang.Character.charCount(r6)     // Catch:{ all -> 0x011b }
            int r4 = r4 + r6
            goto L_0x04be
        L_0x04d4:
            B2.Z r3 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r3 = r3.f904C     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter."
            r3.f(r4)     // Catch:{ all -> 0x011b }
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            r3.E(r5)     // Catch:{ all -> 0x011b }
            C(r8, r13)     // Catch:{ all -> 0x011b }
            r3 = 19
            c0(r8, r3, r9)     // Catch:{ all -> 0x011b }
        L_0x04f1:
            java.lang.String r3 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r15.equals(r3)     // Catch:{ all -> 0x011b }
            r4 = 1000(0x3e8, double:4.94E-321)
            if (r3 == 0) goto L_0x0541
            r1.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = B2.C0023d0.z(r3, r12)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x053c
            if (r16 == 0) goto L_0x0536
            long r6 = r16.m()     // Catch:{ all -> 0x011b }
            long r9 = r8.m()     // Catch:{ all -> 0x011b }
            long r6 = r6 - r9
            long r6 = java.lang.Math.abs(r6)     // Catch:{ all -> 0x011b }
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x0536
            com.google.android.gms.internal.measurement.i2 r3 = r16.clone()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r3 = (com.google.android.gms.internal.measurement.C2045f1) r3     // Catch:{ all -> 0x011b }
            boolean r4 = r1.I(r8, r3)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0536
            r7 = r23
            r7.X(r2, r3)     // Catch:{ all -> 0x011b }
            r9 = r28
        L_0x0532:
            r15 = 0
            r16 = 0
            goto L_0x0590
        L_0x0536:
            r7 = r23
            r9 = r50
            r15 = r8
            goto L_0x0590
        L_0x053c:
            r7 = r23
        L_0x053e:
            r4 = r28
            goto L_0x058e
        L_0x0541:
            r7 = r23
            java.lang.String r3 = "_vs"
            java.lang.String r6 = r8.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r3.equals(r6)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x053e
            r1.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = B2.C0023d0.z(r3, r11)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x053e
            if (r19 == 0) goto L_0x0584
            long r9 = r19.m()     // Catch:{ all -> 0x011b }
            long r11 = r8.m()     // Catch:{ all -> 0x011b }
            long r9 = r9 - r11
            long r9 = java.lang.Math.abs(r9)     // Catch:{ all -> 0x011b }
            int r3 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x0584
            com.google.android.gms.internal.measurement.i2 r3 = r19.clone()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r3 = (com.google.android.gms.internal.measurement.C2045f1) r3     // Catch:{ all -> 0x011b }
            boolean r4 = r1.I(r3, r8)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0584
            r4 = r28
            r7.X(r4, r3)     // Catch:{ all -> 0x011b }
            r9 = r4
            goto L_0x0532
        L_0x0584:
            r4 = r28
            r2 = r50
            r9 = r4
            r16 = r8
        L_0x058b:
            r15 = r19
            goto L_0x0590
        L_0x058e:
            r9 = r4
            goto L_0x058b
        L_0x0590:
            com.google.android.gms.internal.measurement.j2 r3 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            int r3 = r3.q()     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x06bd
            r1.i0()     // Catch:{ all -> 0x011b }
            java.util.List r3 = r8.h()     // Catch:{ all -> 0x011b }
            android.os.Bundle r3 = B2.C0023d0.y(r3)     // Catch:{ all -> 0x011b }
            r4 = 0
        L_0x05a6:
            com.google.android.gms.internal.measurement.j2 r5 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r5 = (com.google.android.gms.internal.measurement.C2050g1) r5     // Catch:{ all -> 0x011b }
            int r5 = r5.q()     // Catch:{ all -> 0x011b }
            if (r4 >= r5) goto L_0x0664
            com.google.android.gms.internal.measurement.j1 r5 = r8.i(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r5.q()     // Catch:{ all -> 0x011b }
            r10 = r22
            boolean r6 = r6.equals(r10)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0639
            java.util.List r6 = r5.z()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0639
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            java.util.List r5 = r5.z()     // Catch:{ all -> 0x011b }
            int r11 = r5.size()     // Catch:{ all -> 0x011b }
            android.os.Bundle[] r11 = new android.os.Bundle[r11]     // Catch:{ all -> 0x011b }
            r12 = 0
        L_0x05dd:
            int r13 = r5.size()     // Catch:{ all -> 0x011b }
            if (r12 >= r13) goto L_0x0631
            java.lang.Object r13 = r5.get(r12)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r13 = (com.google.android.gms.internal.measurement.C2065j1) r13     // Catch:{ all -> 0x011b }
            r1.i0()     // Catch:{ all -> 0x011b }
            java.util.List r19 = r13.z()     // Catch:{ all -> 0x011b }
            r21 = r2
            android.os.Bundle r2 = B2.C0023d0.y(r19)     // Catch:{ all -> 0x011b }
            java.util.List r13 = r13.z()     // Catch:{ all -> 0x011b }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ all -> 0x011b }
        L_0x05fe:
            boolean r19 = r13.hasNext()     // Catch:{ all -> 0x011b }
            if (r19 == 0) goto L_0x0622
            java.lang.Object r19 = r13.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r19 = (com.google.android.gms.internal.measurement.C2065j1) r19     // Catch:{ all -> 0x011b }
            r22 = r4
            java.lang.String r4 = r8.l()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r19 = r19.i()     // Catch:{ all -> 0x011b }
            r23 = r5
            r5 = r19
            com.google.android.gms.internal.measurement.i1 r5 = (com.google.android.gms.internal.measurement.C2060i1) r5     // Catch:{ all -> 0x011b }
            r1.w(r4, r5, r2, r6)     // Catch:{ all -> 0x011b }
            r4 = r22
            r5 = r23
            goto L_0x05fe
        L_0x0622:
            r22 = r4
            r23 = r5
            r11[r12] = r2     // Catch:{ all -> 0x011b }
            int r12 = r12 + 1
            r2 = r21
            r4 = r22
            r5 = r23
            goto L_0x05dd
        L_0x0631:
            r21 = r2
            r22 = r4
            r3.putParcelableArray(r10, r11)     // Catch:{ all -> 0x011b }
            goto L_0x065c
        L_0x0639:
            r21 = r2
            r22 = r4
            java.lang.String r2 = r5.q()     // Catch:{ all -> 0x011b }
            boolean r2 = r2.equals(r10)     // Catch:{ all -> 0x011b }
            if (r2 != 0) goto L_0x065c
            java.lang.String r2 = r8.l()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r4 = r5.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r4 = (com.google.android.gms.internal.measurement.C2060i1) r4     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            r1.w(r2, r4, r3, r5)     // Catch:{ all -> 0x011b }
        L_0x065c:
            int r4 = r22 + 1
            r22 = r10
            r2 = r21
            goto L_0x05a6
        L_0x0664:
            r21 = r2
            r10 = r22
            r8.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r8.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r2 = (com.google.android.gms.internal.measurement.C2050g1) r2     // Catch:{ all -> 0x011b }
            r2.D()     // Catch:{ all -> 0x011b }
            B2.d0 r2 = r1.i0()     // Catch:{ all -> 0x011b }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x011b }
            r4.<init>()     // Catch:{ all -> 0x011b }
            java.util.Set r5 = r3.keySet()     // Catch:{ all -> 0x011b }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x011b }
        L_0x0683:
            boolean r6 = r5.hasNext()     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x06a9
            java.lang.Object r6 = r5.next()     // Catch:{ all -> 0x011b }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r11 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r11.h(r6)     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r3.get(r6)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0683
            r2.R(r11, r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r6 = r11.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r6 = (com.google.android.gms.internal.measurement.C2065j1) r6     // Catch:{ all -> 0x011b }
            r4.add(r6)     // Catch:{ all -> 0x011b }
            goto L_0x0683
        L_0x06a9:
            java.util.Iterator r2 = r4.iterator()     // Catch:{ all -> 0x011b }
        L_0x06ad:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x06c1
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r3 = (com.google.android.gms.internal.measurement.C2065j1) r3     // Catch:{ all -> 0x011b }
            r8.j(r3)     // Catch:{ all -> 0x011b }
            goto L_0x06ad
        L_0x06bd:
            r21 = r2
            r10 = r22
        L_0x06c1:
            java.lang.Object r2 = r14.f1173u     // Catch:{ all -> 0x011b }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r8.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            r4 = r26
            r2.set(r4, r3)     // Catch:{ all -> 0x011b }
            r7.Y(r8)     // Catch:{ all -> 0x011b }
            int r11 = r50 + 1
            r2 = r21
            goto L_0x012e
        L_0x06d9:
            int r3 = r4 + 1
            r6 = r10
            r4 = r30
            r5 = r31
            r10 = r3
            r3 = r27
            goto L_0x0052
        L_0x06e5:
            r7 = r23
            r2 = 0
            r5 = r50
            r8 = r2
            r4 = 0
        L_0x06ed:
            if (r4 >= r5) goto L_0x073c
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r6 = r6.T1(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r6.s()     // Catch:{ all -> 0x011b }
            boolean r10 = r15.equals(r10)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0710
            r1.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r10 = B2.C0023d0.z(r6, r12)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0710
            r7.Z(r4)     // Catch:{ all -> 0x011b }
            int r5 = r5 + r0
            int r4 = r4 + r0
            goto L_0x0739
        L_0x0710:
            r1.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r6 = B2.C0023d0.z(r6, r11)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0739
            boolean r10 = r6.t()     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0728
            long r18 = r6.u()     // Catch:{ all -> 0x011b }
            java.lang.Long r6 = java.lang.Long.valueOf(r18)     // Catch:{ all -> 0x011b }
            goto L_0x0729
        L_0x0728:
            r6 = 0
        L_0x0729:
            if (r6 == 0) goto L_0x0739
            long r18 = r6.longValue()     // Catch:{ all -> 0x011b }
            int r10 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            if (r10 <= 0) goto L_0x0739
            long r18 = r6.longValue()     // Catch:{ all -> 0x011b }
            long r8 = r8 + r18
        L_0x0739:
            int r4 = r4 + 1
            goto L_0x06ed
        L_0x073c:
            r4 = 0
            r1.H(r7, r8, r4)     // Catch:{ all -> 0x011b }
            java.util.List r0 = r7.U()     // Catch:{ all -> 0x011b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x011b }
        L_0x0748:
            boolean r4 = r0.hasNext()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "_se"
            if (r4 == 0) goto L_0x076d
            java.lang.Object r4 = r0.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r4 = (com.google.android.gms.internal.measurement.C2050g1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r6 = "_s"
            java.lang.String r4 = r4.s()     // Catch:{ all -> 0x011b }
            boolean r4 = r6.equals(r4)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0748
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r7.o()     // Catch:{ all -> 0x011b }
            r0.l0(r4, r5)     // Catch:{ all -> 0x011b }
        L_0x076d:
            java.lang.String r0 = "_sid"
            int r0 = B2.C0023d0.f0(r7, r0)     // Catch:{ all -> 0x011b }
            if (r0 < 0) goto L_0x077b
            r4 = r17
            r1.H(r7, r8, r4)     // Catch:{ all -> 0x011b }
            goto L_0x07a4
        L_0x077b:
            int r0 = B2.C0023d0.f0(r7, r5)     // Catch:{ all -> 0x011b }
            if (r0 < 0) goto L_0x07a4
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r4 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4     // Catch:{ all -> 0x011b }
            r4.e0(r0)     // Catch:{ all -> 0x011b }
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r0 = r0.v()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Session engagement user property is in the bundle without session ID. appId"
            java.lang.Object r5 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            B2.Y r5 = B2.Z.z(r5)     // Catch:{ all -> 0x011b }
            r0.g(r4, r5)     // Catch:{ all -> 0x011b }
        L_0x07a4:
            java.lang.Object r0 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            java.lang.String r0 = r0.p()     // Catch:{ all -> 0x011b }
            B2.v0 r4 = r1.c()     // Catch:{ all -> 0x011b }
            r4.r()     // Catch:{ all -> 0x011b }
            r1.k0()     // Catch:{ all -> 0x011b }
            B2.o r4 = r1.f0()     // Catch:{ all -> 0x011b }
            B2.f0 r4 = r4.v0(r0)     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x07d2
            B2.Z r4 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r4 = r4.v()     // Catch:{ all -> 0x011b }
            B2.Y r0 = B2.Z.z(r0)     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Cannot fix consent fields without appInfo. appId"
            r4.g(r5, r0)     // Catch:{ all -> 0x011b }
            goto L_0x07d5
        L_0x07d2:
            r1.m(r4, r7)     // Catch:{ all -> 0x011b }
        L_0x07d5:
            java.lang.Object r0 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            java.lang.String r0 = r0.p()     // Catch:{ all -> 0x011b }
            B2.v0 r4 = r1.c()     // Catch:{ all -> 0x011b }
            r4.r()     // Catch:{ all -> 0x011b }
            r1.k0()     // Catch:{ all -> 0x011b }
            B2.o r4 = r1.f0()     // Catch:{ all -> 0x011b }
            B2.f0 r4 = r4.v0(r0)     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x0803
            B2.Z r4 = r1.a()     // Catch:{ all -> 0x011b }
            B2.X r4 = r4.w()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Cannot populate ad_campaign_info without appInfo. appId"
            B2.Y r0 = B2.Z.z(r0)     // Catch:{ all -> 0x011b }
            r4.g(r5, r0)     // Catch:{ all -> 0x011b }
            goto L_0x0806
        L_0x0803:
            r1.n(r4, r7)     // Catch:{ all -> 0x011b }
        L_0x0806:
            R(r7)     // Catch:{ all -> 0x011b }
            r7.M()     // Catch:{ all -> 0x011b }
            B2.P0 r0 = B2.P0.f816c     // Catch:{ all -> 0x011b }
            java.lang.Object r0 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            java.lang.String r0 = r0.p()     // Catch:{ all -> 0x011b }
            B2.P0 r0 = r1.b(r0)     // Catch:{ all -> 0x011b }
            java.lang.Object r4 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r4.u0()     // Catch:{ all -> 0x011b }
            r5 = 100
            B2.P0 r4 = B2.P0.c(r5, r4)     // Catch:{ all -> 0x011b }
            B2.P0 r0 = r0.j(r4)     // Catch:{ all -> 0x011b }
            B2.o r4 = r1.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            B2.P0 r4 = r4.a0(r5)     // Catch:{ all -> 0x011b }
            B2.o r5 = r1.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            r5.Z(r6, r0)     // Catch:{ all -> 0x011b }
            B2.O0 r5 = B2.O0.ANALYTICS_STORAGE     // Catch:{ all -> 0x011b }
            boolean r6 = r0.i(r5)     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0869
            boolean r6 = r4.i(r5)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0869
            B2.o r4 = r1.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            r4.j0(r6)     // Catch:{ all -> 0x011b }
            goto L_0x0884
        L_0x0869:
            boolean r6 = r0.i(r5)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0884
            boolean r4 = r4.i(r5)     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x0884
            B2.o r4 = r1.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            r4.k0(r6)     // Catch:{ all -> 0x011b }
        L_0x0884:
            B2.O0 r4 = B2.O0.AD_STORAGE     // Catch:{ all -> 0x011b }
            boolean r6 = r0.i(r4)     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x08aa
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            r6.z1()     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            r6.B1()     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            r6.S0()     // Catch:{ all -> 0x011b }
        L_0x08aa:
            boolean r6 = r0.i(r5)     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x08c4
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            r6.D1()     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            r6.Z0()     // Catch:{ all -> 0x011b }
        L_0x08c4:
            com.google.android.gms.internal.measurement.O3.a()     // Catch:{ all -> 0x011b }
            B2.h r6 = r1.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r8 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r8 = (com.google.android.gms.internal.measurement.C2090o1) r8     // Catch:{ all -> 0x011b }
            java.lang.String r8 = r8.p()     // Catch:{ all -> 0x011b }
            B2.G r9 = B2.H.f675P0     // Catch:{ all -> 0x011b }
            boolean r6 = r6.B(r8, r9)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0afe
            r1.j0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            boolean r6 = B2.f2.M(r6)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0afe
            java.lang.Object r6 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            B2.P0 r6 = r1.b(r6)     // Catch:{ all -> 0x011b }
            boolean r4 = r6.i(r4)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0afe
            java.lang.Object r4 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4     // Catch:{ all -> 0x011b }
            boolean r4 = r4.z0()     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0afe
            r4 = 0
        L_0x0909:
            int r6 = r7.V()     // Catch:{ all -> 0x011b }
            if (r4 >= r6) goto L_0x0afe
            com.google.android.gms.internal.measurement.j2 r6 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r6 = r6.T1(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r6 = r6.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r6 = (com.google.android.gms.internal.measurement.C2045f1) r6     // Catch:{ all -> 0x011b }
            java.util.List r8 = r6.h()     // Catch:{ all -> 0x011b }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x011b }
        L_0x0925:
            boolean r9 = r8.hasNext()     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x0af3
            java.lang.Object r9 = r8.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r9 = (com.google.android.gms.internal.measurement.C2065j1) r9     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r9 = r13.equals(r9)     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x0aef
            java.lang.Object r8 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r8 = (com.google.android.gms.internal.measurement.C2090o1) r8     // Catch:{ all -> 0x011b }
            int r8 = r8.G0()     // Catch:{ all -> 0x011b }
            B2.h r9 = r1.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            B2.G r11 = B2.H.f725l0     // Catch:{ all -> 0x011b }
            int r9 = r9.z(r10, r11)     // Catch:{ all -> 0x011b }
            if (r8 < r9) goto L_0x0ae1
            B2.h r8 = r1.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r9 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.p()     // Catch:{ all -> 0x011b }
            B2.G r10 = B2.H.f750y0     // Catch:{ all -> 0x011b }
            int r8 = r8.z(r9, r10)     // Catch:{ all -> 0x011b }
            java.util.LinkedList r9 = r1.f928H
            java.lang.String r10 = "Generated trigger URI. appId, uri"
            java.lang.String r11 = "_tr"
            java.lang.String r12 = "_tu"
            if (r8 <= 0) goto L_0x0a49
            B2.o r26 = r1.f0()     // Catch:{ all -> 0x011b }
            long r27 = r1.g()     // Catch:{ all -> 0x011b }
            java.lang.Object r15 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r15 = (com.google.android.gms.internal.measurement.C2090o1) r15     // Catch:{ all -> 0x011b }
            java.lang.String r29 = r15.p()     // Catch:{ all -> 0x011b }
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 1
            B2.k r15 = r26.x0(r27, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x011b }
            r18 = r2
            long r2 = r15.f1194g     // Catch:{ all -> 0x011b }
            r15 = r2
            long r1 = (long) r8     // Catch:{ all -> 0x011b }
            int r1 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x09b2
            com.google.android.gms.internal.measurement.i1 r1 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            java.lang.String r2 = "_tnr"
            r1.h(r2)     // Catch:{ all -> 0x011b }
            r2 = 1
            r1.j(r2)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r1 = r1.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r1 = (com.google.android.gms.internal.measurement.C2065j1) r1     // Catch:{ all -> 0x011b }
            r6.j(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0ae3
        L_0x09b2:
            B2.h r1 = r47.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            B2.G r3 = B2.H.f679R0     // Catch:{ all -> 0x011b }
            boolean r1 = r1.B(r2, r3)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x09e2
            B2.f2 r1 = r47.j0()     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r2 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r2.h(r12)     // Catch:{ all -> 0x011b }
            r2.i(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r2 = (com.google.android.gms.internal.measurement.C2065j1) r2     // Catch:{ all -> 0x011b }
            r6.j(r2)     // Catch:{ all -> 0x011b }
            goto L_0x09e3
        L_0x09e2:
            r1 = 0
        L_0x09e3:
            com.google.android.gms.internal.measurement.i1 r2 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r2.h(r11)     // Catch:{ all -> 0x011b }
            r11 = 1
            r2.j(r11)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r2 = (com.google.android.gms.internal.measurement.C2065j1) r2     // Catch:{ all -> 0x011b }
            r6.j(r2)     // Catch:{ all -> 0x011b }
            B2.d0 r2 = r47.i0()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            B2.O1 r1 = r2.S(r3, r7, r6, r1)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0ae3
            B2.Z r2 = r47.a()     // Catch:{ all -> 0x011b }
            B2.X r2 = r2.y()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            java.lang.String r8 = r1.f800r     // Catch:{ all -> 0x011b }
            r2.h(r3, r8, r10)     // Catch:{ all -> 0x011b }
            B2.o r2 = r47.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            r2.X(r3, r1)     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            boolean r1 = r9.contains(r1)     // Catch:{ all -> 0x011b }
            if (r1 != 0) goto L_0x0ae3
            java.lang.Object r1 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            r9.add(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0ae3
        L_0x0a49:
            r18 = r2
            B2.h r1 = r47.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            B2.G r3 = B2.H.f679R0     // Catch:{ all -> 0x011b }
            boolean r1 = r1.B(r2, r3)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0a7b
            B2.f2 r1 = r47.j0()     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i1 r2 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r2.h(r12)     // Catch:{ all -> 0x011b }
            r2.i(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r2 = (com.google.android.gms.internal.measurement.C2065j1) r2     // Catch:{ all -> 0x011b }
            r6.j(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0a7c
        L_0x0a7b:
            r1 = 0
        L_0x0a7c:
            com.google.android.gms.internal.measurement.i1 r2 = com.google.android.gms.internal.measurement.C2065j1.B()     // Catch:{ all -> 0x011b }
            r2.h(r11)     // Catch:{ all -> 0x011b }
            r11 = 1
            r2.j(r11)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r2 = (com.google.android.gms.internal.measurement.C2065j1) r2     // Catch:{ all -> 0x011b }
            r6.j(r2)     // Catch:{ all -> 0x011b }
            B2.d0 r2 = r47.i0()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            B2.O1 r1 = r2.S(r3, r7, r6, r1)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0ae3
            B2.Z r2 = r47.a()     // Catch:{ all -> 0x011b }
            B2.X r2 = r2.y()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            java.lang.String r8 = r1.f800r     // Catch:{ all -> 0x011b }
            r2.h(r3, r8, r10)     // Catch:{ all -> 0x011b }
            B2.o r2 = r47.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            r2.X(r3, r1)     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            boolean r1 = r9.contains(r1)     // Catch:{ all -> 0x011b }
            if (r1 != 0) goto L_0x0ae3
            java.lang.Object r1 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            r9.add(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0ae3
        L_0x0ae1:
            r18 = r2
        L_0x0ae3:
            com.google.android.gms.internal.measurement.j2 r1 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r1 = (com.google.android.gms.internal.measurement.C2050g1) r1     // Catch:{ all -> 0x011b }
            r7.W(r4, r1)     // Catch:{ all -> 0x011b }
        L_0x0aec:
            r17 = 1
            goto L_0x0af6
        L_0x0aef:
            r1 = r47
            goto L_0x0925
        L_0x0af3:
            r18 = r2
            goto L_0x0aec
        L_0x0af6:
            int r4 = r4 + 1
            r1 = r47
            r2 = r18
            goto L_0x0909
        L_0x0afe:
            r18 = r2
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r1 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            r1.L1()     // Catch:{ all -> 0x011b }
            B2.c r26 = r47.h0()     // Catch:{ all -> 0x011b }
            java.lang.String r27 = r7.o()     // Catch:{ all -> 0x011b }
            java.util.List r28 = r7.U()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r1 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.p2 r1 = r1.U1()     // Catch:{ all -> 0x011b }
            java.util.List r29 = java.util.Collections.unmodifiableList(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r1 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            long r1 = r1.a2()     // Catch:{ all -> 0x011b }
            java.lang.Long r30 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r1 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            long r1 = r1.c2()     // Catch:{ all -> 0x011b }
            java.lang.Long r31 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x011b }
            boolean r0 = r0.i(r5)     // Catch:{ all -> 0x011b }
            r17 = 1
            r32 = r0 ^ 1
            java.util.ArrayList r0 = r26.v(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x011b }
            r7.J(r0)     // Catch:{ all -> 0x011b }
            B2.h r0 = r47.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            boolean r0 = r0.t(r1)     // Catch:{ all -> 0x011b }
            if (r0 == 0) goto L_0x0eb3
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x011b }
            r1.<init>()     // Catch:{ all -> 0x011b }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x011b }
            r2.<init>()     // Catch:{ all -> 0x011b }
            B2.f2 r0 = r47.j0()     // Catch:{ all -> 0x011b }
            java.security.SecureRandom r3 = r0.n0()     // Catch:{ all -> 0x011b }
            r4 = 0
        L_0x0b6e:
            int r0 = r7.V()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "events"
            if (r4 >= r0) goto L_0x0e71
            com.google.android.gms.internal.measurement.j2 r0 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r0 = r0.T1(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.i2 r0 = r0.i()     // Catch:{ all -> 0x011b }
            r6 = r0
            com.google.android.gms.internal.measurement.f1 r6 = (com.google.android.gms.internal.measurement.C2045f1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r0 = r6.l()     // Catch:{ all -> 0x011b }
            java.lang.String r8 = "_ep"
            boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x011b }
            java.lang.String r8 = "_efs"
            java.lang.String r9 = "_sr"
            if (r0 == 0) goto L_0x0c0b
            r47.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "_en"
            java.io.Serializable r0 = B2.C0023d0.A(r0, r10)     // Catch:{ all -> 0x011b }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r1.get(r0)     // Catch:{ all -> 0x011b }
            B2.u r10 = (B2.C0072u) r10     // Catch:{ all -> 0x011b }
            if (r10 != 0) goto L_0x0bc6
            B2.o r10 = r47.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r11 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r11 = (com.google.android.gms.internal.measurement.C2090o1) r11     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r11.p()     // Catch:{ all -> 0x011b }
            i2.y.h(r0)     // Catch:{ all -> 0x011b }
            B2.u r10 = r10.R(r5, r11, r0)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0bc6
            r1.put(r0, r10)     // Catch:{ all -> 0x011b }
        L_0x0bc6:
            if (r10 == 0) goto L_0x0bff
            java.lang.Long r0 = r10.f1348i     // Catch:{ all -> 0x011b }
            if (r0 != 0) goto L_0x0bff
            java.lang.Long r0 = r10.j     // Catch:{ all -> 0x011b }
            if (r0 == 0) goto L_0x0be0
            long r11 = r0.longValue()     // Catch:{ all -> 0x011b }
            r24 = 1
            int r5 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r5 <= 0) goto L_0x0be0
            r47.i0()     // Catch:{ all -> 0x011b }
            B2.C0023d0.x(r6, r9, r0)     // Catch:{ all -> 0x011b }
        L_0x0be0:
            java.lang.Boolean r0 = r10.f1349k     // Catch:{ all -> 0x011b }
            if (r0 == 0) goto L_0x0bf6
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x011b }
            if (r0 == 0) goto L_0x0bf6
            r47.i0()     // Catch:{ all -> 0x011b }
            r24 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r24)     // Catch:{ all -> 0x011b }
            B2.C0023d0.x(r6, r8, r0)     // Catch:{ all -> 0x011b }
        L_0x0bf6:
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ all -> 0x011b }
            r2.add(r0)     // Catch:{ all -> 0x011b }
        L_0x0bff:
            r7.X(r4, r6)     // Catch:{ all -> 0x011b }
            r50 = r3
            r3 = 0
            r17 = 1
            r24 = 1
            goto L_0x0e6b
        L_0x0c0b:
            B2.r0 r10 = r47.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r0 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r0.p()     // Catch:{ all -> 0x011b }
            java.lang.String r0 = "measurement.account.time_zone_offset_minutes"
            java.lang.String r0 = r10.b(r11, r0)     // Catch:{ all -> 0x011b }
            boolean r12 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x011b }
            if (r12 != 0) goto L_0x0c3e
            long r10 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x0c28 }
            goto L_0x0c40
        L_0x0c28:
            r0 = move-exception
            java.lang.Object r10 = r10.f768s     // Catch:{ all -> 0x011b }
            B2.z0 r10 = (B2.C0088z0) r10     // Catch:{ all -> 0x011b }
            B2.Z r10 = r10.a()     // Catch:{ all -> 0x011b }
            B2.X r10 = r10.w()     // Catch:{ all -> 0x011b }
            B2.Y r11 = B2.Z.z(r11)     // Catch:{ all -> 0x011b }
            java.lang.String r12 = "Unable to parse timezone offset. appId"
            r10.h(r11, r0, r12)     // Catch:{ all -> 0x011b }
        L_0x0c3e:
            r10 = r18
        L_0x0c40:
            r47.j0()     // Catch:{ all -> 0x011b }
            long r12 = r6.m()     // Catch:{ all -> 0x011b }
            r15 = 60000(0xea60, double:2.9644E-319)
            long r10 = r10 * r15
            long r12 = r12 + r10
            r15 = 86400000(0x5265c00, double:4.2687272E-316)
            long r12 = r12 / r15
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ all -> 0x011b }
            r22 = r15
            r24 = 1
            java.lang.Long r15 = java.lang.Long.valueOf(r24)     // Catch:{ all -> 0x011b }
            r26 = r10
            java.lang.String r10 = "_dbg"
            boolean r11 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x011b }
            if (r11 != 0) goto L_0x0c99
            java.util.List r0 = r0.p()     // Catch:{ all -> 0x011b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x011b }
        L_0x0c70:
            boolean r11 = r0.hasNext()     // Catch:{ all -> 0x011b }
            if (r11 == 0) goto L_0x0c99
            java.lang.Object r11 = r0.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r11 = (com.google.android.gms.internal.measurement.C2065j1) r11     // Catch:{ all -> 0x011b }
            r50 = r11
            java.lang.String r11 = r50.q()     // Catch:{ all -> 0x011b }
            boolean r11 = r10.equals(r11)     // Catch:{ all -> 0x011b }
            if (r11 == 0) goto L_0x0c70
            long r10 = r50.u()     // Catch:{ all -> 0x011b }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x011b }
            boolean r0 = r15.equals(r0)     // Catch:{ all -> 0x011b }
            if (r0 != 0) goto L_0x0c97
            goto L_0x0c99
        L_0x0c97:
            r0 = 1
            goto L_0x0cad
        L_0x0c99:
            B2.r0 r0 = r47.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r6.l()     // Catch:{ all -> 0x011b }
            int r0 = r0.I(r10, r11)     // Catch:{ all -> 0x011b }
        L_0x0cad:
            if (r0 > 0) goto L_0x0cd7
            B2.Z r5 = r47.a()     // Catch:{ all -> 0x011b }
            B2.X r5 = r5.w()     // Catch:{ all -> 0x011b }
            java.lang.String r8 = "Sample rate must be positive. event, rate"
            java.lang.String r9 = r6.l()     // Catch:{ all -> 0x011b }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x011b }
            r5.h(r9, r0, r8)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ all -> 0x011b }
            r2.add(r0)     // Catch:{ all -> 0x011b }
            r7.X(r4, r6)     // Catch:{ all -> 0x011b }
        L_0x0cd0:
            r50 = r3
            r3 = 0
        L_0x0cd3:
            r17 = 1
            goto L_0x0e6b
        L_0x0cd7:
            java.lang.String r10 = r6.l()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r1.get(r10)     // Catch:{ all -> 0x011b }
            B2.u r10 = (B2.C0072u) r10     // Catch:{ all -> 0x011b }
            if (r10 != 0) goto L_0x0d3c
            B2.o r10 = r47.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r11 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r11 = (com.google.android.gms.internal.measurement.C2090o1) r11     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r11.p()     // Catch:{ all -> 0x011b }
            r28 = r12
            java.lang.String r12 = r6.l()     // Catch:{ all -> 0x011b }
            B2.u r10 = r10.R(r5, r11, r12)     // Catch:{ all -> 0x011b }
            if (r10 != 0) goto L_0x0d3e
            B2.Z r5 = r47.a()     // Catch:{ all -> 0x011b }
            B2.X r5 = r5.w()     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "Event being bundled has no eventAggregate. appId, eventName"
            java.lang.Object r11 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r11 = (com.google.android.gms.internal.measurement.C2090o1) r11     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r11.p()     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r6.l()     // Catch:{ all -> 0x011b }
            r5.h(r11, r12, r10)     // Catch:{ all -> 0x011b }
            B2.u r30 = new B2.u     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r31 = r5.p()     // Catch:{ all -> 0x011b }
            java.lang.String r32 = r6.l()     // Catch:{ all -> 0x011b }
            long r39 = r6.m()     // Catch:{ all -> 0x011b }
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r33 = 1
            r35 = 1
            r37 = 1
            r41 = 0
            r30.<init>(r31, r32, r33, r35, r37, r39, r41, r43, r44, r45, r46)     // Catch:{ all -> 0x011b }
            r10 = r30
            goto L_0x0d3e
        L_0x0d3c:
            r28 = r12
        L_0x0d3e:
            r47.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r5 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r5 = (com.google.android.gms.internal.measurement.C2050g1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r11 = "_eid"
            java.io.Serializable r5 = B2.C0023d0.A(r5, r11)     // Catch:{ all -> 0x011b }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x0d54
            r11 = 1
        L_0x0d52:
            r12 = 1
            goto L_0x0d56
        L_0x0d54:
            r11 = 0
            goto L_0x0d52
        L_0x0d56:
            if (r0 != r12) goto L_0x0d80
            com.google.android.gms.internal.measurement.j2 r0 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ all -> 0x011b }
            r2.add(r0)     // Catch:{ all -> 0x011b }
            if (r11 == 0) goto L_0x0d7b
            java.lang.Long r0 = r10.f1348i     // Catch:{ all -> 0x011b }
            if (r0 != 0) goto L_0x0d6f
            java.lang.Long r0 = r10.j     // Catch:{ all -> 0x011b }
            if (r0 != 0) goto L_0x0d6f
            java.lang.Boolean r0 = r10.f1349k     // Catch:{ all -> 0x011b }
            if (r0 == 0) goto L_0x0d7b
        L_0x0d6f:
            r5 = 0
            B2.u r0 = r10.b(r5, r5, r5)     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r6.l()     // Catch:{ all -> 0x011b }
            r1.put(r5, r0)     // Catch:{ all -> 0x011b }
        L_0x0d7b:
            r7.X(r4, r6)     // Catch:{ all -> 0x011b }
            goto L_0x0cd0
        L_0x0d80:
            int r12 = r3.nextInt(r0)     // Catch:{ all -> 0x011b }
            if (r12 != 0) goto L_0x0de0
            r47.i0()     // Catch:{ all -> 0x011b }
            long r12 = (long) r0     // Catch:{ all -> 0x011b }
            java.lang.Long r0 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x011b }
            B2.C0023d0.x(r6, r9, r0)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r5 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r5 = (com.google.android.gms.internal.measurement.C2050g1) r5     // Catch:{ all -> 0x011b }
            r2.add(r5)     // Catch:{ all -> 0x011b }
            if (r11 == 0) goto L_0x0da1
            r5 = 0
            B2.u r10 = r10.b(r5, r0, r5)     // Catch:{ all -> 0x011b }
        L_0x0da1:
            java.lang.String r0 = r6.l()     // Catch:{ all -> 0x011b }
            long r41 = r6.m()     // Catch:{ all -> 0x011b }
            B2.u r30 = new B2.u     // Catch:{ all -> 0x011b }
            java.lang.Long r43 = java.lang.Long.valueOf(r28)     // Catch:{ all -> 0x011b }
            long r8 = r10.f1344e     // Catch:{ all -> 0x011b }
            long r11 = r10.f1345f     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r10.f1340a     // Catch:{ all -> 0x011b }
            java.lang.String r13 = r10.f1341b     // Catch:{ all -> 0x011b }
            r37 = r8
            long r8 = r10.f1342c     // Catch:{ all -> 0x011b }
            r33 = r8
            long r8 = r10.f1343d     // Catch:{ all -> 0x011b }
            java.lang.Long r15 = r10.f1348i     // Catch:{ all -> 0x011b }
            r50 = r3
            java.lang.Long r3 = r10.j     // Catch:{ all -> 0x011b }
            java.lang.Boolean r10 = r10.f1349k     // Catch:{ all -> 0x011b }
            r45 = r3
            r31 = r5
            r35 = r8
            r46 = r10
            r39 = r11
            r32 = r13
            r44 = r15
            r30.<init>(r31, r32, r33, r35, r37, r39, r41, r43, r44, r45, r46)     // Catch:{ all -> 0x011b }
            r3 = r30
            r1.put(r0, r3)     // Catch:{ all -> 0x011b }
        L_0x0ddd:
            r3 = 0
            goto L_0x0e66
        L_0x0de0:
            r50 = r3
            java.lang.Long r3 = r10.f1347h     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0deb
            long r12 = r3.longValue()     // Catch:{ all -> 0x011b }
            goto L_0x0df6
        L_0x0deb:
            r47.j0()     // Catch:{ all -> 0x011b }
            long r12 = r6.n()     // Catch:{ all -> 0x011b }
            long r12 = r26 + r12
            long r12 = r12 / r22
        L_0x0df6:
            int r3 = (r12 > r28 ? 1 : (r12 == r28 ? 0 : -1))
            if (r3 == 0) goto L_0x0e58
            r47.i0()     // Catch:{ all -> 0x011b }
            B2.C0023d0.x(r6, r8, r15)     // Catch:{ all -> 0x011b }
            r47.i0()     // Catch:{ all -> 0x011b }
            long r12 = (long) r0     // Catch:{ all -> 0x011b }
            java.lang.Long r0 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x011b }
            B2.C0023d0.x(r6, r9, r0)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r6.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3     // Catch:{ all -> 0x011b }
            r2.add(r3)     // Catch:{ all -> 0x011b }
            if (r11 == 0) goto L_0x0e1d
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x011b }
            r5 = 0
            B2.u r10 = r10.b(r5, r0, r3)     // Catch:{ all -> 0x011b }
        L_0x0e1d:
            java.lang.String r0 = r6.l()     // Catch:{ all -> 0x011b }
            long r41 = r6.m()     // Catch:{ all -> 0x011b }
            B2.u r30 = new B2.u     // Catch:{ all -> 0x011b }
            java.lang.Long r43 = java.lang.Long.valueOf(r28)     // Catch:{ all -> 0x011b }
            long r8 = r10.f1344e     // Catch:{ all -> 0x011b }
            long r11 = r10.f1345f     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r10.f1340a     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r10.f1341b     // Catch:{ all -> 0x011b }
            r37 = r8
            long r8 = r10.f1342c     // Catch:{ all -> 0x011b }
            r33 = r8
            long r8 = r10.f1343d     // Catch:{ all -> 0x011b }
            java.lang.Long r13 = r10.f1348i     // Catch:{ all -> 0x011b }
            java.lang.Long r15 = r10.j     // Catch:{ all -> 0x011b }
            java.lang.Boolean r10 = r10.f1349k     // Catch:{ all -> 0x011b }
            r31 = r3
            r32 = r5
            r35 = r8
            r46 = r10
            r39 = r11
            r44 = r13
            r45 = r15
            r30.<init>(r31, r32, r33, r35, r37, r39, r41, r43, r44, r45, r46)     // Catch:{ all -> 0x011b }
            r3 = r30
            r1.put(r0, r3)     // Catch:{ all -> 0x011b }
            goto L_0x0ddd
        L_0x0e58:
            if (r11 == 0) goto L_0x0ddd
            java.lang.String r0 = r6.l()     // Catch:{ all -> 0x011b }
            r3 = 0
            B2.u r5 = r10.b(r5, r3, r3)     // Catch:{ all -> 0x011b }
            r1.put(r0, r5)     // Catch:{ all -> 0x011b }
        L_0x0e66:
            r7.X(r4, r6)     // Catch:{ all -> 0x011b }
            goto L_0x0cd3
        L_0x0e6b:
            int r4 = r4 + 1
            r3 = r50
            goto L_0x0b6e
        L_0x0e71:
            r17 = 1
            int r0 = r2.size()     // Catch:{ all -> 0x011b }
            int r3 = r7.V()     // Catch:{ all -> 0x011b }
            if (r0 >= r3) goto L_0x0e91
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r0 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            r0.a0()     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r0 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            r0.Z(r2)     // Catch:{ all -> 0x011b }
        L_0x0e91:
            java.util.Set r0 = r1.entrySet()     // Catch:{ all -> 0x011b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x011b }
        L_0x0e99:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0eb5
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x011b }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x011b }
            B2.o r2 = r47.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x011b }
            B2.u r1 = (B2.C0072u) r1     // Catch:{ all -> 0x011b }
            r2.S(r5, r1)     // Catch:{ all -> 0x011b }
            goto L_0x0e99
        L_0x0eb3:
            r17 = 1
        L_0x0eb5:
            java.lang.Object r0 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x011b }
            java.lang.String r0 = r0.p()     // Catch:{ all -> 0x011b }
            B2.o r1 = r47.f0()     // Catch:{ all -> 0x011b }
            B2.f0 r1 = r1.v0(r0)     // Catch:{ all -> 0x011b }
            if (r1 != 0) goto L_0x0ee2
            B2.Z r1 = r47.a()     // Catch:{ all -> 0x011b }
            B2.X r1 = r1.v()     // Catch:{ all -> 0x011b }
            java.lang.String r2 = "Bundling raw events w/o app info. appId"
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            B2.Y r3 = B2.Z.z(r3)     // Catch:{ all -> 0x011b }
            r1.g(r2, r3)     // Catch:{ all -> 0x011b }
            goto L_0x0f76
        L_0x0ee2:
            int r2 = r7.V()     // Catch:{ all -> 0x011b }
            if (r2 <= 0) goto L_0x0f76
            B2.z0 r2 = r1.f1056a     // Catch:{ all -> 0x011b }
            B2.v0 r2 = r2.f1415x     // Catch:{ all -> 0x011b }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x011b }
            r2.r()     // Catch:{ all -> 0x011b }
            long r2 = r1.f1064i     // Catch:{ all -> 0x011b }
            int r4 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r4 == 0) goto L_0x0efc
            r7.h(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0eff
        L_0x0efc:
            r7.i()     // Catch:{ all -> 0x011b }
        L_0x0eff:
            B2.z0 r4 = r1.f1056a     // Catch:{ all -> 0x011b }
            B2.v0 r4 = r4.f1415x     // Catch:{ all -> 0x011b }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x011b }
            r4.r()     // Catch:{ all -> 0x011b }
            long r4 = r1.f1063h     // Catch:{ all -> 0x011b }
            int r6 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r6 != 0) goto L_0x0f10
            goto L_0x0f11
        L_0x0f10:
            r2 = r4
        L_0x0f11:
            int r4 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r4 == 0) goto L_0x0f19
            r7.c0(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0f1c
        L_0x0f19:
            r7.d0()     // Catch:{ all -> 0x011b }
        L_0x0f1c:
            int r2 = r7.V()     // Catch:{ all -> 0x011b }
            long r2 = (long) r2     // Catch:{ all -> 0x011b }
            r1.h(r2)     // Catch:{ all -> 0x011b }
            B2.z0 r2 = r1.f1056a     // Catch:{ all -> 0x011b }
            B2.v0 r2 = r2.f1415x     // Catch:{ all -> 0x011b }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x011b }
            r2.r()     // Catch:{ all -> 0x011b }
            long r2 = r1.f1043F     // Catch:{ all -> 0x011b }
            int r2 = (int) r2     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            r3.j1(r2)     // Catch:{ all -> 0x011b }
            B2.z0 r2 = r1.f1056a     // Catch:{ all -> 0x011b }
            B2.v0 r2 = r2.f1415x     // Catch:{ all -> 0x011b }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x011b }
            r2.r()     // Catch:{ all -> 0x011b }
            long r2 = r1.f1062g     // Catch:{ all -> 0x011b }
            int r2 = (int) r2     // Catch:{ all -> 0x011b }
            r7.x(r2)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x011b }
            long r2 = r2.a2()     // Catch:{ all -> 0x011b }
            r1.L(r2)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x011b }
            long r2 = r2.c2()     // Catch:{ all -> 0x011b }
            r1.M(r2)     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r1.u()     // Catch:{ all -> 0x011b }
            if (r2 == 0) goto L_0x0f6b
            r7.F(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0f6e
        L_0x0f6b:
            r7.G()     // Catch:{ all -> 0x011b }
        L_0x0f6e:
            B2.o r2 = r47.f0()     // Catch:{ all -> 0x011b }
            r4 = 0
            r2.w0(r1, r4)     // Catch:{ all -> 0x011b }
        L_0x0f76:
            int r1 = r7.V()     // Catch:{ all -> 0x011b }
            if (r1 <= 0) goto L_0x0fea
            r21.getClass()     // Catch:{ all -> 0x011b }
            B2.r0 r1 = r47.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.K0 r1 = r1.D(r2)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0fa7
            boolean r2 = r1.p()     // Catch:{ all -> 0x011b }
            if (r2 != 0) goto L_0x0f98
            goto L_0x0fa7
        L_0x0f98:
            long r1 = r1.q()     // Catch:{ all -> 0x011b }
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r3 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            r3.Q0(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0fdb
        L_0x0fa7:
            java.lang.Object r1 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.E()     // Catch:{ all -> 0x011b }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0fc2
            r7.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r1 = r7.f18457s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r1 = (com.google.android.gms.internal.measurement.C2090o1) r1     // Catch:{ all -> 0x011b }
            r2 = -1
            r1.Q0(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0fdb
        L_0x0fc2:
            B2.Z r1 = r47.a()     // Catch:{ all -> 0x011b }
            B2.X r1 = r1.w()     // Catch:{ all -> 0x011b }
            java.lang.String r2 = "Did not find measurement config or missing version info. appId"
            java.lang.Object r3 = r14.f1171s     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.p()     // Catch:{ all -> 0x011b }
            B2.Y r3 = B2.Z.z(r3)     // Catch:{ all -> 0x011b }
            r1.g(r2, r3)     // Catch:{ all -> 0x011b }
        L_0x0fdb:
            B2.o r1 = r47.f0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j2 r2 = r7.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x011b }
            r13 = r20
            r1.A0(r2, r13)     // Catch:{ all -> 0x011b }
        L_0x0fea:
            B2.o r1 = r47.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r14.f1172t     // Catch:{ all -> 0x011b }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x011b }
            r1.H(r2)     // Catch:{ all -> 0x011b }
            B2.o r1 = r47.f0()     // Catch:{ all -> 0x011b }
            r1.I(r0)     // Catch:{ all -> 0x011b }
            B2.o r0 = r47.f0()     // Catch:{ all -> 0x011b }
            r0.g0()     // Catch:{ all -> 0x011b }
            r2 = r17
            goto L_0x100e
        L_0x1006:
            B2.o r0 = r47.f0()     // Catch:{ all -> 0x011b }
            r0.g0()     // Catch:{ all -> 0x011b }
            r2 = r4
        L_0x100e:
            B2.o r0 = r47.f0()
            r0.h0()
            return r2
        L_0x1016:
            B2.o r1 = r47.f0()
            r1.h0()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.G(java.lang.String, long):boolean");
    }

    public final void H(C2085n1 n1Var, long j, boolean z3) {
        String str;
        d2 d2Var;
        String str2;
        Object obj;
        if (true != z3) {
            str = "_lte";
        } else {
            str = "_se";
        }
        String str3 = str;
        C0055o oVar = this.f948t;
        S(oVar);
        d2 n0 = oVar.n0(n1Var.o(), str3);
        if (n0 == null || (obj = n0.f1023e) == null) {
            String o6 = n1Var.o();
            e().getClass();
            d2Var = new d2(o6, "auto", str3, System.currentTimeMillis(), Long.valueOf(j));
        } else {
            String o7 = n1Var.o();
            e().getClass();
            d2Var = new d2(o7, "auto", str3, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        }
        C2129w1 A2 = C2134x1.A();
        A2.b();
        ((C2134x1) A2.f18457s).C(str3);
        e().getClass();
        long currentTimeMillis = System.currentTimeMillis();
        A2.b();
        ((C2134x1) A2.f18457s).B(currentTimeMillis);
        Object obj2 = d2Var.f1023e;
        long longValue = ((Long) obj2).longValue();
        A2.b();
        ((C2134x1) A2.f18457s).F(longValue);
        C2134x1 x1Var = (C2134x1) A2.e();
        int f02 = C0023d0.f0(n1Var, str3);
        if (f02 >= 0) {
            n1Var.b();
            ((C2090o1) n1Var.f18457s).c0(f02, x1Var);
        } else {
            n1Var.b();
            ((C2090o1) n1Var.f18457s).d0(x1Var);
        }
        if (j > 0) {
            C0055o oVar2 = this.f948t;
            S(oVar2);
            oVar2.m0(d2Var);
            if (true != z3) {
                str2 = "lifetime";
            } else {
                str2 = "session-scoped";
            }
            a().f906F.h(str2, obj2, "Updated engagement user property. scope, value");
        }
    }

    public final boolean I(C2045f1 f1Var, C2045f1 f1Var2) {
        String str;
        y.b("_e".equals(f1Var.l()));
        i0();
        C2065j1 z3 = C0023d0.z((C2050g1) f1Var.e(), "_sc");
        String str2 = null;
        if (z3 == null) {
            str = null;
        } else {
            str = z3.s();
        }
        i0();
        C2065j1 z6 = C0023d0.z((C2050g1) f1Var2.e(), "_pc");
        if (z6 != null) {
            str2 = z6.s();
        }
        if (str2 == null || !str2.equals(str)) {
            return false;
        }
        y.b("_e".equals(f1Var.l()));
        i0();
        C2065j1 z7 = C0023d0.z((C2050g1) f1Var.e(), "_et");
        if (z7 == null || !z7.t() || z7.u() <= 0) {
            return true;
        }
        long u6 = z7.u();
        i0();
        C2065j1 z8 = C0023d0.z((C2050g1) f1Var2.e(), "_et");
        if (z8 != null && z8.u() > 0) {
            u6 += z8.u();
        }
        i0();
        C0023d0.x(f1Var2, "_et", Long.valueOf(u6));
        i0();
        C0023d0.x(f1Var, "_fr", 1L);
        return true;
    }

    public final boolean J() {
        c().r();
        k0();
        C0055o oVar = this.f948t;
        S(oVar);
        if (oVar.N("select count(1) > 0 from raw_events", (String[]) null) != 0) {
            return true;
        }
        C0055o oVar2 = this.f948t;
        S(oVar2);
        if (!TextUtils.isEmpty(oVar2.z())) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L() {
        /*
            r22 = this;
            r1 = r22
            B2.v0 r2 = r1.c()
            r2.r()
            r1.k0()
            long r2 = r1.f926F
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x004f
            m2.a r2 = r1.e()
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r6 = r1.f926F
            long r2 = r2 - r6
            long r2 = java.lang.Math.abs(r2)
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            long r6 = r6 - r2
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x004d
            B2.Z r0 = r1.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            B2.X r0 = r0.f906F
            java.lang.String r3 = "Upload has been suspended. Will update scheduling later in approximately ms"
            r0.g(r3, r2)
            B2.g0 r0 = r1.g0()
            r0.a()
            B2.P1 r0 = r1.f950v
            S(r0)
            r0.v()
            return
        L_0x004d:
            r1.f926F = r4
        L_0x004f:
            B2.z0 r2 = r1.f924C
            boolean r2 = r2.h()
            if (r2 == 0) goto L_0x03ac
            boolean r2 = r1.J()
            if (r2 != 0) goto L_0x005f
            goto L_0x03ac
        L_0x005f:
            m2.a r2 = r1.e()
            r2.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r1.d0()
            B2.G r6 = B2.H.f673O
            r7 = 0
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r8 = r6.longValue()
            long r8 = java.lang.Math.max(r4, r8)
            B2.o r6 = r1.f948t
            S(r6)
            java.lang.String r10 = "select count(1) > 0 from raw_events where realtime = 1"
            long r10 = r6.N(r10, r7)
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x008f
        L_0x008d:
            r6 = 1
            goto L_0x00a0
        L_0x008f:
            B2.o r6 = r1.f948t
            S(r6)
            java.lang.String r11 = "select count(1) > 0 from queue where has_realtime = 1"
            long r11 = r6.N(r11, r7)
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x009f
            goto L_0x008d
        L_0x009f:
            r6 = 0
        L_0x00a0:
            if (r6 == 0) goto L_0x00e2
            B2.h r11 = r1.d0()
            java.lang.String r12 = "debug.firebase.analytics.app"
            java.lang.String r11 = r11.v(r12)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 != 0) goto L_0x00ce
            java.lang.String r12 = ".none."
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L_0x00ce
            r1.d0()
            B2.G r11 = B2.H.f663J
            java.lang.Object r11 = r11.a(r7)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r4, r11)
            goto L_0x00f5
        L_0x00ce:
            r1.d0()
            B2.G r11 = B2.H.I
            java.lang.Object r11 = r11.a(r7)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r4, r11)
            goto L_0x00f5
        L_0x00e2:
            r1.d0()
            B2.G r11 = B2.H.f660H
            java.lang.Object r11 = r11.a(r7)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r4, r11)
        L_0x00f5:
            B2.E1 r13 = r1.f954z
            B2.i0 r13 = r13.f625z
            long r13 = r13.a()
            B2.E1 r15 = r1.f954z
            B2.i0 r15 = r15.f619A
            long r15 = r15.a()
            r17 = 1
            B2.o r0 = r1.f948t
            S(r0)
            java.lang.String r10 = "select max(bundle_end_timestamp) from queue"
            r18 = r2
            long r2 = r0.O(r10, r7, r4)
            B2.o r0 = r1.f948t
            S(r0)
            java.lang.String r10 = "select max(timestamp) from raw_events"
            r20 = r8
            long r8 = r0.O(r10, r7, r4)
            long r2 = java.lang.Math.max(r2, r8)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            B2.d0 r8 = r1.f952x
            if (r0 != 0) goto L_0x012e
        L_0x012b:
            r2 = r4
            goto L_0x01a8
        L_0x012e:
            long r2 = r2 - r18
            long r2 = java.lang.Math.abs(r2)
            long r2 = r18 - r2
            long r13 = r13 - r18
            long r9 = java.lang.Math.abs(r13)
            long r9 = r18 - r9
            long r15 = r15 - r18
            long r13 = java.lang.Math.abs(r15)
            long r13 = r18 - r13
            long r15 = r2 + r20
            long r9 = java.lang.Math.max(r9, r13)
            if (r6 == 0) goto L_0x0157
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0157
            long r15 = java.lang.Math.min(r2, r9)
            long r15 = r15 + r11
        L_0x0157:
            S(r8)
            boolean r0 = r8.b0(r9, r11)
            if (r0 != 0) goto L_0x0162
            long r15 = r9 + r11
        L_0x0162:
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x01a3
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x01a3
            r0 = 0
        L_0x016b:
            r1.d0()
            B2.G r2 = B2.H.f676Q
            java.lang.Object r2 = r2.a(r7)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = 0
            int r2 = java.lang.Math.max(r3, r2)
            r3 = 20
            int r2 = java.lang.Math.min(r3, r2)
            if (r0 >= r2) goto L_0x012b
            r2 = 1
            long r2 = r2 << r0
            r1.d0()
            B2.G r6 = B2.H.f674P
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r9 = r6.longValue()
            long r9 = java.lang.Math.max(r4, r9)
            long r9 = r9 * r2
            long r15 = r15 + r9
            int r2 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r2 <= 0) goto L_0x01a5
        L_0x01a3:
            r2 = r15
            goto L_0x01a8
        L_0x01a5:
            int r0 = r0 + 1
            goto L_0x016b
        L_0x01a8:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x01c7
            B2.Z r0 = r1.a()
            java.lang.String r2 = "Next upload time is 0"
            B2.X r0 = r0.f906F
            r0.f(r2)
            B2.g0 r0 = r1.g0()
            r0.a()
            B2.P1 r0 = r1.f950v
            S(r0)
            r0.v()
            return
        L_0x01c7:
            B2.d0 r0 = r1.f947s
            S(r0)
            boolean r0 = r0.L()
            if (r0 == 0) goto L_0x0355
            B2.E1 r0 = r1.f954z
            B2.i0 r0 = r0.f624y
            long r9 = r0.a()
            r1.d0()
            B2.G r0 = B2.H.f658G
            java.lang.Object r0 = r0.a(r7)
            java.lang.Long r0 = (java.lang.Long) r0
            long r11 = r0.longValue()
            long r11 = java.lang.Math.max(r4, r11)
            S(r8)
            boolean r0 = r8.b0(r9, r11)
            if (r0 != 0) goto L_0x01fb
            long r9 = r9 + r11
            long r2 = java.lang.Math.max(r2, r9)
        L_0x01fb:
            B2.g0 r0 = r1.g0()
            r0.a()
            m2.a r0 = r1.e()
            r0.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r8
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L_0x0237
            r1.d0()
            B2.G r0 = B2.H.f665K
            java.lang.Object r0 = r0.a(r7)
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            long r2 = java.lang.Math.max(r4, r2)
            B2.E1 r0 = r1.f954z
            B2.i0 r0 = r0.f625z
            m2.a r6 = r1.e()
            r6.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            r0.b(r8)
        L_0x0237:
            B2.Z r0 = r1.a()
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            B2.X r0 = r0.f906F
            java.lang.String r8 = "Upload scheduled in approximately ms"
            r0.g(r8, r6)
            B2.P1 r0 = r1.f950v
            S(r0)
            r0.s()
            java.lang.Object r6 = r0.f768s
            B2.z0 r6 = (B2.C0088z0) r6
            r6.getClass()
            android.content.Context r8 = r6.f1409r
            boolean r9 = B2.f2.g0(r8)
            B2.Z r10 = r6.f1414w
            if (r9 != 0) goto L_0x0269
            B2.C0088z0.l(r10)
            java.lang.String r9 = "Receiver not registered/enabled"
            B2.X r11 = r10.E
            r11.f(r9)
        L_0x0269:
            boolean r9 = B2.f2.K(r8)
            if (r9 != 0) goto L_0x0279
            B2.C0088z0.l(r10)
            java.lang.String r9 = "Service not registered/enabled"
            B2.X r11 = r10.E
            r11.f(r9)
        L_0x0279:
            r0.v()
            B2.C0088z0.l(r10)
            java.lang.Long r9 = java.lang.Long.valueOf(r2)
            java.lang.String r11 = "Scheduling upload, millis"
            B2.X r10 = r10.f906F
            r10.g(r11, r9)
            m2.a r6 = r6.f1392B
            r6.getClass()
            android.os.SystemClock.elapsedRealtime()
            B2.G r6 = B2.H.f667L
            java.lang.Object r6 = r6.a(r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            long r6 = java.lang.Math.max(r4, r6)
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x02b8
            B2.q r6 = r0.w()
            long r6 = r6.f1284c
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x02b1
            goto L_0x02b8
        L_0x02b1:
            B2.q r4 = r0.w()
            r4.b(r2)
        L_0x02b8:
            android.content.ComponentName r4 = new android.content.ComponentName
            java.lang.String r5 = "com.google.android.gms.measurement.AppMeasurementJobService"
            r4.<init>(r8, r5)
            int r0 = r0.y()
            android.os.PersistableBundle r5 = new android.os.PersistableBundle
            r5.<init>()
            java.lang.String r6 = "action"
            java.lang.String r7 = "com.google.android.gms.measurement.UPLOAD"
            r5.putString(r6, r7)
            android.app.job.JobInfo$Builder r6 = new android.app.job.JobInfo$Builder
            r6.<init>(r0, r4)
            android.app.job.JobInfo$Builder r0 = r6.setMinimumLatency(r2)
            long r2 = r2 + r2
            android.app.job.JobInfo$Builder r0 = r0.setOverrideDeadline(r2)
            android.app.job.JobInfo$Builder r0 = r0.setExtras(r5)
            android.app.job.JobInfo r2 = r0.build()
            java.lang.reflect.Method r0 = com.google.android.gms.internal.measurement.F.f18134a
            java.lang.String r0 = "jobscheduler"
            java.lang.Object r0 = r8.getSystemService(r0)
            r3 = r0
            android.app.job.JobScheduler r3 = (android.app.job.JobScheduler) r3
            r3.getClass()
            java.lang.reflect.Method r4 = com.google.android.gms.internal.measurement.F.f18134a
            if (r4 == 0) goto L_0x0351
            java.lang.String r0 = "android.permission.UPDATE_DEVICE_STATS"
            int r0 = r8.checkSelfPermission(r0)
            if (r0 == 0) goto L_0x0300
            goto L_0x0351
        L_0x0300:
            java.lang.reflect.Method r0 = com.google.android.gms.internal.measurement.F.f18135b
            if (r0 == 0) goto L_0x0330
            java.lang.Class<android.os.UserHandle> r5 = android.os.UserHandle.class
            r6 = 0
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ IllegalAccessException -> 0x0318, InvocationTargetException -> 0x0316 }
            java.lang.Object r0 = r0.invoke(r5, r7)     // Catch:{ IllegalAccessException -> 0x0318, InvocationTargetException -> 0x0316 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ IllegalAccessException -> 0x0318, InvocationTargetException -> 0x0316 }
            if (r0 == 0) goto L_0x031a
            int r10 = r0.intValue()     // Catch:{ IllegalAccessException -> 0x0318, InvocationTargetException -> 0x0316 }
            goto L_0x0332
        L_0x0316:
            r0 = move-exception
            goto L_0x0321
        L_0x0318:
            r0 = move-exception
            goto L_0x0321
        L_0x031a:
            r10 = r6
            goto L_0x0332
        L_0x031c:
            r0 = move-exception
        L_0x031d:
            r6 = 0
            goto L_0x0321
        L_0x031f:
            r0 = move-exception
            goto L_0x031d
        L_0x0321:
            java.lang.String r5 = "JobSchedulerCompat"
            r7 = 6
            boolean r7 = android.util.Log.isLoggable(r5, r7)
            if (r7 == 0) goto L_0x031a
            java.lang.String r7 = "myUserId invocation illegal"
            android.util.Log.e(r5, r7, r0)
            goto L_0x031a
        L_0x0330:
            r6 = 0
            goto L_0x031a
        L_0x0332:
            java.lang.String r5 = "UploadAlarm"
            java.lang.String r0 = "com.google.android.gms"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)     // Catch:{ IllegalAccessException -> 0x0347, InvocationTargetException -> 0x0345 }
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0, r6, r5}     // Catch:{ IllegalAccessException -> 0x0347, InvocationTargetException -> 0x0345 }
            java.lang.Object r0 = r4.invoke(r3, r0)     // Catch:{ IllegalAccessException -> 0x0347, InvocationTargetException -> 0x0345 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ IllegalAccessException -> 0x0347, InvocationTargetException -> 0x0345 }
            goto L_0x0350
        L_0x0345:
            r0 = move-exception
            goto L_0x0348
        L_0x0347:
            r0 = move-exception
        L_0x0348:
            java.lang.String r4 = "error calling scheduleAsPackage"
            android.util.Log.e(r5, r4, r0)
            r3.schedule(r2)
        L_0x0350:
            return
        L_0x0351:
            r3.schedule(r2)
            return
        L_0x0355:
            B2.Z r0 = r1.a()
            java.lang.String r2 = "No network"
            B2.X r0 = r0.f906F
            r0.f(r2)
            B2.g0 r0 = r1.g0()
            B2.Z1 r2 = r0.f1090a
            r2.k0()
            B2.v0 r3 = r2.c()
            r3.r()
            boolean r3 = r0.f1091b
            if (r3 == 0) goto L_0x0375
            goto L_0x03a3
        L_0x0375:
            B2.z0 r3 = r2.f924C
            android.content.Context r3 = r3.f1409r
            android.content.IntentFilter r4 = new android.content.IntentFilter
            java.lang.String r5 = "android.net.conn.CONNECTIVITY_CHANGE"
            r4.<init>(r5)
            r3.registerReceiver(r0, r4)
            B2.d0 r3 = r2.f947s
            S(r3)
            boolean r3 = r3.L()
            r0.f1092c = r3
            B2.Z r2 = r2.a()
            boolean r3 = r0.f1092c
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r4 = "Registering connectivity change receiver. Network connected"
            B2.X r2 = r2.f906F
            r2.g(r4, r3)
            r2 = r17
            r0.f1091b = r2
        L_0x03a3:
            B2.P1 r0 = r1.f950v
            S(r0)
            r0.v()
            return
        L_0x03ac:
            B2.Z r0 = r1.a()
            java.lang.String r2 = "Nothing to upload or uploading impossible"
            B2.X r0 = r0.f906F
            r0.f(r2)
            B2.g0 r0 = r1.g0()
            r0.a()
            B2.P1 r0 = r1.f950v
            S(r0)
            r0.v()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.L():void");
    }

    public final void M() {
        c().r();
        if (this.f930K || this.f931L || this.f932M) {
            Z a6 = a();
            a6.f906F.i("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f930K), Boolean.valueOf(this.f931L), Boolean.valueOf(this.f932M));
            return;
        }
        a().f906F.f("Stopping uploading service(s)");
        ArrayList arrayList = this.f927G;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ArrayList arrayList2 = this.f927G;
            y.h(arrayList2);
            arrayList2.clear();
        }
    }

    public final Boolean N(C0029f0 f0Var) {
        try {
            int i6 = (f0Var.P() > -2147483648L ? 1 : (f0Var.P() == -2147483648L ? 0 : -1));
            C0088z0 z0Var = this.f924C;
            if (i6 != 0) {
                if (f0Var.P() == ((long) C2503b.a(z0Var.f1409r).d(0, f0Var.D()).versionCode)) {
                    return Boolean.TRUE;
                }
            } else {
                String str = C2503b.a(z0Var.f1409r).d(0, f0Var.D()).versionName;
                String N6 = f0Var.N();
                if (N6 != null && N6.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final h2 O(String str) {
        String str2 = str;
        C0055o oVar = this.f948t;
        S(oVar);
        C0029f0 v02 = oVar.v0(str2);
        if (v02 == null || TextUtils.isEmpty(v02.N())) {
            a().E.g("No app data available; dropping", str2);
            return null;
        }
        Boolean N6 = N(v02);
        if (N6 == null || N6.booleanValue()) {
            String G6 = v02.G();
            String N7 = v02.N();
            long P6 = v02.P();
            C0088z0 z0Var = v02.f1056a;
            C0076v0 v0Var = z0Var.f1415x;
            C0088z0.l(v0Var);
            v0Var.r();
            String str3 = v02.f1066l;
            C0076v0 v0Var2 = z0Var.f1415x;
            C0088z0.l(v0Var2);
            v0Var2.r();
            long j = v02.f1067m;
            C0076v0 v0Var3 = z0Var.f1415x;
            C0088z0.l(v0Var3);
            v0Var3.r();
            long j5 = j;
            long j6 = v02.f1068n;
            C0076v0 v0Var4 = z0Var.f1415x;
            C0088z0.l(v0Var4);
            v0Var4.r();
            boolean z3 = v02.f1069o;
            long j7 = j5;
            String J6 = v02.J();
            C0076v0 v0Var5 = z0Var.f1415x;
            C0088z0.l(v0Var5);
            v0Var5.r();
            boolean z6 = v02.f1070p;
            Boolean w6 = v02.w();
            long b6 = v02.b();
            C0076v0 v0Var6 = z0Var.f1415x;
            C0088z0.l(v0Var6);
            v0Var6.r();
            ArrayList arrayList = v02.f1073s;
            String g6 = b(str).g();
            boolean y2 = v02.y();
            C0076v0 v0Var7 = z0Var.f1415x;
            C0088z0.l(v0Var7);
            v0Var7.r();
            long j8 = v02.f1076v;
            String str4 = G6;
            P0 b7 = b(str);
            long j9 = j8;
            String str5 = n0(str).f1291b;
            C0076v0 v0Var8 = z0Var.f1415x;
            C0088z0.l(v0Var8);
            v0Var8.r();
            int i6 = v02.f1078x;
            C0076v0 v0Var9 = z0Var.f1415x;
            C0088z0.l(v0Var9);
            v0Var9.r();
            String str6 = str5;
            int i7 = i6;
            long j10 = v02.f1040B;
            long j11 = j10;
            return new h2(str, str4, N7, P6, str3, j7, j6, (String) null, z3, false, J6, 0, 0, z6, false, w6, b6, (List) arrayList, g6, "", (String) null, y2, j9, b7.f818b, str6, i7, j11, v02.C(), v02.s(), 0, v02.t());
        }
        Z a6 = a();
        a6.f910x.g("App version does not match; dropping. appId", Z.z(str2));
        return null;
    }

    public final boolean P(String str, String str2) {
        C0055o oVar = this.f948t;
        S(oVar);
        C0072u R6 = oVar.R("events", str, str2);
        if (R6 == null || R6.f1342c < 1) {
            return true;
        }
        return false;
    }

    public final void U(c2 c2Var, h2 h2Var) {
        long j;
        int i6;
        c2 c2Var2 = c2Var;
        h2 h2Var2 = h2Var;
        c().r();
        k0();
        if (Q(h2Var2)) {
            if (!h2Var2.f1149y) {
                a0(h2Var2);
                return;
            }
            f2 j02 = j0();
            String str = c2Var2.f1007s;
            int v02 = j02.v0(str);
            c cVar = this.f945a0;
            if (v02 != 0) {
                j0();
                d0();
                int i7 = 0;
                String w6 = f2.w(24, str, true);
                if (str != null) {
                    i7 = str.length();
                }
                j0();
                f2.H(cVar, h2Var2.f1142r, v02, "_ev", w6, i7);
                return;
            }
            c cVar2 = cVar;
            int E6 = j0().E(str, c2Var2.b());
            if (E6 != 0) {
                j0();
                d0();
                String w7 = f2.w(24, str, true);
                Object b6 = c2Var2.b();
                if (b6 == null || (!(b6 instanceof String) && !(b6 instanceof CharSequence))) {
                    i6 = 0;
                } else {
                    i6 = b6.toString().length();
                }
                j0();
                f2.H(cVar2, h2Var2.f1142r, E6, "_ev", w7, i6);
                return;
            }
            c cVar3 = cVar2;
            Object F6 = j0().F(str, c2Var2.b());
            if (F6 != null) {
                boolean equals = "_sid".equals(str);
                long j5 = 0;
                String str2 = h2Var2.f1142r;
                if (equals) {
                    y.h(str2);
                    C0055o oVar = this.f948t;
                    S(oVar);
                    d2 n0 = oVar.n0(str2, "_sno");
                    if (n0 != null) {
                        Object obj = n0.f1023e;
                        if (obj instanceof Long) {
                            j = ((Long) obj).longValue();
                            U(new c2(c2Var2.f1008t, Long.valueOf(j + 1), "_sno", c2Var2.f1011w), h2Var2);
                        }
                    }
                    if (n0 != null) {
                        a().f902A.g("Retrieved last session number from database does not contain a valid (long) value", n0.f1023e);
                    }
                    C0055o oVar2 = this.f948t;
                    S(oVar2);
                    C0072u R6 = oVar2.R("events", str2, "_s");
                    if (R6 != null) {
                        Z a6 = a();
                        long j6 = R6.f1342c;
                        a6.f906F.g("Backfill the session number. Last used session number", Long.valueOf(j6));
                        j = j6;
                    } else {
                        j = 0;
                    }
                    U(new c2(c2Var2.f1008t, Long.valueOf(j + 1), "_sno", c2Var2.f1011w), h2Var2);
                }
                y.h(str2);
                String str3 = c2Var2.f1011w;
                y.h(str3);
                d2 d2Var = new d2(str2, str3, str, c2Var2.f1008t, F6);
                Z a7 = a();
                C0088z0 z0Var = this.f924C;
                T t4 = z0Var.f1391A;
                String str4 = d2Var.f1021c;
                a7.f906F.h(t4.c(str4), F6, "Setting user property");
                C0055o oVar3 = this.f948t;
                S(oVar3);
                oVar3.f0();
                try {
                    boolean equals2 = "_id".equals(str4);
                    Object obj2 = d2Var.f1023e;
                    if (equals2) {
                        C0055o oVar4 = this.f948t;
                        S(oVar4);
                        d2 n02 = oVar4.n0(str2, "_id");
                        if (n02 != null && !obj2.equals(n02.f1023e)) {
                            C0055o oVar5 = this.f948t;
                            S(oVar5);
                            oVar5.l0(str2, "_lair");
                        }
                    }
                    a0(h2Var2);
                    C0055o oVar6 = this.f948t;
                    S(oVar6);
                    boolean m02 = oVar6.m0(d2Var);
                    if ("_sid".equals(str)) {
                        C0023d0 d0Var = this.f952x;
                        S(d0Var);
                        String str5 = h2Var2.f1132L;
                        if (!TextUtils.isEmpty(str5)) {
                            j5 = d0Var.c0(str5.getBytes(Charset.forName("UTF-8")));
                        }
                        long j7 = j5;
                        C0055o oVar7 = this.f948t;
                        S(oVar7);
                        C0029f0 v03 = oVar7.v0(str2);
                        if (v03 != null) {
                            v03.A(j7);
                            if (v03.o()) {
                                C0055o oVar8 = this.f948t;
                                S(oVar8);
                                oVar8.w0(v03, false);
                            }
                        }
                    }
                    C0055o oVar9 = this.f948t;
                    S(oVar9);
                    oVar9.g0();
                    if (!m02) {
                        a().f910x.h(z0Var.f1391A.c(str4), obj2, "Too many unique user properties are set. Ignoring user property");
                        j0();
                        f2.H(cVar3, str2, 9, (String) null, (String) null, 0);
                    }
                    C0055o oVar10 = this.f948t;
                    S(oVar10);
                    oVar10.h0();
                } catch (Throwable th) {
                    C0055o oVar11 = this.f948t;
                    S(oVar11);
                    oVar11.h0();
                    throw th;
                }
            }
        }
    }

    public final void V(String str, h2 h2Var) {
        long j;
        c().r();
        k0();
        if (Q(h2Var)) {
            if (!h2Var.f1149y) {
                a0(h2Var);
                return;
            }
            Boolean T6 = T(h2Var);
            if (!"_npa".equals(str) || T6 == null) {
                Z a6 = a();
                C0088z0 z0Var = this.f924C;
                a6.E.g("Removing user property", z0Var.f1391A.c(str));
                C0055o oVar = this.f948t;
                S(oVar);
                oVar.f0();
                try {
                    a0(h2Var);
                    boolean equals = "_id".equals(str);
                    String str2 = h2Var.f1142r;
                    if (equals) {
                        C0055o oVar2 = this.f948t;
                        S(oVar2);
                        y.h(str2);
                        oVar2.l0(str2, "_lair");
                    }
                    C0055o oVar3 = this.f948t;
                    S(oVar3);
                    y.h(str2);
                    oVar3.l0(str2, str);
                    C0055o oVar4 = this.f948t;
                    S(oVar4);
                    oVar4.g0();
                    a().E.g("User property removed", z0Var.f1391A.c(str));
                    C0055o oVar5 = this.f948t;
                    S(oVar5);
                    oVar5.h0();
                } catch (Throwable th) {
                    Throwable th2 = th;
                    C0055o oVar6 = this.f948t;
                    S(oVar6);
                    oVar6.h0();
                    throw th2;
                }
            } else {
                a().E.f("Falling back to manifest metadata value for ad personalization");
                e().getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (true != T6.booleanValue()) {
                    j = 0;
                } else {
                    j = 1;
                }
                U(new c2(currentTimeMillis, Long.valueOf(j), "_npa", "auto"), h2Var);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x0284 A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02a8 A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02bd A[SYNTHETIC, Splitter:B:112:0x02bd] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x034f A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x036e A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x03da A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0108 A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x010f A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x011a A[SYNTHETIC, Splitter:B:52:0x011a] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0127 A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0135 A[Catch:{ RuntimeException -> 0x0221, all -> 0x00c0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W(B2.h2 r33) {
        /*
            r32 = this;
            r1 = r32
            r2 = r33
            B2.z0 r3 = r1.f924C
            java.lang.String r4 = "_sysu"
            java.lang.String r5 = "_sys"
            java.lang.String r6 = "_pfo"
            java.lang.String r0 = "com.android.vending"
            java.lang.String r7 = "_npa"
            java.lang.String r8 = "_uwa"
            B2.v0 r9 = r1.c()
            r9.r()
            r1.k0()
            i2.y.h(r2)
            java.lang.String r9 = r2.f1142r
            i2.y.e(r9)
            boolean r10 = Q(r2)
            if (r10 != 0) goto L_0x002b
            return
        L_0x002b:
            B2.o r10 = r1.f948t
            S(r10)
            B2.f0 r10 = r10.v0(r9)
            r11 = 0
            r12 = 0
            if (r10 == 0) goto L_0x0063
            java.lang.String r14 = r10.G()
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 == 0) goto L_0x0063
            java.lang.String r14 = r2.f1143s
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 != 0) goto L_0x0063
            r10.f(r12)
            B2.o r14 = r1.f948t
            S(r14)
            r14.w0(r10, r11)
            B2.r0 r10 = r1.f946r
            S(r10)
            r10.r()
            s.e r10 = r10.f1304z
            r10.remove(r9)
        L_0x0063:
            boolean r10 = r2.f1149y
            if (r10 != 0) goto L_0x006b
            r32.a0(r33)
            return
        L_0x006b:
            long r14 = r2.f1125C
            int r10 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r10 != 0) goto L_0x007c
            m2.a r10 = r1.e()
            r10.getClass()
            long r14 = java.lang.System.currentTimeMillis()
        L_0x007c:
            r17 = r14
            r10 = 1
            int r14 = r2.f1126D
            if (r14 == 0) goto L_0x0099
            if (r14 == r10) goto L_0x0099
            B2.Z r15 = r1.a()
            B2.Y r12 = B2.Z.z(r9)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            java.lang.String r14 = "Incorrect app type, assuming installed app. appId, appType"
            B2.X r15 = r15.f902A
            r15.h(r12, r13, r14)
            r14 = r11
        L_0x0099:
            B2.o r12 = r1.f948t
            S(r12)
            r12.f0()
            B2.o r12 = r1.f948t     // Catch:{ all -> 0x00c0 }
            S(r12)     // Catch:{ all -> 0x00c0 }
            B2.d2 r12 = r12.n0(r9, r7)     // Catch:{ all -> 0x00c0 }
            java.lang.Boolean r13 = T(r2)     // Catch:{ all -> 0x00c0 }
            if (r12 == 0) goto L_0x00c3
            java.lang.String r15 = "auto"
            r25 = 1
            java.lang.String r10 = r12.f1020b     // Catch:{ all -> 0x00c0 }
            boolean r10 = r15.equals(r10)     // Catch:{ all -> 0x00c0 }
            if (r10 == 0) goto L_0x00bd
            goto L_0x00c5
        L_0x00bd:
            r10 = r17
            goto L_0x00fb
        L_0x00c0:
            r0 = move-exception
            goto L_0x040e
        L_0x00c3:
            r25 = 1
        L_0x00c5:
            if (r13 == 0) goto L_0x00f4
            B2.c2 r16 = new B2.c2     // Catch:{ all -> 0x00c0 }
            java.lang.String r20 = "_npa"
            boolean r7 = r13.booleanValue()     // Catch:{ all -> 0x00c0 }
            r10 = 1
            if (r10 == r7) goto L_0x00d5
            r10 = 0
            goto L_0x00d7
        L_0x00d5:
            r10 = r25
        L_0x00d7:
            java.lang.Long r19 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x00c0 }
            java.lang.String r21 = "auto"
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x00c0 }
            r7 = r16
            r10 = r17
            if (r12 == 0) goto L_0x00f0
            java.lang.Object r12 = r12.f1023e     // Catch:{ all -> 0x00c0 }
            java.lang.Long r13 = r7.f1009u     // Catch:{ all -> 0x00c0 }
            boolean r12 = r12.equals(r13)     // Catch:{ all -> 0x00c0 }
            if (r12 != 0) goto L_0x00fb
        L_0x00f0:
            r1.U(r7, r2)     // Catch:{ all -> 0x00c0 }
            goto L_0x00fb
        L_0x00f4:
            r10 = r17
            if (r12 == 0) goto L_0x00fb
            r1.V(r7, r2)     // Catch:{ all -> 0x00c0 }
        L_0x00fb:
            B2.h r7 = r1.d0()     // Catch:{ all -> 0x00c0 }
            B2.G r12 = B2.H.f702c1     // Catch:{ all -> 0x00c0 }
            r13 = 0
            boolean r7 = r7.B(r13, r12)     // Catch:{ all -> 0x00c0 }
            if (r7 == 0) goto L_0x010f
            r7 = r14
            long r13 = r2.U     // Catch:{ all -> 0x00c0 }
            r1.Z(r2, r13)     // Catch:{ all -> 0x00c0 }
            goto L_0x0113
        L_0x010f:
            r7 = r14
            r1.Z(r2, r10)     // Catch:{ all -> 0x00c0 }
        L_0x0113:
            r32.a0(r33)     // Catch:{ all -> 0x00c0 }
            java.lang.String r13 = "events"
            if (r7 != 0) goto L_0x0127
            B2.o r7 = r1.f948t     // Catch:{ all -> 0x00c0 }
            S(r7)     // Catch:{ all -> 0x00c0 }
            java.lang.String r14 = "_f"
            B2.u r7 = r7.R(r13, r9, r14)     // Catch:{ all -> 0x00c0 }
            r15 = 0
            goto L_0x0133
        L_0x0127:
            B2.o r7 = r1.f948t     // Catch:{ all -> 0x00c0 }
            S(r7)     // Catch:{ all -> 0x00c0 }
            java.lang.String r14 = "_v"
            B2.u r7 = r7.R(r13, r9, r14)     // Catch:{ all -> 0x00c0 }
            r15 = 1
        L_0x0133:
            if (r7 != 0) goto L_0x03da
            r13 = 3600000(0x36ee80, double:1.7786363E-317)
            long r17 = r10 / r13
            long r17 = r17 + r25
            long r17 = r17 * r13
            java.lang.String r7 = "_dac"
            java.lang.String r13 = "_et"
            java.lang.String r14 = "_r"
            java.lang.String r12 = "_c"
            r20 = r10
            boolean r10 = r2.f1127F
            if (r15 != 0) goto L_0x038a
            B2.c2 r16 = new B2.c2     // Catch:{ all -> 0x00c0 }
            r27 = r17
            r17 = r20
            java.lang.String r20 = "_fot"
            java.lang.Long r19 = java.lang.Long.valueOf(r27)     // Catch:{ all -> 0x00c0 }
            java.lang.String r21 = "auto"
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x00c0 }
            r11 = r16
            r1.U(r11, r2)     // Catch:{ all -> 0x00c0 }
            B2.v0 r11 = r1.c()     // Catch:{ all -> 0x00c0 }
            r11.r()     // Catch:{ all -> 0x00c0 }
            B2.n0 r11 = r1.f923B     // Catch:{ all -> 0x00c0 }
            i2.y.h(r11)     // Catch:{ all -> 0x00c0 }
            B2.z0 r15 = r11.f1242b
            if (r9 == 0) goto L_0x0178
            boolean r16 = r9.isEmpty()     // Catch:{ all -> 0x00c0 }
            if (r16 == 0) goto L_0x0181
        L_0x0178:
            r30 = r3
            r31 = r9
            r29 = r10
            r0 = r15
            goto L_0x024e
        L_0x0181:
            r29 = r10
            B2.v0 r10 = r15.f1415x     // Catch:{ all -> 0x00c0 }
            r16 = r10
            android.content.Context r10 = r15.f1409r
            B2.C0088z0.l(r16)     // Catch:{ all -> 0x00c0 }
            r16.r()     // Catch:{ all -> 0x00c0 }
            boolean r16 = r11.a()     // Catch:{ all -> 0x00c0 }
            B2.Z r2 = r15.f1414w
            if (r16 != 0) goto L_0x01a7
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x00c0 }
            B2.X r0 = r2.f905D     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Install Referrer Reporter is not available"
            r0.f(r2)     // Catch:{ all -> 0x00c0 }
            r30 = r3
            r31 = r9
            goto L_0x025a
        L_0x01a7:
            r30 = r3
            B2.m0 r3 = new B2.m0     // Catch:{ all -> 0x00c0 }
            r3.<init>(r11, r9)     // Catch:{ all -> 0x00c0 }
            B2.v0 r15 = r15.f1415x     // Catch:{ all -> 0x00c0 }
            B2.C0088z0.l(r15)     // Catch:{ all -> 0x00c0 }
            r15.r()     // Catch:{ all -> 0x00c0 }
            android.content.Intent r15 = new android.content.Intent     // Catch:{ all -> 0x00c0 }
            r16 = r11
            java.lang.String r11 = "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE"
            r15.<init>(r11)     // Catch:{ all -> 0x00c0 }
            android.content.ComponentName r11 = new android.content.ComponentName     // Catch:{ all -> 0x00c0 }
            r31 = r9
            java.lang.String r9 = "com.google.android.finsky.externalreferrer.GetInstallReferrerService"
            r11.<init>(r0, r9)     // Catch:{ all -> 0x00c0 }
            r15.setComponent(r11)     // Catch:{ all -> 0x00c0 }
            android.content.pm.PackageManager r9 = r10.getPackageManager()     // Catch:{ all -> 0x00c0 }
            if (r9 != 0) goto L_0x01dd
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x00c0 }
            B2.X r0 = r2.f903B     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Failed to obtain Package Manager to verify binding conditions for Install Referrer"
            r0.f(r2)     // Catch:{ all -> 0x00c0 }
            goto L_0x025a
        L_0x01dd:
            r11 = 0
            java.util.List r9 = r9.queryIntentServices(r15, r11)     // Catch:{ all -> 0x00c0 }
            if (r9 == 0) goto L_0x0243
            boolean r19 = r9.isEmpty()     // Catch:{ all -> 0x00c0 }
            if (r19 != 0) goto L_0x0243
            java.lang.Object r9 = r9.get(r11)     // Catch:{ all -> 0x00c0 }
            r11 = r15
            android.content.pm.ResolveInfo r9 = (android.content.pm.ResolveInfo) r9     // Catch:{ all -> 0x00c0 }
            android.content.pm.ServiceInfo r9 = r9.serviceInfo     // Catch:{ all -> 0x00c0 }
            if (r9 == 0) goto L_0x025a
            java.lang.String r15 = r9.packageName     // Catch:{ all -> 0x00c0 }
            java.lang.String r9 = r9.name     // Catch:{ all -> 0x00c0 }
            if (r9 == 0) goto L_0x0238
            boolean r0 = r0.equals(r15)     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x0238
            boolean r0 = r16.a()     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x0238
            android.content.Intent r0 = new android.content.Intent     // Catch:{ all -> 0x00c0 }
            r0.<init>(r11)     // Catch:{ all -> 0x00c0 }
            l2.a r9 = l2.C2388a.b()     // Catch:{ RuntimeException -> 0x0221 }
            r11 = 1
            boolean r0 = r9.a(r10, r0, r3, r11)     // Catch:{ RuntimeException -> 0x0221 }
            B2.C0088z0.l(r2)     // Catch:{ RuntimeException -> 0x0221 }
            B2.X r3 = r2.f906F     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r9 = "Install Referrer Service is"
            if (r0 == 0) goto L_0x0223
            java.lang.String r0 = "available"
            goto L_0x0225
        L_0x0221:
            r0 = move-exception
            goto L_0x0229
        L_0x0223:
            java.lang.String r0 = "not available"
        L_0x0225:
            r3.g(r9, r0)     // Catch:{ RuntimeException -> 0x0221 }
            goto L_0x025a
        L_0x0229:
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x00c0 }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x00c0 }
            java.lang.String r3 = "Exception occurred while binding to Install Referrer Service"
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x00c0 }
            r2.g(r3, r0)     // Catch:{ all -> 0x00c0 }
            goto L_0x025a
        L_0x0238:
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x00c0 }
            B2.X r0 = r2.f902A     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Play Store version 8.3.73 or higher required for Install Referrer"
            r0.f(r2)     // Catch:{ all -> 0x00c0 }
            goto L_0x025a
        L_0x0243:
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x00c0 }
            B2.X r0 = r2.f905D     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Play Service for fetching Install Referrer is unavailable on device"
            r0.f(r2)     // Catch:{ all -> 0x00c0 }
            goto L_0x025a
        L_0x024e:
            B2.Z r0 = r0.f1414w     // Catch:{ all -> 0x00c0 }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x00c0 }
            B2.X r0 = r0.f903B     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Install Referrer Reporter was called with invalid app package name"
            r0.f(r2)     // Catch:{ all -> 0x00c0 }
        L_0x025a:
            B2.v0 r0 = r1.c()     // Catch:{ all -> 0x00c0 }
            r0.r()     // Catch:{ all -> 0x00c0 }
            r1.k0()     // Catch:{ all -> 0x00c0 }
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ all -> 0x00c0 }
            r2.<init>()     // Catch:{ all -> 0x00c0 }
            r9 = r25
            r2.putLong(r12, r9)     // Catch:{ all -> 0x00c0 }
            r2.putLong(r14, r9)     // Catch:{ all -> 0x00c0 }
            r11 = 0
            r2.putLong(r8, r11)     // Catch:{ all -> 0x00c0 }
            r2.putLong(r6, r11)     // Catch:{ all -> 0x00c0 }
            r2.putLong(r5, r11)     // Catch:{ all -> 0x00c0 }
            r2.putLong(r4, r11)     // Catch:{ all -> 0x00c0 }
            r2.putLong(r13, r9)     // Catch:{ all -> 0x00c0 }
            if (r29 == 0) goto L_0x0287
            r2.putLong(r7, r9)     // Catch:{ all -> 0x00c0 }
        L_0x0287:
            i2.y.h(r31)     // Catch:{ all -> 0x00c0 }
            B2.o r0 = r1.f948t     // Catch:{ all -> 0x00c0 }
            S(r0)     // Catch:{ all -> 0x00c0 }
            i2.y.e(r31)     // Catch:{ all -> 0x00c0 }
            r0.r()     // Catch:{ all -> 0x00c0 }
            r0.s()     // Catch:{ all -> 0x00c0 }
            r3 = r31
            long r11 = r0.F(r3)     // Catch:{ all -> 0x00c0 }
            r7 = r30
            android.content.Context r0 = r7.f1409r     // Catch:{ all -> 0x00c0 }
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch:{ all -> 0x00c0 }
            if (r0 != 0) goto L_0x02bd
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x00c0 }
            B2.X r0 = r0.f910x     // Catch:{ all -> 0x00c0 }
            java.lang.String r4 = "PackageManager is null, first open report might be inaccurate. appId"
            B2.Y r3 = B2.Z.z(r3)     // Catch:{ all -> 0x00c0 }
            r0.g(r4, r3)     // Catch:{ all -> 0x00c0 }
            r8 = r33
        L_0x02b9:
            r22 = 0
            goto L_0x036a
        L_0x02bd:
            android.content.Context r0 = r7.f1409r     // Catch:{ NameNotFoundException -> 0x02c9 }
            B2.a2 r0 = o2.C2503b.a(r0)     // Catch:{ NameNotFoundException -> 0x02c9 }
            r15 = 0
            android.content.pm.PackageInfo r0 = r0.d(r15, r3)     // Catch:{ NameNotFoundException -> 0x02c9 }
            goto L_0x02da
        L_0x02c9:
            r0 = move-exception
            B2.Z r9 = r1.a()     // Catch:{ all -> 0x00c0 }
            B2.X r9 = r9.f910x     // Catch:{ all -> 0x00c0 }
            java.lang.String r10 = "Package info is null, first open report might be inaccurate. appId"
            B2.Y r13 = B2.Z.z(r3)     // Catch:{ all -> 0x00c0 }
            r9.h(r13, r0, r10)     // Catch:{ all -> 0x00c0 }
            r0 = 0
        L_0x02da:
            if (r0 == 0) goto L_0x032d
            long r9 = r0.firstInstallTime     // Catch:{ all -> 0x00c0 }
            r22 = 0
            int r13 = (r9 > r22 ? 1 : (r9 == r22 ? 0 : -1))
            if (r13 == 0) goto L_0x032d
            long r13 = r0.lastUpdateTime     // Catch:{ all -> 0x00c0 }
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x030e
            B2.h r0 = r1.d0()     // Catch:{ all -> 0x00c0 }
            B2.G r9 = B2.H.f662I0     // Catch:{ all -> 0x00c0 }
            r10 = 0
            boolean r0 = r0.B(r10, r9)     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x0308
            r22 = 0
            int r0 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r0 != 0) goto L_0x0306
            r13 = 1
            r2.putLong(r8, r13)     // Catch:{ all -> 0x00c0 }
            r0 = 0
            r11 = 0
            goto L_0x0310
        L_0x0306:
            r0 = 0
            goto L_0x0310
        L_0x0308:
            r13 = 1
            r2.putLong(r8, r13)     // Catch:{ all -> 0x00c0 }
            goto L_0x0306
        L_0x030e:
            r10 = 0
            r0 = 1
        L_0x0310:
            B2.c2 r16 = new B2.c2     // Catch:{ all -> 0x00c0 }
            java.lang.String r20 = "_fi"
            r8 = 1
            if (r8 == r0) goto L_0x031a
            r8 = 0
            goto L_0x031c
        L_0x031a:
            r8 = 1
        L_0x031c:
            java.lang.Long r19 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x00c0 }
            java.lang.String r21 = "auto"
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x00c0 }
            r0 = r16
            r8 = r33
            r1.U(r0, r8)     // Catch:{ all -> 0x00c0 }
            goto L_0x0330
        L_0x032d:
            r8 = r33
            r10 = 0
        L_0x0330:
            android.content.Context r0 = r7.f1409r     // Catch:{ NameNotFoundException -> 0x033c }
            B2.a2 r0 = o2.C2503b.a(r0)     // Catch:{ NameNotFoundException -> 0x033c }
            r15 = 0
            android.content.pm.ApplicationInfo r13 = r0.b(r15, r3)     // Catch:{ NameNotFoundException -> 0x033c }
            goto L_0x034d
        L_0x033c:
            r0 = move-exception
            B2.Z r7 = r1.a()     // Catch:{ all -> 0x00c0 }
            B2.X r7 = r7.f910x     // Catch:{ all -> 0x00c0 }
            java.lang.String r9 = "Application info is null, first open report might be inaccurate. appId"
            B2.Y r3 = B2.Z.z(r3)     // Catch:{ all -> 0x00c0 }
            r7.h(r3, r0, r9)     // Catch:{ all -> 0x00c0 }
            r13 = r10
        L_0x034d:
            if (r13 == 0) goto L_0x02b9
            int r0 = r13.flags     // Catch:{ all -> 0x00c0 }
            r24 = 1
            r0 = r0 & 1
            if (r0 == 0) goto L_0x035d
            r9 = 1
            r2.putLong(r5, r9)     // Catch:{ all -> 0x00c0 }
            goto L_0x035f
        L_0x035d:
            r9 = 1
        L_0x035f:
            int r0 = r13.flags     // Catch:{ all -> 0x00c0 }
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x02b9
            r2.putLong(r4, r9)     // Catch:{ all -> 0x00c0 }
            goto L_0x02b9
        L_0x036a:
            int r0 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r0 < 0) goto L_0x0371
            r2.putLong(r6, r11)     // Catch:{ all -> 0x00c0 }
        L_0x0371:
            B2.x r16 = new B2.x     // Catch:{ all -> 0x00c0 }
            r20 = r17
            java.lang.String r17 = "_f"
            B2.w r0 = new B2.w     // Catch:{ all -> 0x00c0 }
            r0.<init>(r2)     // Catch:{ all -> 0x00c0 }
            java.lang.String r19 = "auto"
            r18 = r0
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x00c0 }
            r0 = r16
            r1.i(r0, r8)     // Catch:{ all -> 0x00c0 }
            goto L_0x03fd
        L_0x038a:
            r8 = r2
            r29 = r10
            r27 = r17
            r17 = r20
            B2.c2 r16 = new B2.c2     // Catch:{ all -> 0x00c0 }
            java.lang.String r20 = "_fvt"
            java.lang.Long r19 = java.lang.Long.valueOf(r27)     // Catch:{ all -> 0x00c0 }
            java.lang.String r21 = "auto"
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x00c0 }
            r0 = r16
            r1.U(r0, r8)     // Catch:{ all -> 0x00c0 }
            B2.v0 r0 = r1.c()     // Catch:{ all -> 0x00c0 }
            r0.r()     // Catch:{ all -> 0x00c0 }
            r1.k0()     // Catch:{ all -> 0x00c0 }
            android.os.Bundle r0 = new android.os.Bundle     // Catch:{ all -> 0x00c0 }
            r0.<init>()     // Catch:{ all -> 0x00c0 }
            r9 = 1
            r0.putLong(r12, r9)     // Catch:{ all -> 0x00c0 }
            r0.putLong(r14, r9)     // Catch:{ all -> 0x00c0 }
            r0.putLong(r13, r9)     // Catch:{ all -> 0x00c0 }
            if (r29 == 0) goto L_0x03c2
            r0.putLong(r7, r9)     // Catch:{ all -> 0x00c0 }
        L_0x03c2:
            B2.x r16 = new B2.x     // Catch:{ all -> 0x00c0 }
            r20 = r17
            java.lang.String r17 = "_v"
            B2.w r2 = new B2.w     // Catch:{ all -> 0x00c0 }
            r2.<init>(r0)     // Catch:{ all -> 0x00c0 }
            java.lang.String r19 = "auto"
            r18 = r2
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x00c0 }
            r0 = r16
            r1.i(r0, r8)     // Catch:{ all -> 0x00c0 }
            goto L_0x03fd
        L_0x03da:
            r8 = r2
            r17 = r10
            boolean r0 = r8.f1150z     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x03fd
            android.os.Bundle r0 = new android.os.Bundle     // Catch:{ all -> 0x00c0 }
            r0.<init>()     // Catch:{ all -> 0x00c0 }
            B2.x r16 = new B2.x     // Catch:{ all -> 0x00c0 }
            r20 = r17
            java.lang.String r17 = "_cd"
            B2.w r2 = new B2.w     // Catch:{ all -> 0x00c0 }
            r2.<init>(r0)     // Catch:{ all -> 0x00c0 }
            java.lang.String r19 = "auto"
            r18 = r2
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x00c0 }
            r0 = r16
            r1.i(r0, r8)     // Catch:{ all -> 0x00c0 }
        L_0x03fd:
            B2.o r0 = r1.f948t     // Catch:{ all -> 0x00c0 }
            S(r0)     // Catch:{ all -> 0x00c0 }
            r0.g0()     // Catch:{ all -> 0x00c0 }
            B2.o r0 = r1.f948t
            S(r0)
            r0.h0()
            return
        L_0x040e:
            B2.o r2 = r1.f948t
            S(r2)
            r2.h0()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.W(B2.h2):void");
    }

    public final void X(C0028f fVar, h2 h2Var) {
        C0081x xVar;
        y.e(fVar.f1030r);
        y.h(fVar.f1031s);
        y.h(fVar.f1032t);
        y.e(fVar.f1032t.f1007s);
        c().r();
        k0();
        if (Q(h2Var)) {
            if (!h2Var.f1149y) {
                a0(h2Var);
                return;
            }
            C0028f fVar2 = new C0028f(fVar);
            boolean z3 = false;
            fVar2.f1034v = false;
            C0055o oVar = this.f948t;
            S(oVar);
            oVar.f0();
            try {
                C0055o oVar2 = this.f948t;
                S(oVar2);
                String str = fVar2.f1030r;
                y.h(str);
                C0028f r02 = oVar2.r0(str, fVar2.f1032t.f1007s);
                C0088z0 z0Var = this.f924C;
                if (r02 != null) {
                    if (!r02.f1031s.equals(fVar2.f1031s)) {
                        a().f902A.i("Updating a conditional user property with different origin. name, origin, origin (from DB)", z0Var.f1391A.c(fVar2.f1032t.f1007s), fVar2.f1031s, r02.f1031s);
                    }
                }
                if (r02 != null && r02.f1034v) {
                    fVar2.f1031s = r02.f1031s;
                    fVar2.f1033u = r02.f1033u;
                    fVar2.f1037y = r02.f1037y;
                    fVar2.f1035w = r02.f1035w;
                    fVar2.f1038z = r02.f1038z;
                    fVar2.f1034v = true;
                    c2 c2Var = fVar2.f1032t;
                    fVar2.f1032t = new c2(r02.f1032t.f1008t, c2Var.b(), c2Var.f1007s, r02.f1032t.f1011w);
                } else if (TextUtils.isEmpty(fVar2.f1035w)) {
                    c2 c2Var2 = fVar2.f1032t;
                    fVar2.f1032t = new c2(fVar2.f1033u, c2Var2.b(), c2Var2.f1007s, fVar2.f1032t.f1011w);
                    fVar2.f1034v = true;
                    z3 = true;
                }
                if (fVar2.f1034v) {
                    c2 c2Var3 = fVar2.f1032t;
                    String str2 = fVar2.f1030r;
                    y.h(str2);
                    String str3 = fVar2.f1031s;
                    String str4 = c2Var3.f1007s;
                    long j = c2Var3.f1008t;
                    Object b6 = c2Var3.b();
                    y.h(b6);
                    d2 d2Var = new d2(str2, str3, str4, j, b6);
                    Object obj = d2Var.f1023e;
                    String str5 = d2Var.f1021c;
                    C0055o oVar3 = this.f948t;
                    S(oVar3);
                    if (oVar3.m0(d2Var)) {
                        a().E.i("User property updated immediately", fVar2.f1030r, z0Var.f1391A.c(str5), obj);
                    } else {
                        a().f910x.i("(2)Too many active user properties, ignoring", Z.z(fVar2.f1030r), z0Var.f1391A.c(str5), obj);
                    }
                    if (z3 && (xVar = fVar2.f1038z) != null) {
                        l(new C0081x(xVar, fVar2.f1033u), h2Var);
                    }
                }
                C0055o oVar4 = this.f948t;
                S(oVar4);
                if (oVar4.q0(fVar2)) {
                    a().E.i("Conditional property added", fVar2.f1030r, z0Var.f1391A.c(fVar2.f1032t.f1007s), fVar2.f1032t.b());
                } else {
                    a().f910x.i("Too many conditional properties, ignoring", Z.z(fVar2.f1030r), z0Var.f1391A.c(fVar2.f1032t.f1007s), fVar2.f1032t.b());
                }
                C0055o oVar5 = this.f948t;
                S(oVar5);
                oVar5.g0();
                C0055o oVar6 = this.f948t;
                S(oVar6);
                oVar6.h0();
            } catch (Throwable th) {
                Throwable th2 = th;
                C0055o oVar7 = this.f948t;
                S(oVar7);
                oVar7.h0();
                throw th2;
            }
        }
    }

    public final void Y(C0028f fVar, h2 h2Var) {
        Bundle bundle;
        y.e(fVar.f1030r);
        y.h(fVar.f1032t);
        y.e(fVar.f1032t.f1007s);
        c().r();
        k0();
        if (Q(h2Var)) {
            if (!h2Var.f1149y) {
                a0(h2Var);
                return;
            }
            C0055o oVar = this.f948t;
            S(oVar);
            oVar.f0();
            try {
                a0(h2Var);
                String str = fVar.f1030r;
                y.h(str);
                C0055o oVar2 = this.f948t;
                S(oVar2);
                C0028f r02 = oVar2.r0(str, fVar.f1032t.f1007s);
                C0088z0 z0Var = this.f924C;
                if (r02 != null) {
                    a().E.h(fVar.f1030r, z0Var.f1391A.c(fVar.f1032t.f1007s), "Removing conditional user property");
                    C0055o oVar3 = this.f948t;
                    S(oVar3);
                    oVar3.s0(str, fVar.f1032t.f1007s);
                    if (r02.f1034v) {
                        C0055o oVar4 = this.f948t;
                        S(oVar4);
                        oVar4.l0(str, fVar.f1032t.f1007s);
                    }
                    C0081x xVar = fVar.f1029B;
                    if (xVar != null) {
                        C0078w wVar = xVar.f1378s;
                        if (wVar != null) {
                            bundle = wVar.g();
                        } else {
                            bundle = null;
                        }
                        C0081x S5 = j0().S(xVar.f1377r, bundle, r02.f1031s, xVar.f1380u, true);
                        y.h(S5);
                        l(S5, h2Var);
                    }
                } else {
                    a().f902A.h(Z.z(fVar.f1030r), z0Var.f1391A.c(fVar.f1032t.f1007s), "Conditional user property doesn't exist");
                }
                C0055o oVar5 = this.f948t;
                S(oVar5);
                oVar5.g0();
                C0055o oVar6 = this.f948t;
                S(oVar6);
                oVar6.h0();
            } catch (Throwable th) {
                Throwable th2 = th;
                C0055o oVar7 = this.f948t;
                S(oVar7);
                oVar7.h0();
                throw th2;
            }
        }
    }

    public final void Z(h2 h2Var, long j) {
        boolean z3;
        h2 h2Var2 = h2Var;
        C0055o oVar = this.f948t;
        S(oVar);
        String str = h2Var2.f1142r;
        y.h(str);
        C0029f0 v02 = oVar.v0(str);
        if (v02 != null) {
            j0();
            String G6 = v02.G();
            String str2 = h2Var2.f1143s;
            boolean isEmpty = TextUtils.isEmpty(str2);
            boolean isEmpty2 = TextUtils.isEmpty(G6);
            if (!isEmpty && !isEmpty2) {
                y.h(str2);
                if (!str2.equals(G6)) {
                    a().f902A.g("New GMP App Id passed in. Removing cached database data. appId", Z.z(v02.D()));
                    C0055o oVar2 = this.f948t;
                    S(oVar2);
                    C0088z0 z0Var = (C0088z0) oVar2.f768s;
                    String D5 = v02.D();
                    oVar2.s();
                    oVar2.r();
                    y.e(D5);
                    try {
                        SQLiteDatabase i02 = oVar2.i0();
                        String[] strArr = {D5};
                        int delete = i02.delete("events", "app_id=?", strArr) + i02.delete("user_attributes", "app_id=?", strArr) + i02.delete("conditional_properties", "app_id=?", strArr) + i02.delete("apps", "app_id=?", strArr) + i02.delete("raw_events", "app_id=?", strArr) + i02.delete("raw_events_metadata", "app_id=?", strArr) + i02.delete("event_filters", "app_id=?", strArr) + i02.delete("property_filters", "app_id=?", strArr) + i02.delete("audience_filter_values", "app_id=?", strArr) + i02.delete("consent_settings", "app_id=?", strArr) + i02.delete("default_event_params", "app_id=?", strArr) + i02.delete("trigger_uris", "app_id=?", strArr);
                        C2092o3 o3Var = (C2092o3) C2087n3.f18497s.f18498r.f2518r;
                        if (z0Var.f1412u.B((String) null, H.f720i1)) {
                            delete += i02.delete("no_data_mode_events", "app_id=?", strArr);
                        }
                        if (delete > 0) {
                            Z z6 = z0Var.f1414w;
                            C0088z0.l(z6);
                            z6.f906F.h(D5, Integer.valueOf(delete), "Deleted application data. app, records");
                        }
                    } catch (SQLiteException e4) {
                        Z z7 = z0Var.f1414w;
                        C0088z0.l(z7);
                        z7.f910x.h(Z.z(D5), e4, "Error deleting application data. appId, error");
                    }
                    v02 = null;
                }
            }
        }
        if (v02 != null) {
            boolean z8 = true;
            if (v02.P() == -2147483648L || v02.P() == h2Var2.f1123A) {
                z3 = false;
            } else {
                z3 = true;
            }
            String N6 = v02.N();
            if (v02.P() != -2147483648L || N6 == null || N6.equals(h2Var2.f1144t)) {
                z8 = false;
            }
            if (z3 || z8) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", N6);
                C0081x xVar = new C0081x("_au", new C0078w(bundle), "auto", j);
                if (d0().B((String) null, H.f705d1)) {
                    i(xVar, h2Var2);
                } else {
                    j(xVar, h2Var2);
                }
            }
        }
    }

    public final Z a() {
        C0088z0 z0Var = this.f924C;
        y.h(z0Var);
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        return z3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x021c  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0234  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x028e  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x029a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.C0029f0 a0(B2.h2 r13) {
        /*
            r12 = this;
            B2.v0 r0 = r12.c()
            r0.r()
            r12.k0()
            i2.y.h(r13)
            java.lang.String r2 = r13.f1142r
            i2.y.e(r2)
            java.lang.String r0 = r13.f1131K
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0024
            java.util.HashMap r1 = r12.U
            B2.X1 r3 = new B2.X1
            r3.<init>(r12, r0)
            r1.put(r2, r3)
        L_0x0024:
            B2.o r0 = r12.f948t
            S(r0)
            B2.f0 r0 = r0.v0(r2)
            B2.P0 r1 = r12.b(r2)
            java.lang.String r3 = r13.f1130J
            r4 = 100
            B2.P0 r3 = B2.P0.c(r4, r3)
            B2.P0 r1 = r1.j(r3)
            B2.O0 r3 = B2.O0.AD_STORAGE
            boolean r4 = r1.i(r3)
            java.lang.String r5 = ""
            boolean r8 = r13.E
            if (r4 == 0) goto L_0x0050
            B2.E1 r4 = r12.f954z
            java.lang.String r4 = r4.w(r2, r8)
            goto L_0x0051
        L_0x0050:
            r4 = r5
        L_0x0051:
            B2.O0 r6 = B2.O0.ANALYTICS_STORAGE
            r9 = 0
            r10 = 1
            if (r0 != 0) goto L_0x0077
            B2.f0 r0 = new B2.f0
            B2.z0 r5 = r12.f924C
            r0.<init>(r5, r2)
            boolean r2 = r1.i(r6)
            if (r2 == 0) goto L_0x006b
            java.lang.String r2 = r12.o(r1)
            r0.F(r2)
        L_0x006b:
            boolean r1 = r1.i(r3)
            if (r1 == 0) goto L_0x0074
            r0.I(r4)
        L_0x0074:
            r11 = r9
            goto L_0x0146
        L_0x0077:
            boolean r7 = r1.i(r3)
            if (r7 == 0) goto L_0x012d
            if (r4 == 0) goto L_0x012d
            B2.z0 r7 = r0.f1056a
            B2.v0 r11 = r7.f1415x
            B2.C0088z0.l(r11)
            r11.r()
            java.lang.String r11 = r0.f1060e
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L_0x012d
            B2.v0 r7 = r7.f1415x
            B2.C0088z0.l(r7)
            r7.r()
            java.lang.String r7 = r0.f1060e
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            r0.I(r4)
            if (r8 == 0) goto L_0x0114
            B2.E1 r4 = r12.f954z
            r4.getClass()
            boolean r3 = r1.i(r3)
            if (r3 == 0) goto L_0x00b4
            android.util.Pair r3 = r4.v(r2)
            goto L_0x00bb
        L_0x00b4:
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r5, r4)
        L_0x00bb:
            java.lang.Object r3 = r3.first
            java.lang.String r4 = "00000000-0000-0000-0000-000000000000"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x0114
            if (r7 != 0) goto L_0x0114
            boolean r3 = r1.i(r6)
            if (r3 == 0) goto L_0x00d6
            java.lang.String r1 = r12.o(r1)
            r0.F(r1)
            r11 = r9
            goto L_0x00d7
        L_0x00d6:
            r11 = r10
        L_0x00d7:
            B2.o r1 = r12.f948t
            S(r1)
            java.lang.String r3 = "_id"
            B2.d2 r1 = r1.n0(r2, r3)
            if (r1 == 0) goto L_0x0146
            B2.o r1 = r12.f948t
            S(r1)
            java.lang.String r3 = "_lair"
            B2.d2 r1 = r1.n0(r2, r3)
            if (r1 != 0) goto L_0x0146
            m2.a r1 = r12.e()
            r1.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            B2.d2 r1 = new B2.d2
            r3 = 1
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "auto"
            java.lang.String r4 = "_lair"
            r1.<init>(r2, r3, r4, r5, r7)
            B2.o r2 = r12.f948t
            S(r2)
            r2.m0(r1)
            goto L_0x0146
        L_0x0114:
            java.lang.String r2 = r0.E()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0074
            boolean r2 = r1.i(r6)
            if (r2 == 0) goto L_0x0074
            java.lang.String r1 = r12.o(r1)
            r0.F(r1)
            goto L_0x0074
        L_0x012d:
            java.lang.String r2 = r0.E()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0074
            boolean r2 = r1.i(r6)
            if (r2 == 0) goto L_0x0074
            java.lang.String r1 = r12.o(r1)
            r0.F(r1)
            goto L_0x0074
        L_0x0146:
            java.lang.String r1 = r13.f1143s
            r0.H(r1)
            java.lang.String r1 = r13.f1124B
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0156
            r0.K(r1)
        L_0x0156:
            long r1 = r13.f1146v
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0161
            r0.S(r1)
        L_0x0161:
            java.lang.String r1 = r13.f1144t
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x016c
            r0.O(r1)
        L_0x016c:
            long r1 = r13.f1123A
            r0.Q(r1)
            java.lang.String r1 = r13.f1145u
            if (r1 == 0) goto L_0x0178
            r0.R(r1)
        L_0x0178:
            long r1 = r13.f1147w
            r0.a(r1)
            boolean r1 = r13.f1149y
            r0.d(r1)
            java.lang.String r1 = r13.f1148x
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x018d
            r0.v(r1)
        L_0x018d:
            B2.z0 r1 = r0.f1056a
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            boolean r3 = r0.f1070p
            if (r3 == r8) goto L_0x019f
            r3 = r10
            goto L_0x01a0
        L_0x019f:
            r3 = r9
        L_0x01a0:
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1070p = r8
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            java.lang.Boolean r3 = r0.f1071q
            java.lang.Boolean r4 = r13.f1128G
            boolean r3 = java.util.Objects.equals(r3, r4)
            r3 = r3 ^ r10
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1071q = r4
            long r2 = r13.f1129H
            r0.c(r2)
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            java.lang.String r3 = r0.f1074t
            java.lang.String r4 = r13.f1132L
            boolean r3 = java.util.Objects.equals(r3, r4)
            r3 = r3 ^ r10
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1074t = r4
            com.google.android.gms.internal.measurement.q3 r2 = com.google.android.gms.internal.measurement.C2102q3.f18520s
            J2.n r3 = r2.f18521r
            java.lang.Object r3 = r3.f2518r
            com.google.android.gms.internal.measurement.r3 r3 = (com.google.android.gms.internal.measurement.C2106r3) r3
            B2.h r3 = r12.d0()
            B2.G r4 = B2.H.f668L0
            r5 = 0
            boolean r3 = r3.B(r5, r4)
            if (r3 == 0) goto L_0x01f5
            java.util.List r2 = r13.I
            r0.x(r2)
            goto L_0x020a
        L_0x01f5:
            J2.n r2 = r2.f18521r
            java.lang.Object r2 = r2.f2518r
            com.google.android.gms.internal.measurement.r3 r2 = (com.google.android.gms.internal.measurement.C2106r3) r2
            B2.h r2 = r12.d0()
            B2.G r3 = B2.H.f666K0
            boolean r2 = r2.B(r5, r3)
            if (r2 == 0) goto L_0x020a
            r0.x(r5)
        L_0x020a:
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            boolean r3 = r0.f1075u
            boolean r4 = r13.f1133M
            if (r3 == r4) goto L_0x021c
            r3 = r10
            goto L_0x021d
        L_0x021c:
            r3 = r9
        L_0x021d:
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1075u = r4
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            java.lang.String r3 = r0.f1041C
            java.lang.String r4 = r13.f1139S
            if (r3 == r4) goto L_0x0234
            r3 = r10
            goto L_0x0235
        L_0x0234:
            r3 = r9
        L_0x0235:
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1041C = r4
            com.google.android.gms.internal.measurement.O3.a()
            B2.h r2 = r12.d0()
            B2.G r3 = B2.H.f675P0
            boolean r2 = r2.B(r5, r3)
            if (r2 == 0) goto L_0x0261
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            int r3 = r0.f1078x
            int r4 = r13.f1137Q
            if (r3 == r4) goto L_0x025b
            r3 = r10
            goto L_0x025c
        L_0x025b:
            r3 = r9
        L_0x025c:
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1078x = r4
        L_0x0261:
            long r2 = r13.f1134N
            r0.z(r2)
            B2.v0 r2 = r1.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            boolean r2 = r0.f1053Q
            java.lang.String r3 = r0.f1044G
            java.lang.String r4 = r13.f1140T
            if (r3 == r4) goto L_0x0278
            r3 = r10
            goto L_0x0279
        L_0x0278:
            r3 = r9
        L_0x0279:
            r2 = r2 | r3
            r0.f1053Q = r2
            r0.f1044G = r4
            B2.v0 r1 = r1.f1415x
            B2.C0088z0.l(r1)
            r1.r()
            boolean r1 = r0.f1053Q
            int r2 = r0.I
            int r13 = r13.f1141V
            if (r2 == r13) goto L_0x028f
            r9 = r10
        L_0x028f:
            r1 = r1 | r9
            r0.f1053Q = r1
            r0.I = r13
            boolean r13 = r0.o()
            if (r13 != 0) goto L_0x029e
            if (r11 == 0) goto L_0x029d
            goto L_0x029f
        L_0x029d:
            return r0
        L_0x029e:
            r10 = r11
        L_0x029f:
            B2.o r13 = r12.f948t
            S(r13)
            r13.w0(r0, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.a0(B2.h2):B2.f0");
    }

    public final P0 b(String str) {
        P0 p02 = P0.f816c;
        c().r();
        k0();
        HashMap hashMap = this.f938S;
        P0 p03 = (P0) hashMap.get(str);
        if (p03 == null) {
            C0055o oVar = this.f948t;
            S(oVar);
            p03 = oVar.M(str);
            if (p03 == null) {
                p03 = P0.f816c;
            }
            c().r();
            k0();
            hashMap.put(str, p03);
            C0055o oVar2 = this.f948t;
            S(oVar2);
            oVar2.Y(str, p03);
        }
        return p03;
    }

    public final List b0(h2 h2Var, Bundle bundle) {
        List list;
        int[] iArr;
        h2 h2Var2 = h2Var;
        Bundle bundle2 = bundle;
        c().r();
        O3.a();
        C0034h d02 = d0();
        String str = h2Var2.f1142r;
        if (!d02.B(str, H.f675P0) || str == null) {
            return new ArrayList();
        }
        if (bundle2 != null) {
            int[] intArray = bundle2.getIntArray("uriSources");
            long[] longArray = bundle2.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    a().f910x.f("Uri sources and timestamps do not match");
                } else {
                    int i6 = 0;
                    while (i6 < intArray.length) {
                        C0055o oVar = this.f948t;
                        S(oVar);
                        C0088z0 z0Var = (C0088z0) oVar.f768s;
                        int i7 = intArray[i6];
                        long j = longArray[i6];
                        y.e(str);
                        oVar.r();
                        oVar.s();
                        try {
                            iArr = intArray;
                            try {
                                int delete = oVar.i0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i7), String.valueOf(j)});
                                Z z3 = z0Var.f1414w;
                                C0088z0.l(z3);
                                X x6 = z3.f906F;
                                StringBuilder sb = new StringBuilder(String.valueOf(delete).length() + 46);
                                sb.append("Pruned ");
                                sb.append(delete);
                                sb.append(" trigger URIs. appId, source, timestamp");
                                x6.i(sb.toString(), str, Integer.valueOf(i7), Long.valueOf(j));
                            } catch (SQLiteException e4) {
                                e = e4;
                            }
                        } catch (SQLiteException e6) {
                            e = e6;
                            iArr = intArray;
                            Z z6 = z0Var.f1414w;
                            C0088z0.l(z6);
                            z6.f910x.h(Z.z(str), e, "Error pruning trigger URIs. appId");
                            i6++;
                            intArray = iArr;
                        }
                        i6++;
                        intArray = iArr;
                    }
                }
            }
        }
        C0055o oVar2 = this.f948t;
        S(oVar2);
        String str2 = h2Var2.f1142r;
        y.e(str2);
        oVar2.r();
        oVar2.s();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = oVar2.i0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, (String) null, (String) null, "rowid", (String) null);
            list = arrayList;
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arrayList.add(new O1(cursor.getInt(2), string, cursor.getLong(1)));
                } while (cursor.moveToNext());
                list = arrayList;
            }
        } catch (SQLiteException e7) {
            Z z7 = ((C0088z0) oVar2.f768s).f1414w;
            C0088z0.l(z7);
            z7.f910x.h(Z.z(str2), e7, "Error querying trigger uris. appId");
            list = Collections.EMPTY_LIST;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    public final C0076v0 c() {
        C0088z0 z0Var = this.f924C;
        y.h(z0Var);
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        return v0Var;
    }

    public final Context d() {
        return this.f924C.f1409r;
    }

    public final C0034h d0() {
        C0088z0 z0Var = this.f924C;
        y.h(z0Var);
        return z0Var.f1412u;
    }

    public final C2399a e() {
        C0088z0 z0Var = this.f924C;
        y.h(z0Var);
        return z0Var.f1392B;
    }

    public final C0064r0 e0() {
        C0064r0 r0Var = this.f946r;
        S(r0Var);
        return r0Var;
    }

    public final W f() {
        return this.f924C.f1411t;
    }

    public final C0055o f0() {
        C0055o oVar = this.f948t;
        S(oVar);
        return oVar;
    }

    public final long g() {
        e().getClass();
        long currentTimeMillis = System.currentTimeMillis();
        E1 e12 = this.f954z;
        e12.s();
        e12.r();
        C0038i0 i0Var = e12.f620B;
        long a6 = i0Var.a();
        if (a6 == 0) {
            f2 f2Var = ((C0088z0) e12.f768s).f1417z;
            C0088z0.j(f2Var);
            a6 = ((long) f2Var.n0().nextInt(86400000)) + 1;
            i0Var.b(a6);
        }
        return ((((currentTimeMillis + a6) / 1000) / 60) / 60) / 24;
    }

    public final C0032g0 g0() {
        C0032g0 g0Var = this.f949u;
        if (g0Var != null) {
            return g0Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final void h(C0081x xVar, String str) {
        C0081x xVar2 = xVar;
        String str2 = str;
        C0055o oVar = this.f948t;
        S(oVar);
        C0029f0 v02 = oVar.v0(str2);
        if (v02 == null || TextUtils.isEmpty(v02.N())) {
            a().E.g("No app data available; dropping event", str2);
            return;
        }
        Boolean N6 = N(v02);
        if (N6 == null) {
            if (!"_ui".equals(xVar2.f1377r)) {
                Z a6 = a();
                a6.f902A.g("Could not find package. appId", Z.z(str2));
            }
        } else if (!N6.booleanValue()) {
            Z a7 = a();
            a7.f910x.g("App version does not match; dropping event. appId", Z.z(str2));
            return;
        }
        String G6 = v02.G();
        String N7 = v02.N();
        long P6 = v02.P();
        C0088z0 z0Var = v02.f1056a;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        String str3 = v02.f1066l;
        C0076v0 v0Var2 = z0Var.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.r();
        long j = v02.f1067m;
        C0076v0 v0Var3 = z0Var.f1415x;
        C0088z0.l(v0Var3);
        v0Var3.r();
        long j5 = j;
        long j6 = v02.f1068n;
        C0076v0 v0Var4 = z0Var.f1415x;
        C0088z0.l(v0Var4);
        v0Var4.r();
        boolean z3 = v02.f1069o;
        long j7 = j5;
        String J6 = v02.J();
        C0076v0 v0Var5 = z0Var.f1415x;
        C0088z0.l(v0Var5);
        v0Var5.r();
        boolean z6 = v02.f1070p;
        Boolean w6 = v02.w();
        long b6 = v02.b();
        C0076v0 v0Var6 = z0Var.f1415x;
        C0088z0.l(v0Var6);
        v0Var6.r();
        ArrayList arrayList = v02.f1073s;
        String g6 = b(str2).g();
        boolean y2 = v02.y();
        String str4 = G6;
        C0076v0 v0Var7 = z0Var.f1415x;
        C0088z0.l(v0Var7);
        v0Var7.r();
        String str5 = N7;
        long j8 = v02.f1076v;
        P0 b7 = b(str2);
        String str6 = n0(str2).f1291b;
        C0076v0 v0Var8 = z0Var.f1415x;
        C0088z0.l(v0Var8);
        v0Var8.r();
        int i6 = v02.f1078x;
        C0076v0 v0Var9 = z0Var.f1415x;
        C0088z0.l(v0Var9);
        v0Var9.r();
        String str7 = str6;
        long j9 = v02.f1040B;
        String C6 = v02.C();
        String s6 = v02.s();
        int t4 = v02.t();
        long j10 = j9;
        int i7 = b7.f818b;
        String str8 = str4;
        int i8 = i6;
        String str9 = str;
        i(xVar2, new h2(str9, str8, str5, P6, str3, j7, j6, (String) null, z3, false, J6, 0, 0, z6, false, w6, b6, (List) arrayList, g6, "", (String) null, y2, j8, i7, str7, i8, j10, C6, s6, 0, t4));
    }

    public final C0019c h0() {
        C0019c cVar = this.f951w;
        S(cVar);
        return cVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(B2.C0081x r10, B2.h2 r11) {
        /*
            r9 = this;
            java.lang.String r1 = r11.f1142r
            i2.y.e(r1)
            B2.a0 r10 = B2.C0014a0.c(r10)
            B2.f2 r2 = r9.j0()
            B2.o r0 = r9.f948t
            S(r0)
            java.lang.Object r3 = r0.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            r0.r()
            r0.s()
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = r0.i0()     // Catch:{ SQLiteException -> 0x0082, all -> 0x007e }
            java.lang.String r6 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r1}     // Catch:{ SQLiteException -> 0x0082, all -> 0x007e }
            android.database.Cursor r5 = r5.rawQuery(r6, r7)     // Catch:{ SQLiteException -> 0x0082, all -> 0x007e }
            boolean r6 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0041 }
            if (r6 != 0) goto L_0x0043
            B2.Z r0 = r3.f1414w     // Catch:{ SQLiteException -> 0x0041 }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x0041 }
            B2.X r0 = r0.f906F     // Catch:{ SQLiteException -> 0x0041 }
            java.lang.String r6 = "Default event parameters not found"
            r0.f(r6)     // Catch:{ SQLiteException -> 0x0041 }
            goto L_0x0090
        L_0x003e:
            r0 = move-exception
            r10 = r0
            goto L_0x007b
        L_0x0041:
            r0 = move-exception
            goto L_0x0084
        L_0x0043:
            r6 = 0
            byte[] r6 = r5.getBlob(r6)     // Catch:{ SQLiteException -> 0x0041 }
            com.google.android.gms.internal.measurement.f1 r7 = com.google.android.gms.internal.measurement.C2050g1.z()     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.measurement.i2 r6 = B2.C0023d0.e0(r7, r6)     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.measurement.f1 r6 = (com.google.android.gms.internal.measurement.C2045f1) r6     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.measurement.j2 r6 = r6.e()     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.measurement.g1 r6 = (com.google.android.gms.internal.measurement.C2050g1) r6     // Catch:{ IOException -> 0x0069 }
            B2.Z1 r0 = r0.f835t     // Catch:{ SQLiteException -> 0x0041 }
            r0.i0()     // Catch:{ SQLiteException -> 0x0041 }
            java.util.List r0 = r6.p()     // Catch:{ SQLiteException -> 0x0041 }
            android.os.Bundle r0 = B2.C0023d0.y(r0)     // Catch:{ SQLiteException -> 0x0041 }
            r5.close()
            goto L_0x0096
        L_0x0069:
            r0 = move-exception
            B2.Z r6 = r3.f1414w     // Catch:{ SQLiteException -> 0x0041 }
            B2.C0088z0.l(r6)     // Catch:{ SQLiteException -> 0x0041 }
            B2.X r6 = r6.f910x     // Catch:{ SQLiteException -> 0x0041 }
            java.lang.String r7 = "Failed to retrieve default event parameters. appId"
            B2.Y r8 = B2.Z.z(r1)     // Catch:{ SQLiteException -> 0x0041 }
            r6.h(r8, r0, r7)     // Catch:{ SQLiteException -> 0x0041 }
            goto L_0x0090
        L_0x007b:
            r4 = r5
            goto L_0x010a
        L_0x007e:
            r0 = move-exception
            r10 = r0
            goto L_0x010a
        L_0x0082:
            r0 = move-exception
            r5 = r4
        L_0x0084:
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x003e }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x003e }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x003e }
            java.lang.String r6 = "Error selecting default event parameters"
            r3.g(r6, r0)     // Catch:{ all -> 0x003e }
        L_0x0090:
            if (r5 == 0) goto L_0x0095
            r5.close()
        L_0x0095:
            r0 = r4
        L_0x0096:
            java.lang.Object r3 = r10.f963e
            android.os.Bundle r3 = (android.os.Bundle) r3
            r2.C(r3, r0)
            B2.f2 r0 = r9.j0()
            B2.h r2 = r9.d0()
            r2.getClass()
            B2.G r3 = B2.H.f689X
            int r1 = r2.z(r1, r3)
            r2 = 100
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 25
            int r1 = java.lang.Math.max(r1, r2)
            r0.A(r10, r1)
            B2.x r10 = r10.e()
            B2.h r0 = r9.d0()
            B2.G r1 = B2.H.f714g1
            boolean r0 = r0.B(r4, r1)
            if (r0 == 0) goto L_0x00ce
            goto L_0x0106
        L_0x00ce:
            java.lang.String r0 = r10.f1377r
            java.lang.String r1 = "_cmp"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0106
            B2.w r0 = r10.f1378s
            android.os.Bundle r1 = r0.f1368r
            java.lang.String r2 = "_cis"
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "referrer API v2"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0106
            android.os.Bundle r0 = r0.f1368r
            java.lang.String r1 = "gclid"
            java.lang.String r5 = r0.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x0106
            B2.c2 r2 = new B2.c2
            java.lang.String r6 = "_lgclid"
            long r3 = r10.f1380u
            java.lang.String r7 = "auto"
            r2.<init>(r3, r5, r6, r7)
            r9.U(r2, r11)
        L_0x0106:
            r9.j(r10, r11)
            return
        L_0x010a:
            if (r4 == 0) goto L_0x010f
            r4.close()
        L_0x010f:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.i(B2.x, B2.h2):void");
    }

    public final C0023d0 i0() {
        C0023d0 d0Var = this.f952x;
        S(d0Var);
        return d0Var;
    }

    public final void j(C0081x xVar, h2 h2Var) {
        C0057o1 o1Var;
        List list;
        C0088z0 z0Var;
        List list2;
        List<C0028f> list3;
        long j;
        String str;
        h2 h2Var2 = h2Var;
        y.h(h2Var2);
        String str2 = h2Var2.f1142r;
        y.e(str2);
        c().r();
        k0();
        C0014a0 c2 = C0014a0.c(xVar);
        c().r();
        if (this.f941W == null || (str = this.f942X) == null || !str.equals(str2)) {
            o1Var = null;
        } else {
            o1Var = this.f941W;
        }
        f2.h0(o1Var, (Bundle) c2.f963e, false);
        C0081x e4 = c2.e();
        i0();
        if (!TextUtils.isEmpty(h2Var2.f1143s)) {
            if (!h2Var2.f1149y) {
                a0(h2Var2);
                return;
            }
            List list4 = h2Var2.I;
            if (list4 != null) {
                String str3 = e4.f1377r;
                if (list4.contains(str3)) {
                    Bundle g6 = e4.f1378s.g();
                    g6.putLong("ga_safelisted", 1);
                    e4 = new C0081x(str3, new C0078w(g6), e4.f1379t, e4.f1380u);
                } else {
                    a().E.i("Dropping non-safelisted event. appId, event name, origin", str2, e4.f1377r, e4.f1379t);
                    return;
                }
            }
            C0055o oVar = this.f948t;
            S(oVar);
            oVar.f0();
            try {
                String str4 = e4.f1377r;
                if ("_s".equals(str4)) {
                    C0055o oVar2 = this.f948t;
                    S(oVar2);
                    if (!oVar2.G(str2, "_s") && e4.f1378s.f1368r.getLong("_sid") != 0) {
                        C0055o oVar3 = this.f948t;
                        S(oVar3);
                        if (!oVar3.G(str2, "_f")) {
                            C0055o oVar4 = this.f948t;
                            S(oVar4);
                            if (!oVar4.G(str2, "_v")) {
                                C0055o oVar5 = this.f948t;
                                S(oVar5);
                                e().getClass();
                                oVar5.L(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", k(e4, str2));
                            }
                        }
                        C0055o oVar6 = this.f948t;
                        S(oVar6);
                        oVar6.L(str2, (Long) null, "_sid", k(e4, str2));
                    }
                }
                C0055o oVar7 = this.f948t;
                S(oVar7);
                y.e(str2);
                oVar7.r();
                oVar7.s();
                long j5 = xVar.f1380u;
                int i6 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
                if (i6 < 0) {
                    Z z3 = ((C0088z0) oVar7.f768s).f1414w;
                    C0088z0.l(z3);
                    z3.f902A.h(Z.z(str2), Long.valueOf(j5), "Invalid time querying timed out conditional properties");
                    list = Collections.EMPTY_LIST;
                } else {
                    list = oVar7.u0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j5)});
                }
                Iterator it = list.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    z0Var = this.f924C;
                    if (!hasNext) {
                        break;
                    }
                    C0028f fVar = (C0028f) it.next();
                    if (fVar != null) {
                        a().f906F.i("User property timed out", fVar.f1030r, z0Var.f1391A.c(fVar.f1032t.f1007s), fVar.f1032t.b());
                        C0081x xVar2 = fVar.f1036x;
                        if (xVar2 != null) {
                            l(new C0081x(xVar2, j5), h2Var2);
                        }
                        C0055o oVar8 = this.f948t;
                        S(oVar8);
                        oVar8.s0(str2, fVar.f1032t.f1007s);
                    }
                }
                C0055o oVar9 = this.f948t;
                S(oVar9);
                y.e(str2);
                oVar9.r();
                oVar9.s();
                if (i6 < 0) {
                    Z z6 = ((C0088z0) oVar9.f768s).f1414w;
                    C0088z0.l(z6);
                    z6.f902A.h(Z.z(str2), Long.valueOf(j5), "Invalid time querying expired conditional properties");
                    list2 = Collections.EMPTY_LIST;
                } else {
                    list2 = oVar9.u0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j5)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C0028f fVar2 = (C0028f) it2.next();
                    if (fVar2 != null) {
                        Iterator it3 = it2;
                        a().f906F.i("User property expired", fVar2.f1030r, z0Var.f1391A.c(fVar2.f1032t.f1007s), fVar2.f1032t.b());
                        C0055o oVar10 = this.f948t;
                        S(oVar10);
                        oVar10.l0(str2, fVar2.f1032t.f1007s);
                        C0081x xVar3 = fVar2.f1029B;
                        if (xVar3 != null) {
                            arrayList.add(xVar3);
                        }
                        C0055o oVar11 = this.f948t;
                        S(oVar11);
                        oVar11.s0(str2, fVar2.f1032t.f1007s);
                        it2 = it3;
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    l(new C0081x((C0081x) it4.next(), j5), h2Var2);
                }
                C0055o oVar12 = this.f948t;
                S(oVar12);
                y.e(str2);
                y.e(str4);
                oVar12.r();
                oVar12.s();
                if (i6 < 0) {
                    C0088z0 z0Var2 = (C0088z0) oVar12.f768s;
                    Z z7 = z0Var2.f1414w;
                    C0088z0.l(z7);
                    z7.f902A.i("Invalid time querying triggered conditional properties", Z.z(str2), z0Var2.f1391A.a(str4), Long.valueOf(j5));
                    list3 = Collections.EMPTY_LIST;
                } else {
                    list3 = oVar12.u0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j5)});
                }
                ArrayList arrayList2 = new ArrayList(list3.size());
                for (C0028f fVar3 : list3) {
                    if (fVar3 != null) {
                        c2 c2Var = fVar3.f1032t;
                        String str5 = fVar3.f1030r;
                        y.h(str5);
                        String str6 = fVar3.f1031s;
                        String str7 = c2Var.f1007s;
                        Object b6 = c2Var.b();
                        y.h(b6);
                        long j6 = j5;
                        d2 d2Var = new d2(str5, str6, str7, j6, b6);
                        j = j6;
                        Object obj = d2Var.f1023e;
                        String str8 = d2Var.f1021c;
                        C0055o oVar13 = this.f948t;
                        S(oVar13);
                        if (oVar13.m0(d2Var)) {
                            a().f906F.i("User property triggered", fVar3.f1030r, z0Var.f1391A.c(str8), obj);
                        } else {
                            a().f910x.i("Too many active user properties, ignoring", Z.z(fVar3.f1030r), z0Var.f1391A.c(str8), obj);
                        }
                        C0081x xVar4 = fVar3.f1038z;
                        if (xVar4 != null) {
                            arrayList2.add(xVar4);
                        }
                        fVar3.f1032t = new c2(d2Var);
                        fVar3.f1034v = true;
                        C0055o oVar14 = this.f948t;
                        S(oVar14);
                        oVar14.q0(fVar3);
                    } else {
                        j = j5;
                    }
                    j5 = j;
                }
                long j7 = j5;
                l(e4, h2Var2);
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    l(new C0081x((C0081x) it5.next(), j7), h2Var2);
                }
                C0055o oVar15 = this.f948t;
                S(oVar15);
                oVar15.g0();
                C0055o oVar16 = this.f948t;
                S(oVar16);
                oVar16.h0();
            } catch (Throwable th) {
                C0055o oVar17 = this.f948t;
                S(oVar17);
                oVar17.h0();
                throw th;
            }
        }
    }

    public final f2 j0() {
        C0088z0 z0Var = this.f924C;
        y.h(z0Var);
        f2 f2Var = z0Var.f1417z;
        C0088z0.j(f2Var);
        return f2Var;
    }

    public final Bundle k(C0081x xVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", xVar.f1378s.f1368r.getLong("_sid"));
        C0055o oVar = this.f948t;
        S(oVar);
        d2 n0 = oVar.n0(str, "_sno");
        if (n0 != null) {
            Object obj = n0.f1023e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final void k0() {
        if (!this.f925D.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(82:(2:108|(3:110|(1:112)|113))|114|(3:116|117|(3:119|(1:121)|122))(1:123)|124|125|(2:127|128)|129|(2:133|(1:135))|136|(2:142|(2:144|145))|146|147|148|149|150|151|152|153|154|155|156|162|(1:164)|165|(2:167|(3:173|174|175)(1:170))(1:176)|177|(1:179)|180|(1:182)(1:183)|184|(1:186)(1:187)|188|(1:190)(1:191)|192|(3:194|195|196)|197|(1:199)|200|201|(3:203|204|(47:206|(1:210)|211|(1:213)(1:214)|215|(1:217)(15:218|(1:220)(1:221)|222|(1:224)(1:225)|226|(1:228)(1:229)|230|(1:232)(1:233)|234|(1:236)(1:237)|238|(1:240)(1:241)|242|(1:244)(1:245)|246)|248|(2:250|251)|252|253|254|255|(1:257)(1:258)|(1:262)(36:264|(2:265|(3:267|(3:269|270|(2:272|(2:416|274)(1:420))(1:419))(1:418)|276)(2:417|279))|280|(1:282)|(1:284)|285|(1:287)|288|(3:290|291|(4:293|(1:295)(1:296)|297|(5:299|(2:301|302)|303|304|(4:310|311|312|(30:314|(1:316)(1:319)|320|(1:322)|323|325|(2:327|(1:329)(2:330|331))|332|(7:334|335|336|337|(1:339)|340|343)(1:344)|345|(1:349)|350|(1:352)|353|(6:356|(2:358|(5:360|(1:362)(1:363)|364|(2:366|424)(1:423)|368))|367|422|368|354)|369|370|371|372|373|374|(2:375|(2:377|(1:426))(3:425|380|(1:385)(1:384)))|379|386|387|388|(1:390)(3:392|393|394)|403|404|405)))))|324|325|(0)|332|(0)(0)|345|347|349|350|(0)|353|(1:354)|369|370|371|372|373|374|(3:375|(0)(0)|378)|379|386|387|388|(0)(0)|403|404|405)|263|(0)|285|(0)|288|(0)|324|325|(0)|332|(0)(0)|345|347|349|350|(0)|353|(1:354)|369|370|371|372|373|374|(3:375|(0)(0)|378)|379|386|387|388|(0)(0)|403|404|405))|247|248|(0)|252|253|254|255|(0)(0)|(0)(0)|263|(0)|285|(0)|288|(0)|324|325|(0)|332|(0)(0)|345|347|349|350|(0)|353|(1:354)|369|370|371|372|373|374|(3:375|(0)(0)|378)|379|386|387|388|(0)(0)|403|404|405) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:146:0x0507 */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x03c4 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x03ea A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x055e A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x059e A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0635 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0674 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x067d A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0683 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x068b A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0691 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0699 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x069f  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x06aa  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x06bb A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x06eb A[SYNTHETIC, Splitter:B:203:0x06eb] */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0793 A[SYNTHETIC, Splitter:B:250:0x0793] */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x07c1 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x07c4 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x07d0 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x07d5 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x085f A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x086f A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0886 A[SYNTHETIC, Splitter:B:290:0x0886] */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x0989 A[Catch:{ all -> 0x0919 }] */
    /* JADX WARNING: Removed duplicated region for block: B:334:0x09a9 A[Catch:{ all -> 0x0919 }] */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0a0f A[Catch:{ SQLiteException -> 0x0c0f, all -> 0x09d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x0a38 A[Catch:{ SQLiteException -> 0x0c0f, all -> 0x09d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:356:0x0a51 A[Catch:{ SQLiteException -> 0x0c0f, all -> 0x09d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:377:0x0b55 A[Catch:{ SQLiteException -> 0x0c0f, all -> 0x09d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x0bf9 A[Catch:{ SQLiteException -> 0x0c0f, all -> 0x09d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:392:0x0c11  */
    /* JADX WARNING: Removed duplicated region for block: B:425:0x0b63 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01fd A[SYNTHETIC, Splitter:B:58:0x01fd] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0258 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0266 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0316 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0351 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0354 A[Catch:{ SQLiteException -> 0x02de, all -> 0x01c9 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(B2.C0081x r50, B2.h2 r51) {
        /*
            r49 = this;
            r1 = r49
            r2 = r51
            java.lang.String r3 = "events"
            java.lang.String r4 = "raw_events"
            java.lang.String r5 = "_sno"
            i2.y.h(r2)
            long r6 = r2.f1129H
            java.lang.String r8 = r2.f1130J
            long r9 = r2.f1146v
            java.lang.String r11 = r2.f1132L
            java.lang.String r12 = r2.f1144t
            java.lang.String r13 = r2.f1145u
            java.lang.String r15 = r2.f1142r
            i2.y.e(r15)
            long r31 = java.lang.System.nanoTime()
            B2.v0 r0 = r1.c()
            r0.r()
            r1.k0()
            r1.i0()
            java.lang.String r14 = r2.f1143s
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 == 0) goto L_0x0039
            goto L_0x0107
        L_0x0039:
            r33 = r6
            boolean r6 = r2.f1149y
            if (r6 != 0) goto L_0x0043
            r1.a0(r2)
            return
        L_0x0043:
            B2.r0 r0 = r1.e0()
            r7 = r50
            r16 = r14
            java.lang.String r14 = r7.f1377r
            boolean r0 = r0.G(r15, r14)
            java.lang.String r7 = "_err"
            r35 = r6
            B2.z0 r6 = r1.f924C
            r36 = r6
            i4.c r6 = r1.f945a0
            if (r0 == 0) goto L_0x0108
            B2.Z r0 = r1.a()
            B2.X r0 = r0.w()
            B2.Y r2 = B2.Z.z(r15)
            B2.T r3 = r36.m()
            java.lang.String r3 = r3.a(r14)
            java.lang.String r4 = "Dropping blocked event. appId"
            r0.h(r2, r3, r4)
            B2.r0 r0 = r1.e0()
            java.lang.String r2 = "measurement.upload.blacklist_internal"
            java.lang.String r0 = r0.b(r15, r2)
            java.lang.String r2 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00af
            B2.r0 r0 = r1.e0()
            java.lang.String r3 = "measurement.upload.blacklist_public"
            java.lang.String r0 = r0.b(r15, r3)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0099
            goto L_0x00af
        L_0x0099:
            boolean r0 = r7.equals(r14)
            if (r0 != 0) goto L_0x0107
            r1.j0()
            r19 = 0
            r16 = 11
            java.lang.String r17 = "_ev"
            r18 = r14
            r14 = r6
            B2.f2.H(r14, r15, r16, r17, r18, r19)
            return
        L_0x00af:
            B2.o r0 = r1.f0()
            B2.f0 r0 = r0.v0(r15)
            if (r0 == 0) goto L_0x0107
            B2.z0 r2 = r0.f1056a
            B2.v0 r3 = r2.f1415x
            B2.C0088z0.l(r3)
            r3.r()
            long r3 = r0.f1055S
            B2.v0 r2 = r2.f1415x
            B2.C0088z0.l(r2)
            r2.r()
            long r5 = r0.f1054R
            long r2 = java.lang.Math.max(r3, r5)
            m2.a r4 = r1.e()
            r4.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            long r2 = java.lang.Math.abs(r4)
            r1.d0()
            B2.G r4 = B2.H.f671N
            r5 = 0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0107
            B2.Z r2 = r1.a()
            B2.X r2 = r2.x()
            java.lang.String r3 = "Fetching config for blocked app"
            r2.f(r3)
            r1.y(r0)
        L_0x0107:
            return
        L_0x0108:
            B2.a0 r0 = B2.C0014a0.c(r50)
            B2.f2 r14 = r1.j0()
            r21 = r6
            B2.h r6 = r1.d0()
            r6.getClass()
            r37 = r8
            B2.G r8 = B2.H.f689X
            int r6 = r6.z(r15, r8)
            r8 = 100
            int r6 = java.lang.Math.min(r6, r8)
            r8 = 25
            int r6 = java.lang.Math.max(r6, r8)
            r14.A(r0, r6)
            B2.h r6 = r1.d0()
            B2.G r8 = B2.H.f713g0
            int r6 = r6.z(r15, r8)
            r8 = 35
            int r6 = java.lang.Math.min(r6, r8)
            r8 = 10
            int r6 = java.lang.Math.max(r6, r8)
            java.util.TreeSet r8 = new java.util.TreeSet
            java.lang.Object r14 = r0.f963e
            android.os.Bundle r14 = (android.os.Bundle) r14
            r38 = r9
            java.util.Set r9 = r14.keySet()
            r8.<init>(r9)
            java.util.Iterator r8 = r8.iterator()
        L_0x0159:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0179
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = "items"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L_0x0159
            B2.f2 r10 = r1.j0()
            android.os.Parcelable[] r9 = r14.getParcelableArray(r9)
            r10.B(r9, r6)
            goto L_0x0159
        L_0x0179:
            B2.x r6 = r0.e()
            java.lang.String r8 = r6.f1377r
            B2.Z r0 = r1.a()
            java.lang.String r0 = r0.B()
            r9 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r9)
            if (r0 == 0) goto L_0x01a3
            B2.Z r0 = r1.a()
            B2.X r0 = r0.y()
            B2.T r9 = r36.m()
            java.lang.String r9 = r9.d(r6)
            java.lang.String r10 = "Logging event"
            r0.g(r10, r9)
        L_0x01a3:
            B2.o r0 = r1.f0()
            r0.f0()
            r1.a0(r2)     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = "ecommerce_purchase"
            boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x01c9 }
            java.lang.String r10 = "refund"
            if (r0 != 0) goto L_0x01c5
            java.lang.String r0 = "purchase"
            boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x01c5
            boolean r0 = r10.equals(r8)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x01c7
        L_0x01c5:
            r0 = 1
            goto L_0x01cd
        L_0x01c7:
            r0 = 0
            goto L_0x01cd
        L_0x01c9:
            r0 = move-exception
            r6 = r1
            goto L_0x0c91
        L_0x01cd:
            java.lang.String r9 = "_iap"
            boolean r9 = r9.equals(r8)     // Catch:{ all -> 0x01c9 }
            r17 = r9
            java.lang.String r9 = "value"
            r40 = r11
            B2.w r11 = r6.f1378s
            if (r17 != 0) goto L_0x01ef
            if (r0 == 0) goto L_0x01e1
            r0 = 1
            goto L_0x01ef
        L_0x01e1:
            r43 = r3
            r44 = r4
            r41 = r12
            r42 = r13
        L_0x01e9:
            r12 = r16
        L_0x01eb:
            r3 = r21
            goto L_0x0344
        L_0x01ef:
            java.lang.String r14 = "_ltv_"
            r41 = r12
            java.lang.String r12 = r11.f()     // Catch:{ all -> 0x01c9 }
            r42 = r13
            android.os.Bundle r13 = r11.f1368r
            if (r0 == 0) goto L_0x0258
            java.lang.Double r0 = r11.c()     // Catch:{ all -> 0x01c9 }
            double r18 = r0.doubleValue()     // Catch:{ all -> 0x01c9 }
            r22 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r18 = r18 * r22
            r24 = 0
            int r0 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r0 != 0) goto L_0x021e
            r43 = r3
            r44 = r4
            long r3 = r13.getLong(r9)     // Catch:{ all -> 0x01c9 }
            double r3 = (double) r3     // Catch:{ all -> 0x01c9 }
            double r18 = r3 * r22
            goto L_0x0222
        L_0x021e:
            r43 = r3
            r44 = r4
        L_0x0222:
            r3 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x023a
            r3 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r0 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x023a
            long r3 = java.lang.Math.round(r18)     // Catch:{ all -> 0x01c9 }
            boolean r0 = r10.equals(r8)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0260
            long r3 = -r3
            goto L_0x0260
        L_0x023a:
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r0 = r0.w()     // Catch:{ all -> 0x01c9 }
            java.lang.String r2 = "Data lost. Currency value is too big. appId"
            B2.Y r3 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            java.lang.Double r4 = java.lang.Double.valueOf(r18)     // Catch:{ all -> 0x01c9 }
            r0.h(r3, r4, r2)     // Catch:{ all -> 0x01c9 }
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            r0.g0()     // Catch:{ all -> 0x01c9 }
            goto L_0x060e
        L_0x0258:
            r43 = r3
            r44 = r4
            long r3 = r13.getLong(r9)     // Catch:{ all -> 0x01c9 }
        L_0x0260:
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x01e9
            java.util.Locale r0 = java.util.Locale.US     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = r12.toUpperCase(r0)     // Catch:{ all -> 0x01c9 }
            java.lang.String r10 = "[A-Z]{3}"
            boolean r10 = r0.matches(r10)     // Catch:{ all -> 0x01c9 }
            if (r10 == 0) goto L_0x01e9
            java.lang.String r10 = r14.concat(r0)     // Catch:{ all -> 0x01c9 }
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            B2.d2 r0 = r0.n0(r15, r10)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0288
            java.lang.Object r0 = r0.f1023e     // Catch:{ all -> 0x01c9 }
            boolean r12 = r0 instanceof java.lang.Long     // Catch:{ all -> 0x01c9 }
            if (r12 != 0) goto L_0x028e
        L_0x0288:
            r17 = r10
            r12 = r16
            r10 = 0
            goto L_0x02b3
        L_0x028e:
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x01c9 }
            long r12 = r0.longValue()     // Catch:{ all -> 0x01c9 }
            B2.d2 r14 = new B2.d2     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = r6.f1379t     // Catch:{ all -> 0x01c9 }
            m2.a r18 = r1.e()     // Catch:{ all -> 0x01c9 }
            r18.getClass()     // Catch:{ all -> 0x01c9 }
            long r18 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01c9 }
            long r12 = r12 + r3
            java.lang.Long r20 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x01c9 }
            r17 = r10
            r12 = r16
            r10 = 0
            r16 = r0
            r14.<init>(r15, r16, r17, r18, r20)     // Catch:{ all -> 0x01c9 }
            goto L_0x030c
        L_0x02b3:
            B2.o r13 = r1.f0()     // Catch:{ all -> 0x01c9 }
            B2.h r0 = r1.d0()     // Catch:{ all -> 0x01c9 }
            B2.G r14 = B2.H.f682T     // Catch:{ all -> 0x01c9 }
            int r0 = r0.z(r15, r14)     // Catch:{ all -> 0x01c9 }
            int r0 = r0 + -1
            i2.y.e(r15)     // Catch:{ all -> 0x01c9 }
            r13.r()     // Catch:{ all -> 0x01c9 }
            r13.s()     // Catch:{ all -> 0x01c9 }
            android.database.sqlite.SQLiteDatabase r14 = r13.i0()     // Catch:{ SQLiteException -> 0x02de }
            java.lang.String r10 = "delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ SQLiteException -> 0x02de }
            java.lang.String[] r0 = new java.lang.String[]{r15, r15, r0}     // Catch:{ SQLiteException -> 0x02de }
            r14.execSQL(r10, r0)     // Catch:{ SQLiteException -> 0x02de }
            goto L_0x02f4
        L_0x02de:
            r0 = move-exception
            java.lang.Object r10 = r13.f768s     // Catch:{ all -> 0x01c9 }
            B2.z0 r10 = (B2.C0088z0) r10     // Catch:{ all -> 0x01c9 }
            B2.Z r10 = r10.a()     // Catch:{ all -> 0x01c9 }
            B2.X r10 = r10.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r13 = "Error pruning currencies. appId"
            B2.Y r14 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            r10.h(r14, r0, r13)     // Catch:{ all -> 0x01c9 }
        L_0x02f4:
            B2.d2 r14 = new B2.d2     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = r6.f1379t     // Catch:{ all -> 0x01c9 }
            m2.a r10 = r1.e()     // Catch:{ all -> 0x01c9 }
            r10.getClass()     // Catch:{ all -> 0x01c9 }
            long r18 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01c9 }
            java.lang.Long r20 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x01c9 }
            r16 = r0
            r14.<init>(r15, r16, r17, r18, r20)     // Catch:{ all -> 0x01c9 }
        L_0x030c:
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            boolean r0 = r0.m0(r14)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x01eb
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r0 = r0.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r3 = "Too many unique user properties are set. Ignoring user property. appId"
            B2.Y r4 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            B2.T r10 = r36.m()     // Catch:{ all -> 0x01c9 }
            java.lang.String r13 = r14.f1021c     // Catch:{ all -> 0x01c9 }
            java.lang.String r10 = r10.c(r13)     // Catch:{ all -> 0x01c9 }
            java.lang.Object r13 = r14.f1023e     // Catch:{ all -> 0x01c9 }
            r0.i(r3, r4, r10, r13)     // Catch:{ all -> 0x01c9 }
            r1.j0()     // Catch:{ all -> 0x01c9 }
            r18 = 0
            r19 = 0
            r16 = 9
            r17 = 0
            r14 = r21
            B2.f2.H(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x01c9 }
            r3 = r14
        L_0x0344:
            boolean r21 = B2.f2.o0(r8)     // Catch:{ all -> 0x01c9 }
            boolean r23 = r7.equals(r8)     // Catch:{ all -> 0x01c9 }
            r1.j0()     // Catch:{ all -> 0x01c9 }
            if (r11 != 0) goto L_0x0354
            r16 = 0
            goto L_0x037b
        L_0x0354:
            android.os.Bundle r0 = r11.f1368r     // Catch:{ all -> 0x01c9 }
            java.util.Set r0 = r0.keySet()     // Catch:{ all -> 0x01c9 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x01c9 }
            r16 = 0
        L_0x0360:
            boolean r4 = r0.hasNext()     // Catch:{ all -> 0x01c9 }
            if (r4 == 0) goto L_0x037b
            java.lang.Object r4 = r0.next()     // Catch:{ all -> 0x01c9 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x01c9 }
            java.lang.Object r4 = r11.b(r4)     // Catch:{ all -> 0x01c9 }
            boolean r7 = r4 instanceof android.os.Parcelable[]     // Catch:{ all -> 0x01c9 }
            if (r7 == 0) goto L_0x0360
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4     // Catch:{ all -> 0x01c9 }
            int r4 = r4.length     // Catch:{ all -> 0x01c9 }
            long r13 = (long) r4     // Catch:{ all -> 0x01c9 }
            long r16 = r16 + r13
            goto L_0x0360
        L_0x037b:
            r13 = 1
            long r16 = r16 + r13
            r24 = r13
            B2.o r14 = r1.f0()     // Catch:{ all -> 0x01c9 }
            r18 = r16
            r26 = 0
            r17 = r15
            long r15 = r1.g()     // Catch:{ all -> 0x01c9 }
            r22 = 0
            r28 = r24
            r24 = 0
            r25 = 0
            r45 = r26
            r26 = 0
            r20 = 1
            r7 = r3
            r3 = r28
            B2.k r0 = r14.y0(r15, r17, r18, r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x01c9 }
            r15 = r17
            r10 = r21
            long r13 = r0.f1189b     // Catch:{ all -> 0x01c9 }
            r1.d0()     // Catch:{ all -> 0x01c9 }
            r47 = r3
            B2.G r3 = B2.H.f724l     // Catch:{ all -> 0x01c9 }
            r4 = 0
            java.lang.Object r3 = r3.a(r4)     // Catch:{ all -> 0x01c9 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x01c9 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x01c9 }
            long r3 = (long) r3     // Catch:{ all -> 0x01c9 }
            long r13 = r13 - r3
            int r3 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            r16 = 1000(0x3e8, double:4.94E-321)
            if (r3 <= 0) goto L_0x03ea
            long r13 = r13 % r16
            int r2 = (r13 > r47 ? 1 : (r13 == r47 ? 0 : -1))
            if (r2 != 0) goto L_0x03e1
            B2.Z r2 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r2 = r2.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r3 = "Data loss. Too many events logged. appId, count"
            B2.Y r4 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            long r5 = r0.f1189b     // Catch:{ all -> 0x01c9 }
            java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x01c9 }
            r2.h(r4, r0, r3)     // Catch:{ all -> 0x01c9 }
        L_0x03e1:
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            r0.g0()     // Catch:{ all -> 0x01c9 }
            goto L_0x060e
        L_0x03ea:
            if (r10 == 0) goto L_0x043b
            long r3 = r0.f1188a     // Catch:{ all -> 0x01c9 }
            r1.d0()     // Catch:{ all -> 0x01c9 }
            B2.G r13 = B2.H.f728n     // Catch:{ all -> 0x01c9 }
            r14 = 0
            java.lang.Object r13 = r13.a(r14)     // Catch:{ all -> 0x01c9 }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ all -> 0x01c9 }
            int r13 = r13.intValue()     // Catch:{ all -> 0x01c9 }
            long r13 = (long) r13     // Catch:{ all -> 0x01c9 }
            long r3 = r3 - r13
            int r13 = (r3 > r45 ? 1 : (r3 == r45 ? 0 : -1))
            if (r13 <= 0) goto L_0x043b
            long r3 = r3 % r16
            int r2 = (r3 > r47 ? 1 : (r3 == r47 ? 0 : -1))
            if (r2 != 0) goto L_0x0421
            B2.Z r2 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r2 = r2.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r3 = "Data loss. Too many public events logged. appId, count"
            B2.Y r4 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            long r8 = r0.f1188a     // Catch:{ all -> 0x01c9 }
            java.lang.Long r0 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x01c9 }
            r2.h(r4, r0, r3)     // Catch:{ all -> 0x01c9 }
        L_0x0421:
            r1.j0()     // Catch:{ all -> 0x01c9 }
            java.lang.String r17 = "_ev"
            java.lang.String r0 = r6.f1377r     // Catch:{ all -> 0x01c9 }
            r19 = 0
            r16 = 16
            r18 = r0
            r14 = r7
            B2.f2.H(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x01c9 }
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            r0.g0()     // Catch:{ all -> 0x01c9 }
            goto L_0x060e
        L_0x043b:
            r3 = r7
            java.lang.String r7 = r2.f1142r
            if (r23 == 0) goto L_0x0484
            long r13 = r0.f1191d     // Catch:{ all -> 0x01c9 }
            B2.h r4 = r1.d0()     // Catch:{ all -> 0x01c9 }
            r24 = r3
            B2.G r3 = B2.H.f726m     // Catch:{ all -> 0x01c9 }
            int r3 = r4.z(r7, r3)     // Catch:{ all -> 0x01c9 }
            r4 = 1000000(0xf4240, float:1.401298E-39)
            int r3 = java.lang.Math.min(r4, r3)     // Catch:{ all -> 0x01c9 }
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)     // Catch:{ all -> 0x01c9 }
            long r3 = (long) r3     // Catch:{ all -> 0x01c9 }
            long r13 = r13 - r3
            int r3 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            if (r3 <= 0) goto L_0x0486
            int r2 = (r13 > r47 ? 1 : (r13 == r47 ? 0 : -1))
            if (r2 != 0) goto L_0x047b
            B2.Z r2 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r2 = r2.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r3 = "Too many error events logged. appId, count"
            B2.Y r4 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            long r5 = r0.f1191d     // Catch:{ all -> 0x01c9 }
            java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x01c9 }
            r2.h(r4, r0, r3)     // Catch:{ all -> 0x01c9 }
        L_0x047b:
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            r0.g0()     // Catch:{ all -> 0x01c9 }
            goto L_0x060e
        L_0x0484:
            r24 = r3
        L_0x0486:
            android.os.Bundle r3 = r11.g()     // Catch:{ all -> 0x01c9 }
            B2.f2 r0 = r1.j0()     // Catch:{ all -> 0x01c9 }
            java.lang.String r4 = "_o"
            java.lang.String r11 = r6.f1379t     // Catch:{ all -> 0x01c9 }
            r0.G(r3, r4, r11)     // Catch:{ all -> 0x01c9 }
            B2.f2 r0 = r1.j0()     // Catch:{ all -> 0x01c9 }
            java.lang.String r4 = r2.f1139S     // Catch:{ all -> 0x01c9 }
            boolean r0 = r0.Q(r15, r4)     // Catch:{ all -> 0x01c9 }
            java.lang.String r4 = "_r"
            if (r0 == 0) goto L_0x04b7
            B2.f2 r0 = r1.j0()     // Catch:{ all -> 0x01c9 }
            java.lang.String r13 = "_dbg"
            java.lang.Long r14 = java.lang.Long.valueOf(r47)     // Catch:{ all -> 0x01c9 }
            r0.G(r3, r13, r14)     // Catch:{ all -> 0x01c9 }
            B2.f2 r0 = r1.j0()     // Catch:{ all -> 0x01c9 }
            r0.G(r3, r4, r14)     // Catch:{ all -> 0x01c9 }
        L_0x04b7:
            java.lang.String r0 = "_s"
            boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x04d6
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            B2.d2 r0 = r0.n0(r7, r5)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x04d6
            java.lang.Object r0 = r0.f1023e     // Catch:{ all -> 0x01c9 }
            boolean r13 = r0 instanceof java.lang.Long     // Catch:{ all -> 0x01c9 }
            if (r13 == 0) goto L_0x04d6
            B2.f2 r13 = r1.j0()     // Catch:{ all -> 0x01c9 }
            r13.G(r3, r5, r0)     // Catch:{ all -> 0x01c9 }
        L_0x04d6:
            B2.h r0 = r1.d0()     // Catch:{ all -> 0x01c9 }
            B2.G r5 = B2.H.X0     // Catch:{ all -> 0x01c9 }
            r14 = 0
            boolean r0 = r0.B(r14, r5)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0507
            java.lang.String r0 = "am"
            boolean r0 = java.util.Objects.equals(r11, r0)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0507
            java.lang.String r0 = "_ai"
            boolean r0 = r8.equals(r0)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0507
            java.lang.Object r0 = r3.get(r9)     // Catch:{ all -> 0x01c9 }
            boolean r5 = r0 instanceof java.lang.String     // Catch:{ all -> 0x01c9 }
            if (r5 == 0) goto L_0x0507
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NumberFormatException -> 0x0507 }
            double r13 = java.lang.Double.parseDouble(r0)     // Catch:{ NumberFormatException -> 0x0507 }
            r3.remove(r9)     // Catch:{ NumberFormatException -> 0x0507 }
            r3.putDouble(r9, r13)     // Catch:{ NumberFormatException -> 0x0507 }
        L_0x0507:
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            java.lang.Object r5 = r0.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            i2.y.e(r15)     // Catch:{ all -> 0x01c9 }
            r0.r()     // Catch:{ all -> 0x01c9 }
            r0.s()     // Catch:{ all -> 0x01c9 }
            android.database.sqlite.SQLiteDatabase r0 = r0.i0()     // Catch:{ SQLiteException -> 0x0544 }
            B2.h r8 = r5.f1412u     // Catch:{ SQLiteException -> 0x0544 }
            B2.G r9 = B2.H.f733q     // Catch:{ SQLiteException -> 0x0544 }
            int r8 = r8.z(r15, r9)     // Catch:{ SQLiteException -> 0x0544 }
            r9 = 1000000(0xf4240, float:1.401298E-39)
            int r8 = java.lang.Math.min(r9, r8)     // Catch:{ SQLiteException -> 0x0544 }
            r9 = 0
            int r8 = java.lang.Math.max(r9, r8)     // Catch:{ SQLiteException -> 0x0544 }
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ SQLiteException -> 0x0544 }
            java.lang.String r9 = "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)"
            java.lang.String[] r8 = new java.lang.String[]{r15, r8}     // Catch:{ SQLiteException -> 0x0544 }
            r11 = r44
            int r0 = r0.delete(r11, r9, r8)     // Catch:{ SQLiteException -> 0x0542 }
            long r13 = (long) r0
            goto L_0x055a
        L_0x0542:
            r0 = move-exception
            goto L_0x0547
        L_0x0544:
            r0 = move-exception
            r11 = r44
        L_0x0547:
            B2.Z r5 = r5.a()     // Catch:{ all -> 0x01c9 }
            B2.X r5 = r5.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r8 = "Error deleting over the limit events. appId"
            B2.Y r9 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            r5.h(r9, r0, r8)     // Catch:{ all -> 0x01c9 }
            r13 = r45
        L_0x055a:
            int r0 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            if (r0 <= 0) goto L_0x0573
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r0 = r0.w()     // Catch:{ all -> 0x01c9 }
            java.lang.String r5 = "Data lost. Too many events stored on disk, deleted. appId"
            B2.Y r8 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            java.lang.Long r9 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x01c9 }
            r0.h(r8, r9, r5)     // Catch:{ all -> 0x01c9 }
        L_0x0573:
            B2.t r14 = new B2.t     // Catch:{ all -> 0x01c9 }
            r17 = r15
            B2.z0 r15 = r1.f924C     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = r6.f1379t     // Catch:{ all -> 0x01c9 }
            java.lang.String r5 = r6.f1377r     // Catch:{ all -> 0x01c9 }
            long r8 = r6.f1380u     // Catch:{ all -> 0x01c9 }
            r21 = 0
            r16 = r0
            r23 = r3
            r18 = r5
            r19 = r8
            r14.<init>((B2.C0088z0) r15, (java.lang.String) r16, (java.lang.String) r17, (java.lang.String) r18, (long) r19, (long) r21, (android.os.Bundle) r23)     // Catch:{ all -> 0x01c9 }
            r0 = r14
            r3 = r15
            r15 = r17
            B2.o r5 = r1.f0()     // Catch:{ all -> 0x01c9 }
            java.lang.String r6 = r0.f1324b     // Catch:{ all -> 0x01c9 }
            r8 = r43
            B2.u r5 = r5.R(r8, r15, r6)     // Catch:{ all -> 0x01c9 }
            if (r5 != 0) goto L_0x0635
            B2.o r5 = r1.f0()     // Catch:{ all -> 0x01c9 }
            long r13 = r5.J(r15)     // Catch:{ all -> 0x01c9 }
            B2.h r5 = r1.d0()     // Catch:{ all -> 0x01c9 }
            r5.getClass()     // Catch:{ all -> 0x01c9 }
            B2.G r9 = B2.H.f687W     // Catch:{ all -> 0x01c9 }
            int r5 = r5.z(r15, r9)     // Catch:{ all -> 0x01c9 }
            r21 = r10
            r10 = 2000(0x7d0, float:2.803E-42)
            int r5 = java.lang.Math.min(r5, r10)     // Catch:{ all -> 0x01c9 }
            r10 = 500(0x1f4, float:7.0E-43)
            int r5 = java.lang.Math.max(r5, r10)     // Catch:{ all -> 0x01c9 }
            r44 = r11
            long r10 = (long) r5     // Catch:{ all -> 0x01c9 }
            int r5 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r5 < 0) goto L_0x0616
            if (r21 == 0) goto L_0x0616
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x01c9 }
            B2.X r0 = r0.v()     // Catch:{ all -> 0x01c9 }
            java.lang.String r2 = "Too many event names used, ignoring event. appId, name, supported count"
            B2.Y r4 = B2.Z.z(r15)     // Catch:{ all -> 0x01c9 }
            B2.T r3 = r3.m()     // Catch:{ all -> 0x01c9 }
            java.lang.String r3 = r3.a(r6)     // Catch:{ all -> 0x01c9 }
            B2.h r5 = r1.d0()     // Catch:{ all -> 0x01c9 }
            r5.getClass()     // Catch:{ all -> 0x01c9 }
            int r5 = r5.z(r15, r9)     // Catch:{ all -> 0x01c9 }
            r6 = 2000(0x7d0, float:2.803E-42)
            int r5 = java.lang.Math.min(r5, r6)     // Catch:{ all -> 0x01c9 }
            r6 = 500(0x1f4, float:7.0E-43)
            int r5 = java.lang.Math.max(r5, r6)     // Catch:{ all -> 0x01c9 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x01c9 }
            r0.i(r2, r4, r3, r5)     // Catch:{ all -> 0x01c9 }
            r1.j0()     // Catch:{ all -> 0x01c9 }
            r18 = 0
            r19 = 0
            r16 = 8
            r17 = 0
            r14 = r24
            B2.f2.H(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x01c9 }
        L_0x060e:
            B2.o r0 = r1.f0()
            r0.h0()
            return
        L_0x0616:
            r9 = r24
            B2.u r14 = new B2.u     // Catch:{ all -> 0x01c9 }
            long r10 = r0.f1326d     // Catch:{ all -> 0x01c9 }
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r25 = 0
            r16 = r6
            r23 = r10
            r14.<init>(r15, r16, r17, r19, r21, r23, r25, r27, r28, r29, r30)     // Catch:{ all -> 0x01c9 }
            r3 = r0
            goto L_0x0647
        L_0x0635:
            r44 = r11
            r9 = r24
            long r10 = r5.f1345f     // Catch:{ all -> 0x01c9 }
            B2.t r14 = r0.a(r3, r10)     // Catch:{ all -> 0x01c9 }
            long r10 = r14.f1326d     // Catch:{ all -> 0x01c9 }
            B2.u r0 = r5.a(r10)     // Catch:{ all -> 0x01c9 }
            r3 = r14
            r14 = r0
        L_0x0647:
            B2.o r0 = r1.f0()     // Catch:{ all -> 0x01c9 }
            r0.S(r8, r14)     // Catch:{ all -> 0x01c9 }
            B2.v0 r0 = r1.c()     // Catch:{ all -> 0x01c9 }
            r0.r()     // Catch:{ all -> 0x01c9 }
            r1.k0()     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = r3.f1323a     // Catch:{ all -> 0x01c9 }
            i2.y.e(r0)     // Catch:{ all -> 0x01c9 }
            boolean r0 = r0.equals(r7)     // Catch:{ all -> 0x01c9 }
            i2.y.b(r0)     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.measurement.n1 r5 = com.google.android.gms.internal.measurement.C2090o1.U()     // Catch:{ all -> 0x01c9 }
            r5.y()     // Catch:{ all -> 0x01c9 }
            r5.j()     // Catch:{ all -> 0x01c9 }
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x0677
            r5.p(r7)     // Catch:{ all -> 0x01c9 }
        L_0x0677:
            boolean r0 = android.text.TextUtils.isEmpty(r42)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x0683
            r6 = r42
            r5.n(r6)     // Catch:{ all -> 0x01c9 }
            goto L_0x0685
        L_0x0683:
            r6 = r42
        L_0x0685:
            boolean r0 = android.text.TextUtils.isEmpty(r41)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x0691
            r8 = r41
            r5.q(r8)     // Catch:{ all -> 0x01c9 }
            goto L_0x0693
        L_0x0691:
            r8 = r41
        L_0x0693:
            boolean r0 = android.text.TextUtils.isEmpty(r40)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x069f
            r10 = r40
            r5.R(r10)     // Catch:{ all -> 0x01c9 }
            goto L_0x06a1
        L_0x069f:
            r10 = r40
        L_0x06a1:
            r15 = -2147483648(0xffffffff80000000, double:NaN)
            long r13 = r2.f1123A
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 == 0) goto L_0x06ae
            int r0 = (int) r13
            r5.L(r0)     // Catch:{ all -> 0x01c9 }
        L_0x06ae:
            r40 = r10
            r10 = r38
            r5.r(r10)     // Catch:{ all -> 0x01c9 }
            boolean r0 = android.text.TextUtils.isEmpty(r12)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x06be
            r5.H(r12)     // Catch:{ all -> 0x01c9 }
        L_0x06be:
            i2.y.h(r7)     // Catch:{ all -> 0x01c9 }
            B2.P0 r0 = r1.b(r7)     // Catch:{ all -> 0x01c9 }
            r38 = r10
            r15 = r37
            r10 = 100
            B2.P0 r11 = B2.P0.c(r10, r15)     // Catch:{ all -> 0x01c9 }
            B2.P0 r0 = r0.j(r11)     // Catch:{ all -> 0x01c9 }
            java.lang.String r10 = r0.f()     // Catch:{ all -> 0x01c9 }
            r5.Q(r10)     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.measurement.O3.a()     // Catch:{ all -> 0x01c9 }
            B2.h r10 = r1.d0()     // Catch:{ all -> 0x01c9 }
            B2.G r11 = B2.H.f675P0     // Catch:{ all -> 0x01c9 }
            boolean r10 = r10.B(r7, r11)     // Catch:{ all -> 0x01c9 }
            B2.O0 r11 = B2.O0.AD_STORAGE
            if (r10 == 0) goto L_0x078b
            r1.j0()     // Catch:{ all -> 0x01c9 }
            boolean r10 = B2.f2.M(r7)     // Catch:{ all -> 0x01c9 }
            if (r10 == 0) goto L_0x078b
            int r10 = r2.f1137Q     // Catch:{ all -> 0x01c9 }
            r5.z(r10)     // Catch:{ all -> 0x01c9 }
            r16 = r13
            long r13 = r2.f1138R     // Catch:{ all -> 0x01c9 }
            boolean r0 = r0.i(r11)     // Catch:{ all -> 0x01c9 }
            r18 = 32
            if (r0 != 0) goto L_0x070f
            int r0 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            if (r0 == 0) goto L_0x070f
            r20 = -2
            long r13 = r13 & r20
            long r13 = r13 | r18
        L_0x070f:
            int r0 = (r13 > r47 ? 1 : (r13 == r47 ? 0 : -1))
            if (r0 != 0) goto L_0x0715
            r0 = 1
            goto L_0x0716
        L_0x0715:
            r0 = 0
        L_0x0716:
            r5.T(r0)     // Catch:{ all -> 0x01c9 }
            int r0 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            if (r0 != 0) goto L_0x071f
            goto L_0x078d
        L_0x071f:
            com.google.android.gms.internal.measurement.V0 r0 = com.google.android.gms.internal.measurement.W0.w()     // Catch:{ all -> 0x01c9 }
            long r20 = r13 & r47
            int r10 = (r20 > r45 ? 1 : (r20 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x072b
            r10 = 1
            goto L_0x072c
        L_0x072b:
            r10 = 0
        L_0x072c:
            r0.h(r10)     // Catch:{ all -> 0x01c9 }
            r20 = 2
            long r20 = r13 & r20
            int r10 = (r20 > r45 ? 1 : (r20 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x0739
            r10 = 1
            goto L_0x073a
        L_0x0739:
            r10 = 0
        L_0x073a:
            r0.i(r10)     // Catch:{ all -> 0x01c9 }
            r20 = 4
            long r20 = r13 & r20
            int r10 = (r20 > r45 ? 1 : (r20 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x0747
            r10 = 1
            goto L_0x0748
        L_0x0747:
            r10 = 0
        L_0x0748:
            r0.j(r10)     // Catch:{ all -> 0x01c9 }
            r20 = 8
            long r20 = r13 & r20
            int r10 = (r20 > r45 ? 1 : (r20 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x0755
            r10 = 1
            goto L_0x0756
        L_0x0755:
            r10 = 0
        L_0x0756:
            r0.k(r10)     // Catch:{ all -> 0x01c9 }
            r20 = 16
            long r20 = r13 & r20
            int r10 = (r20 > r45 ? 1 : (r20 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x0763
            r10 = 1
            goto L_0x0764
        L_0x0763:
            r10 = 0
        L_0x0764:
            r0.l(r10)     // Catch:{ all -> 0x01c9 }
            long r18 = r13 & r18
            int r10 = (r18 > r45 ? 1 : (r18 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x076f
            r10 = 1
            goto L_0x0770
        L_0x076f:
            r10 = 0
        L_0x0770:
            r0.m(r10)     // Catch:{ all -> 0x01c9 }
            r18 = 64
            long r13 = r13 & r18
            int r10 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            if (r10 == 0) goto L_0x077d
            r14 = 1
            goto L_0x077e
        L_0x077d:
            r14 = 0
        L_0x077e:
            r0.n(r14)     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.measurement.W0 r0 = (com.google.android.gms.internal.measurement.W0) r0     // Catch:{ all -> 0x01c9 }
            r5.A(r0)     // Catch:{ all -> 0x01c9 }
            goto L_0x078d
        L_0x078b:
            r16 = r13
        L_0x078d:
            long r13 = r2.f1147w
            int r0 = (r13 > r45 ? 1 : (r13 == r45 ? 0 : -1))
            if (r0 == 0) goto L_0x0796
            r5.w(r13)     // Catch:{ all -> 0x01c9 }
        L_0x0796:
            r18 = r13
            r13 = r33
            r5.O(r13)     // Catch:{ all -> 0x01c9 }
            B2.d0 r0 = r1.i0()     // Catch:{ all -> 0x01c9 }
            java.lang.Object r10 = r0.f768s
            B2.z0 r10 = (B2.C0088z0) r10
            B2.Z1 r0 = r0.f835t     // Catch:{ all -> 0x01c9 }
            B2.z0 r0 = r0.f924C     // Catch:{ all -> 0x01c9 }
            android.content.Context r0 = r0.d()     // Catch:{ all -> 0x01c9 }
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch:{ all -> 0x01c9 }
            r20 = r10
            android.net.Uri r10 = com.google.android.gms.internal.measurement.P1.a()     // Catch:{ all -> 0x01c9 }
            r33 = r13
            B2.F r13 = B2.F.f626s     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.measurement.I1 r0 = com.google.android.gms.internal.measurement.I1.a(r0, r10, r13)     // Catch:{ all -> 0x01c9 }
            if (r0 != 0) goto L_0x07c4
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x01c9 }
            goto L_0x07c8
        L_0x07c4:
            java.util.Map r0 = r0.b()     // Catch:{ all -> 0x01c9 }
        L_0x07c8:
            if (r0 == 0) goto L_0x07d0
            boolean r10 = r0.isEmpty()     // Catch:{ all -> 0x01c9 }
            if (r10 == 0) goto L_0x07d5
        L_0x07d0:
            r42 = r6
        L_0x07d2:
            r10 = 0
            goto L_0x085d
        L_0x07d5:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x01c9 }
            r10.<init>()     // Catch:{ all -> 0x01c9 }
            B2.G r13 = B2.H.f710f0     // Catch:{ all -> 0x01c9 }
            r14 = 0
            java.lang.Object r13 = r13.a(r14)     // Catch:{ all -> 0x01c9 }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ all -> 0x01c9 }
            int r13 = r13.intValue()     // Catch:{ all -> 0x01c9 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x01c9 }
            java.util.Iterator r14 = r0.iterator()     // Catch:{ all -> 0x01c9 }
        L_0x07ef:
            boolean r0 = r14.hasNext()     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0853
            java.lang.Object r0 = r14.next()     // Catch:{ all -> 0x01c9 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x01c9 }
            java.lang.Object r21 = r0.getKey()     // Catch:{ all -> 0x01c9 }
            r22 = r14
            r14 = r21
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ all -> 0x01c9 }
            r42 = r6
            java.lang.String r6 = "measurement.id."
            boolean r6 = r14.startsWith(r6)     // Catch:{ all -> 0x01c9 }
            if (r6 == 0) goto L_0x0840
            java.lang.Object r0 = r0.getValue()     // Catch:{ NumberFormatException -> 0x083e }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NumberFormatException -> 0x083e }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x083e }
            if (r0 == 0) goto L_0x0840
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x083e }
            r10.add(r0)     // Catch:{ NumberFormatException -> 0x083e }
            int r0 = r10.size()     // Catch:{ NumberFormatException -> 0x083e }
            if (r0 < r13) goto L_0x0840
            B2.Z r0 = r20.a()     // Catch:{ NumberFormatException -> 0x083e }
            B2.X r0 = r0.w()     // Catch:{ NumberFormatException -> 0x083e }
            java.lang.String r6 = "Too many experiment IDs. Number of IDs"
            int r14 = r10.size()     // Catch:{ NumberFormatException -> 0x083e }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ NumberFormatException -> 0x083e }
            r0.g(r6, r14)     // Catch:{ NumberFormatException -> 0x083e }
            goto L_0x0855
        L_0x083e:
            r0 = move-exception
            goto L_0x0845
        L_0x0840:
            r14 = r22
            r6 = r42
            goto L_0x07ef
        L_0x0845:
            B2.Z r6 = r20.a()     // Catch:{ all -> 0x01c9 }
            B2.X r6 = r6.w()     // Catch:{ all -> 0x01c9 }
            java.lang.String r14 = "Experiment ID NumberFormatException"
            r6.g(r14, r0)     // Catch:{ all -> 0x01c9 }
            goto L_0x0840
        L_0x0853:
            r42 = r6
        L_0x0855:
            boolean r0 = r10.isEmpty()     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x085d
            goto L_0x07d2
        L_0x085d:
            if (r10 == 0) goto L_0x0862
            r5.N(r10)     // Catch:{ all -> 0x01c9 }
        L_0x0862:
            B2.h r0 = r1.d0()     // Catch:{ all -> 0x01c9 }
            B2.G r6 = B2.H.f699b1     // Catch:{ all -> 0x01c9 }
            r14 = 0
            boolean r0 = r0.B(r14, r6)     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0872
            r5.D()     // Catch:{ all -> 0x01c9 }
        L_0x0872:
            B2.P0 r0 = r1.b(r7)     // Catch:{ all -> 0x01c9 }
            r10 = 100
            B2.P0 r6 = B2.P0.c(r10, r15)     // Catch:{ all -> 0x01c9 }
            B2.P0 r0 = r0.j(r6)     // Catch:{ all -> 0x01c9 }
            boolean r6 = r0.i(r11)     // Catch:{ all -> 0x01c9 }
            if (r6 == 0) goto L_0x0942
            boolean r6 = r2.E     // Catch:{ all -> 0x0919 }
            if (r6 == 0) goto L_0x0942
            B2.E1 r6 = r1.f954z     // Catch:{ all -> 0x0919 }
            r6.getClass()     // Catch:{ all -> 0x0919 }
            boolean r10 = r0.i(r11)     // Catch:{ all -> 0x0919 }
            if (r10 == 0) goto L_0x089a
            android.util.Pair r6 = r6.v(r7)     // Catch:{ all -> 0x0919 }
            goto L_0x08a3
        L_0x089a:
            android.util.Pair r6 = new android.util.Pair     // Catch:{ all -> 0x0919 }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0919 }
            java.lang.String r13 = ""
            r6.<init>(r13, r10)     // Catch:{ all -> 0x0919 }
        L_0x08a3:
            java.lang.Object r10 = r6.first     // Catch:{ all -> 0x0919 }
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10     // Catch:{ all -> 0x0919 }
            boolean r10 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0919 }
            if (r10 != 0) goto L_0x0942
            java.lang.Object r10 = r6.first     // Catch:{ all -> 0x0919 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0919 }
            r5.t(r10)     // Catch:{ all -> 0x0919 }
            java.lang.Object r10 = r6.second     // Catch:{ all -> 0x0919 }
            if (r10 == 0) goto L_0x08c1
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x01c9 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x01c9 }
            r5.u(r10)     // Catch:{ all -> 0x01c9 }
        L_0x08c1:
            java.lang.String r10 = r3.f1324b     // Catch:{ all -> 0x0919 }
            java.lang.String r13 = "_fx"
            boolean r10 = r10.equals(r13)     // Catch:{ all -> 0x0919 }
            if (r10 != 0) goto L_0x0942
            java.lang.Object r6 = r6.first     // Catch:{ all -> 0x0919 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0919 }
            java.lang.String r10 = "00000000-0000-0000-0000-000000000000"
            boolean r6 = r6.equals(r10)     // Catch:{ all -> 0x0919 }
            if (r6 != 0) goto L_0x0942
            B2.o r6 = r1.f0()     // Catch:{ all -> 0x0919 }
            B2.f0 r6 = r6.v0(r7)     // Catch:{ all -> 0x0919 }
            if (r6 == 0) goto L_0x0942
            B2.z0 r10 = r6.f1056a
            B2.v0 r13 = r10.f1415x     // Catch:{ all -> 0x0919 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0919 }
            r13.r()     // Catch:{ all -> 0x0919 }
            boolean r13 = r6.f1079y     // Catch:{ all -> 0x0919 }
            if (r13 == 0) goto L_0x0942
            r13 = 0
            r14 = 0
            r1.u(r7, r13, r14, r14)     // Catch:{ all -> 0x0919 }
            android.os.Bundle r13 = new android.os.Bundle     // Catch:{ all -> 0x0919 }
            r13.<init>()     // Catch:{ all -> 0x0919 }
            B2.v0 r14 = r10.f1415x     // Catch:{ all -> 0x0919 }
            B2.C0088z0.l(r14)     // Catch:{ all -> 0x0919 }
            r14.r()     // Catch:{ all -> 0x0919 }
            java.lang.Long r14 = r6.f1080z     // Catch:{ all -> 0x0919 }
            if (r14 == 0) goto L_0x091e
            java.lang.String r15 = "_pfo"
            r20 = r11
            r50 = r12
            long r11 = r14.longValue()     // Catch:{ all -> 0x0919 }
            r1 = r45
            long r11 = java.lang.Math.max(r1, r11)     // Catch:{ all -> 0x0919 }
            r13.putLong(r15, r11)     // Catch:{ all -> 0x0919 }
            goto L_0x0922
        L_0x0919:
            r0 = move-exception
            r6 = r49
            goto L_0x0c91
        L_0x091e:
            r20 = r11
            r50 = r12
        L_0x0922:
            B2.v0 r1 = r10.f1415x     // Catch:{ all -> 0x0919 }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x0919 }
            r1.r()     // Catch:{ all -> 0x0919 }
            java.lang.Long r1 = r6.f1039A     // Catch:{ all -> 0x0919 }
            if (r1 == 0) goto L_0x0937
            java.lang.String r2 = "_uwa"
            long r10 = r1.longValue()     // Catch:{ all -> 0x0919 }
            r13.putLong(r2, r10)     // Catch:{ all -> 0x0919 }
        L_0x0937:
            r1 = r47
            r13.putLong(r4, r1)     // Catch:{ all -> 0x0919 }
            java.lang.String r1 = "_fx"
            r9.X(r7, r1, r13)     // Catch:{ all -> 0x0919 }
            goto L_0x0946
        L_0x0942:
            r20 = r11
            r50 = r12
        L_0x0946:
            B2.s r1 = r36.p()     // Catch:{ all -> 0x0919 }
            r1.t()     // Catch:{ all -> 0x0919 }
            java.lang.String r1 = android.os.Build.MODEL     // Catch:{ all -> 0x0919 }
            r5.k()     // Catch:{ all -> 0x0919 }
            B2.s r1 = r36.p()     // Catch:{ all -> 0x0919 }
            r1.t()     // Catch:{ all -> 0x0919 }
            java.lang.String r1 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x0919 }
            r5.b()     // Catch:{ all -> 0x0919 }
            com.google.android.gms.internal.measurement.j2 r2 = r5.f18457s     // Catch:{ all -> 0x0919 }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x0919 }
            r2.o0(r1)     // Catch:{ all -> 0x0919 }
            B2.s r1 = r36.p()     // Catch:{ all -> 0x0919 }
            long r1 = r1.v()     // Catch:{ all -> 0x0919 }
            int r1 = (int) r1     // Catch:{ all -> 0x0919 }
            r5.m(r1)     // Catch:{ all -> 0x0919 }
            B2.s r1 = r36.p()     // Catch:{ all -> 0x0919 }
            java.lang.String r1 = r1.w()     // Catch:{ all -> 0x0919 }
            r5.l(r1)     // Catch:{ all -> 0x0919 }
            r2 = r51
            long r9 = r2.f1134N     // Catch:{ all -> 0x0919 }
            r5.S(r9)     // Catch:{ all -> 0x0919 }
            boolean r1 = r36.b()     // Catch:{ all -> 0x0919 }
            if (r1 == 0) goto L_0x099f
            r5.o()     // Catch:{ all -> 0x0919 }
            r14 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r14)     // Catch:{ all -> 0x0919 }
            if (r1 == 0) goto L_0x0994
            goto L_0x099f
        L_0x0994:
            r5.b()     // Catch:{ all -> 0x0919 }
            com.google.android.gms.internal.measurement.j2 r0 = r5.f18457s     // Catch:{ all -> 0x0919 }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ all -> 0x0919 }
            r0.R0(r14)     // Catch:{ all -> 0x0919 }
            throw r14     // Catch:{ all -> 0x0919 }
        L_0x099f:
            B2.o r1 = r49.f0()     // Catch:{ all -> 0x0919 }
            B2.f0 r1 = r1.v0(r7)     // Catch:{ all -> 0x0919 }
            if (r1 != 0) goto L_0x0a0f
            B2.f0 r1 = new B2.f0     // Catch:{ all -> 0x0919 }
            r6 = r36
            r1.<init>(r6, r7)     // Catch:{ all -> 0x0919 }
            r6 = r49
            java.lang.String r9 = r6.o(r0)     // Catch:{ all -> 0x09d9 }
            r1.F(r9)     // Catch:{ all -> 0x09d9 }
            java.lang.String r9 = r2.f1124B     // Catch:{ all -> 0x09d9 }
            r1.K(r9)     // Catch:{ all -> 0x09d9 }
            r12 = r50
            r1.H(r12)     // Catch:{ all -> 0x09d9 }
            r9 = r20
            boolean r9 = r0.i(r9)     // Catch:{ all -> 0x09d9 }
            if (r9 == 0) goto L_0x09d6
            B2.E1 r9 = r6.f954z     // Catch:{ all -> 0x09d9 }
            boolean r2 = r2.E     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = r9.w(r7, r2)     // Catch:{ all -> 0x09d9 }
            r1.I(r2)     // Catch:{ all -> 0x09d9 }
        L_0x09d6:
            r9 = 0
            goto L_0x09dc
        L_0x09d9:
            r0 = move-exception
            goto L_0x0c91
        L_0x09dc:
            r1.e(r9)     // Catch:{ all -> 0x09d9 }
            r1.L(r9)     // Catch:{ all -> 0x09d9 }
            r1.M(r9)     // Catch:{ all -> 0x09d9 }
            r1.O(r8)     // Catch:{ all -> 0x09d9 }
            r8 = r16
            r1.Q(r8)     // Catch:{ all -> 0x09d9 }
            r2 = r42
            r1.R(r2)     // Catch:{ all -> 0x09d9 }
            r10 = r38
            r1.S(r10)     // Catch:{ all -> 0x09d9 }
            r8 = r18
            r1.a(r8)     // Catch:{ all -> 0x09d9 }
            r2 = r35
            r1.d(r2)     // Catch:{ all -> 0x09d9 }
            r13 = r33
            r1.c(r13)     // Catch:{ all -> 0x09d9 }
            B2.o r2 = r6.f0()     // Catch:{ all -> 0x09d9 }
            r13 = 0
            r2.w0(r1, r13)     // Catch:{ all -> 0x09d9 }
            goto L_0x0a12
        L_0x0a0f:
            r13 = 0
            r6 = r49
        L_0x0a12:
            B2.O0 r2 = B2.O0.ANALYTICS_STORAGE     // Catch:{ all -> 0x09d9 }
            boolean r0 = r0.i(r2)     // Catch:{ all -> 0x09d9 }
            if (r0 == 0) goto L_0x0a2e
            java.lang.String r0 = r1.E()     // Catch:{ all -> 0x09d9 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x09d9 }
            if (r0 != 0) goto L_0x0a2e
            java.lang.String r0 = r1.E()     // Catch:{ all -> 0x09d9 }
            i2.y.h(r0)     // Catch:{ all -> 0x09d9 }
            r5.v(r0)     // Catch:{ all -> 0x09d9 }
        L_0x0a2e:
            java.lang.String r0 = r1.J()     // Catch:{ all -> 0x09d9 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x09d9 }
            if (r0 != 0) goto L_0x0a42
            java.lang.String r0 = r1.J()     // Catch:{ all -> 0x09d9 }
            i2.y.h(r0)     // Catch:{ all -> 0x09d9 }
            r5.K(r0)     // Catch:{ all -> 0x09d9 }
        L_0x0a42:
            B2.o r0 = r6.f0()     // Catch:{ all -> 0x09d9 }
            java.util.List r0 = r0.o0(r7)     // Catch:{ all -> 0x09d9 }
            r14 = r13
        L_0x0a4b:
            int r2 = r0.size()     // Catch:{ all -> 0x09d9 }
            if (r14 >= r2) goto L_0x0aef
            com.google.android.gms.internal.measurement.w1 r2 = com.google.android.gms.internal.measurement.C2134x1.A()     // Catch:{ all -> 0x09d9 }
            java.lang.Object r7 = r0.get(r14)     // Catch:{ all -> 0x09d9 }
            B2.d2 r7 = (B2.d2) r7     // Catch:{ all -> 0x09d9 }
            java.lang.String r7 = r7.f1021c     // Catch:{ all -> 0x09d9 }
            r2.b()     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.j2 r8 = r2.f18457s     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.x1 r8 = (com.google.android.gms.internal.measurement.C2134x1) r8     // Catch:{ all -> 0x09d9 }
            r8.C(r7)     // Catch:{ all -> 0x09d9 }
            java.lang.Object r7 = r0.get(r14)     // Catch:{ all -> 0x09d9 }
            B2.d2 r7 = (B2.d2) r7     // Catch:{ all -> 0x09d9 }
            long r7 = r7.f1022d     // Catch:{ all -> 0x09d9 }
            r2.b()     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.j2 r9 = r2.f18457s     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.x1 r9 = (com.google.android.gms.internal.measurement.C2134x1) r9     // Catch:{ all -> 0x09d9 }
            r9.B(r7)     // Catch:{ all -> 0x09d9 }
            B2.d0 r7 = r6.i0()     // Catch:{ all -> 0x09d9 }
            java.lang.Object r8 = r0.get(r14)     // Catch:{ all -> 0x09d9 }
            B2.d2 r8 = (B2.d2) r8     // Catch:{ all -> 0x09d9 }
            java.lang.Object r8 = r8.f1023e     // Catch:{ all -> 0x09d9 }
            r7.P(r2, r8)     // Catch:{ all -> 0x09d9 }
            r5.a0(r2)     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = "_sid"
            java.lang.Object r7 = r0.get(r14)     // Catch:{ all -> 0x09d9 }
            B2.d2 r7 = (B2.d2) r7     // Catch:{ all -> 0x09d9 }
            java.lang.String r7 = r7.f1021c     // Catch:{ all -> 0x09d9 }
            boolean r2 = r2.equals(r7)     // Catch:{ all -> 0x09d9 }
            if (r2 == 0) goto L_0x0ae7
            B2.z0 r2 = r1.f1056a     // Catch:{ all -> 0x09d9 }
            B2.v0 r2 = r2.f1415x     // Catch:{ all -> 0x09d9 }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x09d9 }
            r2.r()     // Catch:{ all -> 0x09d9 }
            long r7 = r1.f1077w     // Catch:{ all -> 0x09d9 }
            r45 = 0
            int r2 = (r7 > r45 ? 1 : (r7 == r45 ? 0 : -1))
            if (r2 == 0) goto L_0x0ae7
            B2.d0 r2 = r6.i0()     // Catch:{ all -> 0x09d9 }
            boolean r7 = android.text.TextUtils.isEmpty(r40)     // Catch:{ all -> 0x09d9 }
            if (r7 == 0) goto L_0x0abc
            r10 = r40
            r7 = 0
            goto L_0x0acc
        L_0x0abc:
            java.lang.String r7 = "UTF-8"
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)     // Catch:{ all -> 0x09d9 }
            r10 = r40
            byte[] r7 = r10.getBytes(r7)     // Catch:{ all -> 0x09d9 }
            long r7 = r2.c0(r7)     // Catch:{ all -> 0x09d9 }
        L_0x0acc:
            B2.z0 r2 = r1.f1056a     // Catch:{ all -> 0x09d9 }
            B2.v0 r2 = r2.f1415x     // Catch:{ all -> 0x09d9 }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x09d9 }
            r2.r()     // Catch:{ all -> 0x09d9 }
            long r11 = r1.f1077w     // Catch:{ all -> 0x09d9 }
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 == 0) goto L_0x0ae9
            r5.b()     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.j2 r2 = r5.f18457s     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ all -> 0x09d9 }
            r2.Z0()     // Catch:{ all -> 0x09d9 }
            goto L_0x0ae9
        L_0x0ae7:
            r10 = r40
        L_0x0ae9:
            int r14 = r14 + 1
            r40 = r10
            goto L_0x0a4b
        L_0x0aef:
            B2.o r1 = r6.f0()     // Catch:{ IOException -> 0x0c2e }
            com.google.android.gms.internal.measurement.j2 r0 = r5.e()     // Catch:{ IOException -> 0x0c2e }
            r2 = r0
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2     // Catch:{ IOException -> 0x0c2e }
            r1.r()     // Catch:{ IOException -> 0x0c2e }
            r1.s()     // Catch:{ IOException -> 0x0c2e }
            java.lang.String r0 = r2.p()     // Catch:{ IOException -> 0x0c2e }
            i2.y.e(r0)     // Catch:{ IOException -> 0x0c2e }
            byte[] r0 = r2.a()     // Catch:{ IOException -> 0x0c2e }
            B2.Z1 r7 = r1.f835t     // Catch:{ IOException -> 0x0c2e }
            B2.d0 r7 = r7.i0()     // Catch:{ IOException -> 0x0c2e }
            long r7 = r7.c0(r0)     // Catch:{ IOException -> 0x0c2e }
            android.content.ContentValues r9 = new android.content.ContentValues     // Catch:{ IOException -> 0x0c2e }
            r9.<init>()     // Catch:{ IOException -> 0x0c2e }
            java.lang.String r10 = "app_id"
            java.lang.String r11 = r2.p()     // Catch:{ IOException -> 0x0c2e }
            r9.put(r10, r11)     // Catch:{ IOException -> 0x0c2e }
            java.lang.String r10 = "metadata_fingerprint"
            java.lang.Long r11 = java.lang.Long.valueOf(r7)     // Catch:{ IOException -> 0x0c2e }
            r9.put(r10, r11)     // Catch:{ IOException -> 0x0c2e }
            java.lang.String r10 = "metadata"
            r9.put(r10, r0)     // Catch:{ IOException -> 0x0c2e }
            android.database.sqlite.SQLiteDatabase r0 = r1.i0()     // Catch:{ SQLiteException -> 0x0c30 }
            java.lang.String r10 = "raw_events_metadata"
            r11 = 4
            r14 = 0
            r0.insertWithOnConflict(r10, r14, r9, r11)     // Catch:{ SQLiteException -> 0x0c30 }
            B2.o r1 = r6.f0()     // Catch:{ all -> 0x09d9 }
            B2.w r0 = r3.f1328f     // Catch:{ all -> 0x09d9 }
            java.util.Objects.requireNonNull(r0)     // Catch:{ all -> 0x09d9 }
            android.os.Bundle r0 = r0.f1368r     // Catch:{ all -> 0x09d9 }
            java.util.Set r0 = r0.keySet()     // Catch:{ all -> 0x09d9 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x09d9 }
        L_0x0b4f:
            boolean r2 = r0.hasNext()     // Catch:{ all -> 0x09d9 }
            if (r2 == 0) goto L_0x0b63
            java.lang.Object r2 = r0.next()     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x09d9 }
            boolean r2 = r4.equals(r2)     // Catch:{ all -> 0x09d9 }
            if (r2 == 0) goto L_0x0b4f
        L_0x0b61:
            r9 = 1
            goto L_0x0b9c
        L_0x0b63:
            B2.r0 r0 = r6.e0()     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = r3.f1323a     // Catch:{ all -> 0x09d9 }
            java.lang.String r4 = r3.f1324b     // Catch:{ all -> 0x09d9 }
            boolean r0 = r0.H(r2, r4)     // Catch:{ all -> 0x09d9 }
            B2.o r14 = r6.f0()     // Catch:{ all -> 0x09d9 }
            long r15 = r6.g()     // Catch:{ all -> 0x09d9 }
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r17 = r2
            B2.k r2 = r14.x0(r15, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x09d9 }
            r4 = r17
            if (r0 == 0) goto L_0x0b9b
            long r9 = r2.f1192e     // Catch:{ all -> 0x09d9 }
            B2.h r0 = r6.d0()     // Catch:{ all -> 0x09d9 }
            B2.G r2 = B2.H.f731p     // Catch:{ all -> 0x09d9 }
            int r0 = r0.z(r4, r2)     // Catch:{ all -> 0x09d9 }
            long r4 = (long) r0     // Catch:{ all -> 0x09d9 }
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x0b9b
            goto L_0x0b61
        L_0x0b9b:
            r9 = r13
        L_0x0b9c:
            r1.r()     // Catch:{ all -> 0x09d9 }
            r1.s()     // Catch:{ all -> 0x09d9 }
            java.lang.String r0 = r3.f1323a     // Catch:{ all -> 0x09d9 }
            i2.y.e(r0)     // Catch:{ all -> 0x09d9 }
            B2.Z1 r2 = r1.f835t     // Catch:{ all -> 0x09d9 }
            B2.d0 r2 = r2.i0()     // Catch:{ all -> 0x09d9 }
            com.google.android.gms.internal.measurement.g1 r2 = r2.T(r3)     // Catch:{ all -> 0x09d9 }
            byte[] r2 = r2.a()     // Catch:{ all -> 0x09d9 }
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch:{ all -> 0x09d9 }
            r4.<init>()     // Catch:{ all -> 0x09d9 }
            java.lang.String r5 = "app_id"
            r4.put(r5, r0)     // Catch:{ all -> 0x09d9 }
            java.lang.String r5 = "name"
            java.lang.String r10 = r3.f1324b     // Catch:{ all -> 0x09d9 }
            r4.put(r5, r10)     // Catch:{ all -> 0x09d9 }
            java.lang.String r5 = "timestamp"
            long r10 = r3.f1326d     // Catch:{ all -> 0x09d9 }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x09d9 }
            r4.put(r5, r10)     // Catch:{ all -> 0x09d9 }
            java.lang.String r5 = "metadata_fingerprint"
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x09d9 }
            r4.put(r5, r7)     // Catch:{ all -> 0x09d9 }
            java.lang.String r5 = "data"
            r4.put(r5, r2)     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = "realtime"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x09d9 }
            r4.put(r2, r5)     // Catch:{ all -> 0x09d9 }
            android.database.sqlite.SQLiteDatabase r2 = r1.i0()     // Catch:{ SQLiteException -> 0x0c0f }
            r11 = r44
            r14 = 0
            long r4 = r2.insert(r11, r14, r4)     // Catch:{ SQLiteException -> 0x0c0f }
            r7 = -1
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 != 0) goto L_0x0c11
            java.lang.Object r2 = r1.f768s     // Catch:{ SQLiteException -> 0x0c0f }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ SQLiteException -> 0x0c0f }
            B2.Z r2 = r2.a()     // Catch:{ SQLiteException -> 0x0c0f }
            B2.X r2 = r2.v()     // Catch:{ SQLiteException -> 0x0c0f }
            java.lang.String r4 = "Failed to insert raw event (got -1). appId"
            B2.Y r0 = B2.Z.z(r0)     // Catch:{ SQLiteException -> 0x0c0f }
            r2.g(r4, r0)     // Catch:{ SQLiteException -> 0x0c0f }
            goto L_0x0c60
        L_0x0c0f:
            r0 = move-exception
            goto L_0x0c16
        L_0x0c11:
            r9 = 0
            r6.f926F = r9     // Catch:{ all -> 0x09d9 }
            goto L_0x0c60
        L_0x0c16:
            java.lang.Object r1 = r1.f768s     // Catch:{ all -> 0x09d9 }
            B2.z0 r1 = (B2.C0088z0) r1     // Catch:{ all -> 0x09d9 }
            B2.Z r1 = r1.a()     // Catch:{ all -> 0x09d9 }
            B2.X r1 = r1.v()     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = "Error storing raw event. appId"
            java.lang.String r3 = r3.f1323a     // Catch:{ all -> 0x09d9 }
            B2.Y r3 = B2.Z.z(r3)     // Catch:{ all -> 0x09d9 }
            r1.h(r3, r0, r2)     // Catch:{ all -> 0x09d9 }
            goto L_0x0c60
        L_0x0c2e:
            r0 = move-exception
            goto L_0x0c4b
        L_0x0c30:
            r0 = move-exception
            java.lang.Object r1 = r1.f768s     // Catch:{ IOException -> 0x0c2e }
            B2.z0 r1 = (B2.C0088z0) r1     // Catch:{ IOException -> 0x0c2e }
            B2.Z r1 = r1.a()     // Catch:{ IOException -> 0x0c2e }
            B2.X r1 = r1.v()     // Catch:{ IOException -> 0x0c2e }
            java.lang.String r3 = "Error storing raw event metadata. appId"
            java.lang.String r2 = r2.p()     // Catch:{ IOException -> 0x0c2e }
            B2.Y r2 = B2.Z.z(r2)     // Catch:{ IOException -> 0x0c2e }
            r1.h(r2, r0, r3)     // Catch:{ IOException -> 0x0c2e }
            throw r0     // Catch:{ IOException -> 0x0c2e }
        L_0x0c4b:
            B2.Z r1 = r6.a()     // Catch:{ all -> 0x09d9 }
            B2.X r1 = r1.v()     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = "Data loss. Failed to insert raw event metadata. appId"
            java.lang.String r3 = r5.o()     // Catch:{ all -> 0x09d9 }
            B2.Y r3 = B2.Z.z(r3)     // Catch:{ all -> 0x09d9 }
            r1.h(r3, r0, r2)     // Catch:{ all -> 0x09d9 }
        L_0x0c60:
            B2.o r0 = r6.f0()     // Catch:{ all -> 0x09d9 }
            r0.g0()     // Catch:{ all -> 0x09d9 }
            B2.o r0 = r6.f0()
            r0.h0()
            r6.L()
            B2.Z r0 = r6.a()
            B2.X r0 = r0.y()
            long r1 = java.lang.System.nanoTime()
            long r1 = r1 - r31
            r3 = 500000(0x7a120, double:2.47033E-318)
            long r1 = r1 + r3
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 / r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "Background event processing time, ms"
            r0.g(r2, r1)
            return
        L_0x0c91:
            B2.o r1 = r6.f0()
            r1.h0()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.l(B2.x, B2.h2):void");
    }

    public final void l0(h2 h2Var) {
        c().r();
        k0();
        String str = h2Var.f1142r;
        y.e(str);
        P0 c2 = P0.c(h2Var.f1135O, h2Var.f1130J);
        b(str);
        a().f906F.h(str, c2, "Setting storage consent for package");
        c().r();
        k0();
        this.f938S.put(str, c2);
        C0055o oVar = this.f948t;
        S(oVar);
        oVar.Y(str, c2);
    }

    public final void m(C0029f0 f0Var, C2085n1 n1Var) {
        c cVar;
        C2134x1 x1Var;
        boolean z3;
        C0037i iVar;
        C2085n1 n1Var2 = n1Var;
        c().r();
        k0();
        String B02 = ((C2090o1) n1Var2.f18457s).B0();
        EnumMap enumMap = new EnumMap(O0.class);
        int length = B02.length();
        int length2 = O0.values().length;
        C0037i iVar2 = C0037i.UNSET;
        int i6 = 0;
        if (length < length2 || B02.charAt(0) != '1') {
            cVar = new c(1);
        } else {
            O0[] values = O0.values();
            int length3 = values.length;
            int i7 = 0;
            int i8 = 1;
            while (i7 < length3) {
                O0 o02 = values[i7];
                int i9 = i8 + 1;
                char charAt = B02.charAt(i8);
                C0037i[] values2 = C0037i.values();
                int length4 = values2.length;
                int i10 = i6;
                while (true) {
                    if (i10 >= length4) {
                        iVar = iVar2;
                        break;
                    }
                    iVar = values2[i10];
                    if (iVar.f1161r == charAt) {
                        break;
                    }
                    i10++;
                }
                enumMap.put(o02, iVar);
                i7++;
                i8 = i9;
                i6 = 0;
            }
            cVar = new c(enumMap);
        }
        String D5 = f0Var.D();
        c().r();
        k0();
        P0 b6 = b(D5);
        O0 o03 = O0.AD_STORAGE;
        EnumMap enumMap2 = b6.f817a;
        M0 m02 = (M0) enumMap2.get(o03);
        M0 m03 = M0.UNINITIALIZED;
        if (m02 == null) {
            m02 = m03;
        }
        int ordinal = m02.ordinal();
        C0037i iVar3 = C0037i.REMOTE_ENFORCED_DEFAULT;
        C0037i iVar4 = C0037i.FAILSAFE;
        int i11 = b6.f818b;
        if (ordinal == 1) {
            cVar.n(o03, iVar3);
        } else if (ordinal == 2 || ordinal == 3) {
            cVar.l(o03, i11);
        } else {
            cVar.n(o03, iVar4);
        }
        O0 o04 = O0.ANALYTICS_STORAGE;
        M0 m04 = (M0) enumMap2.get(o04);
        if (m04 != null) {
            m03 = m04;
        }
        int ordinal2 = m03.ordinal();
        if (ordinal2 == 1) {
            cVar.n(o04, iVar3);
        } else if (ordinal2 == 2 || ordinal2 == 3) {
            cVar.l(o04, i11);
        } else {
            cVar.n(o04, iVar4);
        }
        String D6 = f0Var.D();
        c().r();
        k0();
        r p02 = p0(D6, n0(D6), b(D6), cVar);
        Boolean bool = p02.f1292c;
        y.h(bool);
        boolean booleanValue = bool.booleanValue();
        n1Var2.b();
        ((C2090o1) n1Var2.f18457s).f1(booleanValue);
        String str = p02.f1293d;
        if (!TextUtils.isEmpty(str)) {
            n1Var2.b();
            ((C2090o1) n1Var2.f18457s).g1(str);
        }
        c().r();
        k0();
        Iterator it = Collections.unmodifiableList(((C2090o1) n1Var2.f18457s).U1()).iterator();
        while (true) {
            if (!it.hasNext()) {
                x1Var = null;
                break;
            }
            x1Var = (C2134x1) it.next();
            if ("_npa".equals(x1Var.r())) {
                break;
            }
        }
        if (x1Var != null) {
            O0 o05 = O0.AD_PERSONALIZATION;
            C0037i iVar5 = (C0037i) ((EnumMap) cVar.f19947s).get(o05);
            if (iVar5 == null) {
                iVar5 = iVar2;
            }
            if (iVar5 == iVar2) {
                C0055o oVar = this.f948t;
                S(oVar);
                d2 n0 = oVar.n0(f0Var.D(), "_npa");
                C0037i iVar6 = C0037i.MANIFEST;
                C0037i iVar7 = C0037i.API;
                if (n0 != null) {
                    String str2 = n0.f1020b;
                    if ("tcf".equals(str2)) {
                        cVar.n(o05, C0037i.TCF);
                    } else if ("app".equals(str2)) {
                        cVar.n(o05, iVar7);
                    } else {
                        cVar.n(o05, iVar6);
                    }
                } else {
                    Boolean w6 = f0Var.w();
                    if (w6 == null || ((w6.booleanValue() && x1Var.v() != 1) || (!w6.booleanValue() && x1Var.v() != 0))) {
                        cVar.n(o05, iVar7);
                    } else {
                        cVar.n(o05, iVar6);
                    }
                }
            }
        } else {
            int D7 = D(f0Var.D(), cVar);
            C2129w1 A2 = C2134x1.A();
            A2.b();
            ((C2134x1) A2.f18457s).C("_npa");
            e().getClass();
            long currentTimeMillis = System.currentTimeMillis();
            A2.b();
            ((C2134x1) A2.f18457s).B(currentTimeMillis);
            A2.b();
            ((C2134x1) A2.f18457s).F((long) D7);
            n1Var2.b();
            ((C2090o1) n1Var2.f18457s).d0((C2134x1) A2.e());
            a().f906F.h("non_personalized_ads(_npa)", Integer.valueOf(D7), "Setting user property");
        }
        String cVar2 = cVar.toString();
        n1Var2.b();
        ((C2090o1) n1Var2.f18457s).e1(cVar2);
        String D8 = f0Var.D();
        C0064r0 r0Var = this.f946r;
        r0Var.r();
        r0Var.x(D8);
        F0 M6 = r0Var.M(D8);
        if (M6 != null && M6.s() && !M6.t()) {
            z3 = false;
        } else {
            z3 = true;
        }
        List U6 = n1Var2.U();
        for (int i12 = 0; i12 < U6.size(); i12++) {
            if ("_tcf".equals(((C2050g1) U6.get(i12)).s())) {
                C2045f1 f1Var = (C2045f1) ((C2050g1) U6.get(i12)).i();
                List h6 = f1Var.h();
                int i13 = 0;
                while (true) {
                    if (i13 >= h6.size()) {
                        break;
                    } else if ("_tcfd".equals(((C2065j1) h6.get(i13)).q())) {
                        String s6 = ((C2065j1) h6.get(i13)).s();
                        if (z3 && s6.length() > 4) {
                            char[] charArray = s6.toCharArray();
                            int i14 = 1;
                            while (true) {
                                if (i14 >= 64) {
                                    i14 = 0;
                                    break;
                                } else if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i14)) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i14 | 1);
                            s6 = String.valueOf(charArray);
                        }
                        C2060i1 B6 = C2065j1.B();
                        B6.h("_tcfd");
                        B6.i(s6);
                        f1Var.b();
                        ((C2050g1) f1Var.f18457s).A(i13, (C2065j1) B6.e());
                    } else {
                        i13++;
                    }
                }
                n1Var2.X(i12, f1Var);
                return;
            }
        }
    }

    public final void m0(h2 h2Var) {
        boolean z3;
        c().r();
        k0();
        String str = h2Var.f1142r;
        y.e(str);
        r b6 = r.b(h2Var.f1136P);
        a().f906F.h(str, b6, "Setting DMA consent for package");
        c().r();
        k0();
        M0 a6 = r.c(100, o0(str)).a();
        this.f939T.put(str, b6);
        C0055o oVar = this.f948t;
        S(oVar);
        y.h(str);
        y.h(b6);
        oVar.r();
        oVar.s();
        P0 M6 = oVar.M(str);
        P0 p02 = P0.f816c;
        if (M6 == p02) {
            oVar.Y(str, p02);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", b6.f1291b);
        oVar.Q(contentValues);
        M0 a7 = r.c(100, o0(str)).a();
        c().r();
        k0();
        M0 m02 = M0.DENIED;
        M0 m03 = M0.GRANTED;
        boolean z6 = true;
        if (a6 == m02 && a7 == m03) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!(a6 == m03 && a7 == m02)) {
            z6 = false;
        }
        if (z3 || z6) {
            a().f906F.g("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            C0055o oVar2 = this.f948t;
            S(oVar2);
            if (oVar2.x0(g(), str, false, false, false, false).f1193f < ((long) d0().z(str, H.f727m0))) {
                bundle.putLong("_r", 1);
                C0055o oVar3 = this.f948t;
                S(oVar3);
                C0043k x02 = oVar3.x0(g(), str, false, false, true, false);
                a().f906F.h(str, Long.valueOf(x02.f1193f), "_dcu realtime event count");
            }
            this.f945a0.X(str, "_dcu", bundle);
        }
    }

    public final void n(C0029f0 f0Var, C2085n1 n1Var) {
        boolean z3;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Serializable G6;
        C0029f0 f0Var2 = f0Var;
        c().r();
        k0();
        Q0 O6 = T0.O();
        C0088z0 z0Var = f0Var2.f1056a;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        v0Var.r();
        byte[] bArr = f0Var2.f1045H;
        if (bArr != null) {
            try {
                O6 = (Q0) C0023d0.e0(O6, bArr);
            } catch (C2110s2 unused) {
                a().f902A.g("Failed to parse locally stored ad campaign info. appId", Z.z(f0Var2.D()));
            }
        }
        Iterator it = n1Var.U().iterator();
        while (true) {
            Serializable serializable = null;
            if (!it.hasNext()) {
                break;
            }
            C2050g1 g1Var = (C2050g1) it.next();
            if (g1Var.s().equals("_cmp")) {
                C2065j1 z6 = C0023d0.z(g1Var, "gclid");
                if (z6 == null) {
                    obj = null;
                } else {
                    obj = C0023d0.G(z6);
                }
                Object obj5 = "";
                if (obj == null) {
                    obj = obj5;
                }
                String str = (String) obj;
                C2065j1 z7 = C0023d0.z(g1Var, "gbraid");
                if (z7 == null) {
                    obj2 = null;
                } else {
                    obj2 = C0023d0.G(z7);
                }
                if (obj2 == null) {
                    obj2 = obj5;
                }
                String str2 = (String) obj2;
                C2065j1 z8 = C0023d0.z(g1Var, "gad_source");
                if (z8 == null) {
                    obj3 = null;
                } else {
                    obj3 = C0023d0.G(z8);
                }
                if (obj3 != null) {
                    obj5 = obj3;
                }
                String str3 = (String) obj5;
                String[] split = ((String) H.f717h1.a((Object) null)).split(",");
                i0();
                HashMap hashMap = new HashMap();
                for (C2065j1 j1Var : g1Var.p()) {
                    if (Arrays.asList(split).contains(j1Var.q()) && (G6 = C0023d0.G(j1Var)) != null) {
                        hashMap.put(j1Var.q(), G6);
                    }
                }
                if (!hashMap.isEmpty()) {
                    long j = 0L;
                    C2065j1 z9 = C0023d0.z(g1Var, "click_timestamp");
                    if (z9 == null) {
                        obj4 = null;
                    } else {
                        obj4 = C0023d0.G(z9);
                    }
                    if (obj4 != null) {
                        j = obj4;
                    }
                    long longValue = ((Long) j).longValue();
                    if (longValue <= 0) {
                        longValue = g1Var.u();
                    }
                    C2065j1 z10 = C0023d0.z(g1Var, "_cis");
                    if (z10 != null) {
                        serializable = C0023d0.G(z10);
                    }
                    if ("referrer API v2".equals(serializable)) {
                        if (longValue > ((T0) O6.f18457s).N()) {
                            if (str.isEmpty()) {
                                O6.b();
                                ((T0) O6.f18457s).q();
                            } else {
                                O6.b();
                                ((T0) O6.f18457s).p(str);
                            }
                            if (str2.isEmpty()) {
                                O6.b();
                                ((T0) O6.f18457s).s();
                            } else {
                                O6.b();
                                ((T0) O6.f18457s).r(str2);
                            }
                            if (str3.isEmpty()) {
                                O6.b();
                                ((T0) O6.f18457s).u();
                            } else {
                                O6.b();
                                ((T0) O6.f18457s).t(str3);
                            }
                            O6.b();
                            ((T0) O6.f18457s).v(longValue);
                            O6.b();
                            ((T0) O6.f18457s).x().clear();
                            HashMap E6 = E(g1Var);
                            O6.b();
                            ((T0) O6.f18457s).x().putAll(E6);
                        }
                    } else if (longValue > ((T0) O6.f18457s).F()) {
                        if (str.isEmpty()) {
                            O6.b();
                            ((T0) O6.f18457s).R();
                        } else {
                            O6.b();
                            ((T0) O6.f18457s).Q(str);
                        }
                        if (str2.isEmpty()) {
                            O6.b();
                            ((T0) O6.f18457s).T();
                        } else {
                            O6.b();
                            ((T0) O6.f18457s).S(str2);
                        }
                        if (str3.isEmpty()) {
                            O6.b();
                            ((T0) O6.f18457s).V();
                        } else {
                            O6.b();
                            ((T0) O6.f18457s).U(str3);
                        }
                        O6.b();
                        ((T0) O6.f18457s).W(longValue);
                        O6.b();
                        ((T0) O6.f18457s).w().clear();
                        HashMap E7 = E(g1Var);
                        O6.b();
                        ((T0) O6.f18457s).w().putAll(E7);
                    }
                }
            }
        }
        if (!((T0) O6.e()).equals(T0.P())) {
            n1Var.b();
            ((C2090o1) n1Var.f18457s).k1((T0) O6.e());
        }
        byte[] a6 = ((T0) O6.e()).a();
        C0076v0 v0Var2 = z0Var.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.r();
        boolean z11 = f0Var2.f1053Q;
        if (f0Var2.f1045H != a6) {
            z3 = true;
        } else {
            z3 = false;
        }
        f0Var2.f1053Q = z11 | z3;
        f0Var2.f1045H = a6;
        if (f0Var2.o()) {
            C0055o oVar = this.f948t;
            S(oVar);
            oVar.w0(f0Var2, false);
        }
        if (d0().B((String) null, H.f714g1)) {
            C0055o oVar2 = this.f948t;
            S(oVar2);
            oVar2.l0(f0Var2.D(), "_lgclid");
        }
    }

    public final r n0(String str) {
        c().r();
        k0();
        HashMap hashMap = this.f939T;
        r rVar = (r) hashMap.get(str);
        if (rVar != null) {
            return rVar;
        }
        C0055o oVar = this.f948t;
        S(oVar);
        y.h(str);
        oVar.r();
        oVar.s();
        r b6 = r.b(oVar.P("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        hashMap.put(str, b6);
        return b6;
    }

    public final String o(P0 p02) {
        if (!p02.i(O0.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        j0().n0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, bArr)});
    }

    public final Bundle o0(String str) {
        String str2;
        int i6;
        String str3;
        c().r();
        k0();
        C0064r0 r0Var = this.f946r;
        S(r0Var);
        if (r0Var.M(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        P0 b6 = b(str);
        Bundle bundle2 = new Bundle();
        Iterator it = b6.f817a.entrySet().iterator();
        while (true) {
            str2 = "denied";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int ordinal = ((M0) entry.getValue()).ordinal();
            if (ordinal != 2) {
                if (ordinal != 3) {
                    str2 = null;
                } else {
                    str2 = "granted";
                }
            }
            if (str2 != null) {
                bundle2.putString(((O0) entry.getKey()).f799r, str2);
            }
        }
        bundle.putAll(bundle2);
        r p02 = p0(str, n0(str), b6, new c(1));
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : p02.f1294e.entrySet()) {
            int ordinal2 = ((M0) entry2.getValue()).ordinal();
            if (ordinal2 == 2) {
                str3 = str2;
            } else if (ordinal2 != 3) {
                str3 = null;
            } else {
                str3 = "granted";
            }
            if (str3 != null) {
                bundle3.putString(((O0) entry2.getKey()).f799r, str3);
            }
        }
        Boolean bool = p02.f1292c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = p02.f1293d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        C0055o oVar = this.f948t;
        S(oVar);
        d2 n0 = oVar.n0(str, "_npa");
        if (n0 != null) {
            i6 = n0.f1023e.equals(1L);
        } else {
            i6 = D(str, new c(1));
        }
        if (1 != i6) {
            str2 = "granted";
        }
        bundle.putString("ad_personalization", str2);
        return bundle;
    }

    public final void p(ArrayList arrayList) {
        y.b(!arrayList.isEmpty());
        if (this.f935P != null) {
            a().f910x.f("Set uploading progress before finishing the previous upload");
        } else {
            this.f935P = new ArrayList(arrayList);
        }
    }

    public final r p0(String str, r rVar, P0 p02, c cVar) {
        O0 o02;
        boolean z3;
        M0 v6;
        C0064r0 r0Var = this.f946r;
        S(r0Var);
        F0 M6 = r0Var.M(str);
        M0 m02 = M0.DENIED;
        O0 o03 = O0.AD_USER_DATA;
        int i6 = 90;
        if (M6 == null) {
            if (rVar.a() == m02) {
                i6 = rVar.f1290a;
                cVar.l(o03, i6);
            } else {
                cVar.n(o03, C0037i.FAILSAFE);
            }
            return new r(Boolean.FALSE, i6, Boolean.TRUE, "-");
        }
        M0 a6 = rVar.a();
        M0 m03 = M0.GRANTED;
        boolean z6 = false;
        if (a6 == m03 || a6 == m02) {
            i6 = rVar.f1290a;
            cVar.l(o03, i6);
        } else {
            M0 m04 = M0.POLICY;
            M0 m05 = M0.UNINITIALIZED;
            if (a6 != m04 || (v6 = r0Var.v(str, o03)) == m05) {
                r0Var.r();
                r0Var.x(str);
                F0 M7 = r0Var.M(str);
                if (M7 != null) {
                    Iterator it = M7.q().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C0 c02 = (C0) it.next();
                        if (o03 == C0064r0.C(c02.p())) {
                            o02 = C0064r0.C(c02.q());
                            break;
                        }
                    }
                }
                o02 = null;
                O0 o04 = O0.AD_STORAGE;
                M0 m06 = (M0) p02.f817a.get(o04);
                if (m06 != null) {
                    m05 = m06;
                }
                if (m05 == m03 || m05 == m02) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (o02 != o04 || !z3) {
                    cVar.n(o03, C0037i.REMOTE_DEFAULT);
                    if (true != r0Var.L(str, o03)) {
                        a6 = m02;
                    } else {
                        a6 = m03;
                    }
                } else {
                    cVar.n(o03, C0037i.REMOTE_DELEGATION);
                    a6 = m05;
                }
            } else {
                cVar.n(o03, C0037i.REMOTE_ENFORCED_DEFAULT);
                a6 = v6;
            }
        }
        r0Var.r();
        r0Var.x(str);
        F0 M8 = r0Var.M(str);
        if (M8 == null || !M8.s() || M8.t()) {
            z6 = true;
        }
        S(r0Var);
        r0Var.r();
        r0Var.x(str);
        TreeSet treeSet = new TreeSet();
        F0 M9 = r0Var.M(str);
        if (M9 != null) {
            for (E0 p6 : M9.r()) {
                treeSet.add(p6.p());
            }
        }
        if (a6 == m02 || treeSet.isEmpty()) {
            return new r(Boolean.FALSE, i6, Boolean.valueOf(z6), "-");
        }
        Boolean bool = Boolean.TRUE;
        Boolean valueOf = Boolean.valueOf(z6);
        String str2 = "";
        if (z6) {
            str2 = TextUtils.join(str2, treeSet);
        }
        return new r(bool, i6, valueOf, str2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r7v3 */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: type inference failed for: r7v6, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r7v9 */
    /* JADX WARNING: type inference failed for: r7v10 */
    /* JADX WARNING: type inference failed for: r7v13 */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0127, code lost:
        if (r7 == 0) goto L_0x012a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01a2, code lost:
        if (r1 != null) goto L_0x017d;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01c1 A[SYNTHETIC, Splitter:B:80:0x01c1] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:71:0x01a5=Splitter:B:71:0x01a5, B:44:0x012a=Splitter:B:44:0x012a, B:35:0x010b=Splitter:B:35:0x010b, B:57:0x017d=Splitter:B:57:0x017d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r11 = this;
            B2.v0 r0 = r11.c()
            r0.r()
            r11.k0()
            r0 = 1
            r11.f932M = r0
            r0 = 0
            B2.z0 r1 = r11.f924C     // Catch:{ all -> 0x0028 }
            r1.getClass()     // Catch:{ all -> 0x0028 }
            B2.C1 r1 = r1.o()     // Catch:{ all -> 0x0028 }
            java.lang.Boolean r1 = r1.f590w     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x002b
            B2.Z r1 = r11.a()     // Catch:{ all -> 0x0028 }
            B2.X r1 = r1.f902A     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Upload data called on the client side before use of service was decided"
            r1.f(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x0028:
            r1 = move-exception
            goto L_0x01c5
        L_0x002b:
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x003e
            B2.Z r1 = r11.a()     // Catch:{ all -> 0x0028 }
            B2.X r1 = r1.f910x     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Upload called in the client side when service should be used"
            r1.f(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x003e:
            long r1 = r11.f926F     // Catch:{ all -> 0x0028 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x004b
            r11.L()     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x004b:
            B2.v0 r1 = r11.c()     // Catch:{ all -> 0x0028 }
            r1.r()     // Catch:{ all -> 0x0028 }
            java.util.ArrayList r1 = r11.f935P     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x0063
            B2.Z r1 = r11.a()     // Catch:{ all -> 0x0028 }
            B2.X r1 = r1.f906F     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Uploading requested multiple times"
            r1.f(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x0063:
            B2.d0 r1 = r11.f947s     // Catch:{ all -> 0x0028 }
            S(r1)     // Catch:{ all -> 0x0028 }
            boolean r1 = r1.L()     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x007e
            B2.Z r1 = r11.a()     // Catch:{ all -> 0x0028 }
            B2.X r1 = r1.f906F     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Network not connected, ignoring upload request"
            r1.f(r2)     // Catch:{ all -> 0x0028 }
            r11.L()     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x007e:
            m2.a r1 = r11.e()     // Catch:{ all -> 0x0028 }
            r1.getClass()     // Catch:{ all -> 0x0028 }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0028 }
            B2.h r5 = r11.d0()     // Catch:{ all -> 0x0028 }
            B2.G r6 = B2.H.f719i0     // Catch:{ all -> 0x0028 }
            r7 = 0
            int r5 = r5.z(r7, r6)     // Catch:{ all -> 0x0028 }
            r11.d0()     // Catch:{ all -> 0x0028 }
            B2.G r6 = B2.H.f706e     // Catch:{ all -> 0x0028 }
            java.lang.Object r6 = r6.a(r7)     // Catch:{ all -> 0x0028 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0028 }
            long r8 = r6.longValue()     // Catch:{ all -> 0x0028 }
            long r8 = r1 - r8
            r6 = r0
        L_0x00a6:
            if (r6 >= r5) goto L_0x00b1
            boolean r10 = r11.G(r7, r8)     // Catch:{ all -> 0x0028 }
            if (r10 == 0) goto L_0x00b1
            int r6 = r6 + 1
            goto L_0x00a6
        L_0x00b1:
            com.google.android.gms.internal.measurement.O3.a()     // Catch:{ all -> 0x0028 }
            B2.v0 r5 = r11.c()     // Catch:{ all -> 0x0028 }
            r5.r()     // Catch:{ all -> 0x0028 }
            r11.F()     // Catch:{ all -> 0x0028 }
            B2.E1 r5 = r11.f954z     // Catch:{ all -> 0x0028 }
            B2.i0 r5 = r5.f625z     // Catch:{ all -> 0x0028 }
            long r5 = r5.a()     // Catch:{ all -> 0x0028 }
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x00df
            B2.Z r3 = r11.a()     // Catch:{ all -> 0x0028 }
            B2.X r3 = r3.E     // Catch:{ all -> 0x0028 }
            java.lang.String r4 = "Uploading events. Elapsed time since last upload attempt (ms)"
            long r5 = r1 - r5
            long r5 = java.lang.Math.abs(r5)     // Catch:{ all -> 0x0028 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0028 }
            r3.g(r4, r5)     // Catch:{ all -> 0x0028 }
        L_0x00df:
            B2.o r3 = r11.f948t     // Catch:{ all -> 0x0028 }
            S(r3)     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = r3.z()     // Catch:{ all -> 0x0028 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0028 }
            r5 = -1
            if (r4 != 0) goto L_0x0138
            long r8 = r11.f937R     // Catch:{ all -> 0x0028 }
            int r4 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x0133
            B2.o r4 = r11.f948t     // Catch:{ all -> 0x0028 }
            S(r4)     // Catch:{ all -> 0x0028 }
            android.database.sqlite.SQLiteDatabase r8 = r4.i0()     // Catch:{ SQLiteException -> 0x0116 }
            java.lang.String r9 = "select rowid from raw_events order by rowid desc limit 1;"
            android.database.Cursor r7 = r8.rawQuery(r9, r7)     // Catch:{ SQLiteException -> 0x0116 }
            boolean r8 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x0116 }
            if (r8 != 0) goto L_0x010f
        L_0x010b:
            r7.close()     // Catch:{ all -> 0x0028 }
            goto L_0x012a
        L_0x010f:
            long r5 = r7.getLong(r0)     // Catch:{ SQLiteException -> 0x0116 }
            goto L_0x010b
        L_0x0114:
            r1 = move-exception
            goto L_0x012d
        L_0x0116:
            r8 = move-exception
            java.lang.Object r4 = r4.f768s     // Catch:{ all -> 0x0114 }
            B2.z0 r4 = (B2.C0088z0) r4     // Catch:{ all -> 0x0114 }
            B2.Z r4 = r4.f1414w     // Catch:{ all -> 0x0114 }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x0114 }
            B2.X r4 = r4.f910x     // Catch:{ all -> 0x0114 }
            java.lang.String r9 = "Error querying raw events"
            r4.g(r9, r8)     // Catch:{ all -> 0x0114 }
            if (r7 == 0) goto L_0x012a
            goto L_0x010b
        L_0x012a:
            r11.f937R = r5     // Catch:{ all -> 0x0028 }
            goto L_0x0133
        L_0x012d:
            if (r7 == 0) goto L_0x0132
            r7.close()     // Catch:{ all -> 0x0028 }
        L_0x0132:
            throw r1     // Catch:{ all -> 0x0028 }
        L_0x0133:
            r11.r(r3, r1)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x0138:
            r11.f937R = r5     // Catch:{ all -> 0x0028 }
            B2.o r3 = r11.f948t     // Catch:{ all -> 0x0028 }
            S(r3)     // Catch:{ all -> 0x0028 }
            r11.d0()     // Catch:{ all -> 0x0028 }
            B2.G r4 = B2.H.f706e     // Catch:{ all -> 0x0028 }
            java.lang.Object r4 = r4.a(r7)     // Catch:{ all -> 0x0028 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0028 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0028 }
            long r1 = r1 - r4
            r3.r()     // Catch:{ all -> 0x0028 }
            r3.s()     // Catch:{ all -> 0x0028 }
            android.database.sqlite.SQLiteDatabase r4 = r3.i0()     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            java.lang.String r5 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            android.database.Cursor r1 = r4.rawQuery(r5, r1)     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            boolean r2 = r1.moveToFirst()     // Catch:{ SQLiteException -> 0x0183 }
            if (r2 != 0) goto L_0x0185
            java.lang.Object r2 = r3.f768s     // Catch:{ SQLiteException -> 0x0183 }
            B2.z0 r2 = (B2.C0088z0) r2     // Catch:{ SQLiteException -> 0x0183 }
            B2.Z r2 = r2.f1414w     // Catch:{ SQLiteException -> 0x0183 }
            B2.C0088z0.l(r2)     // Catch:{ SQLiteException -> 0x0183 }
            B2.X r2 = r2.f906F     // Catch:{ SQLiteException -> 0x0183 }
            java.lang.String r4 = "No expired configs for apps with pending events"
            r2.f(r4)     // Catch:{ SQLiteException -> 0x0183 }
        L_0x017d:
            r1.close()     // Catch:{ all -> 0x0028 }
            goto L_0x01a5
        L_0x0181:
            r2 = move-exception
            goto L_0x018a
        L_0x0183:
            r2 = move-exception
            goto L_0x0192
        L_0x0185:
            java.lang.String r7 = r1.getString(r0)     // Catch:{ SQLiteException -> 0x0183 }
            goto L_0x017d
        L_0x018a:
            r7 = r1
            goto L_0x01bf
        L_0x018c:
            r1 = move-exception
            r2 = r1
            goto L_0x01bf
        L_0x018f:
            r1 = move-exception
            r2 = r1
            r1 = r7
        L_0x0192:
            java.lang.Object r3 = r3.f768s     // Catch:{ all -> 0x0181 }
            B2.z0 r3 = (B2.C0088z0) r3     // Catch:{ all -> 0x0181 }
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x0181 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x0181 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x0181 }
            java.lang.String r4 = "Error selecting expired configs"
            r3.g(r4, r2)     // Catch:{ all -> 0x0181 }
            if (r1 == 0) goto L_0x01a5
            goto L_0x017d
        L_0x01a5:
            boolean r1 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x01b9
            B2.o r1 = r11.f948t     // Catch:{ all -> 0x0028 }
            S(r1)     // Catch:{ all -> 0x0028 }
            B2.f0 r1 = r1.v0(r7)     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x01b9
            r11.y(r1)     // Catch:{ all -> 0x0028 }
        L_0x01b9:
            r11.f932M = r0
            r11.M()
            return
        L_0x01bf:
            if (r7 == 0) goto L_0x01c4
            r7.close()     // Catch:{ all -> 0x0028 }
        L_0x01c4:
            throw r2     // Catch:{ all -> 0x0028 }
        L_0x01c5:
            r11.f932M = r0
            r11.M()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.q():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0202, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0204, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0205, code lost:
        r23 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x020e, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0225, code lost:
        if (r11 != null) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x03ff, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0400, code lost:
        r22 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0457, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0459, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x0465, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0466, code lost:
        r22 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0481, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x049b, code lost:
        r22.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x058a, code lost:
        r14.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:400:0x0ae0, code lost:
        r14.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0202 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:9:0x0043] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x034e A[Catch:{ SQLiteException -> 0x0361 }] */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x03ff A[ExcHandler: all (th java.lang.Throwable), PHI: r4 
      PHI: (r4v70 android.database.Cursor) = (r4v69 android.database.Cursor), (r4v71 android.database.Cursor), (r4v71 android.database.Cursor) binds: [B:163:0x03da, B:174:0x0405, B:175:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:163:0x03da] */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0457 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:160:0x03ad] */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x049b  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x058a  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x05a5  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x0621  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x0623  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x0652  */
    /* JADX WARNING: Removed duplicated region for block: B:319:0x07af  */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0803  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x0811  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0a93  */
    /* JADX WARNING: Removed duplicated region for block: B:400:0x0ae0  */
    /* JADX WARNING: Removed duplicated region for block: B:421:0x02ad A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:434:0x07f7 A[EDGE_INSN: B:434:0x07f7->B:327:0x07f7 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:436:0x07e9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:447:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:451:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:452:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(java.lang.String r34, long r35) {
        /*
            r33 = this;
            r1 = r33
            r6 = r34
            r2 = r35
            java.lang.String r4 = "data"
            B2.h r0 = r1.d0()
            B2.G r5 = B2.H.f715h
            int r0 = r0.z(r6, r5)
            B2.h r5 = r1.d0()
            B2.G r7 = B2.H.f718i
            int r5 = r5.z(r6, r7)
            r7 = 0
            int r5 = java.lang.Math.max(r7, r5)
            B2.o r8 = r1.f0()
            java.lang.Object r9 = r8.f768s
            B2.z0 r9 = (B2.C0088z0) r9
            r8.r()
            r8.s()
            r10 = 1
            if (r0 <= 0) goto L_0x0034
            r11 = r10
            goto L_0x0035
        L_0x0034:
            r11 = r7
        L_0x0035:
            i2.y.b(r11)
            if (r5 <= 0) goto L_0x003c
            r11 = r10
            goto L_0x003d
        L_0x003c:
            r11 = r7
        L_0x003d:
            i2.y.b(r11)
            i2.y.e(r6)
            android.database.sqlite.SQLiteDatabase r15 = r8.i0()     // Catch:{ SQLiteException -> 0x0208, all -> 0x0202 }
            java.lang.String r16 = "queue"
            r24 = -1
            java.lang.String r11 = "rowid"
            java.lang.String r12 = "retry_count"
            java.lang.String[] r17 = new java.lang.String[]{r11, r4, r12}     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            java.lang.String r18 = "app_id=?"
            java.lang.String[] r19 = new java.lang.String[]{r6}     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            java.lang.String r22 = "rowid"
            java.lang.String r23 = java.lang.String.valueOf(r0)     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            r20 = 0
            r21 = 0
            android.database.Cursor r11 = r15.query(r16, r17, r18, r19, r20, r21, r22, r23)     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            boolean r0 = r11.moveToFirst()     // Catch:{ SQLiteException -> 0x0078 }
            if (r0 != 0) goto L_0x007d
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch:{ SQLiteException -> 0x0078 }
        L_0x006f:
            r11.close()
        L_0x0072:
            r12 = r0
            goto L_0x0229
        L_0x0075:
            r0 = move-exception
            goto L_0x01ff
        L_0x0078:
            r0 = move-exception
            r23 = r9
            goto L_0x0212
        L_0x007d:
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x0078 }
            r12.<init>()     // Catch:{ SQLiteException -> 0x0078 }
            r15 = r7
        L_0x0083:
            long r16 = r11.getLong(r7)     // Catch:{ SQLiteException -> 0x0078 }
            byte[] r0 = r11.getBlob(r10)     // Catch:{ IOException -> 0x01d4 }
            B2.Z1 r10 = r8.f835t     // Catch:{ IOException -> 0x01d4 }
            B2.d0 r10 = r10.i0()     // Catch:{ IOException -> 0x01d4 }
            java.io.ByteArrayInputStream r14 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x01ba }
            r14.<init>(r0)     // Catch:{ IOException -> 0x01ba }
            java.util.zip.GZIPInputStream r0 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x01ba }
            r0.<init>(r14)     // Catch:{ IOException -> 0x01ba }
            java.io.ByteArrayOutputStream r13 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01ba }
            r13.<init>()     // Catch:{ IOException -> 0x01ba }
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch:{ IOException -> 0x01ba }
            r22 = r8
        L_0x00a6:
            int r8 = r0.read(r7)     // Catch:{ IOException -> 0x01aa }
            if (r8 > 0) goto L_0x01ae
            r0.close()     // Catch:{ IOException -> 0x01aa }
            r14.close()     // Catch:{ IOException -> 0x01aa }
            byte[] r0 = r13.toByteArray()     // Catch:{ IOException -> 0x01aa }
            boolean r7 = r12.isEmpty()     // Catch:{ SQLiteException -> 0x0078 }
            if (r7 != 0) goto L_0x00c2
            int r7 = r0.length     // Catch:{ SQLiteException -> 0x0078 }
            int r7 = r7 + r15
            if (r7 <= r5) goto L_0x00c2
            goto L_0x01fb
        L_0x00c2:
            com.google.android.gms.internal.measurement.n1 r7 = com.google.android.gms.internal.measurement.C2090o1.U()     // Catch:{ IOException -> 0x0197 }
            com.google.android.gms.internal.measurement.i2 r7 = B2.C0023d0.e0(r7, r0)     // Catch:{ IOException -> 0x0197 }
            com.google.android.gms.internal.measurement.n1 r7 = (com.google.android.gms.internal.measurement.C2085n1) r7     // Catch:{ IOException -> 0x0197 }
            boolean r8 = r12.isEmpty()     // Catch:{ SQLiteException -> 0x0078 }
            if (r8 != 0) goto L_0x016c
            r8 = 0
            java.lang.Object r10 = r12.get(r8)     // Catch:{ SQLiteException -> 0x0078 }
            android.util.Pair r10 = (android.util.Pair) r10     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.Object r8 = r10.first     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.o1 r8 = (com.google.android.gms.internal.measurement.C2090o1) r8     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.j2 r10 = r7.e()     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r13 = r8.u0()     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r14 = r10.u0()     // Catch:{ SQLiteException -> 0x0078 }
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x0078 }
            if (r13 == 0) goto L_0x01fb
            java.lang.String r13 = r8.B0()     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r14 = r10.B0()     // Catch:{ SQLiteException -> 0x0078 }
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x0078 }
            if (r13 == 0) goto L_0x01fb
            boolean r13 = r8.D0()     // Catch:{ SQLiteException -> 0x0078 }
            boolean r14 = r10.D0()     // Catch:{ SQLiteException -> 0x0078 }
            if (r13 != r14) goto L_0x01fb
            java.lang.String r13 = r8.F0()     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r14 = r10.F0()     // Catch:{ SQLiteException -> 0x0078 }
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x0078 }
            if (r13 == 0) goto L_0x01fb
            com.google.android.gms.internal.measurement.p2 r8 = r8.U1()     // Catch:{ SQLiteException -> 0x0078 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ SQLiteException -> 0x0078 }
        L_0x011f:
            boolean r13 = r8.hasNext()     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r14 = "_npa"
            if (r13 == 0) goto L_0x0141
            java.lang.Object r13 = r8.next()     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.x1 r13 = (com.google.android.gms.internal.measurement.C2134x1) r13     // Catch:{ SQLiteException -> 0x0078 }
            r23 = r8
            java.lang.String r8 = r13.r()     // Catch:{ SQLiteException -> 0x0078 }
            boolean r8 = r14.equals(r8)     // Catch:{ SQLiteException -> 0x0078 }
            if (r8 == 0) goto L_0x013e
            long r26 = r13.v()     // Catch:{ SQLiteException -> 0x0078 }
            goto L_0x0143
        L_0x013e:
            r8 = r23
            goto L_0x011f
        L_0x0141:
            r26 = r24
        L_0x0143:
            com.google.android.gms.internal.measurement.p2 r8 = r10.U1()     // Catch:{ SQLiteException -> 0x0078 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ SQLiteException -> 0x0078 }
        L_0x014b:
            boolean r10 = r8.hasNext()     // Catch:{ SQLiteException -> 0x0078 }
            if (r10 == 0) goto L_0x0166
            java.lang.Object r10 = r8.next()     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.x1 r10 = (com.google.android.gms.internal.measurement.C2134x1) r10     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r13 = r10.r()     // Catch:{ SQLiteException -> 0x0078 }
            boolean r13 = r14.equals(r13)     // Catch:{ SQLiteException -> 0x0078 }
            if (r13 == 0) goto L_0x014b
            long r13 = r10.v()     // Catch:{ SQLiteException -> 0x0078 }
            goto L_0x0168
        L_0x0166:
            r13 = r24
        L_0x0168:
            int r8 = (r26 > r13 ? 1 : (r26 == r13 ? 0 : -1))
            if (r8 != 0) goto L_0x01fb
        L_0x016c:
            r8 = 2
            boolean r10 = r11.isNull(r8)     // Catch:{ SQLiteException -> 0x0078 }
            if (r10 != 0) goto L_0x0181
            int r10 = r11.getInt(r8)     // Catch:{ SQLiteException -> 0x0078 }
            r7.b()     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.j2 r8 = r7.f18457s     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.o1 r8 = (com.google.android.gms.internal.measurement.C2090o1) r8     // Catch:{ SQLiteException -> 0x0078 }
            r8.T0(r10)     // Catch:{ SQLiteException -> 0x0078 }
        L_0x0181:
            int r0 = r0.length     // Catch:{ SQLiteException -> 0x0078 }
            int r15 = r15 + r0
            com.google.android.gms.internal.measurement.j2 r0 = r7.e()     // Catch:{ SQLiteException -> 0x0078 }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.Long r7 = java.lang.Long.valueOf(r16)     // Catch:{ SQLiteException -> 0x0078 }
            android.util.Pair r0 = android.util.Pair.create(r0, r7)     // Catch:{ SQLiteException -> 0x0078 }
            r12.add(r0)     // Catch:{ SQLiteException -> 0x0078 }
        L_0x0194:
            r23 = r9
            goto L_0x01ea
        L_0x0197:
            r0 = move-exception
            B2.Z r7 = r9.a()     // Catch:{ SQLiteException -> 0x0078 }
            B2.X r7 = r7.v()     // Catch:{ SQLiteException -> 0x0078 }
            java.lang.String r8 = "Failed to merge queued bundle. appId"
            B2.Y r10 = B2.Z.z(r6)     // Catch:{ SQLiteException -> 0x0078 }
            r7.h(r10, r0, r8)     // Catch:{ SQLiteException -> 0x0078 }
            goto L_0x0194
        L_0x01aa:
            r0 = move-exception
        L_0x01ab:
            r23 = r9
            goto L_0x01be
        L_0x01ae:
            r23 = r9
            r9 = 0
            r13.write(r7, r9, r8)     // Catch:{ IOException -> 0x01b8 }
            r9 = r23
            goto L_0x00a6
        L_0x01b8:
            r0 = move-exception
            goto L_0x01be
        L_0x01ba:
            r0 = move-exception
            r22 = r8
            goto L_0x01ab
        L_0x01be:
            java.lang.Object r7 = r10.f768s     // Catch:{ IOException -> 0x01d0 }
            B2.z0 r7 = (B2.C0088z0) r7     // Catch:{ IOException -> 0x01d0 }
            B2.Z r7 = r7.a()     // Catch:{ IOException -> 0x01d0 }
            B2.X r7 = r7.v()     // Catch:{ IOException -> 0x01d0 }
            java.lang.String r8 = "Failed to ungzip content"
            r7.g(r8, r0)     // Catch:{ IOException -> 0x01d0 }
            throw r0     // Catch:{ IOException -> 0x01d0 }
        L_0x01d0:
            r0 = move-exception
            goto L_0x01d9
        L_0x01d2:
            r0 = move-exception
            goto L_0x0212
        L_0x01d4:
            r0 = move-exception
            r22 = r8
            r23 = r9
        L_0x01d9:
            B2.Z r7 = r23.a()     // Catch:{ SQLiteException -> 0x01d2 }
            B2.X r7 = r7.v()     // Catch:{ SQLiteException -> 0x01d2 }
            java.lang.String r8 = "Failed to unzip queued bundle. appId"
            B2.Y r9 = B2.Z.z(r6)     // Catch:{ SQLiteException -> 0x01d2 }
            r7.h(r9, r0, r8)     // Catch:{ SQLiteException -> 0x01d2 }
        L_0x01ea:
            boolean r0 = r11.moveToNext()     // Catch:{ SQLiteException -> 0x01d2 }
            if (r0 == 0) goto L_0x01fb
            if (r15 <= r5) goto L_0x01f3
            goto L_0x01fb
        L_0x01f3:
            r8 = r22
            r9 = r23
            r7 = 0
            r10 = 1
            goto L_0x0083
        L_0x01fb:
            r11.close()
            goto L_0x0229
        L_0x01ff:
            r14 = r11
            goto L_0x0ade
        L_0x0202:
            r0 = move-exception
            goto L_0x020e
        L_0x0204:
            r0 = move-exception
            r23 = r9
            goto L_0x0211
        L_0x0208:
            r0 = move-exception
            r23 = r9
            r24 = -1
            goto L_0x0211
        L_0x020e:
            r14 = 0
            goto L_0x0ade
        L_0x0211:
            r11 = 0
        L_0x0212:
            B2.Z r5 = r23.a()     // Catch:{ all -> 0x0075 }
            B2.X r5 = r5.v()     // Catch:{ all -> 0x0075 }
            java.lang.String r7 = "Error querying bundles. appId"
            B2.Y r8 = B2.Z.z(r6)     // Catch:{ all -> 0x0075 }
            r5.h(r8, r0, r7)     // Catch:{ all -> 0x0075 }
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x0075 }
            if (r11 == 0) goto L_0x0072
            goto L_0x006f
        L_0x0229:
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L_0x0231
            goto L_0x0add
        L_0x0231:
            com.google.android.gms.internal.measurement.n3 r0 = com.google.android.gms.internal.measurement.C2087n3.f18497s
            J2.n r5 = r0.f18498r
            java.lang.Object r5 = r5.f2518r
            com.google.android.gms.internal.measurement.o3 r5 = (com.google.android.gms.internal.measurement.C2092o3) r5
            B2.h r5 = r1.d0()
            B2.G r7 = B2.H.f720i1
            r8 = 0
            boolean r5 = r5.B(r8, r7)
            B2.O0 r9 = B2.O0.ANALYTICS_STORAGE
            java.lang.String r11 = "_f"
            if (r5 == 0) goto L_0x0597
            J2.n r0 = r0.f18498r
            java.lang.Object r0 = r0.f2518r
            com.google.android.gms.internal.measurement.o3 r0 = (com.google.android.gms.internal.measurement.C2092o3) r0
            B2.h r0 = r1.d0()
            boolean r0 = r0.B(r8, r7)
            if (r0 == 0) goto L_0x058e
            B2.P0 r0 = r33.b(r34)
            boolean r0 = r0.i(r9)
            java.lang.String r5 = "no_data_mode_events"
            if (r0 != 0) goto L_0x0388
            B2.r0 r0 = r1.e0()
            boolean r0 = r0.w(r6)
            if (r0 == 0) goto L_0x0388
            B2.G r0 = B2.H.f722j1
            java.lang.Object r0 = r0.a(r8)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r7 = ","
            java.lang.String[] r0 = r0.split(r7)
            java.util.List r7 = java.util.Arrays.asList(r0)
            java.util.Iterator r8 = r12.iterator()
        L_0x0286:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0382
            java.lang.Object r0 = r8.next()
            android.util.Pair r0 = (android.util.Pair) r0
            B2.o r12 = r1.f0()     // Catch:{ SQLiteException -> 0x02da }
            java.lang.Object r13 = r0.second     // Catch:{ SQLiteException -> 0x02da }
            java.lang.Long r13 = (java.lang.Long) r13     // Catch:{ SQLiteException -> 0x02da }
            long r13 = r13.longValue()     // Catch:{ SQLiteException -> 0x02da }
            r12.A(r13)     // Catch:{ SQLiteException -> 0x02da }
            java.lang.Object r0 = r0.first     // Catch:{ SQLiteException -> 0x02da }
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0     // Catch:{ SQLiteException -> 0x02da }
            java.util.List r0 = r0.P1()     // Catch:{ SQLiteException -> 0x02da }
            java.util.Iterator r12 = r0.iterator()     // Catch:{ SQLiteException -> 0x02da }
        L_0x02ad:
            boolean r0 = r12.hasNext()     // Catch:{ SQLiteException -> 0x02da }
            if (r0 == 0) goto L_0x0286
            java.lang.Object r0 = r12.next()     // Catch:{ SQLiteException -> 0x02da }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ SQLiteException -> 0x02da }
            java.lang.String r13 = r0.s()     // Catch:{ SQLiteException -> 0x02da }
            boolean r13 = r7.contains(r13)     // Catch:{ SQLiteException -> 0x02da }
            if (r13 == 0) goto L_0x02ad
            java.lang.String r13 = r0.s()     // Catch:{ SQLiteException -> 0x02da }
            boolean r13 = r13.equals(r11)     // Catch:{ SQLiteException -> 0x02da }
            if (r13 != 0) goto L_0x02de
            java.lang.String r13 = r0.s()     // Catch:{ SQLiteException -> 0x02da }
            java.lang.String r14 = "_v"
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x02da }
            if (r13 == 0) goto L_0x02f8
            goto L_0x02de
        L_0x02da:
            r16 = 34
            goto L_0x0375
        L_0x02de:
            com.google.android.gms.internal.measurement.i2 r0 = r0.i()     // Catch:{ SQLiteException -> 0x02da }
            com.google.android.gms.internal.measurement.f1 r0 = (com.google.android.gms.internal.measurement.C2045f1) r0     // Catch:{ SQLiteException -> 0x02da }
            r1.i0()     // Catch:{ SQLiteException -> 0x02da }
            java.lang.String r13 = "_dac"
            r14 = 1
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ SQLiteException -> 0x02da }
            B2.C0023d0.x(r0, r13, r14)     // Catch:{ SQLiteException -> 0x02da }
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()     // Catch:{ SQLiteException -> 0x02da }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ SQLiteException -> 0x02da }
        L_0x02f8:
            B2.o r13 = r1.f0()     // Catch:{ SQLiteException -> 0x02da }
            java.lang.Object r14 = r13.f768s
            B2.z0 r14 = (B2.C0088z0) r14
            r13.r()     // Catch:{ SQLiteException -> 0x02da }
            r13.s()     // Catch:{ SQLiteException -> 0x02da }
            i2.y.e(r6)     // Catch:{ SQLiteException -> 0x02da }
            B2.Z r15 = r14.a()     // Catch:{ SQLiteException -> 0x02da }
            B2.X r15 = r15.y()     // Catch:{ SQLiteException -> 0x02da }
            r16 = 34
            java.lang.String r10 = "Caching events in NO_DATA mode"
            r15.g(r10, r0)     // Catch:{ SQLiteException -> 0x0375 }
            android.content.ContentValues r10 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x0375 }
            r10.<init>()     // Catch:{ SQLiteException -> 0x0375 }
            java.lang.String r15 = "app_id"
            r10.put(r15, r6)     // Catch:{ SQLiteException -> 0x0375 }
            java.lang.String r15 = "name"
            r17 = r0
            java.lang.String r0 = r17.s()     // Catch:{ SQLiteException -> 0x0375 }
            r10.put(r15, r0)     // Catch:{ SQLiteException -> 0x0375 }
            byte[] r0 = r17.a()     // Catch:{ SQLiteException -> 0x0375 }
            r10.put(r4, r0)     // Catch:{ SQLiteException -> 0x0375 }
            java.lang.String r0 = "timestamp_millis"
            long r22 = r17.u()     // Catch:{ SQLiteException -> 0x0375 }
            java.lang.Long r15 = java.lang.Long.valueOf(r22)     // Catch:{ SQLiteException -> 0x0375 }
            r10.put(r0, r15)     // Catch:{ SQLiteException -> 0x0375 }
            android.database.sqlite.SQLiteDatabase r0 = r13.i0()     // Catch:{ SQLiteException -> 0x0361 }
            r13 = 0
            long r22 = r0.insert(r5, r13, r10)     // Catch:{ SQLiteException -> 0x0361 }
            int r0 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r0 != 0) goto L_0x02ad
            B2.Z r0 = r14.a()     // Catch:{ SQLiteException -> 0x0361 }
            B2.X r0 = r0.v()     // Catch:{ SQLiteException -> 0x0361 }
            java.lang.String r10 = "Failed to insert NO_DATA mode event (got -1). appId"
            B2.Y r13 = B2.Z.z(r6)     // Catch:{ SQLiteException -> 0x0361 }
            r0.g(r10, r13)     // Catch:{ SQLiteException -> 0x0361 }
            goto L_0x02ad
        L_0x0361:
            r0 = move-exception
            B2.Z r10 = r14.a()     // Catch:{ SQLiteException -> 0x0375 }
            B2.X r10 = r10.v()     // Catch:{ SQLiteException -> 0x0375 }
            java.lang.String r13 = "Error storing NO_DATA mode event. appId"
            B2.Y r14 = B2.Z.z(r6)     // Catch:{ SQLiteException -> 0x0375 }
            r10.h(r14, r0, r13)     // Catch:{ SQLiteException -> 0x0375 }
            goto L_0x02ad
        L_0x0375:
            B2.Z r0 = r1.a()
            java.lang.String r10 = "Failed handling NO_DATA mode bundles. appId"
            B2.X r0 = r0.f904C
            r0.g(r10, r6)
            goto L_0x0286
        L_0x0382:
            r16 = 34
            java.util.List r12 = java.util.Collections.EMPTY_LIST
            goto L_0x0590
        L_0x0388:
            r16 = 34
            java.util.ArrayList r7 = new java.util.ArrayList
            int r0 = r12.size()
            r7.<init>(r0)
            B2.o r0 = r1.f0()
            java.lang.Object r8 = r0.f768s
            B2.z0 r8 = (B2.C0088z0) r8
            i2.y.e(r6)
            r0.r()
            r0.s()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.String r13 = " NO_DATA mode events. appId"
            java.lang.String r14 = "Pruned "
            android.database.sqlite.SQLiteDatabase r22 = r0.i0()     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            m2.a r0 = r8.e()     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            r0.getClass()     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            long r31 = java.lang.System.currentTimeMillis()     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            java.lang.String r23 = "no_data_mode_events"
            java.lang.String[] r24 = new java.lang.String[]{r4}     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            java.lang.String r25 = "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)"
            java.lang.String r0 = java.lang.String.valueOf(r31)     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            java.lang.String[] r26 = new java.lang.String[]{r6, r0}     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            java.lang.String r29 = "rowid"
            r27 = 0
            r28 = 0
            r30 = 0
            android.database.Cursor r4 = r22.query(r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ SQLiteException -> 0x047d, all -> 0x0457 }
            r15 = r22
            boolean r0 = r4.moveToFirst()     // Catch:{ SQLiteException -> 0x0477, all -> 0x03ff }
            if (r0 == 0) goto L_0x0469
            r17 = r8
        L_0x03e2:
            r8 = 0
            byte[] r0 = r4.getBlob(r8)     // Catch:{ s2 -> 0x0404 }
            com.google.android.gms.internal.measurement.f1 r8 = com.google.android.gms.internal.measurement.C2050g1.z()     // Catch:{ s2 -> 0x0404 }
            com.google.android.gms.internal.measurement.i2 r0 = B2.C0023d0.e0(r8, r0)     // Catch:{ s2 -> 0x0404 }
            com.google.android.gms.internal.measurement.f1 r0 = (com.google.android.gms.internal.measurement.C2045f1) r0     // Catch:{ s2 -> 0x0404 }
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()     // Catch:{ s2 -> 0x0404 }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ s2 -> 0x0404 }
            r10.add(r0)     // Catch:{ s2 -> 0x0404 }
            r22 = r4
            r23 = r10
            goto L_0x0418
        L_0x03ff:
            r0 = move-exception
            r22 = r4
            goto L_0x0473
        L_0x0404:
            r0 = move-exception
            B2.Z r8 = r17.a()     // Catch:{ SQLiteException -> 0x0465, all -> 0x03ff }
            B2.X r8 = r8.f904C     // Catch:{ SQLiteException -> 0x0465, all -> 0x03ff }
            r22 = r4
            java.lang.String r4 = "Failed to parse stored NO_DATA mode event, appId"
            r23 = r10
            B2.Y r10 = B2.Z.z(r6)     // Catch:{ SQLiteException -> 0x045d }
            r8.h(r10, r0, r4)     // Catch:{ SQLiteException -> 0x045d }
        L_0x0418:
            boolean r0 = r22.moveToNext()     // Catch:{ SQLiteException -> 0x045d }
            if (r0 != 0) goto L_0x045f
            r22.close()     // Catch:{ SQLiteException -> 0x045d }
            java.lang.String r0 = "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)"
            java.lang.String r4 = java.lang.String.valueOf(r31)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            java.lang.String[] r4 = new java.lang.String[]{r6, r4}     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            int r0 = r15.delete(r5, r0, r4)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            B2.Z r4 = r17.a()     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            B2.X r4 = r4.y()     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            java.lang.String r5 = java.lang.String.valueOf(r0)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            int r5 = r5.length()     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            int r5 = r5 + 34
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            r8.<init>(r5)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            r8.append(r14)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            r8.append(r0)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            r8.append(r13)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            java.lang.String r0 = r8.toString()     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            r4.g(r0, r6)     // Catch:{ SQLiteException -> 0x0459, all -> 0x0457 }
            goto L_0x0470
        L_0x0457:
            r0 = move-exception
            goto L_0x0481
        L_0x0459:
            r0 = move-exception
            goto L_0x0484
        L_0x045b:
            r0 = move-exception
            goto L_0x0473
        L_0x045d:
            r0 = move-exception
            goto L_0x0486
        L_0x045f:
            r4 = r22
            r10 = r23
            goto L_0x03e2
        L_0x0465:
            r0 = move-exception
            r22 = r4
            goto L_0x0486
        L_0x0469:
            r22 = r4
            r23 = r10
            r22.close()
        L_0x0470:
            r10 = r23
            goto L_0x049e
        L_0x0473:
            r14 = r22
            goto L_0x0588
        L_0x0477:
            r0 = move-exception
            r22 = r4
            r17 = r8
            goto L_0x0486
        L_0x047d:
            r0 = move-exception
            r17 = r8
            goto L_0x0484
        L_0x0481:
            r14 = 0
            goto L_0x0588
        L_0x0484:
            r22 = 0
        L_0x0486:
            B2.Z r4 = r17.a()     // Catch:{ all -> 0x045b }
            B2.X r4 = r4.v()     // Catch:{ all -> 0x045b }
            java.lang.String r5 = "Error flushing NO_DATA mode events. appId"
            B2.Y r8 = B2.Z.z(r6)     // Catch:{ all -> 0x045b }
            r4.h(r8, r0, r5)     // Catch:{ all -> 0x045b }
            java.util.List r10 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x045b }
            if (r22 == 0) goto L_0x049e
            r22.close()
        L_0x049e:
            java.util.Iterator r0 = r12.iterator()
            r4 = 1
        L_0x04a3:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0586
            java.lang.Object r5 = r0.next()
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r8 = r5.first
            com.google.android.gms.internal.measurement.o1 r8 = (com.google.android.gms.internal.measurement.C2090o1) r8
            com.google.android.gms.internal.measurement.i2 r8 = r8.i()
            com.google.android.gms.internal.measurement.n1 r8 = (com.google.android.gms.internal.measurement.C2085n1) r8
            if (r4 == 0) goto L_0x04e4
            boolean r12 = r10.isEmpty()
            if (r12 != 0) goto L_0x04e4
            java.util.List r4 = r8.U()
            r8.b()
            com.google.android.gms.internal.measurement.j2 r12 = r8.f18457s
            com.google.android.gms.internal.measurement.o1 r12 = (com.google.android.gms.internal.measurement.C2090o1) r12
            r12.a0()
            r8.b()
            com.google.android.gms.internal.measurement.j2 r12 = r8.f18457s
            com.google.android.gms.internal.measurement.o1 r12 = (com.google.android.gms.internal.measurement.C2090o1) r12
            r12.Z(r10)
            r8.b()
            com.google.android.gms.internal.measurement.j2 r12 = r8.f18457s
            com.google.android.gms.internal.measurement.o1 r12 = (com.google.android.gms.internal.measurement.C2090o1) r12
            r12.Z(r4)
            r4 = 0
        L_0x04e4:
            com.google.android.gms.internal.measurement.Z0 r12 = com.google.android.gms.internal.measurement.C2030c1.q()
            B2.r0 r13 = r1.e0()
            com.google.android.gms.internal.measurement.F0 r13 = r13.M(r6)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            if (r13 != 0) goto L_0x04ff
        L_0x04f7:
            r17 = r0
            r23 = r4
            r22 = r10
            goto L_0x0567
        L_0x04ff:
            java.util.List r13 = r13.p()
            java.util.Iterator r13 = r13.iterator()
        L_0x0507:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L_0x04f7
            java.lang.Object r15 = r13.next()
            com.google.android.gms.internal.measurement.B0 r15 = (com.google.android.gms.internal.measurement.B0) r15
            r17 = r0
            com.google.android.gms.internal.measurement.a1 r0 = com.google.android.gms.internal.measurement.C2025b1.p()
            int r22 = r15.p()
            r23 = r4
            int r4 = r22 + -1
            r22 = r10
            r10 = 1
            if (r4 == r10) goto L_0x053c
            r10 = 2
            if (r4 == r10) goto L_0x0537
            r10 = 4
            r25 = r13
            r13 = 3
            if (r4 == r13) goto L_0x0535
            if (r4 == r10) goto L_0x0533
            r4 = 1
            goto L_0x0540
        L_0x0533:
            r4 = 5
            goto L_0x0540
        L_0x0535:
            r4 = r10
            goto L_0x0540
        L_0x0537:
            r25 = r13
            r13 = 3
            r4 = r13
            goto L_0x0540
        L_0x053c:
            r25 = r13
            r13 = 3
            r4 = 2
        L_0x0540:
            r0.h(r4)
            int r4 = r15.r()
            int r4 = r4 + -1
            r10 = 1
            if (r4 == r10) goto L_0x0551
            r10 = 2
            if (r4 == r10) goto L_0x0552
            r13 = 1
            goto L_0x0552
        L_0x0551:
            r13 = 2
        L_0x0552:
            r0.i(r13)
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()
            com.google.android.gms.internal.measurement.b1 r0 = (com.google.android.gms.internal.measurement.C2025b1) r0
            r14.add(r0)
            r0 = r17
            r10 = r22
            r4 = r23
            r13 = r25
            goto L_0x0507
        L_0x0567:
            r12.h(r14)
            r8.E(r12)
            com.google.android.gms.internal.measurement.j2 r0 = r8.e()
            com.google.android.gms.internal.measurement.o1 r0 = (com.google.android.gms.internal.measurement.C2090o1) r0
            java.lang.Object r4 = r5.second
            java.lang.Long r4 = (java.lang.Long) r4
            android.util.Pair r0 = android.util.Pair.create(r0, r4)
            r7.add(r0)
            r0 = r17
            r10 = r22
            r4 = r23
            goto L_0x04a3
        L_0x0586:
            r12 = r7
            goto L_0x0590
        L_0x0588:
            if (r14 == 0) goto L_0x058d
            r14.close()
        L_0x058d:
            throw r0
        L_0x058e:
            r16 = 34
        L_0x0590:
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L_0x0add
            goto L_0x0599
        L_0x0597:
            r16 = 34
        L_0x0599:
            B2.P0 r0 = r33.b(r34)
            B2.O0 r4 = B2.O0.AD_STORAGE
            boolean r0 = r0.i(r4)
            if (r0 == 0) goto L_0x05fb
            java.util.Iterator r0 = r12.iterator()
        L_0x05a9:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x05c8
            java.lang.Object r5 = r0.next()
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.first
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            java.lang.String r7 = r5.v()
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x05a9
            java.lang.String r0 = r5.v()
            goto L_0x05c9
        L_0x05c8:
            r0 = 0
        L_0x05c9:
            if (r0 == 0) goto L_0x05fb
            r8 = 0
        L_0x05cc:
            int r5 = r12.size()
            if (r8 >= r5) goto L_0x05fb
            java.lang.Object r5 = r12.get(r8)
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.first
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            java.lang.String r7 = r5.v()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x05e8
        L_0x05e6:
            r5 = 0
            goto L_0x05f8
        L_0x05e8:
            java.lang.String r5 = r5.v()
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x05e6
            r5 = 0
            java.util.List r12 = r12.subList(r5, r8)
            goto L_0x05fc
        L_0x05f8:
            int r8 = r8 + 1
            goto L_0x05cc
        L_0x05fb:
            r5 = 0
        L_0x05fc:
            com.google.android.gms.internal.measurement.l1 r0 = com.google.android.gms.internal.measurement.C2080m1.w()
            int r7 = r12.size()
            java.util.ArrayList r8 = new java.util.ArrayList
            int r10 = r12.size()
            r8.<init>(r10)
            B2.h r10 = r1.d0()
            boolean r10 = r10.s(r6)
            if (r10 == 0) goto L_0x0623
            B2.P0 r10 = r33.b(r34)
            boolean r10 = r10.i(r4)
            if (r10 == 0) goto L_0x0623
            r10 = 1
            goto L_0x0624
        L_0x0623:
            r10 = r5
        L_0x0624:
            B2.P0 r13 = r33.b(r34)
            boolean r4 = r13.i(r4)
            B2.P0 r13 = r33.b(r34)
            boolean r9 = r13.i(r9)
            com.google.android.gms.internal.measurement.X3 r13 = com.google.android.gms.internal.measurement.X3.f18293s
            J2.n r13 = r13.f18294r
            java.lang.Object r13 = r13.f2518r
            com.google.android.gms.internal.measurement.Y3 r13 = (com.google.android.gms.internal.measurement.Y3) r13
            B2.h r13 = r1.d0()
            B2.G r14 = B2.H.f670M0
            boolean r13 = r13.B(r6, r14)
            B2.W1 r14 = r1.f922A
            B2.V1 r15 = r14.s(r6)
            r17 = r4
        L_0x064e:
            B2.z0 r4 = r1.f924C
            if (r5 >= r7) goto L_0x07f7
            java.lang.Object r22 = r12.get(r5)
            r23 = r4
            r4 = r22
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r4 = r4.first
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4
            com.google.android.gms.internal.measurement.i2 r4 = r4.i()
            com.google.android.gms.internal.measurement.n1 r4 = (com.google.android.gms.internal.measurement.C2085n1) r4
            java.lang.Object r22 = r12.get(r5)
            r24 = r5
            r5 = r22
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.second
            java.lang.Long r5 = (java.lang.Long) r5
            r8.add(r5)
            B2.h r5 = r1.d0()
            r5.w()
            r4.s()
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.f0(r2)
            r23.getClass()
            r4.I()
            if (r10 != 0) goto L_0x069d
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.S0()
        L_0x069d:
            if (r17 != 0) goto L_0x06b3
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.z1()
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.B1()
        L_0x06b3:
            if (r9 != 0) goto L_0x06bf
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.D1()
        L_0x06bf:
            r1.v(r4, r6)
            if (r13 != 0) goto L_0x06ce
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.Z0()
        L_0x06ce:
            if (r9 != 0) goto L_0x06da
            r4.b()
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            r5.L1()
        L_0x06da:
            com.google.android.gms.internal.measurement.j2 r5 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            java.lang.String r5 = r5.v()
            boolean r22 = android.text.TextUtils.isEmpty(r5)
            if (r22 != 0) goto L_0x06fd
            r22 = r7
            java.lang.String r7 = "00000000-0000-0000-0000-000000000000"
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L_0x06f3
            goto L_0x06ff
        L_0x06f3:
            r27 = r9
            r29 = r10
            r28 = r12
            r30 = r13
            goto L_0x07a8
        L_0x06fd:
            r22 = r7
        L_0x06ff:
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.List r7 = r4.U()
            r5.<init>(r7)
            java.util.Iterator r7 = r5.iterator()
            r26 = r7
            r27 = r9
            r7 = 0
            r9 = 0
            r23 = 0
            r25 = 0
        L_0x0716:
            boolean r28 = r26.hasNext()
            if (r28 == 0) goto L_0x0782
            java.lang.Object r28 = r26.next()
            r29 = r10
            r10 = r28
            com.google.android.gms.internal.measurement.g1 r10 = (com.google.android.gms.internal.measurement.C2050g1) r10
            r28 = r12
            java.lang.String r12 = r10.s()
            r30 = r13
            java.lang.String r13 = "_fx"
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L_0x0744
            r26.remove()
            r12 = r28
            r10 = r29
            r13 = r30
            r23 = 1
        L_0x0741:
            r25 = 1
            goto L_0x0716
        L_0x0744:
            java.lang.String r12 = r10.s()
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x077b
            r1.i0()
            java.lang.String r12 = "_pfo"
            com.google.android.gms.internal.measurement.j1 r12 = B2.C0023d0.z(r10, r12)
            if (r12 == 0) goto L_0x0761
            long r12 = r12.u()
            java.lang.Long r7 = java.lang.Long.valueOf(r12)
        L_0x0761:
            r1.i0()
            java.lang.String r12 = "_uwa"
            com.google.android.gms.internal.measurement.j1 r10 = B2.C0023d0.z(r10, r12)
            if (r10 == 0) goto L_0x0774
            long r9 = r10.u()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
        L_0x0774:
            r12 = r28
            r10 = r29
            r13 = r30
            goto L_0x0741
        L_0x077b:
            r12 = r28
            r10 = r29
            r13 = r30
            goto L_0x0716
        L_0x0782:
            r29 = r10
            r28 = r12
            r30 = r13
            if (r23 == 0) goto L_0x079e
            r4.b()
            com.google.android.gms.internal.measurement.j2 r10 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10
            r10.a0()
            r4.b()
            com.google.android.gms.internal.measurement.j2 r10 = r4.f18457s
            com.google.android.gms.internal.measurement.o1 r10 = (com.google.android.gms.internal.measurement.C2090o1) r10
            r10.Z(r5)
        L_0x079e:
            if (r25 == 0) goto L_0x07a8
            java.lang.String r5 = r4.o()
            r10 = 1
            r1.u(r5, r10, r7, r9)
        L_0x07a8:
            int r5 = r4.V()
            if (r5 != 0) goto L_0x07af
            goto L_0x07e9
        L_0x07af:
            B2.h r5 = r1.d0()
            B2.G r7 = B2.H.f652C0
            boolean r5 = r5.B(r6, r7)
            if (r5 == 0) goto L_0x07d0
            com.google.android.gms.internal.measurement.j2 r5 = r4.e()
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            byte[] r5 = r5.a()
            B2.d0 r7 = r1.i0()
            long r9 = r7.c0(r5)
            r4.P(r9)
        L_0x07d0:
            com.google.android.gms.internal.measurement.v1 r5 = r15.b()
            if (r5 == 0) goto L_0x07d9
            r4.B(r5)
        L_0x07d9:
            r0.b()
            com.google.android.gms.internal.measurement.j2 r5 = r0.f18457s
            com.google.android.gms.internal.measurement.m1 r5 = (com.google.android.gms.internal.measurement.C2080m1) r5
            com.google.android.gms.internal.measurement.j2 r4 = r4.e()
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4
            r5.z(r4)
        L_0x07e9:
            int r5 = r24 + 1
            r7 = r22
            r9 = r27
            r12 = r28
            r10 = r29
            r13 = r30
            goto L_0x064e
        L_0x07f7:
            r23 = r4
            com.google.android.gms.internal.measurement.j2 r4 = r0.f18457s
            com.google.android.gms.internal.measurement.m1 r4 = (com.google.android.gms.internal.measurement.C2080m1) r4
            int r4 = r4.q()
            if (r4 != 0) goto L_0x0811
            r1.p(r8)
            java.util.List r7 = java.util.Collections.EMPTY_LIST
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r2 = 0
            r5 = 0
            r1.x(r2, r3, r4, r5, r6, r7)
            return
        L_0x0811:
            com.google.android.gms.internal.measurement.j2 r4 = r0.e()
            com.google.android.gms.internal.measurement.m1 r4 = (com.google.android.gms.internal.measurement.C2080m1) r4
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            B2.n1 r5 = r15.f871c
            B2.n1 r9 = B2.C0054n1.SGTM_CLIENT
            if (r5 != r9) goto L_0x0824
            r9 = 1
            goto L_0x0825
        L_0x0824:
            r9 = 0
        L_0x0825:
            B2.n1 r10 = B2.C0054n1.SGTM
            if (r5 == r10) goto L_0x0830
            if (r9 == 0) goto L_0x082d
            r10 = 1
            goto L_0x0831
        L_0x082d:
            r13 = 0
            goto L_0x0a88
        L_0x0830:
            r10 = r9
        L_0x0831:
            com.google.android.gms.internal.measurement.j2 r4 = r0.e()
            com.google.android.gms.internal.measurement.m1 r4 = (com.google.android.gms.internal.measurement.C2080m1) r4
            java.util.List r4 = r4.p()
            java.util.Iterator r4 = r4.iterator()
        L_0x083f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x085a
            java.lang.Object r5 = r4.next()
            com.google.android.gms.internal.measurement.o1 r5 = (com.google.android.gms.internal.measurement.C2090o1) r5
            boolean r5 = r5.N()
            if (r5 == 0) goto L_0x083f
            java.util.UUID r4 = java.util.UUID.randomUUID()
            java.lang.String r4 = r4.toString()
            goto L_0x085b
        L_0x085a:
            r4 = 0
        L_0x085b:
            com.google.android.gms.internal.measurement.j2 r5 = r0.e()
            com.google.android.gms.internal.measurement.m1 r5 = (com.google.android.gms.internal.measurement.C2080m1) r5
            B2.v0 r9 = r1.c()
            r9.r()
            r1.k0()
            com.google.android.gms.internal.measurement.l1 r9 = com.google.android.gms.internal.measurement.C2080m1.x(r5)
            boolean r11 = android.text.TextUtils.isEmpty(r4)
            if (r11 != 0) goto L_0x087f
            r9.b()
            com.google.android.gms.internal.measurement.j2 r11 = r9.f18457s
            com.google.android.gms.internal.measurement.m1 r11 = (com.google.android.gms.internal.measurement.C2080m1) r11
            r11.C(r4)
        L_0x087f:
            B2.r0 r11 = r1.e0()
            java.lang.String r11 = r11.E(r6)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 != 0) goto L_0x0890
            r9.i(r11)
        L_0x0890:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.List r5 = r5.p()
            java.util.Iterator r5 = r5.iterator()
        L_0x089d:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L_0x08c1
            java.lang.Object r12 = r5.next()
            com.google.android.gms.internal.measurement.o1 r12 = (com.google.android.gms.internal.measurement.C2090o1) r12
            com.google.android.gms.internal.measurement.n1 r12 = com.google.android.gms.internal.measurement.C2090o1.V(r12)
            r12.b()
            com.google.android.gms.internal.measurement.j2 r13 = r12.f18457s
            com.google.android.gms.internal.measurement.o1 r13 = (com.google.android.gms.internal.measurement.C2090o1) r13
            r13.S0()
            com.google.android.gms.internal.measurement.j2 r12 = r12.e()
            com.google.android.gms.internal.measurement.o1 r12 = (com.google.android.gms.internal.measurement.C2090o1) r12
            r11.add(r12)
            goto L_0x089d
        L_0x08c1:
            r9.b()
            com.google.android.gms.internal.measurement.j2 r5 = r9.f18457s
            com.google.android.gms.internal.measurement.m1 r5 = (com.google.android.gms.internal.measurement.C2080m1) r5
            r5.B()
            r9.b()
            com.google.android.gms.internal.measurement.j2 r5 = r9.f18457s
            com.google.android.gms.internal.measurement.m1 r5 = (com.google.android.gms.internal.measurement.C2080m1) r5
            r5.A(r11)
            B2.Z r5 = r1.a()
            B2.X r5 = r5.y()
            boolean r11 = android.text.TextUtils.isEmpty(r4)
            if (r11 == 0) goto L_0x08e6
            java.lang.String r11 = "null"
            goto L_0x08ea
        L_0x08e6:
            java.lang.String r11 = r9.h()
        L_0x08ea:
            java.lang.String r12 = "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: "
            r5.g(r12, r11)
            com.google.android.gms.internal.measurement.j2 r5 = r9.e()
            com.google.android.gms.internal.measurement.m1 r5 = (com.google.android.gms.internal.measurement.C2080m1) r5
            boolean r9 = android.text.TextUtils.isEmpty(r4)
            if (r9 != 0) goto L_0x09f6
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()
            com.google.android.gms.internal.measurement.m1 r0 = (com.google.android.gms.internal.measurement.C2080m1) r0
            B2.v0 r9 = r1.c()
            r9.r()
            r1.k0()
            com.google.android.gms.internal.measurement.l1 r9 = com.google.android.gms.internal.measurement.C2080m1.w()
            B2.Z r11 = r1.a()
            B2.X r11 = r11.y()
            java.lang.String r12 = "[sgtm] Processing Google Signal, sgtmJoinId:"
            r11.g(r12, r4)
            r9.b()
            com.google.android.gms.internal.measurement.j2 r11 = r9.f18457s
            com.google.android.gms.internal.measurement.m1 r11 = (com.google.android.gms.internal.measurement.C2080m1) r11
            r11.C(r4)
            java.util.List r0 = r0.p()
            java.util.Iterator r0 = r0.iterator()
        L_0x092e:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x096b
            java.lang.Object r4 = r0.next()
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4
            com.google.android.gms.internal.measurement.n1 r11 = com.google.android.gms.internal.measurement.C2090o1.U()
            java.lang.String r12 = r4.O()
            r11.b()
            com.google.android.gms.internal.measurement.j2 r13 = r11.f18457s
            com.google.android.gms.internal.measurement.o1 r13 = (com.google.android.gms.internal.measurement.C2090o1) r13
            r13.R0(r12)
            int r4 = r4.K0()
            r11.b()
            com.google.android.gms.internal.measurement.j2 r12 = r11.f18457s
            com.google.android.gms.internal.measurement.o1 r12 = (com.google.android.gms.internal.measurement.C2090o1) r12
            r12.j1(r4)
            r9.b()
            com.google.android.gms.internal.measurement.j2 r4 = r9.f18457s
            com.google.android.gms.internal.measurement.m1 r4 = (com.google.android.gms.internal.measurement.C2080m1) r4
            com.google.android.gms.internal.measurement.j2 r11 = r11.e()
            com.google.android.gms.internal.measurement.o1 r11 = (com.google.android.gms.internal.measurement.C2090o1) r11
            r4.z(r11)
            goto L_0x092e
        L_0x096b:
            com.google.android.gms.internal.measurement.j2 r0 = r9.e()
            com.google.android.gms.internal.measurement.m1 r0 = (com.google.android.gms.internal.measurement.C2080m1) r0
            B2.Z1 r4 = r14.f835t
            B2.r0 r4 = r4.e0()
            java.lang.String r4 = r4.E(r6)
            boolean r9 = android.text.TextUtils.isEmpty(r4)
            B2.n1 r11 = B2.C0054n1.GOOGLE_SIGNAL
            B2.n1 r12 = B2.C0054n1.GOOGLE_SIGNAL_PENDING
            if (r9 != 0) goto L_0x09db
            B2.G r9 = B2.H.f737s
            r13 = 0
            java.lang.Object r9 = r9.a(r13)
            java.lang.String r9 = (java.lang.String) r9
            android.net.Uri r9 = android.net.Uri.parse(r9)
            android.net.Uri$Builder r13 = r9.buildUpon()
            java.lang.String r9 = r9.getAuthority()
            java.lang.String r14 = java.lang.String.valueOf(r4)
            int r14 = r14.length()
            java.lang.String r17 = java.lang.String.valueOf(r9)
            r18 = 1
            int r14 = r14 + 1
            int r17 = r17.length()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r14 = r14 + r17
            r6.<init>(r14)
            r6.append(r4)
            java.lang.String r4 = "."
            r6.append(r4)
            r6.append(r9)
            java.lang.String r4 = r6.toString()
            r13.authority(r4)
            B2.V1 r4 = new B2.V1
            android.net.Uri r6 = r13.build()
            java.lang.String r6 = r6.toString()
            if (r10 == 0) goto L_0x09d4
            r11 = r12
        L_0x09d4:
            java.util.Map r9 = java.util.Collections.EMPTY_MAP
            r13 = 0
            r4.<init>(r6, r9, r11, r13)
            goto L_0x09ee
        L_0x09db:
            r13 = 0
            B2.V1 r4 = new B2.V1
            B2.G r6 = B2.H.f737s
            java.lang.Object r6 = r6.a(r13)
            java.lang.String r6 = (java.lang.String) r6
            if (r10 == 0) goto L_0x09e9
            r11 = r12
        L_0x09e9:
            java.util.Map r9 = java.util.Collections.EMPTY_MAP
            r4.<init>(r6, r9, r11, r13)
        L_0x09ee:
            android.util.Pair r0 = android.util.Pair.create(r0, r4)
            r7.add(r0)
            goto L_0x09f7
        L_0x09f6:
            r13 = 0
        L_0x09f7:
            if (r10 == 0) goto L_0x0a85
            com.google.android.gms.internal.measurement.i2 r0 = r5.i()
            com.google.android.gms.internal.measurement.l1 r0 = (com.google.android.gms.internal.measurement.C2075l1) r0
            r4 = 0
        L_0x0a00:
            int r6 = r5.q()
            if (r4 >= r6) goto L_0x0a29
            com.google.android.gms.internal.measurement.o1 r6 = r5.r(r4)
            com.google.android.gms.internal.measurement.i2 r6 = r6.i()
            com.google.android.gms.internal.measurement.n1 r6 = (com.google.android.gms.internal.measurement.C2085n1) r6
            r6.b0()
            r6.C(r2)
            r0.b()
            com.google.android.gms.internal.measurement.j2 r9 = r0.f18457s
            com.google.android.gms.internal.measurement.m1 r9 = (com.google.android.gms.internal.measurement.C2080m1) r9
            com.google.android.gms.internal.measurement.j2 r6 = r6.e()
            com.google.android.gms.internal.measurement.o1 r6 = (com.google.android.gms.internal.measurement.C2090o1) r6
            r9.y(r4, r6)
            int r4 = r4 + 1
            goto L_0x0a00
        L_0x0a29:
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()
            com.google.android.gms.internal.measurement.m1 r0 = (com.google.android.gms.internal.measurement.C2080m1) r0
            android.util.Pair r0 = android.util.Pair.create(r0, r15)
            r7.add(r0)
            r1.p(r8)
            r2 = 0
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r5 = 0
            r6 = r34
            r1.x(r2, r3, r4, r5, r6, r7)
            java.lang.String r0 = r15.a()
            boolean r0 = r1.s(r6, r0)
            if (r0 == 0) goto L_0x0add
            B2.Z r0 = r1.a()
            B2.X r0 = r0.y()
            java.lang.String r2 = "[sgtm] Sending sgtm batches available notification to app"
            r0.g(r2, r6)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r2 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            r0.setAction(r2)
            r0.setPackage(r6)
            android.content.Context r2 = r23.d()
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = r16
            if (r3 >= r4) goto L_0x0a75
            r2.sendBroadcast(r0)
            goto L_0x0add
        L_0x0a75:
            android.app.BroadcastOptions r3 = android.app.BroadcastOptions.makeBasic()
            android.app.BroadcastOptions r3 = r3.setShareIdentityEnabled(true)
            android.os.Bundle r3 = r3.toBundle()
            r2.sendBroadcast(r0, (java.lang.String) null, r3)
            goto L_0x0add
        L_0x0a85:
            r6 = r34
            r4 = r5
        L_0x0a88:
            B2.d0 r0 = r1.f947s
            S(r0)
            boolean r5 = r0.L()
            if (r5 == 0) goto L_0x0add
            B2.Z r5 = r1.a()
            java.lang.String r5 = r5.B()
            r10 = 2
            boolean r5 = android.util.Log.isLoggable(r5, r10)
            if (r5 == 0) goto L_0x0aab
            B2.d0 r5 = r1.i0()
            java.lang.String r14 = r5.U(r4)
            goto L_0x0aac
        L_0x0aab:
            r14 = r13
        L_0x0aac:
            r1.i0()
            byte[] r5 = r4.a()
            r1.p(r8)
            B2.E1 r8 = r1.f954z
            B2.i0 r8 = r8.f619A
            r8.b(r2)
            B2.Z r2 = r1.a()
            B2.X r2 = r2.y()
            int r3 = r5.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = "Uploading data. app, uncompressed size, data"
            r2.i(r5, r6, r3, r14)
            r10 = 1
            r1.f931L = r10
            S(r0)
            s2.e r2 = new s2.e
            r2.<init>((B2.Z1) r1, (java.lang.String) r6, (java.util.ArrayList) r7)
            r0.Q(r6, r15, r4, r2)
        L_0x0add:
            return
        L_0x0ade:
            if (r14 == 0) goto L_0x0ae3
            r14.close()
        L_0x0ae3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.r(java.lang.String, long):void");
    }

    public final boolean s(String str, String str2) {
        C0055o oVar = this.f948t;
        S(oVar);
        C0029f0 v02 = oVar.v0(str);
        HashMap hashMap = this.f940V;
        if (v02 == null || !j0().Q(str, v02.C())) {
            Y1 y1 = (Y1) hashMap.get(str2);
            if (y1 != null) {
                y1.f899a.e().getClass();
                if (System.currentTimeMillis() >= y1.f901c) {
                    return true;
                }
                return false;
            }
            return true;
        }
        hashMap.remove(str2);
        return true;
    }

    public final void t(String str) {
        b2 b2Var;
        c().r();
        k0();
        this.f932M = true;
        try {
            C0088z0 z0Var = this.f924C;
            z0Var.getClass();
            Boolean bool = z0Var.o().f590w;
            if (bool == null) {
                a().f902A.f("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                a().f910x.f("Upload called in the client side when service should be used");
            } else if (this.f926F > 0) {
                L();
            } else {
                C0023d0 d0Var = this.f947s;
                S(d0Var);
                if (!d0Var.L()) {
                    a().f906F.f("Network not connected, ignoring upload request");
                    L();
                } else {
                    C0055o oVar = this.f948t;
                    S(oVar);
                    if (!oVar.x(str)) {
                        a().f906F.g("[sgtm] Upload queue has no batches for appId", str);
                    } else {
                        C0055o oVar2 = this.f948t;
                        S(oVar2);
                        y.e(str);
                        oVar2.r();
                        oVar2.s();
                        List w6 = oVar2.w(str, S1.b(C0054n1.GOOGLE_SIGNAL), 1);
                        if (w6.isEmpty()) {
                            b2Var = null;
                        } else {
                            b2Var = (b2) w6.get(0);
                        }
                        if (b2Var != null) {
                            C2080m1 m1Var = b2Var.f981b;
                            a().f906F.i("[sgtm] Uploading data from upload queue. appId, type, url", str, b2Var.f984e, b2Var.f982c);
                            byte[] a6 = m1Var.a();
                            if (Log.isLoggable(a().B(), 2)) {
                                C0023d0 d0Var2 = this.f952x;
                                S(d0Var2);
                                a().f906F.i("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(a6.length), d0Var2.U(m1Var));
                            }
                            V1 v12 = new V1(b2Var.f982c, b2Var.f983d, b2Var.f984e, (C2124v1) null);
                            this.f931L = true;
                            C0023d0 d0Var3 = this.f947s;
                            S(d0Var3);
                            d0Var3.Q(str, v12, m1Var, new e(this, str, b2Var));
                        }
                    }
                }
            }
        } finally {
            this.f932M = false;
            M();
        }
    }

    public final void u(String str, boolean z3, Long l5, Long l6) {
        boolean z6;
        C0055o oVar = this.f948t;
        S(oVar);
        C0029f0 v02 = oVar.v0(str);
        if (v02 != null) {
            C0088z0 z0Var = v02.f1056a;
            C0076v0 v0Var = z0Var.f1415x;
            C0088z0.l(v0Var);
            v0Var.r();
            boolean z7 = v02.f1053Q;
            if (v02.f1079y != z3) {
                z6 = true;
            } else {
                z6 = false;
            }
            v02.f1053Q = z7 | z6;
            v02.f1079y = z3;
            C0076v0 v0Var2 = z0Var.f1415x;
            C0088z0.l(v0Var2);
            v0Var2.r();
            v02.f1053Q |= !Objects.equals(v02.f1080z, l5);
            v02.f1080z = l5;
            C0076v0 v0Var3 = z0Var.f1415x;
            C0088z0.l(v0Var3);
            v0Var3.r();
            v02.f1053Q |= !Objects.equals(v02.f1039A, l6);
            v02.f1039A = l6;
            if (v02.o()) {
                C0055o oVar2 = this.f948t;
                S(oVar2);
                oVar2.w0(v02, false);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x011d, code lost:
        if (r4 < android.os.SystemClock.elapsedRealtime()) goto L_0x011f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(com.google.android.gms.internal.measurement.C2085n1 r9, java.lang.String r10) {
        /*
            r8 = this;
            B2.r0 r0 = r8.f946r
            S(r0)
            r0.r()
            r0.x(r10)
            s.e r1 = r0.f1301w
            java.lang.Object r2 = r1.get(r10)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L_0x001f
            r9.b()
            com.google.android.gms.internal.measurement.j2 r3 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3
            r3.a1(r2)
        L_0x001f:
            S(r0)
            r0.r()
            r0.x(r10)
            java.lang.Object r2 = r1.get(r10)
            if (r2 == 0) goto L_0x0055
            java.lang.Object r2 = r1.get(r10)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "device_model"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L_0x004b
            java.lang.Object r2 = r1.get(r10)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "device_info"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L_0x004b
            goto L_0x0055
        L_0x004b:
            r9.b()
            com.google.android.gms.internal.measurement.j2 r2 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2
            r2.q1()
        L_0x0055:
            S(r0)
            boolean r2 = r0.J(r10)
            r3 = -1
            if (r2 == 0) goto L_0x0084
            com.google.android.gms.internal.measurement.j2 r2 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2
            java.lang.String r2 = r2.i2()
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L_0x0084
            java.lang.String r4 = "."
            int r4 = r2.indexOf(r4)
            if (r4 == r3) goto L_0x0084
            r5 = 0
            java.lang.String r2 = r2.substring(r5, r4)
            r9.b()
            com.google.android.gms.internal.measurement.j2 r4 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4
            r4.o0(r2)
        L_0x0084:
            S(r0)
            r0.r()
            r0.x(r10)
            java.lang.Object r2 = r1.get(r10)
            if (r2 == 0) goto L_0x00b3
            java.lang.Object r2 = r1.get(r10)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r4 = "user_id"
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L_0x00b3
            java.lang.String r2 = "_id"
            int r2 = B2.C0023d0.f0(r9, r2)
            if (r2 == r3) goto L_0x00b3
            r9.b()
            com.google.android.gms.internal.measurement.j2 r3 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r3 = (com.google.android.gms.internal.measurement.C2090o1) r3
            r3.e0(r2)
        L_0x00b3:
            S(r0)
            r0.r()
            r0.x(r10)
            java.lang.Object r2 = r1.get(r10)
            if (r2 == 0) goto L_0x00da
            java.lang.Object r2 = r1.get(r10)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "google_signals"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x00da
            r9.b()
            com.google.android.gms.internal.measurement.j2 r2 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2
            r2.S0()
        L_0x00da:
            S(r0)
            boolean r2 = r0.K(r10)
            if (r2 == 0) goto L_0x013b
            r9.b()
            com.google.android.gms.internal.measurement.j2 r2 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2
            r2.D1()
            B2.P0 r2 = r8.b(r10)
            B2.O0 r3 = B2.O0.ANALYTICS_STORAGE
            boolean r2 = r2.i(r3)
            if (r2 == 0) goto L_0x013b
            java.util.HashMap r2 = r8.U
            java.lang.Object r3 = r2.get(r10)
            B2.X1 r3 = (B2.X1) r3
            if (r3 == 0) goto L_0x011f
            B2.h r4 = r8.d0()
            B2.G r5 = B2.H.k0
            long r4 = r4.y(r10, r5)
            long r6 = r3.f891b
            long r4 = r4 + r6
            m2.a r6 = r8.e()
            r6.getClass()
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L_0x012f
        L_0x011f:
            B2.X1 r3 = new B2.X1
            B2.f2 r4 = r8.j0()
            java.lang.String r4 = r4.i0()
            r3.<init>(r8, r4)
            r2.put(r10, r3)
        L_0x012f:
            r9.b()
            com.google.android.gms.internal.measurement.j2 r2 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r2 = (com.google.android.gms.internal.measurement.C2090o1) r2
            java.lang.String r3 = r3.f890a
            r2.b1(r3)
        L_0x013b:
            S(r0)
            r0.r()
            r0.x(r10)
            java.lang.Object r0 = r1.get(r10)
            if (r0 == 0) goto L_0x0162
            java.lang.Object r10 = r1.get(r10)
            java.util.Set r10 = (java.util.Set) r10
            java.lang.String r0 = "enhanced_user_id"
            boolean r10 = r10.contains(r0)
            if (r10 == 0) goto L_0x0162
            r9.b()
            com.google.android.gms.internal.measurement.j2 r9 = r9.f18457s
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9
            r9.Z0()
        L_0x0162:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.v(com.google.android.gms.internal.measurement.n1, java.lang.String):void");
    }

    public final void w(String str, C2060i1 i1Var, Bundle bundle, String str2) {
        int max;
        List unmodifiableList = Collections.unmodifiableList(Arrays.asList(new String[]{"_o", "_sn", "_sc", "_si"}));
        if (f2.O(((C2065j1) i1Var.f18457s).q()) || f2.O(str)) {
            C0034h d02 = d0();
            d02.getClass();
            max = Math.max(Math.max(Math.min(d02.z(str2, H.f716h0), 500), 100), 256);
        } else {
            C0034h d03 = d0();
            d03.getClass();
            max = Math.max(Math.min(d03.z(str2, H.f716h0), 500), 100);
        }
        long j = (long) max;
        long codePointCount = (long) ((C2065j1) i1Var.f18457s).s().codePointCount(0, ((C2065j1) i1Var.f18457s).s().length());
        j0();
        String q6 = ((C2065j1) i1Var.f18457s).q();
        d0();
        String w6 = f2.w(40, q6, true);
        if (codePointCount > j && !unmodifiableList.contains(((C2065j1) i1Var.f18457s).q())) {
            if ("_ev".equals(((C2065j1) i1Var.f18457s).q())) {
                j0();
                String s6 = ((C2065j1) i1Var.f18457s).s();
                C0034h d04 = d0();
                d04.getClass();
                bundle.putString("_ev", f2.w(Math.max(Math.max(Math.min(d04.z(str2, H.f716h0), 500), 100), 256), s6, true));
                return;
            }
            Z a6 = a();
            a6.f904C.h(w6, Long.valueOf(codePointCount), "Param value is too long; discarded. Name, value length");
            if (bundle.getLong("_err") == 0) {
                bundle.putLong("_err", 4);
                if (bundle.getString("_ev") == null) {
                    bundle.putString("_ev", w6);
                    bundle.putLong("_el", codePointCount);
                }
            }
            bundle.remove(((C2065j1) i1Var.f18457s).q());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
        if (r2 != null) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(boolean r19, int r20, java.io.IOException r21, byte[] r22, java.lang.String r23, java.util.List r24) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            r2 = r21
            B2.d0 r9 = r1.f947s
            B2.v0 r3 = r1.c()
            r3.r()
            r1.k0()
            r10 = 0
            if (r22 != 0) goto L_0x001b
            byte[] r3 = new byte[r10]     // Catch:{ all -> 0x0018 }
            goto L_0x001d
        L_0x0018:
            r0 = move-exception
            goto L_0x029b
        L_0x001b:
            r3 = r22
        L_0x001d:
            java.util.ArrayList r11 = r1.f935P     // Catch:{ all -> 0x0018 }
            i2.y.h(r11)     // Catch:{ all -> 0x0018 }
            r12 = 0
            r1.f935P = r12     // Catch:{ all -> 0x0018 }
            if (r19 == 0) goto L_0x008f
            r4 = 200(0xc8, float:2.8E-43)
            if (r0 == r4) goto L_0x0030
            r4 = 204(0xcc, float:2.86E-43)
            if (r0 != r4) goto L_0x0032
            r0 = r4
        L_0x0030:
            if (r2 == 0) goto L_0x008f
        L_0x0032:
            java.lang.String r4 = new java.lang.String     // Catch:{ all -> 0x0018 }
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ all -> 0x0018 }
            r4.<init>(r3, r5)     // Catch:{ all -> 0x0018 }
            int r3 = r4.length()     // Catch:{ all -> 0x0018 }
            r5 = 32
            int r3 = java.lang.Math.min(r5, r3)     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = r4.substring(r10, r3)     // Catch:{ all -> 0x0018 }
            B2.Z r4 = r1.a()     // Catch:{ all -> 0x0018 }
            B2.X r4 = r4.f904C     // Catch:{ all -> 0x0018 }
            java.lang.String r5 = "Network upload failed. Will retry later. code, error"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0018 }
            r4.i(r5, r6, r2, r3)     // Catch:{ all -> 0x0018 }
            B2.E1 r2 = r1.f954z     // Catch:{ all -> 0x0018 }
            B2.i0 r2 = r2.f619A     // Catch:{ all -> 0x0018 }
            m2.a r3 = r1.e()     // Catch:{ all -> 0x0018 }
            r3.getClass()     // Catch:{ all -> 0x0018 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0018 }
            r2.b(r3)     // Catch:{ all -> 0x0018 }
            r2 = 503(0x1f7, float:7.05E-43)
            if (r0 == r2) goto L_0x0070
            r2 = 429(0x1ad, float:6.01E-43)
            if (r0 != r2) goto L_0x0082
        L_0x0070:
            B2.E1 r0 = r1.f954z     // Catch:{ all -> 0x0018 }
            B2.i0 r0 = r0.f624y     // Catch:{ all -> 0x0018 }
            m2.a r2 = r1.e()     // Catch:{ all -> 0x0018 }
            r2.getClass()     // Catch:{ all -> 0x0018 }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0018 }
            r0.b(r2)     // Catch:{ all -> 0x0018 }
        L_0x0082:
            B2.o r0 = r1.f948t     // Catch:{ all -> 0x0018 }
            S(r0)     // Catch:{ all -> 0x0018 }
            r0.C(r11)     // Catch:{ all -> 0x0018 }
            r1.L()     // Catch:{ all -> 0x0018 }
            goto L_0x0295
        L_0x008f:
            B2.Z r2 = r1.a()     // Catch:{ all -> 0x0018 }
            B2.X r2 = r2.f906F     // Catch:{ all -> 0x0018 }
            java.lang.String r4 = "Network upload successful with code, uploadAttempted"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0018 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r19)     // Catch:{ all -> 0x0018 }
            r2.h(r0, r5, r4)     // Catch:{ all -> 0x0018 }
            if (r19 == 0) goto L_0x00ba
            B2.E1 r2 = r1.f954z     // Catch:{ SQLiteException -> 0x00b7 }
            B2.i0 r2 = r2.f625z     // Catch:{ SQLiteException -> 0x00b7 }
            m2.a r4 = r1.e()     // Catch:{ SQLiteException -> 0x00b7 }
            r4.getClass()     // Catch:{ SQLiteException -> 0x00b7 }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ SQLiteException -> 0x00b7 }
            r2.b(r4)     // Catch:{ SQLiteException -> 0x00b7 }
            goto L_0x00ba
        L_0x00b7:
            r0 = move-exception
            goto L_0x026c
        L_0x00ba:
            B2.E1 r2 = r1.f954z     // Catch:{ SQLiteException -> 0x00b7 }
            B2.i0 r2 = r2.f619A     // Catch:{ SQLiteException -> 0x00b7 }
            r13 = 0
            r2.b(r13)     // Catch:{ SQLiteException -> 0x00b7 }
            r1.L()     // Catch:{ SQLiteException -> 0x00b7 }
            if (r19 == 0) goto L_0x00d9
            B2.Z r2 = r1.a()     // Catch:{ SQLiteException -> 0x00b7 }
            B2.X r2 = r2.f906F     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String r4 = "Successful upload. Got network response. code, size"
            int r3 = r3.length     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ SQLiteException -> 0x00b7 }
            r2.h(r0, r3, r4)     // Catch:{ SQLiteException -> 0x00b7 }
            goto L_0x00e4
        L_0x00d9:
            B2.Z r0 = r1.a()     // Catch:{ SQLiteException -> 0x00b7 }
            B2.X r0 = r0.f906F     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String r2 = "Purged empty bundles"
            r0.f(r2)     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x00e4:
            B2.o r0 = r1.f948t     // Catch:{ SQLiteException -> 0x00b7 }
            S(r0)     // Catch:{ SQLiteException -> 0x00b7 }
            r0.f0()     // Catch:{ SQLiteException -> 0x00b7 }
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0151 }
            r0.<init>()     // Catch:{ all -> 0x0151 }
            java.util.Iterator r15 = r24.iterator()     // Catch:{ all -> 0x0151 }
        L_0x00f5:
            boolean r2 = r15.hasNext()     // Catch:{ all -> 0x0151 }
            B2.n1 r3 = B2.C0054n1.SGTM_CLIENT
            r4 = -1
            if (r2 == 0) goto L_0x0154
            java.lang.Object r2 = r15.next()     // Catch:{ all -> 0x0151 }
            android.util.Pair r2 = (android.util.Pair) r2     // Catch:{ all -> 0x0151 }
            java.lang.Object r6 = r2.first     // Catch:{ all -> 0x0151 }
            com.google.android.gms.internal.measurement.m1 r6 = (com.google.android.gms.internal.measurement.C2080m1) r6     // Catch:{ all -> 0x0151 }
            java.lang.Object r2 = r2.second     // Catch:{ all -> 0x0151 }
            B2.V1 r2 = (B2.V1) r2     // Catch:{ all -> 0x0151 }
            B2.n1 r7 = r2.f871c     // Catch:{ all -> 0x0151 }
            if (r7 == r3) goto L_0x00f5
            B2.o r3 = r1.f948t     // Catch:{ all -> 0x0151 }
            S(r3)     // Catch:{ all -> 0x0151 }
            r7 = r4
            java.lang.String r5 = r2.f869a     // Catch:{ all -> 0x0151 }
            java.util.Map r4 = r2.f870b     // Catch:{ all -> 0x0151 }
            if (r4 != 0) goto L_0x011f
            java.util.Map r4 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x0151 }
        L_0x011f:
            B2.n1 r2 = r2.f871c
            r16 = r7
            r8 = 0
            r7 = r6
            r6 = r4
            r4 = r7
            r7 = r2
            r2 = r3
            r13 = r16
            r3 = r23
            long r5 = r2.v(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0151 }
            B2.n1 r2 = B2.C0054n1.GOOGLE_SIGNAL_PENDING     // Catch:{ all -> 0x0151 }
            if (r7 != r2) goto L_0x014e
            int r2 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r2 == 0) goto L_0x014e
            java.lang.String r2 = r4.t()     // Catch:{ all -> 0x0151 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0151 }
            if (r2 != 0) goto L_0x014e
            java.lang.String r2 = r4.t()     // Catch:{ all -> 0x0151 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0151 }
            r0.put(r2, r3)     // Catch:{ all -> 0x0151 }
        L_0x014e:
            r13 = 0
            goto L_0x00f5
        L_0x0151:
            r0 = move-exception
            goto L_0x0263
        L_0x0154:
            r13 = r4
            java.util.Iterator r15 = r24.iterator()     // Catch:{ all -> 0x0151 }
        L_0x0159:
            boolean r2 = r15.hasNext()     // Catch:{ all -> 0x0151 }
            if (r2 == 0) goto L_0x01a1
            java.lang.Object r2 = r15.next()     // Catch:{ all -> 0x0151 }
            android.util.Pair r2 = (android.util.Pair) r2     // Catch:{ all -> 0x0151 }
            java.lang.Object r4 = r2.first     // Catch:{ all -> 0x0151 }
            com.google.android.gms.internal.measurement.m1 r4 = (com.google.android.gms.internal.measurement.C2080m1) r4     // Catch:{ all -> 0x0151 }
            java.lang.Object r2 = r2.second     // Catch:{ all -> 0x0151 }
            B2.V1 r2 = (B2.V1) r2     // Catch:{ all -> 0x0151 }
            B2.n1 r5 = r2.f871c     // Catch:{ all -> 0x0151 }
            if (r5 != r3) goto L_0x019c
            java.lang.String r5 = r4.t()     // Catch:{ all -> 0x0151 }
            java.lang.Object r5 = r0.get(r5)     // Catch:{ all -> 0x0151 }
            r8 = r5
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0151 }
            B2.o r5 = r1.f948t     // Catch:{ all -> 0x0151 }
            S(r5)     // Catch:{ all -> 0x0151 }
            r6 = r5
            java.lang.String r5 = r2.f869a     // Catch:{ all -> 0x0151 }
            java.util.Map r7 = r2.f870b     // Catch:{ all -> 0x0151 }
            if (r7 != 0) goto L_0x018a
            java.util.Map r7 = java.util.Collections.EMPTY_MAP     // Catch:{ all -> 0x0151 }
        L_0x018a:
            B2.n1 r2 = r2.f871c     // Catch:{ all -> 0x0151 }
            r16 = r7
            r7 = r2
            r2 = r6
            r6 = r16
            r16 = r3
            r3 = r23
            r2.v(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0151 }
        L_0x0199:
            r3 = r16
            goto L_0x0159
        L_0x019c:
            r16 = r3
            r3 = r23
            goto L_0x0199
        L_0x01a1:
            r16 = r3
            r3 = r23
            B2.o r0 = r1.f948t     // Catch:{ all -> 0x0151 }
            S(r0)     // Catch:{ all -> 0x0151 }
            B2.n1[] r2 = new B2.C0054n1[]{r16}     // Catch:{ all -> 0x0151 }
            B2.S1 r2 = B2.S1.b(r2)     // Catch:{ all -> 0x0151 }
            r4 = 1
            java.util.List r0 = r0.w(r3, r2, r4)     // Catch:{ all -> 0x0151 }
            boolean r2 = r0.isEmpty()     // Catch:{ all -> 0x0151 }
            if (r2 != 0) goto L_0x01f0
            java.lang.Object r0 = r0.get(r10)     // Catch:{ all -> 0x0151 }
            B2.b2 r0 = (B2.b2) r0     // Catch:{ all -> 0x0151 }
            long r4 = r0.f985f     // Catch:{ all -> 0x0151 }
            m2.a r0 = r1.e()     // Catch:{ all -> 0x0151 }
            r0.getClass()     // Catch:{ all -> 0x0151 }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0151 }
            B2.G r0 = B2.H.f656F     // Catch:{ all -> 0x0151 }
            java.lang.Object r0 = r0.a(r12)     // Catch:{ all -> 0x0151 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0151 }
            long r15 = r0.longValue()     // Catch:{ all -> 0x0151 }
            long r15 = r15 + r4
            int r0 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r0 <= 0) goto L_0x01f0
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x0151 }
            B2.X r0 = r0.f902A     // Catch:{ all -> 0x0151 }
            java.lang.String r2 = "[sgtm] client batches are queued too long. appId, creationTime"
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0151 }
            r0.h(r3, r4, r2)     // Catch:{ all -> 0x0151 }
        L_0x01f0:
            java.util.Iterator r2 = r11.iterator()     // Catch:{ all -> 0x0151 }
        L_0x01f4:
            boolean r0 = r2.hasNext()     // Catch:{ all -> 0x0151 }
            if (r0 == 0) goto L_0x021b
            java.lang.Object r0 = r2.next()     // Catch:{ all -> 0x0151 }
            r4 = r0
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0151 }
            B2.o r0 = r1.f948t     // Catch:{ SQLiteException -> 0x020e }
            S(r0)     // Catch:{ SQLiteException -> 0x020e }
            long r5 = r4.longValue()     // Catch:{ SQLiteException -> 0x020e }
            r0.A(r5)     // Catch:{ SQLiteException -> 0x020e }
            goto L_0x01f4
        L_0x020e:
            r0 = move-exception
            java.util.ArrayList r5 = r1.f936Q     // Catch:{ all -> 0x0151 }
            if (r5 == 0) goto L_0x021a
            boolean r4 = r5.contains(r4)     // Catch:{ all -> 0x0151 }
            if (r4 == 0) goto L_0x021a
            goto L_0x01f4
        L_0x021a:
            throw r0     // Catch:{ all -> 0x0151 }
        L_0x021b:
            B2.o r0 = r1.f948t     // Catch:{ all -> 0x0151 }
            S(r0)     // Catch:{ all -> 0x0151 }
            r0.g0()     // Catch:{ all -> 0x0151 }
            B2.o r0 = r1.f948t     // Catch:{ SQLiteException -> 0x00b7 }
            S(r0)     // Catch:{ SQLiteException -> 0x00b7 }
            r0.h0()     // Catch:{ SQLiteException -> 0x00b7 }
            r1.f936Q = r12     // Catch:{ SQLiteException -> 0x00b7 }
            S(r9)     // Catch:{ SQLiteException -> 0x00b7 }
            boolean r0 = r9.L()     // Catch:{ SQLiteException -> 0x00b7 }
            if (r0 == 0) goto L_0x0247
            B2.o r0 = r1.f948t     // Catch:{ SQLiteException -> 0x00b7 }
            S(r0)     // Catch:{ SQLiteException -> 0x00b7 }
            boolean r0 = r0.x(r3)     // Catch:{ SQLiteException -> 0x00b7 }
            if (r0 == 0) goto L_0x0247
            r1.t(r3)     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x0244:
            r2 = 0
            goto L_0x0260
        L_0x0247:
            S(r9)     // Catch:{ SQLiteException -> 0x00b7 }
            boolean r0 = r9.L()     // Catch:{ SQLiteException -> 0x00b7 }
            if (r0 == 0) goto L_0x025a
            boolean r0 = r1.J()     // Catch:{ SQLiteException -> 0x00b7 }
            if (r0 == 0) goto L_0x025a
            r1.q()     // Catch:{ SQLiteException -> 0x00b7 }
            goto L_0x0244
        L_0x025a:
            r1.f937R = r13     // Catch:{ SQLiteException -> 0x00b7 }
            r1.L()     // Catch:{ SQLiteException -> 0x00b7 }
            goto L_0x0244
        L_0x0260:
            r1.f926F = r2     // Catch:{ SQLiteException -> 0x00b7 }
            goto L_0x0295
        L_0x0263:
            B2.o r2 = r1.f948t     // Catch:{ SQLiteException -> 0x00b7 }
            S(r2)     // Catch:{ SQLiteException -> 0x00b7 }
            r2.h0()     // Catch:{ SQLiteException -> 0x00b7 }
            throw r0     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x026c:
            B2.Z r2 = r1.a()     // Catch:{ all -> 0x0018 }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = "Database error while trying to delete uploaded bundles"
            r2.g(r3, r0)     // Catch:{ all -> 0x0018 }
            m2.a r0 = r1.e()     // Catch:{ all -> 0x0018 }
            r0.getClass()     // Catch:{ all -> 0x0018 }
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0018 }
            r1.f926F = r2     // Catch:{ all -> 0x0018 }
            B2.Z r0 = r1.a()     // Catch:{ all -> 0x0018 }
            B2.X r0 = r0.f906F     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = "Disable upload, time"
            long r3 = r1.f926F     // Catch:{ all -> 0x0018 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0018 }
            r0.g(r2, r3)     // Catch:{ all -> 0x0018 }
        L_0x0295:
            r1.f931L = r10
            r1.M()
            return
        L_0x029b:
            r1.f931L = r10
            r1.M()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.x(boolean, int, java.io.IOException, byte[], java.lang.String, java.util.List):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: s.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: s.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: s.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: s.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(B2.C0029f0 r14) {
        /*
            r13 = this;
            B2.v0 r0 = r13.c()
            r0.r()
            java.lang.String r0 = r14.G()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0022
            java.lang.String r2 = r14.D()
            i2.y.h(r2)
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r13
            r1.z(r2, r3, r4, r5, r6)
            return
        L_0x0022:
            r1 = r13
            java.lang.String r0 = r14.D()
            i2.y.h(r0)
            B2.Z r2 = r13.a()
            java.lang.String r3 = "Fetching remote configuration"
            B2.X r2 = r2.f906F
            r2.g(r3, r0)
            B2.r0 r2 = r1.f946r
            S(r2)
            com.google.android.gms.internal.measurement.K0 r3 = r2.D(r0)
            S(r2)
            r2.r()
            s.e r4 = r2.E
            java.lang.Object r4 = r4.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            r5 = 0
            if (r3 == 0) goto L_0x0084
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            r6 = 0
            if (r3 != 0) goto L_0x0061
            s.e r3 = new s.e
            r3.<init>((int) r6)
            java.lang.String r7 = "If-Modified-Since"
            r3.put(r7, r4)
            goto L_0x0062
        L_0x0061:
            r3 = r5
        L_0x0062:
            S(r2)
            r2.r()
            s.e r2 = r2.f1299F
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x0082
            if (r3 != 0) goto L_0x007d
            s.e r3 = new s.e
            r3.<init>((int) r6)
        L_0x007d:
            java.lang.String r2 = "If-None-Match"
            r3.put(r2, r0)
        L_0x0082:
            r11 = r3
            goto L_0x0085
        L_0x0084:
            r11 = r5
        L_0x0085:
            r0 = 1
            r1.f930K = r0
            B2.d0 r7 = r1.f947s
            S(r7)
            N0.h r12 = new N0.h
            r12.<init>(r13)
            java.lang.Object r0 = r7.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            r7.r()
            r7.s()
            B2.Z1 r2 = r7.f835t
            B2.W1 r2 = r2.f922A
            android.net.Uri$Builder r3 = new android.net.Uri$Builder
            r3.<init>()
            java.lang.String r4 = r14.G()
            B2.G r6 = B2.H.f709f
            java.lang.Object r6 = r6.a(r5)
            java.lang.String r6 = (java.lang.String) r6
            android.net.Uri$Builder r6 = r3.scheme(r6)
            B2.G r8 = B2.H.f712g
            java.lang.Object r5 = r8.a(r5)
            java.lang.String r5 = (java.lang.String) r5
            android.net.Uri$Builder r5 = r6.encodedAuthority(r5)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r6 = "config/app/"
            java.lang.String r4 = r6.concat(r4)
            android.net.Uri$Builder r4 = r5.path(r4)
            java.lang.String r5 = "platform"
            java.lang.String r6 = "android"
            android.net.Uri$Builder r4 = r4.appendQueryParameter(r5, r6)
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.h r2 = r2.f1412u
            r2.w()
            r5 = 130000(0x1fbd0, double:6.42285E-319)
            java.lang.String r2 = java.lang.String.valueOf(r5)
            java.lang.String r5 = "gmp_version"
            android.net.Uri$Builder r2 = r4.appendQueryParameter(r5, r2)
            java.lang.String r4 = "runtime_version"
            java.lang.String r5 = "0"
            r2.appendQueryParameter(r4, r5)
            android.net.Uri r2 = r3.build()
            java.lang.String r2 = r2.toString()
            java.net.URI r3 = new java.net.URI     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            r3.<init>(r2)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            java.net.URL r9 = r3.toURL()     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            B2.v0 r3 = r0.f1415x     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            B2.C0088z0.l(r3)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            B2.c0 r6 = new B2.c0     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            java.lang.String r8 = r14.D()     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            r10 = 0
            r6.<init>((B2.C0023d0) r7, (java.lang.String) r8, (java.net.URL) r9, (byte[]) r10, (java.util.Map) r11, (B2.C0017b0) r12)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            r3.D(r6)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x0118 }
            return
        L_0x0118:
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r14 = r14.D()
            B2.Y r14 = B2.Z.z(r14)
            java.lang.String r3 = "Failed to parse config URL. Not fetching. appId"
            B2.X r0 = r0.f910x
            r0.h(r14, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.y(B2.f0):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e A[Catch:{ all -> 0x005f, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x010c A[Catch:{ all -> 0x005f, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0118 A[Catch:{ all -> 0x005f, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0136 A[Catch:{ all -> 0x005f, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x013a A[Catch:{ all -> 0x005f, all -> 0x0015 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(java.lang.String r10, int r11, java.io.IOException r12, byte[] r13, java.util.Map r14) {
        /*
            r9 = this;
            B2.d0 r0 = r9.f947s
            B2.v0 r1 = r9.c()
            r1.r()
            r9.k0()
            i2.y.e(r10)
            r1 = 0
            if (r13 != 0) goto L_0x0018
            byte[] r13 = new byte[r1]     // Catch:{ all -> 0x0015 }
            goto L_0x0018
        L_0x0015:
            r10 = move-exception
            goto L_0x017c
        L_0x0018:
            B2.Z r2 = r9.a()     // Catch:{ all -> 0x0015 }
            B2.X r2 = r2.f906F     // Catch:{ all -> 0x0015 }
            java.lang.String r3 = "onConfigFetched. Response size"
            int r4 = r13.length     // Catch:{ all -> 0x0015 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0015 }
            r2.g(r3, r4)     // Catch:{ all -> 0x0015 }
            B2.o r2 = r9.f948t     // Catch:{ all -> 0x0015 }
            S(r2)     // Catch:{ all -> 0x0015 }
            r2.f0()     // Catch:{ all -> 0x0015 }
            B2.o r2 = r9.f948t     // Catch:{ all -> 0x005f }
            S(r2)     // Catch:{ all -> 0x005f }
            B2.f0 r2 = r2.v0(r10)     // Catch:{ all -> 0x005f }
            r3 = 200(0xc8, float:2.8E-43)
            r5 = 304(0x130, float:4.26E-43)
            if (r11 == r3) goto L_0x0049
            r3 = 204(0xcc, float:2.86E-43)
            if (r11 == r3) goto L_0x0049
            if (r11 != r5) goto L_0x0047
            r11 = r5
            goto L_0x0049
        L_0x0047:
            r3 = r1
            goto L_0x004c
        L_0x0049:
            if (r12 != 0) goto L_0x0047
            r3 = 1
        L_0x004c:
            if (r2 != 0) goto L_0x0062
            B2.Z r11 = r9.a()     // Catch:{ all -> 0x005f }
            B2.X r11 = r11.f902A     // Catch:{ all -> 0x005f }
            java.lang.String r12 = "App does not exist in onConfigFetched. appId"
            B2.Y r10 = B2.Z.z(r10)     // Catch:{ all -> 0x005f }
            r11.g(r12, r10)     // Catch:{ all -> 0x005f }
            goto L_0x015d
        L_0x005f:
            r10 = move-exception
            goto L_0x0173
        L_0x0062:
            r6 = 404(0x194, float:5.66E-43)
            r7 = 0
            B2.r0 r8 = r9.f946r
            if (r3 != 0) goto L_0x00cd
            if (r11 != r6) goto L_0x006c
            goto L_0x00cd
        L_0x006c:
            m2.a r13 = r9.e()     // Catch:{ all -> 0x005f }
            r13.getClass()     // Catch:{ all -> 0x005f }
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005f }
            r2.g(r13)     // Catch:{ all -> 0x005f }
            B2.o r13 = r9.f948t     // Catch:{ all -> 0x005f }
            S(r13)     // Catch:{ all -> 0x005f }
            r13.w0(r2, r1)     // Catch:{ all -> 0x005f }
            B2.Z r13 = r9.a()     // Catch:{ all -> 0x005f }
            B2.X r13 = r13.f906F     // Catch:{ all -> 0x005f }
            java.lang.String r14 = "Fetching config failed. code, error"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x005f }
            r13.h(r0, r12, r14)     // Catch:{ all -> 0x005f }
            S(r8)     // Catch:{ all -> 0x005f }
            r8.r()     // Catch:{ all -> 0x005f }
            s.e r12 = r8.E     // Catch:{ all -> 0x005f }
            r12.put(r10, r7)     // Catch:{ all -> 0x005f }
            B2.E1 r10 = r9.f954z     // Catch:{ all -> 0x005f }
            B2.i0 r10 = r10.f619A     // Catch:{ all -> 0x005f }
            m2.a r12 = r9.e()     // Catch:{ all -> 0x005f }
            r12.getClass()     // Catch:{ all -> 0x005f }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005f }
            r10.b(r12)     // Catch:{ all -> 0x005f }
            r10 = 503(0x1f7, float:7.05E-43)
            if (r11 == r10) goto L_0x00b6
            r10 = 429(0x1ad, float:6.01E-43)
            if (r11 != r10) goto L_0x00c8
        L_0x00b6:
            B2.E1 r10 = r9.f954z     // Catch:{ all -> 0x005f }
            B2.i0 r10 = r10.f624y     // Catch:{ all -> 0x005f }
            m2.a r11 = r9.e()     // Catch:{ all -> 0x005f }
            r11.getClass()     // Catch:{ all -> 0x005f }
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005f }
            r10.b(r11)     // Catch:{ all -> 0x005f }
        L_0x00c8:
            r9.L()     // Catch:{ all -> 0x005f }
            goto L_0x015d
        L_0x00cd:
            java.lang.String r12 = "Last-Modified"
            java.lang.String r12 = K(r12, r14)     // Catch:{ all -> 0x005f }
            java.lang.String r3 = "ETag"
            java.lang.String r14 = K(r3, r14)     // Catch:{ all -> 0x005f }
            if (r11 == r6) goto L_0x00e5
            if (r11 != r5) goto L_0x00de
            goto L_0x00e5
        L_0x00de:
            S(r8)     // Catch:{ all -> 0x005f }
            r8.F(r10, r12, r14, r13)     // Catch:{ all -> 0x005f }
            goto L_0x00f4
        L_0x00e5:
            S(r8)     // Catch:{ all -> 0x005f }
            com.google.android.gms.internal.measurement.K0 r12 = r8.D(r10)     // Catch:{ all -> 0x005f }
            if (r12 != 0) goto L_0x00f4
            S(r8)     // Catch:{ all -> 0x005f }
            r8.F(r10, r7, r7, r7)     // Catch:{ all -> 0x005f }
        L_0x00f4:
            m2.a r12 = r9.e()     // Catch:{ all -> 0x005f }
            r12.getClass()     // Catch:{ all -> 0x005f }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005f }
            r2.f(r12)     // Catch:{ all -> 0x005f }
            B2.o r12 = r9.f948t     // Catch:{ all -> 0x005f }
            S(r12)     // Catch:{ all -> 0x005f }
            r12.w0(r2, r1)     // Catch:{ all -> 0x005f }
            if (r11 != r6) goto L_0x0118
            B2.Z r11 = r9.a()     // Catch:{ all -> 0x005f }
            B2.X r11 = r11.f904C     // Catch:{ all -> 0x005f }
            java.lang.String r12 = "Config not found. Using empty config. appId"
            r11.g(r12, r10)     // Catch:{ all -> 0x005f }
            goto L_0x0127
        L_0x0118:
            B2.Z r10 = r9.a()     // Catch:{ all -> 0x005f }
            B2.X r10 = r10.f906F     // Catch:{ all -> 0x005f }
            java.lang.String r12 = "Successfully fetched config. Got network response. code, size"
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x005f }
            r10.h(r11, r4, r12)     // Catch:{ all -> 0x005f }
        L_0x0127:
            S(r0)     // Catch:{ all -> 0x005f }
            boolean r10 = r0.L()     // Catch:{ all -> 0x005f }
            if (r10 == 0) goto L_0x013a
            boolean r10 = r9.J()     // Catch:{ all -> 0x005f }
            if (r10 == 0) goto L_0x013a
            r9.q()     // Catch:{ all -> 0x005f }
            goto L_0x015d
        L_0x013a:
            S(r0)     // Catch:{ all -> 0x005f }
            boolean r10 = r0.L()     // Catch:{ all -> 0x005f }
            if (r10 == 0) goto L_0x015a
            B2.o r10 = r9.f948t     // Catch:{ all -> 0x005f }
            S(r10)     // Catch:{ all -> 0x005f }
            java.lang.String r11 = r2.D()     // Catch:{ all -> 0x005f }
            boolean r10 = r10.x(r11)     // Catch:{ all -> 0x005f }
            if (r10 == 0) goto L_0x015a
            java.lang.String r10 = r2.D()     // Catch:{ all -> 0x005f }
            r9.t(r10)     // Catch:{ all -> 0x005f }
            goto L_0x015d
        L_0x015a:
            r9.L()     // Catch:{ all -> 0x005f }
        L_0x015d:
            B2.o r10 = r9.f948t     // Catch:{ all -> 0x005f }
            S(r10)     // Catch:{ all -> 0x005f }
            r10.g0()     // Catch:{ all -> 0x005f }
            B2.o r10 = r9.f948t     // Catch:{ all -> 0x0015 }
            S(r10)     // Catch:{ all -> 0x0015 }
            r10.h0()     // Catch:{ all -> 0x0015 }
            r9.f930K = r1
            r9.M()
            return
        L_0x0173:
            B2.o r11 = r9.f948t     // Catch:{ all -> 0x0015 }
            S(r11)     // Catch:{ all -> 0x0015 }
            r11.h0()     // Catch:{ all -> 0x0015 }
            throw r10     // Catch:{ all -> 0x0015 }
        L_0x017c:
            r9.f930K = r1
            r9.M()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Z1.z(java.lang.String, int, java.io.IOException, byte[], java.util.Map):void");
    }
}
