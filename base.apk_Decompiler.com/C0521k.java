package androidx.datastore.preferences.protobuf;

import B5.b;
import Z4.j;
import com.google.android.gms.internal.ads.C1066eC;
import com.google.android.gms.internal.ads.C1634rB;
import com.google.android.gms.internal.ads.C1942yB;
import com.google.android.gms.internal.ads.C1986zB;
import com.google.android.gms.internal.ads.FB;
import com.google.android.gms.internal.ads.GB;
import com.google.android.gms.internal.ads.HB;
import com.google.android.gms.internal.ads.NB;
import com.google.crypto.tink.shaded.protobuf.B;
import com.google.crypto.tink.shaded.protobuf.C2150d;
import com.google.crypto.tink.shaded.protobuf.C2154h;
import com.google.crypto.tink.shaded.protobuf.C2158l;
import com.google.crypto.tink.shaded.protobuf.C2160n;
import com.google.crypto.tink.shaded.protobuf.C2168w;
import com.google.crypto.tink.shaded.protobuf.C2170y;
import com.google.crypto.tink.shaded.protobuf.C2171z;
import com.google.crypto.tink.shaded.protobuf.F;
import com.google.crypto.tink.shaded.protobuf.X;
import com.google.crypto.tink.shaded.protobuf.r;
import com.google.protobuf.C2189f;
import com.google.protobuf.C2201l;
import com.google.protobuf.C2204m0;
import com.google.protobuf.C2213r0;
import com.google.protobuf.C2214s;
import com.google.protobuf.C2218u;
import com.google.protobuf.C2223z;
import com.google.protobuf.D;
import com.google.protobuf.H;
import com.google.protobuf.L;
import com.google.protobuf.N;
import com.google.protobuf.Q;
import com.google.protobuf.S0;
import com.google.protobuf.V;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.NoSuchElementException;
import x0.i;

