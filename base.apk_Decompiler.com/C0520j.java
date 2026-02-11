package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.ads.C1197hB;
import com.google.android.gms.internal.ads.C1327kB;
import com.google.android.gms.internal.ads.IB;
import com.google.crypto.tink.shaded.protobuf.B;
import com.google.crypto.tink.shaded.protobuf.C2153g;
import com.google.crypto.tink.shaded.protobuf.C2155i;
import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.j  reason: case insensitive filesystem */
public abstract class C0520j {

    /* renamed from: a  reason: collision with root package name */
    public int f7719a;

    /* renamed from: b  reason: collision with root package name */
    public Object f7720b;

    public static int F(int i6) {
        return (i6 >>> 1) ^ (-(i6 & 1));
    }

    public static long G(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static C1327kB H(byte[] bArr, int i6, int i7) {
        C1327kB kBVar = new C1327kB(bArr, i6, i7);
        try {
            kBVar.L(i7);
            return kBVar;
        } catch (IB e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public static int b(int i6) {
        return (-(i6 & 1)) ^ (i6 >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static C2155i f(byte[] bArr, int i6, int i7, boolean z3) {
        C2155i iVar = new C2155i(bArr, i6, i7, z3);
        try {
            iVar.h(i7);
            return iVar;
        } catch (B e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public abstract long A();

    public abstract boolean B(int i6);

    public void C() {
        int y2;
        do {
            y2 = y();
            if (y2 != 0) {
                int i6 = this.f7719a;
                if (i6 < 100) {
                    this.f7719a = i6 + 1;
                    this.f7719a--;
                } else {
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
            } else {
                return;
            }
        } while (B(y2));
    }

    public abstract boolean D();

    public abstract boolean E();

    public abstract double I();

    public abstract float J();

    public abstract int K();

    public abstract int L(int i6);

    public abstract int M();

    public abstract int N();

    public abstract int O();

    public abstract int P();

    public abstract int Q();

    public abstract int R();

    public abstract int S();

    public abstract long T();

    public abstract long U();

    public abstract long V();

    public abstract long W();

    public abstract long X();

    public abstract C1197hB Y();

    public abstract String Z();

    public abstract void a(int i6);

    public abstract String a0();

    public abstract void b0();

    public abstract void c0(int i6);

    public abstract int d();

    public abstract boolean e();

    public abstract void g(int i6);

    public abstract int h(int i6);

    public abstract boolean i();

    public abstract C0517g j();

    public abstract C2153g k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public abstract int s();

    public abstract long t();

    public abstract int u();

    public abstract long v();

    public abstract String w();

    public abstract String x();

    public abstract int y();

    public abstract int z();
}
