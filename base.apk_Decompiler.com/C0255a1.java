package O4;

import M4.C0184g;
import M4.C0185h;
import M4.C0186i;
import M4.k0;
import M4.m0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import v.C2717e;
import w4.C2801C;

/* renamed from: O4.a1  reason: case insensitive filesystem */
public final class C0255a1 implements Closeable {

    /* renamed from: A  reason: collision with root package name */
    public boolean f4023A;

    /* renamed from: B  reason: collision with root package name */
    public C0327z f4024B;

    /* renamed from: C  reason: collision with root package name */
    public C0327z f4025C = new C0327z();

    /* renamed from: D  reason: collision with root package name */
    public long f4026D;
    public boolean E = false;

    /* renamed from: F  reason: collision with root package name */
    public int f4027F = -1;

    /* renamed from: G  reason: collision with root package name */
    public int f4028G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f4029H = false;
    public volatile boolean I = false;

    /* renamed from: r  reason: collision with root package name */
    public C0253a f4030r;

    /* renamed from: s  reason: collision with root package name */
    public int f4031s;

    /* renamed from: t  reason: collision with root package name */
    public final b2 f4032t;

    /* renamed from: u  reason: collision with root package name */
    public final f2 f4033u;

    /* renamed from: v  reason: collision with root package name */
    public C0186i f4034v;

    /* renamed from: w  reason: collision with root package name */
    public byte[] f4035w;

    /* renamed from: x  reason: collision with root package name */
    public int f4036x;

    /* renamed from: y  reason: collision with root package name */
    public int f4037y = 1;

    /* renamed from: z  reason: collision with root package name */
    public int f4038z = 5;

    public C0255a1(C0253a aVar, int i6, b2 b2Var, f2 f2Var) {
        C0185h hVar = C0185h.f3139s;
        this.f4030r = aVar;
        this.f4034v = hVar;
        this.f4031s = i6;
        this.f4032t = b2Var;
        C2801C.i("transportTracer", f2Var);
        this.f4033u = f2Var;
    }

    public final void a() {
        String str;
        if (!this.E) {
            boolean z3 = true;
            this.E = true;
            while (!this.I && this.f4026D > 0 && r()) {
                try {
                    int d6 = C2717e.d(this.f4037y);
                    if (d6 == 0) {
                        p();
                    } else if (d6 == 1) {
                        f();
                        this.f4026D--;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid state: ");
                        int i6 = this.f4037y;
                        if (i6 == 1) {
                            str = "HEADER";
                        } else if (i6 != 2) {
                            str = "null";
                        } else {
                            str = "BODY";
                        }
                        sb.append(str);
                        throw new AssertionError(sb.toString());
                    }
                } catch (Throwable th) {
                    this.E = false;
                    throw th;
                }
            }
            if (this.I) {
                close();
                this.E = false;
                return;
            }
            if (this.f4029H) {
                if (this.f4025C.f4313t != 0) {
                    z3 = false;
                }
                if (z3) {
                    close();
                }
            }
            this.E = false;
        }
    }

    public final boolean b() {
        if (this.f4025C == null) {
            return true;
        }
        return false;
    }