/* renamed from: androidx.datastore.preferences.protobuf.k  reason: case insensitive filesystem */
public final class C0521k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7728a;

    /* renamed from: b  reason: collision with root package name */
    public int f7729b;

    /* renamed from: c  reason: collision with root package name */
    public int f7730c;

    /* renamed from: d  reason: collision with root package name */
    public int f7731d;

    /* renamed from: e  reason: collision with root package name */
    public Object f7732e;

    public /* synthetic */ C0521k(int i6) {
        this.f7728a = i6;
    }

    public static final void I0(int i6) {
        if ((i6 & 3) != 0) {
            throw new IOException("Failed to parse the message.");
        }
    }

    public static final void J0(int i6) {
        if ((i6 & 7) != 0) {
            throw new IOException("Failed to parse the message.");
        }
    }

    public static void n0(int i6) {
        if ((i6 & 3) != 0) {
            throw B.f();
        }
    }

    public static void o0(int i6) {
        if ((i6 & 3) != 0) {
            throw N.g();
        }
    }

    public static void p0(int i6) {
        if ((i6 & 7) != 0) {
            throw B.f();
        }
    }

    public static void q0(int i6) {
        if ((i6 & 7) != 0) {
            throw N.g();
        }
    }

    public void A(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 2) {
            int z3 = jVar.z();
            if ((z3 & 3) == 0) {
                int d6 = jVar.d() + z3;
                do {
                    ((U) xVar).add(Integer.valueOf(jVar.n()));
                } while (jVar.d() < d6);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else if (i6 == 5) {
            do {
                ((U) xVar).add(Integer.valueOf(jVar.n()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else {
            throw A.b();
        }
    }

    public void A0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof NB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            NB nb = (NB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    nb.g(jVar.W());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    nb.g(jVar.W());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Long.valueOf(jVar.W()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Long.valueOf(jVar.W()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void B(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2168w;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2168w wVar = (C2168w) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 2) {
                int z6 = jVar.z();
                n0(z6);
                int d6 = jVar.d() + z6;
                do {
                    wVar.c(jVar.n());
                } while (jVar.d() < d6);
            } else if (i6 == 5) {
                do {
                    wVar.c(jVar.n());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 2) {
                int z7 = jVar.z();
                n0(z7);
                int d7 = jVar.d() + z7;
                do {
                    yVar.add(Integer.valueOf(jVar.n()));
                } while (jVar.d() < d7);
            } else if (i7 == 5) {
                do {
                    yVar.add(Integer.valueOf(jVar.n()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else {
                throw B.c();
            }
        }
    }

    public void B0(FB fb, boolean z3) {
        String str;
        int R6;
        if ((this.f7729b & 7) == 2) {
            do {
                C0520j jVar = (C0520j) this.f7732e;
                if (z3) {
                    H0(2);
                    str = jVar.a0();
                } else {
                    H0(2);
                    str = jVar.Z();
                }
                fb.add(str);
                if (!jVar.D()) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == this.f7729b);
            this.f7731d = R6;
            return;
        }
        throw new HB();
    }

    public void C(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof H;
        b bVar = (b) this.f7732e;
        if (z3) {
            H h6 = (H) list;
            int i6 = this.f7729b & 7;
            if (i6 == 2) {
                int D5 = bVar.D();
                o0(D5);
                int i7 = bVar.i() + D5;
                do {
                    h6.c(bVar.r());
                } while (bVar.i() < i7);
            } else if (i6 == 5) {
                do {
                    h6.c(bVar.r());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 2) {
                int D6 = bVar.D();
                o0(D6);
                int i9 = bVar.i() + D6;
                do {
                    list.add(Integer.valueOf(bVar.r()));
                } while (bVar.i() < i9);
            } else if (i8 == 5) {
                do {
                    list.add(Integer.valueOf(bVar.r()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else {
                throw N.d();
            }
        }
    }

    public void C0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof C1986zB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C1986zB zBVar = (C1986zB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    zBVar.g(jVar.S());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    zBVar.g(jVar.S());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Integer.valueOf(jVar.S()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Integer.valueOf(jVar.S()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void D(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 1) {
            do {
                ((U) xVar).add(Long.valueOf(jVar.o()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int z3 = jVar.z();
            if ((z3 & 7) == 0) {
                int d6 = jVar.d() + z3;
                do {
                    ((U) xVar).add(Long.valueOf(jVar.o()));
                } while (jVar.d() < d6);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else {
            throw A.b();
        }
    }

    public void D0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof NB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            NB nb = (NB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    nb.g(jVar.X());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    nb.g(jVar.X());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Long.valueOf(jVar.X()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Long.valueOf(jVar.X()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void E(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof F;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            F f6 = (F) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 1) {
                do {
                    f6.c(jVar.o());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int z6 = jVar.z();
                p0(z6);
                int d6 = jVar.d() + z6;
                do {
                    f6.c(jVar.o());
                } while (jVar.d() < d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 1) {
                do {
                    yVar.add(Long.valueOf(jVar.o()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int z7 = jVar.z();
                p0(z7);
                int d7 = jVar.d() + z7;
                do {
                    yVar.add(Long.valueOf(jVar.o()));
                } while (jVar.d() < d7);
            } else {
                throw B.c();
            }
        }
    }

    public void E0(Object obj, C1066eC eCVar, C1634rB rBVar) {
        int i6 = this.f7730c;
        this.f7730c = ((this.f7729b >>> 3) << 3) | 4;
        try {
            eCVar.i(obj, this, rBVar);
            if (this.f7729b != this.f7730c) {
                throw new IOException("Failed to parse the message.");
            }
        } finally {
            this.f7730c = i6;
        }
    }

    public void F(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof V;
        b bVar = (b) this.f7732e;
        if (z3) {
            V v6 = (V) list;
            int i6 = this.f7729b & 7;
            if (i6 == 1) {
                do {
                    v6.c(bVar.s());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int D5 = bVar.D();
                q0(D5);
                int i7 = bVar.i() + D5;
                do {
                    v6.c(bVar.s());
                } while (bVar.i() < i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 1) {
                do {
                    list.add(Long.valueOf(bVar.s()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int D6 = bVar.D();
                q0(D6);
                int i9 = bVar.i() + D6;
                do {
                    list.add(Long.valueOf(bVar.s()));
                } while (bVar.i() < i9);
            } else {
                throw N.d();
            }
        }
    }

    public void F0(Object obj, C1066eC eCVar, C1634rB rBVar) {
        C0520j jVar = (C0520j) this.f7732e;
        int S5 = jVar.S();
        if (jVar.f7719a < 100) {
            int L6 = jVar.L(S5);
            jVar.f7719a++;
            eCVar.i(obj, this, rBVar);
            jVar.b0();
            jVar.f7719a--;
            jVar.c0(L6);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void G(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 2) {
            int z3 = jVar.z();
            if ((z3 & 3) == 0) {
                int d6 = jVar.d() + z3;
                do {
                    ((U) xVar).add(Float.valueOf(jVar.p()));
                } while (jVar.d() < d6);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else if (i6 == 5) {
            do {
                ((U) xVar).add(Float.valueOf(jVar.p()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else {
            throw A.b();
        }
    }

    public void G0(int i6) {
        if (((C0520j) this.f7732e).K() != i6) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public void H(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof r;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            r rVar = (r) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 2) {
                int z6 = jVar.z();
                n0(z6);
                int d6 = jVar.d() + z6;
                do {
                    rVar.c(jVar.p());
                } while (jVar.d() < d6);
            } else if (i6 == 5) {
                do {
                    rVar.c(jVar.p());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 2) {
                int z7 = jVar.z();
                n0(z7);
                int d7 = jVar.d() + z7;
                do {
                    yVar.add(Float.valueOf(jVar.p()));
                } while (jVar.d() < d7);
            } else if (i7 == 5) {
                do {
                    yVar.add(Float.valueOf(jVar.p()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else {
                throw B.c();
            }
        }
    }

    public void H0(int i6) {
        if ((this.f7729b & 7) != i6) {
            throw new HB();
        }
    }

    public void I(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof C2223z;
        b bVar = (b) this.f7732e;
        if (z3) {
            C2223z zVar = (C2223z) list;
            int i6 = this.f7729b & 7;
            if (i6 == 2) {
                int D5 = bVar.D();
                o0(D5);
                int i7 = bVar.i() + D5;
                do {
                    zVar.c(bVar.t());
                } while (bVar.i() < i7);
            } else if (i6 == 5) {
                do {
                    zVar.c(bVar.t());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 2) {
                int D6 = bVar.D();
                o0(D6);
                int i9 = bVar.i() + D6;
                do {
                    list.add(Float.valueOf(bVar.t()));
                } while (bVar.i() < i9);
            } else if (i8 == 5) {
                do {
                    list.add(Float.valueOf(bVar.t()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else {
                throw N.d();
            }
        }
    }

    public void J(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Integer.valueOf(jVar.q()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Integer.valueOf(jVar.q()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void K(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2168w;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2168w wVar = (C2168w) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    wVar.c(jVar.q());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    wVar.c(jVar.q());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Integer.valueOf(jVar.q()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Integer.valueOf(jVar.q()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public long K0() {
        int i6 = this.f7730c;
        if (i6 != 0) {
            int i7 = this.f7729b;
            long j = ((long[]) this.f7732e)[i7];
            this.f7729b = (i7 + 1) & this.f7731d;
            this.f7730c = i6 - 1;
            return j;
        }
        throw new NoSuchElementException();
    }

    public void L(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof H;
        b bVar = (b) this.f7732e;
        if (z3) {
            H h6 = (H) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    h6.c(bVar.u());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    h6.c(bVar.u());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.u()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Integer.valueOf(bVar.u()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public int L0() {
        int i6 = this.f7731d;
        if (i6 != 0) {
            this.f7729b = i6;
            this.f7731d = 0;
        } else {
            i6 = ((C0520j) this.f7732e).R();
            this.f7729b = i6;
        }
        if (i6 == 0 || i6 == this.f7730c) {
            return Integer.MAX_VALUE;
        }
        return i6 >>> 3;
    }

    public void M(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Long.valueOf(jVar.r()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Long.valueOf(jVar.r()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void M0(FB fb) {
        int R6;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                fb.add(Boolean.valueOf(jVar.E()));
                if (!jVar.D()) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == this.f7729b);
            this.f7731d = R6;
        } else if (i6 == 2) {
            int K4 = jVar.K() + jVar.S();
            do {
                fb.add(Boolean.valueOf(jVar.E()));
            } while (jVar.K() < K4);
            G0(K4);
        } else {
            throw new HB();
        }
    }

    public void N(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof F;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            F f6 = (F) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    f6.c(jVar.r());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    f6.c(jVar.r());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Long.valueOf(jVar.r()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Long.valueOf(jVar.r()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void N0(FB fb) {
        int R6;
        if ((this.f7729b & 7) == 2) {
            do {
                H0(2);
                C0520j jVar = (C0520j) this.f7732e;
                fb.add(jVar.Y());
                if (!jVar.D()) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == this.f7729b);
            this.f7731d = R6;
            return;
        }
        throw new HB();
    }

    public void O(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof V;
        b bVar = (b) this.f7732e;
        if (z3) {
            V v6 = (V) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    v6.c(bVar.v());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    v6.c(bVar.v());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Long.valueOf(bVar.v()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Long.valueOf(bVar.v()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void O0(FB fb) {
        int R6;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 1) {
            do {
                fb.add(Double.valueOf(jVar.I()));
                if (!jVar.D()) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == this.f7729b);
            this.f7731d = R6;
        } else if (i6 == 2) {
            int S5 = jVar.S();
            J0(S5);
            int K4 = jVar.K() + S5;
            do {
                fb.add(Double.valueOf(jVar.I()));
            } while (jVar.K() < K4);
        } else {
            throw new HB();
        }
    }

    public void P(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 2) {
            int z3 = jVar.z();
            if ((z3 & 3) == 0) {
                int d6 = jVar.d() + z3;
                do {
                    ((U) xVar).add(Integer.valueOf(jVar.s()));
                } while (jVar.d() < d6);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else if (i6 == 5) {
            do {
                ((U) xVar).add(Integer.valueOf(jVar.s()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else {
            throw A.b();
        }
    }

    public void P0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof C1986zB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C1986zB zBVar = (C1986zB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    zBVar.g(jVar.M());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    zBVar.g(jVar.M());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Integer.valueOf(jVar.M()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Integer.valueOf(jVar.M()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void Q(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2168w;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2168w wVar = (C2168w) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 2) {
                int z6 = jVar.z();
                n0(z6);
                int d6 = jVar.d() + z6;
                do {
                    wVar.c(jVar.s());
                } while (jVar.d() < d6);
            } else if (i6 == 5) {
                do {
                    wVar.c(jVar.s());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 2) {
                int z7 = jVar.z();
                n0(z7);
                int d7 = jVar.d() + z7;
                do {
                    yVar.add(Integer.valueOf(jVar.s()));
                } while (jVar.d() < d7);
            } else if (i7 == 5) {
                do {
                    yVar.add(Integer.valueOf(jVar.s()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else {
                throw B.c();
            }
        }
    }

    public void Q0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof C1986zB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C1986zB zBVar = (C1986zB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 2) {
                int S5 = jVar.S();
                I0(S5);
                int K4 = jVar.K() + S5;
                do {
                    zBVar.g(jVar.N());
                } while (jVar.K() < K4);
                return;
            } else if (i7 == 5) {
                do {
                    zBVar.g(jVar.N());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 2) {
                int S6 = jVar.S();
                I0(S6);
                int K6 = jVar.K() + S6;
                do {
                    fb.add(Integer.valueOf(jVar.N()));
                } while (jVar.K() < K6);
                return;
            } else if (i8 == 5) {
                do {
                    fb.add(Integer.valueOf(jVar.N()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void R(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof H;
        b bVar = (b) this.f7732e;
        if (z3) {
            H h6 = (H) list;
            int i6 = this.f7729b & 7;
            if (i6 == 2) {
                int D5 = bVar.D();
                o0(D5);
                int i7 = bVar.i() + D5;
                do {
                    h6.c(bVar.w());
                } while (bVar.i() < i7);
            } else if (i6 == 5) {
                do {
                    h6.c(bVar.w());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 2) {
                int D6 = bVar.D();
                o0(D6);
                int i9 = bVar.i() + D6;
                do {
                    list.add(Integer.valueOf(bVar.w()));
                } while (bVar.i() < i9);
            } else if (i8 == 5) {
                do {
                    list.add(Integer.valueOf(bVar.w()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else {
                throw N.d();
            }
        }
    }

    public void S(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 1) {
            do {
                ((U) xVar).add(Long.valueOf(jVar.t()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int z3 = jVar.z();
            if ((z3 & 7) == 0) {
                int d6 = jVar.d() + z3;
                do {
                    ((U) xVar).add(Long.valueOf(jVar.t()));
                } while (jVar.d() < d6);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else {
            throw A.b();
        }
    }

    public void T(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof F;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            F f6 = (F) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 1) {
                do {
                    f6.c(jVar.t());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int z6 = jVar.z();
                p0(z6);
                int d6 = jVar.d() + z6;
                do {
                    f6.c(jVar.t());
                } while (jVar.d() < d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 1) {
                do {
                    yVar.add(Long.valueOf(jVar.t()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int z7 = jVar.z();
                p0(z7);
                int d7 = jVar.d() + z7;
                do {
                    yVar.add(Long.valueOf(jVar.t()));
                } while (jVar.d() < d7);
            } else {
                throw B.c();
            }
        }
    }

    public void U(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof V;
        b bVar = (b) this.f7732e;
        if (z3) {
            V v6 = (V) list;
            int i6 = this.f7729b & 7;
            if (i6 == 1) {
                do {
                    v6.c(bVar.x());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int D5 = bVar.D();
                q0(D5);
                int i7 = bVar.i() + D5;
                do {
                    v6.c(bVar.x());
                } while (bVar.i() < i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 1) {
                do {
                    list.add(Long.valueOf(bVar.x()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int D6 = bVar.D();
                q0(D6);
                int i9 = bVar.i() + D6;
                do {
                    list.add(Long.valueOf(bVar.x()));
                } while (bVar.i() < i9);
            } else {
                throw N.d();
            }
        }
    }

    public void V(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Integer.valueOf(jVar.u()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Integer.valueOf(jVar.u()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void W(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2168w;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2168w wVar = (C2168w) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    wVar.c(jVar.u());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    wVar.c(jVar.u());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Integer.valueOf(jVar.u()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Integer.valueOf(jVar.u()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void X(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof H;
        b bVar = (b) this.f7732e;
        if (z3) {
            H h6 = (H) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    h6.c(bVar.y());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    h6.c(bVar.y());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.y()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Integer.valueOf(bVar.y()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void Y(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Long.valueOf(jVar.v()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Long.valueOf(jVar.v()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void Z(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof F;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            F f6 = (F) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    f6.c(jVar.v());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    f6.c(jVar.v());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Long.valueOf(jVar.v()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Long.valueOf(jVar.v()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void a(int i6) {
        int[] iArr = (int[]) this.f7732e;
        int i7 = this.f7730c;
        iArr[i7] = i6;
        int i8 = this.f7731d & (i7 + 1);
        this.f7730c = i8;
        int i9 = this.f7729b;
        if (i8 == i9) {
            int length = iArr.length;
            int i10 = length - i9;
            int i11 = length << 1;
            if (i11 >= 0) {
                int[] iArr2 = new int[i11];
                j.A(0, i9, length, iArr, iArr2);
                j.A(i10, 0, this.f7729b, (int[]) this.f7732e, iArr2);
                this.f7732e = iArr2;
                this.f7729b = 0;
                this.f7730c = length;
                this.f7731d = i11 - 1;
                return;
            }
            throw new RuntimeException("Max array capacity exceeded");
        }
    }

    public void a0(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof V;
        b bVar = (b) this.f7732e;
        if (z3) {
            V v6 = (V) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    v6.c(bVar.z());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    v6.c(bVar.z());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Long.valueOf(bVar.z()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Long.valueOf(bVar.z()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void b(i iVar) {
        Object[] objArr = (Object[]) this.f7732e;
        int i6 = this.f7730c;
        objArr[i6] = iVar;
        int i7 = this.f7731d & (i6 + 1);
        this.f7730c = i7;
        int i8 = this.f7729b;
        if (i7 == i8) {
            int length = objArr.length;
            int i9 = length - i8;
            int i10 = length << 1;
            if (i10 >= 0) {
                Object[] objArr2 = new Object[i10];
                j.B(0, i8, length, objArr, objArr2);
                j.B(i9, 0, this.f7729b, (Object[]) this.f7732e, objArr2);
                this.f7732e = objArr2;
                this.f7729b = 0;
                this.f7730c = length;
                this.f7731d = i10 - 1;
                return;
            }
            throw new RuntimeException("Max array capacity exceeded");
        }
    }

    public void b0(C0533x xVar, boolean z3) {
        String str;
        int y2;
        if ((this.f7729b & 7) == 2) {
            do {
                C0520j jVar = (C0520j) this.f7732e;
                if (z3) {
                    l0(2);
                    str = jVar.x();
                } else {
                    l0(2);
                    str = jVar.w();
                }
                ((U) xVar).add(str);
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
            return;
        }
        throw A.b();
    }

    public int c() {
        switch (this.f7728a) {
            case 0:
                int i6 = this.f7731d;
                if (i6 != 0) {
                    this.f7729b = i6;
                    this.f7731d = 0;
                } else {
                    this.f7729b = ((C0520j) this.f7732e).y();
                }
                int i7 = this.f7729b;
                if (i7 == 0 || i7 == this.f7730c) {
                    return Integer.MAX_VALUE;
                }
                return i7 >>> 3;
            case 3:
                int i8 = this.f7731d;
                if (i8 != 0) {
                    this.f7729b = i8;
                    this.f7731d = 0;
                } else {
                    this.f7729b = ((C0520j) this.f7732e).y();
                }
                int i9 = this.f7729b;
                if (i9 == 0 || i9 == this.f7730c) {
                    return Integer.MAX_VALUE;
                }
                return i9 >>> 3;
            default:
                int i10 = this.f7731d;
                if (i10 != 0) {
                    this.f7729b = i10;
                    this.f7731d = 0;
                } else {
                    this.f7729b = ((b) this.f7732e).C();
                }
                int i11 = this.f7729b;
                if (i11 == 0 || i11 == this.f7730c) {
                    return Integer.MAX_VALUE;
                }
                return i11 >>> 3;
        }
    }

    public void c0(C2170y yVar, boolean z3) {
        String str;
        int y2;
        if ((this.f7729b & 7) == 2) {
            do {
                C0520j jVar = (C0520j) this.f7732e;
                if (z3) {
                    l0(2);
                    str = jVar.x();
                } else {
                    l0(2);
                    str = jVar.w();
                }
                yVar.add(str);
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
            return;
        }
        throw B.c();
    }

    public void d(Object obj, W w6, C0525o oVar) {
        int i6 = this.f7730c;
        this.f7730c = ((this.f7729b >>> 3) << 3) | 4;
        try {
            w6.h(obj, this, oVar);
            if (this.f7729b != this.f7730c) {
                throw new IOException("Failed to parse the message.");
            }
        } finally {
            this.f7730c = i6;
        }
    }

    public void d0(List list, boolean z3) {
        String str;
        int C6;
        int C7;
        if ((this.f7729b & 7) == 2) {
            boolean z6 = list instanceof Q;
            b bVar = (b) this.f7732e;
            if (!z6 || z3) {
                do {
                    if (z3) {
                        l0(2);
                        str = bVar.B();
                    } else {
                        l0(2);
                        str = bVar.A();
                    }
                    list.add(str);
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
                return;
            }
            Q q6 = (Q) list;
            do {
                q6.d(o());
                if (!bVar.j()) {
                    C7 = bVar.C();
                } else {
                    return;
                }
            } while (C7 == this.f7729b);
            this.f7731d = C7;
            return;
        }
        throw N.d();
    }

    public void e(Object obj, X x6, C2160n nVar) {
        int i6 = this.f7730c;
        this.f7730c = ((this.f7729b >>> 3) << 3) | 4;
        try {
            x6.j(obj, this, nVar);
            if (this.f7729b != this.f7730c) {
                throw B.f();
            }
        } finally {
            this.f7730c = i6;
        }
    }

    public void e0(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Integer.valueOf(jVar.z()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Integer.valueOf(jVar.z()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void f(Object obj, C2213r0 r0Var, C2218u uVar) {
        int i6 = this.f7730c;
        this.f7730c = ((this.f7729b >>> 3) << 3) | 4;
        try {
            r0Var.j(obj, this, uVar);
            if (this.f7729b != this.f7730c) {
                throw N.g();
            }
        } finally {
            this.f7730c = i6;
        }
    }

    public void f0(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2168w;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2168w wVar = (C2168w) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    wVar.c(jVar.z());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    wVar.c(jVar.z());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Integer.valueOf(jVar.z()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Integer.valueOf(jVar.z()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void g(Object obj, W w6, C0525o oVar) {
        C0520j jVar = (C0520j) this.f7732e;
        int z3 = jVar.z();
        if (jVar.f7719a < 100) {
            int h6 = jVar.h(z3);
            jVar.f7719a++;
            w6.h(obj, this, oVar);
            jVar.a(0);
            jVar.f7719a--;
            jVar.g(h6);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void g0(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof H;
        b bVar = (b) this.f7732e;
        if (z3) {
            H h6 = (H) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    h6.c(bVar.D());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    h6.c(bVar.D());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.D()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Integer.valueOf(bVar.D()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void h(Object obj, X x6, C2160n nVar) {
        C0520j jVar = (C0520j) this.f7732e;
        int z3 = jVar.z();
        if (jVar.f7719a + 0 < 100) {
            int h6 = jVar.h(z3);
            jVar.f7719a++;
            x6.j(obj, this, nVar);
            jVar.a(0);
            jVar.f7719a--;
            jVar.g(h6);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void h0(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Long.valueOf(jVar.A()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Long.valueOf(jVar.A()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void i(Object obj, C2213r0 r0Var, C2218u uVar) {
        b bVar = (b) this.f7732e;
        int D5 = bVar.D();
        if (bVar.f1454r < bVar.f1455s) {
            int m6 = bVar.m(D5);
            bVar.f1454r++;
            r0Var.j(obj, this, uVar);
            bVar.c(0);
            bVar.f1454r--;
            bVar.l(m6);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void i0(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof F;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            F f6 = (F) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    f6.c(jVar.A());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    f6.c(jVar.A());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Long.valueOf(jVar.A()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Long.valueOf(jVar.A()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void j(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Boolean.valueOf(jVar.i()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Boolean.valueOf(jVar.i()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void j0(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof V;
        b bVar = (b) this.f7732e;
        if (z3) {
            V v6 = (V) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    v6.c(bVar.E());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    v6.c(bVar.E());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Long.valueOf(bVar.E()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Long.valueOf(bVar.E()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void k(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2150d;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2150d dVar = (C2150d) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    dVar.c(jVar.i());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    dVar.c(jVar.i());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Boolean.valueOf(jVar.i()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Boolean.valueOf(jVar.i()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void k0(int i6) {
        switch (this.f7728a) {
            case 0:
                if (((C0520j) this.f7732e).d() != i6) {
                    throw A.e();
                }
                return;
            case 3:
                if (((C0520j) this.f7732e).d() != i6) {
                    throw B.g();
                }
                return;
            default:
                if (((b) this.f7732e).i() != i6) {
                    throw N.h();
                }
                return;
        }
    }

    public void l(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof C2189f;
        b bVar = (b) this.f7732e;
        if (z3) {
            C2189f fVar = (C2189f) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    fVar.c(bVar.n());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    fVar.c(bVar.n());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Boolean.valueOf(bVar.n()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Boolean.valueOf(bVar.n()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void l0(int i6) {
        switch (this.f7728a) {
            case 0:
                if ((this.f7729b & 7) != i6) {
                    throw A.b();
                }
                return;
            case 3:
                if ((this.f7729b & 7) != i6) {
                    throw B.c();
                }
                return;
            default:
                if ((this.f7729b & 7) != i6) {
                    throw N.d();
                }
                return;
        }
    }

    public C0517g m() {
        l0(2);
        return ((C0520j) this.f7732e).j();
    }

    public boolean m0() {
        int i6;
        int i7;
        switch (this.f7728a) {
            case 0:
                C0520j jVar = (C0520j) this.f7732e;
                if (jVar.e() || (i6 = this.f7729b) == this.f7730c) {
                    return false;
                }
                return jVar.B(i6);
            default:
                b bVar = (b) this.f7732e;
                if (bVar.j() || (i7 = this.f7729b) == this.f7730c) {
                    return false;
                }
                return bVar.F(i7);
        }
    }

    public C2154h n() {
        l0(2);
        return ((C0520j) this.f7732e).k();
    }

    public C2201l o() {
        l0(2);
        return ((b) this.f7732e).o();
    }

    public void p(C0533x xVar) {
        int y2;
        if ((this.f7729b & 7) == 2) {
            do {
                ((U) xVar).add(m());
                C0520j jVar = (C0520j) this.f7732e;
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
            return;
        }
        throw A.b();
    }

    public void q(C2170y yVar) {
        int y2;
        if ((this.f7729b & 7) == 2) {
            do {
                yVar.add(n());
                C0520j jVar = (C0520j) this.f7732e;
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
            return;
        }
        throw B.c();
    }

    public void r(List list) {
        int C6;
        if ((this.f7729b & 7) == 2) {
            do {
                list.add(o());
                b bVar = (b) this.f7732e;
                if (!bVar.j()) {
                    C6 = bVar.C();
                } else {
                    return;
                }
            } while (C6 == this.f7729b);
            this.f7731d = C6;
            return;
        }
        throw N.d();
    }

    public void r0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof NB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            NB nb = (NB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 1) {
                do {
                    nb.g(jVar.T());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int S5 = jVar.S();
                J0(S5);
                int K4 = jVar.K() + S5;
                do {
                    nb.g(jVar.T());
                } while (jVar.K() < K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 1) {
                do {
                    fb.add(Long.valueOf(jVar.T()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int S6 = jVar.S();
                J0(S6);
                int K6 = jVar.K() + S6;
                do {
                    fb.add(Long.valueOf(jVar.T()));
                } while (jVar.K() < K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void s(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 1) {
            do {
                ((U) xVar).add(Double.valueOf(jVar.l()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int z3 = jVar.z();
            if ((z3 & 7) == 0) {
                int d6 = jVar.d() + z3;
                do {
                    ((U) xVar).add(Double.valueOf(jVar.l()));
                } while (jVar.d() < d6);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else {
            throw A.b();
        }
    }

    public void s0(FB fb) {
        int R6;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 2) {
            int S5 = jVar.S();
            I0(S5);
            int K4 = jVar.K() + S5;
            do {
                fb.add(Float.valueOf(jVar.J()));
            } while (jVar.K() < K4);
        } else if (i6 == 5) {
            do {
                fb.add(Float.valueOf(jVar.J()));
                if (!jVar.D()) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == this.f7729b);
            this.f7731d = R6;
        } else {
            throw new HB();
        }
    }

    public void t(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2158l;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2158l lVar = (C2158l) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 1) {
                do {
                    lVar.c(jVar.l());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int z6 = jVar.z();
                p0(z6);
                int d6 = jVar.d() + z6;
                do {
                    lVar.c(jVar.l());
                } while (jVar.d() < d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 1) {
                do {
                    yVar.add(Double.valueOf(jVar.l()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int z7 = jVar.z();
                p0(z7);
                int d7 = jVar.d() + z7;
                do {
                    yVar.add(Double.valueOf(jVar.l()));
                } while (jVar.d() < d7);
            } else {
                throw B.c();
            }
        }
    }

    public void t0(FB fb, C1066eC eCVar, C1634rB rBVar) {
        int R6;
        int i6 = this.f7729b;
        if ((i6 & 7) == 3) {
            do {
                C1942yB b6 = eCVar.b();
                E0(b6, eCVar, rBVar);
                eCVar.a(b6);
                fb.add(b6);
                C0520j jVar = (C0520j) this.f7732e;
                if (!jVar.D() && this.f7731d == 0) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == i6);
            this.f7731d = R6;
            return;
        }
        throw new HB();
    }

    public void u(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof C2214s;
        b bVar = (b) this.f7732e;
        if (z3) {
            C2214s sVar = (C2214s) list;
            int i6 = this.f7729b & 7;
            if (i6 == 1) {
                do {
                    sVar.c(bVar.p());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int D5 = bVar.D();
                q0(D5);
                int i7 = bVar.i() + D5;
                do {
                    sVar.c(bVar.p());
                } while (bVar.i() < i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 1) {
                do {
                    list.add(Double.valueOf(bVar.p()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int D6 = bVar.D();
                q0(D6);
                int i9 = bVar.i() + D6;
                do {
                    list.add(Double.valueOf(bVar.p()));
                } while (bVar.i() < i9);
            } else {
                throw N.d();
            }
        }
    }

    public void u0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof C1986zB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C1986zB zBVar = (C1986zB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    zBVar.g(jVar.O());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    zBVar.g(jVar.O());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Integer.valueOf(jVar.O()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Integer.valueOf(jVar.O()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void v(C0533x xVar) {
        int y2;
        int i6 = this.f7729b & 7;
        C0520j jVar = (C0520j) this.f7732e;
        if (i6 == 0) {
            do {
                ((U) xVar).add(Integer.valueOf(jVar.m()));
                if (!jVar.e()) {
                    y2 = jVar.y();
                } else {
                    return;
                }
            } while (y2 == this.f7729b);
            this.f7731d = y2;
        } else if (i6 == 2) {
            int d6 = jVar.d() + jVar.z();
            do {
                ((U) xVar).add(Integer.valueOf(jVar.m()));
            } while (jVar.d() < d6);
            k0(d6);
        } else {
            throw A.b();
        }
    }

    public void v0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof NB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            NB nb = (NB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    nb.g(jVar.U());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    nb.g(jVar.U());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Long.valueOf(jVar.U()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Long.valueOf(jVar.U()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public void w(C2170y yVar) {
        int y2;
        int y6;
        boolean z3 = yVar instanceof C2168w;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C2168w wVar = (C2168w) yVar;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    wVar.c(jVar.m());
                    if (!jVar.e()) {
                        y6 = jVar.y();
                    } else {
                        return;
                    }
                } while (y6 == this.f7729b);
                this.f7731d = y6;
            } else if (i6 == 2) {
                int d6 = jVar.d() + jVar.z();
                do {
                    wVar.c(jVar.m());
                } while (jVar.d() < d6);
                k0(d6);
            } else {
                throw B.c();
            }
        } else {
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    yVar.add(Integer.valueOf(jVar.m()));
                    if (!jVar.e()) {
                        y2 = jVar.y();
                    } else {
                        return;
                    }
                } while (y2 == this.f7729b);
                this.f7731d = y2;
            } else if (i7 == 2) {
                int d7 = jVar.d() + jVar.z();
                do {
                    yVar.add(Integer.valueOf(jVar.m()));
                } while (jVar.d() < d7);
                k0(d7);
            } else {
                throw B.c();
            }
        }
    }

    public void w0(FB fb, C1066eC eCVar, C1634rB rBVar) {
        int R6;
        int i6 = this.f7729b;
        if ((i6 & 7) == 2) {
            do {
                C1942yB b6 = eCVar.b();
                F0(b6, eCVar, rBVar);
                eCVar.a(b6);
                fb.add(b6);
                C0520j jVar = (C0520j) this.f7732e;
                if (!jVar.D() && this.f7731d == 0) {
                    R6 = jVar.R();
                } else {
                    return;
                }
            } while (R6 == i6);
            this.f7731d = R6;
            return;
        }
        throw new HB();
    }

    public void x(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof H;
        b bVar = (b) this.f7732e;
        if (z3) {
            H h6 = (H) list;
            int i6 = this.f7729b & 7;
            if (i6 == 0) {
                do {
                    h6.c(bVar.q());
                    if (!bVar.j()) {
                        C7 = bVar.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7729b);
                this.f7731d = C7;
            } else if (i6 == 2) {
                int i7 = bVar.i() + bVar.D();
                do {
                    h6.c(bVar.q());
                } while (bVar.i() < i7);
                k0(i7);
            } else {
                throw N.d();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.q()));
                    if (!bVar.j()) {
                        C6 = bVar.C();
                    } else {
                        return;
                    }
                } while (C6 == this.f7729b);
                this.f7731d = C6;
            } else if (i8 == 2) {
                int i9 = bVar.i() + bVar.D();
                do {
                    list.add(Integer.valueOf(bVar.q()));
                } while (bVar.i() < i9);
                k0(i9);
            } else {
                throw N.d();
            }
        }
    }

    public void x0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof C1986zB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C1986zB zBVar = (C1986zB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 2) {
                int S5 = jVar.S();
                I0(S5);
                int K4 = jVar.K() + S5;
                do {
                    zBVar.g(jVar.P());
                } while (jVar.K() < K4);
                return;
            } else if (i7 == 5) {
                do {
                    zBVar.g(jVar.P());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 2) {
                int S6 = jVar.S();
                I0(S6);
                int K6 = jVar.K() + S6;
                do {
                    fb.add(Integer.valueOf(jVar.P()));
                } while (jVar.K() < K6);
                return;
            } else if (i8 == 5) {
                do {
                    fb.add(Integer.valueOf(jVar.P()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public Object y(r0 r0Var, Class cls, C0525o oVar) {
        int ordinal = r0Var.ordinal();
        C0520j jVar = (C0520j) this.f7732e;
        switch (ordinal) {
            case 0:
                l0(1);
                return Double.valueOf(jVar.l());
            case 1:
                l0(5);
                return Float.valueOf(jVar.p());
            case 2:
                l0(0);
                return Long.valueOf(jVar.r());
            case 3:
                l0(0);
                return Long.valueOf(jVar.A());
            case 4:
                l0(0);
                return Integer.valueOf(jVar.q());
            case 5:
                l0(1);
                return Long.valueOf(jVar.o());
            case 6:
                l0(5);
                return Integer.valueOf(jVar.n());
            case 7:
                l0(0);
                return Boolean.valueOf(jVar.i());
            case 8:
                l0(2);
                return jVar.x();
            case 10:
                l0(2);
                W a6 = T.f7654c.a(cls);
                C0532w d6 = a6.d();
                g(d6, a6, oVar);
                a6.b(d6);
                return d6;
            case 11:
                return m();
            case 12:
                l0(0);
                return Integer.valueOf(jVar.z());
            case 13:
                l0(0);
                return Integer.valueOf(jVar.m());
            case 14:
                l0(5);
                return Integer.valueOf(jVar.s());
            case 15:
                l0(1);
                return Long.valueOf(jVar.t());
            case 16:
                l0(0);
                return Integer.valueOf(jVar.u());
            case 17:
                l0(0);
                return Long.valueOf(jVar.v());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public void y0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof NB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            NB nb = (NB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 1) {
                do {
                    nb.g(jVar.V());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int S5 = jVar.S();
                J0(S5);
                int K4 = jVar.K() + S5;
                do {
                    nb.g(jVar.V());
                } while (jVar.K() < K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 1) {
                do {
                    fb.add(Long.valueOf(jVar.V()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int S6 = jVar.S();
                J0(S6);
                int K6 = jVar.K() + S6;
                do {
                    fb.add(Long.valueOf(jVar.V()));
                } while (jVar.K() < K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public Object z(S0 s02, Class cls, C2218u uVar) {
        int ordinal = s02.ordinal();
        b bVar = (b) this.f7732e;
        switch (ordinal) {
            case 0:
                l0(1);
                return Double.valueOf(bVar.p());
            case 1:
                l0(5);
                return Float.valueOf(bVar.t());
            case 2:
                l0(0);
                return Long.valueOf(bVar.v());
            case 3:
                l0(0);
                return Long.valueOf(bVar.E());
            case 4:
                l0(0);
                return Integer.valueOf(bVar.u());
            case 5:
                l0(1);
                return Long.valueOf(bVar.s());
            case 6:
                l0(5);
                return Integer.valueOf(bVar.r());
            case 7:
                l0(0);
                return Boolean.valueOf(bVar.n());
            case 8:
                l0(2);
                return bVar.B();
            case 10:
                l0(2);
                C2213r0 a6 = C2204m0.f19069c.a(cls);
                D d6 = a6.d();
                i(d6, a6, uVar);
                a6.b(d6);
                return d6;
            case 11:
                return o();
            case 12:
                l0(0);
                return Integer.valueOf(bVar.D());
            case 13:
                l0(0);
                return Integer.valueOf(bVar.q());
            case 14:
                l0(5);
                return Integer.valueOf(bVar.w());
            case 15:
                l0(1);
                return Long.valueOf(bVar.x());
            case 16:
                l0(0);
                return Integer.valueOf(bVar.y());
            case 17:
                l0(0);
                return Long.valueOf(bVar.z());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public void z0(FB fb) {
        int i6;
        int R6;
        boolean z3 = fb instanceof C1986zB;
        C0520j jVar = (C0520j) this.f7732e;
        if (z3) {
            C1986zB zBVar = (C1986zB) fb;
            int i7 = this.f7729b & 7;
            if (i7 == 0) {
                do {
                    zBVar.g(jVar.Q());
                    if (!jVar.D()) {
                        i6 = jVar.R();
                    } else {
                        return;
                    }
                } while (i6 == this.f7729b);
            } else if (i7 == 2) {
                int K4 = jVar.K() + jVar.S();
                do {
                    zBVar.g(jVar.Q());
                } while (jVar.K() < K4);
                G0(K4);
                return;
            } else {
                throw new HB();
            }
        } else {
            int i8 = this.f7729b & 7;
            if (i8 == 0) {
                do {
                    fb.add(Integer.valueOf(jVar.Q()));
                    if (!jVar.D()) {
                        R6 = jVar.R();
                    } else {
                        return;
                    }
                } while (R6 == this.f7729b);
                i6 = R6;
            } else if (i8 == 2) {
                int K6 = jVar.K() + jVar.S();
                do {
                    fb.add(Integer.valueOf(jVar.Q()));
                } while (jVar.K() < K6);
                G0(K6);
                return;
            } else {
                throw new HB();
            }
        }
        this.f7731d = i6;
    }

    public C0521k(C0520j jVar, byte b6) {
        this.f7728a = 2;
        this.f7731d = 0;
        Charset charset = GB.f9722a;
        if (jVar != null) {
            this.f7732e = jVar;
            jVar.f7720b = this;
            return;
        }
        throw new NullPointerException("input");
    }

    public C0521k() {
        this.f7728a = 6;
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f7731d = highestOneBit - 1;
        this.f7732e = new int[highestOneBit];
    }

    public C0521k(b bVar) {
        this.f7728a = 4;
        this.f7731d = 0;
        L.a("input", bVar);
        this.f7732e = bVar;
        bVar.f1456t = this;
    }

    public C0521k(C0520j jVar) {
        this.f7728a = 0;
        this.f7731d = 0;
        Charset charset = C0534y.f7775a;
        this.f7732e = jVar;
        jVar.f7720b = this;
    }

    public C0521k(C0520j jVar, char c2) {
        this.f7728a = 3;
        this.f7731d = 0;
        C2171z.a("input", jVar);
        this.f7732e = jVar;
        jVar.f7720b = this;
    }
}
