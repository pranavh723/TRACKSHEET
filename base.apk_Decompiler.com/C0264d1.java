package O4;

import A.d;
import B2.B;
import M4.C0184g;
import M4.C0185h;
import M4.C0186i;
import M4.k0;
import M4.m0;
import P4.t;
import T4.a;
import T4.c;
import com.google.protobuf.C2179a;
import com.google.protobuf.C2211q;
import com.google.protobuf.C2213r0;
import com.google.protobuf.C2218u;
import com.google.protobuf.D;
import com.google.protobuf.r;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;
import w4.C2801C;

/* renamed from: O4.d1  reason: case insensitive filesystem */
public final class C0264d1 implements Z {

    /* renamed from: A  reason: collision with root package name */
    public int f4085A;

    /* renamed from: B  reason: collision with root package name */
    public int f4086B = -1;

    /* renamed from: C  reason: collision with root package name */
    public long f4087C;

    /* renamed from: r  reason: collision with root package name */
    public final C0256b f4088r;

    /* renamed from: s  reason: collision with root package name */
    public int f4089s = -1;

    /* renamed from: t  reason: collision with root package name */
    public t f4090t;

    /* renamed from: u  reason: collision with root package name */
    public C0186i f4091u = C0185h.f3139s;

    /* renamed from: v  reason: collision with root package name */
    public final C0261c1 f4092v = new C0261c1(this);

    /* renamed from: w  reason: collision with root package name */
    public final ByteBuffer f4093w = ByteBuffer.allocate(5);

    /* renamed from: x  reason: collision with root package name */
    public final B f4094x;

    /* renamed from: y  reason: collision with root package name */
    public final b2 f4095y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f4096z;

    public C0264d1(C0256b bVar, B b6, b2 b2Var) {
        this.f4088r = bVar;
        this.f4094x = b6;
        this.f4095y = b2Var;
    }