    public final void close() {
        if (!b()) {
            C0327z zVar = this.f4024B;
            boolean z3 = true;
            if (zVar == null || zVar.f4313t <= 0) {
                z3 = false;
            }
            try {
                C0327z zVar2 = this.f4025C;
                if (zVar2 != null) {
                    zVar2.close();
                }
                C0327z zVar3 = this.f4024B;
                if (zVar3 != null) {
                    zVar3.close();
                }
                this.f4025C = null;
                this.f4024B = null;
                this.f4030r.c(z3);
            } catch (Throwable th) {
                this.f4025C = null;
                this.f4024B = null;
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [N0.h, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v3, types: [O4.t1, java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r5v3, types: [O4.t1, java.io.InputStream] */
    public final void f() {
        Z0 z02;
        int i6 = this.f4027F;
        long j = (long) this.f4028G;
        b2 b2Var = this.f4032t;
        for (C0184g d6 : b2Var.f4058a) {
            d6.d(j, i6);
        }
        this.f4028G = 0;
        if (this.f4023A) {
            C0186i iVar = this.f4034v;
            if (iVar != C0185h.f3139s) {
                try {
                    C0327z zVar = this.f4024B;
                    C0314u1 u1Var = C0317v1.f4281a;
                    ? inputStream = new InputStream();
                    C2801C.i("buffer", zVar);
                    inputStream.f4269r = zVar;
                    z02 = new Z0(iVar.b(inputStream), this.f4031s, b2Var);
                } catch (IOException e4) {
                    throw new RuntimeException(e4);
                }
            } else {
                throw new m0(k0.f3178m.g("Can't decode compressed gRPC message as compression not configured"));
            }
        } else {
            long j5 = (long) this.f4024B.f4313t;
            for (C0184g f6 : b2Var.f4058a) {
                f6.f(j5);
            }
            C0327z zVar2 = this.f4024B;
            C0314u1 u1Var2 = C0317v1.f4281a;
            ? inputStream2 = new InputStream();
            C2801C.i("buffer", zVar2);
            inputStream2.f4269r = zVar2;
            z02 = inputStream2;
        }
        this.f4024B.getClass();
        this.f4024B = null;
        C0253a aVar = this.f4030r;
        ? obj = new Object();
        obj.f3354r = z02;
        aVar.j.m(obj);
        this.f4037y = 1;
        this.f4038z = 5;
    }

    public final void p() {
        boolean z3;
        int y2 = this.f4024B.y();
        if ((y2 & 254) == 0) {
            if ((y2 & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f4023A = z3;
            C0327z zVar = this.f4024B;
            zVar.a(4);
            int y6 = zVar.y() | (zVar.y() << 24) | (zVar.y() << 16) | (zVar.y() << 8);
            this.f4038z = y6;
            if (y6 < 0 || y6 > this.f4031s) {
                k0 k0Var = k0.f3176k;
                Locale locale = Locale.US;
                throw new m0(k0Var.g("gRPC message exceeds maximum size " + this.f4031s + ": " + y6));
            }
            int i6 = this.f4027F + 1;
            this.f4027F = i6;
            for (C0184g c2 : this.f4032t.f4058a) {
                c2.c(i6);
            }
            f2 f2Var = this.f4033u;
            ((A0) f2Var.f4127t).a();
            ((d2) f2Var.f4126s).d();
            this.f4037y = 2;
            return;
        }
        throw new m0(k0.f3178m.g("gRPC frame header malformed: reserved bits not zero"));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [int] */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002b, code lost:
        if (r8.f4037y == 2) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0057, code lost:
        if (r8.f4037y == 2) goto L_0x002d;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean r() {
        /*
            r8 = this;
            O4.b2 r0 = r8.f4032t
            r1 = 2
            r2 = 0
            O4.z r3 = r8.f4024B     // Catch:{ all -> 0x0010 }
            if (r3 != 0) goto L_0x0012
            O4.z r3 = new O4.z     // Catch:{ all -> 0x0010 }
            r3.<init>()     // Catch:{ all -> 0x0010 }
            r8.f4024B = r3     // Catch:{ all -> 0x0010 }
            goto L_0x0012
        L_0x0010:
            r3 = move-exception
            goto L_0x005b
        L_0x0012:
            r3 = r2
        L_0x0013:
            int r4 = r8.f4038z     // Catch:{ all -> 0x0048 }
            O4.z r5 = r8.f4024B     // Catch:{ all -> 0x0048 }
            int r5 = r5.f4313t     // Catch:{ all -> 0x0048 }
            int r4 = r4 - r5
            if (r4 <= 0) goto L_0x004d
            O4.z r5 = r8.f4025C     // Catch:{ all -> 0x0048 }
            int r5 = r5.f4313t     // Catch:{ all -> 0x0048 }
            if (r5 != 0) goto L_0x0037
            if (r3 <= 0) goto L_0x0036
            O4.a r4 = r8.f4030r
            r4.a(r3)
            int r4 = r8.f4037y
            if (r4 != r1) goto L_0x0036
        L_0x002d:
            long r4 = (long) r3
            r0.a(r4)
            int r0 = r8.f4028G
            int r0 = r0 + r3
            r8.f4028G = r0
        L_0x0036:
            return r2
        L_0x0037:
            int r4 = java.lang.Math.min(r4, r5)     // Catch:{ all -> 0x0048 }
            int r3 = r3 + r4
            O4.z r5 = r8.f4024B     // Catch:{ all -> 0x0048 }
            O4.z r6 = r8.f4025C     // Catch:{ all -> 0x0048 }
            O4.c r4 = r6.p(r4)     // Catch:{ all -> 0x0048 }
            r5.F(r4)     // Catch:{ all -> 0x0048 }
            goto L_0x0013
        L_0x0048:
            r2 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
            goto L_0x005b
        L_0x004d:
            r2 = 1
            if (r3 <= 0) goto L_0x005a
            O4.a r4 = r8.f4030r
            r4.a(r3)
            int r4 = r8.f4037y
            if (r4 != r1) goto L_0x005a
            goto L_0x002d
        L_0x005a:
            return r2
        L_0x005b:
            if (r2 <= 0) goto L_0x006f
            O4.a r4 = r8.f4030r
            r4.a(r2)
            int r4 = r8.f4037y
            if (r4 != r1) goto L_0x006f
            long r4 = (long) r2
            r0.a(r4)
            int r0 = r8.f4028G
            int r0 = r0 + r2
            r8.f4028G = r0
        L_0x006f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0255a1.r():boolean");
    }
}
