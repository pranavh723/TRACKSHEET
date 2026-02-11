package B2;

import H5.m;
import M4.C0184g;
import M4.k0;
import O4.C0306s;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: B2.z  reason: case insensitive filesystem */
public final class C0087z implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1387r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final long f1388s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f1389t;

    public C0087z(A a6, long j) {
        this.f1388s = j;
        Objects.requireNonNull(a6);
        this.f1389t = a6;
    }

    public final void run() {
        double d6;
        switch (this.f1387r) {
            case 0:
                ((A) this.f1389t).x(this.f1388s);
                return;
            case 1:
                C0068s1 s1Var = (C0068s1) this.f1389t;
                A a6 = ((C0088z0) s1Var.f768s).E;
                C0088z0.i(a6);
                a6.u(this.f1388s);
                s1Var.f1319w = null;
                return;
            default:
                m mVar = new m(1);
                C0306s sVar = (C0306s) this.f1389t;
                sVar.j.e(mVar);
                long j = this.f1388s;
                long abs = Math.abs(j);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                long nanos = abs / timeUnit.toNanos(1);
                long abs2 = Math.abs(j) % timeUnit.toNanos(1);
                StringBuilder sb = new StringBuilder("deadline exceeded after ");
                if (j < 0) {
                    sb.append('-');
                }
                sb.append(nanos);
                Locale locale = Locale.US;
                sb.append(String.format(locale, ".%09d", new Object[]{Long.valueOf(abs2)}));
                sb.append("s. ");
                Long l5 = (Long) sVar.f4255i.a(C0184g.f3135a);
                if (l5 == null) {
                    d6 = 0.0d;
                } else {
                    d6 = ((double) l5.longValue()) / C0306s.f4246r;
                }
                sb.append(String.format(locale, "Name resolution delay %.9f seconds. ", new Object[]{Double.valueOf(d6)}));
                sb.append(mVar);
                sVar.j.h(k0.f3174h.a(sb.toString()));
                return;
        }
    }

    public C0087z(C0068s1 s1Var, long j) {
        this.f1388s = j;
        Objects.requireNonNull(s1Var);
        this.f1389t = s1Var;
    }

    public C0087z(C0306s sVar, long j) {
        this.f1389t = sVar;
        this.f1388s = j;
    }
}