    public static int i(a aVar, OutputStream outputStream) {
        C2179a aVar2 = aVar.f5936r;
        if (aVar2 != null) {
            int c2 = ((D) aVar2).c((C2213r0) null);
            C2179a aVar3 = aVar.f5936r;
            aVar3.getClass();
            int c6 = ((D) aVar3).c((C2213r0) null);
            Logger logger = r.f19112d;
            if (c6 > 4096) {
                c6 = 4096;
            }
            C2211q qVar = new C2211q(outputStream, c6);
            aVar3.e(qVar);
            if (qVar.f19104h > 0) {
                qVar.f0();
            }
            aVar.f5936r = null;
            return c2;
        }
        ByteArrayInputStream byteArrayInputStream = aVar.f5938t;
        if (byteArrayInputStream == null) {
            return 0;
        }
        C2218u uVar = c.f5943a;
        C2801C.i("outputStream cannot be null!", outputStream);
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int read = byteArrayInputStream.read(bArr);
            if (read == -1) {
                int i6 = (int) j;
                aVar.f5938t = null;
                return i6;
            }
            outputStream.write(bArr, 0, read);
            j += (long) read;
        }
    }

    public final Z a(C0186i iVar) {
        this.f4091u = iVar;
        return this;
    }

    public final void b(boolean z3, boolean z6) {
        t tVar = this.f4090t;
        this.f4090t = null;
        this.f4088r.v(tVar, z3, z6, this.f4085A);
        this.f4085A = 0;
    }

    public final void c(int i6) {
        boolean z3;
        if (this.f4089s == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.n("max size already set", z3);
        this.f4089s = i6;
    }

    public final void close() {
        if (!this.f4096z) {
            this.f4096z = true;
            t tVar = this.f4090t;
            if (tVar != null && tVar.f4927c == 0) {
                this.f4090t = null;
            }
            b(true, true);
        }
    }

    public final boolean d() {
        return this.f4096z;
    }

    public final void e(a aVar) {
        int i6;
        if (!this.f4096z) {
            boolean z3 = true;
            this.f4085A++;
            int i7 = this.f4086B + 1;
            this.f4086B = i7;
            this.f4087C = 0;
            b2 b2Var = this.f4095y;
            for (C0184g i8 : b2Var.f4058a) {
                i8.i(i7);
            }
            if (this.f4091u == C0185h.f3139s) {
                z3 = false;
            }
            try {
                int available = aVar.available();
                if (available == 0 || !z3) {
                    i6 = j(aVar, available);
                } else {
                    i6 = g(aVar);
                }
                if (available == -1 || i6 == available) {
                    long j = (long) i6;
                    C0184g[] gVarArr = b2Var.f4058a;
                    for (C0184g k5 : gVarArr) {
                        k5.k(j);
                    }
                    long j5 = this.f4087C;
                    for (C0184g l5 : gVarArr) {
                        l5.l(j5);
                    }
                    int i9 = this.f4086B;
                    b2 b2Var2 = b2Var;
                    long j6 = this.f4087C;
                    C0184g[] gVarArr2 = b2Var2.f4058a;
                    int length = gVarArr2.length;
                    int i10 = 0;
                    while (i10 < length) {
                        long j7 = j;
                        gVarArr2[i10].j(i9, j6, j7);
                        i10++;
                        j = j7;
                    }
                    return;
                }
                throw new m0(k0.f3178m.g(d.g(i6, available, "Message length inaccurate ", " != ")));
            } catch (IOException e4) {
                throw new m0(k0.f3178m.g("Failed to frame message").f(e4));
            } catch (m0 e6) {
                throw e6;
            } catch (RuntimeException e7) {
                throw new m0(k0.f3178m.g("Failed to frame message").f(e7));
            }
        } else {
            throw new IllegalStateException("Framer already closed");
        }
    }

    public final void f(C0258b1 b1Var, boolean z3) {
        ArrayList arrayList = b1Var.f4055r;
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            i6 += ((t) it.next()).f4927c;
        }
        int i7 = this.f4089s;
        if (i7 < 0 || i6 <= i7) {
            ByteBuffer byteBuffer = this.f4093w;
            byteBuffer.clear();
            byteBuffer.put(z3 ? (byte) 1 : 0).putInt(i6);
            this.f4094x.getClass();
            t f6 = B.f(5);
            f6.a(byteBuffer.array(), 0, byteBuffer.position());
            if (i6 == 0) {
                this.f4090t = f6;
                return;
            }
            C0256b bVar = this.f4088r;
            bVar.v(f6, false, false, this.f4085A - 1);
            this.f4085A = 1;
            for (int i8 = 0; i8 < arrayList.size() - 1; i8++) {
                bVar.v((t) arrayList.get(i8), false, false, 0);
            }
            this.f4090t = (t) arrayList.get(arrayList.size() - 1);
            this.f4087C = (long) i6;
            return;
        }
        k0 k0Var = k0.f3176k;
        Locale locale = Locale.US;
        throw new m0(k0Var.g("message too large " + i6 + " > " + i7));
    }

    public final void flush() {
        t tVar = this.f4090t;
        if (tVar != null && tVar.f4927c > 0) {
            b(false, true);
        }
    }

    /* JADX INFO: finally extract failed */
    public final int g(a aVar) {
        C0258b1 b1Var = new C0258b1(this);
        OutputStream g6 = this.f4091u.g(b1Var);
        try {
            int i6 = i(aVar, g6);
            g6.close();
            int i7 = this.f4089s;
            if (i7 < 0 || i6 <= i7) {
                f(b1Var, true);
                return i6;
            }
            k0 k0Var = k0.f3176k;
            Locale locale = Locale.US;
            throw new m0(k0Var.g("message too large " + i6 + " > " + i7));
        } catch (Throwable th) {
            g6.close();
            throw th;
        }
    }

    public final void h(byte[] bArr, int i6, int i7) {
        while (i7 > 0) {
            t tVar = this.f4090t;
            if (tVar != null && tVar.f4926b == 0) {
                b(false, false);
            }
            if (this.f4090t == null) {
                this.f4094x.getClass();
                this.f4090t = B.f(i7);
            }
            int min = Math.min(i7, this.f4090t.f4926b);
            this.f4090t.a(bArr, i6, min);
            i6 += min;
            i7 -= min;
        }
    }

    public final int j(a aVar, int i6) {
        if (i6 != -1) {
            this.f4087C = (long) i6;
            int i7 = this.f4089s;
            if (i7 < 0 || i6 <= i7) {
                ByteBuffer byteBuffer = this.f4093w;
                byteBuffer.clear();
                byteBuffer.put((byte) 0).putInt(i6);
                if (this.f4090t == null) {
                    int position = byteBuffer.position() + i6;
                    this.f4094x.getClass();
                    this.f4090t = B.f(position);
                }
                h(byteBuffer.array(), 0, byteBuffer.position());
                return i(aVar, this.f4092v);
            }
            k0 k0Var = k0.f3176k;
            Locale locale = Locale.US;
            throw new m0(k0Var.g("message too large " + i6 + " > " + i7));
        }
        C0258b1 b1Var = new C0258b1(this);
        int i8 = i(aVar, b1Var);
        f(b1Var, false);
        return i8;
    }
}
