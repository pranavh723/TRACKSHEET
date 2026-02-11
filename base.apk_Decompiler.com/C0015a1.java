package B2;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: B2.a1  reason: case insensitive filesystem */
public final class C0015a1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f964r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f965s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f966t;

    public /* synthetic */ C0015a1(C0033g1 g1Var, AtomicReference atomicReference, int i6, boolean z3) {
        this.f964r = i6;
        this.f966t = g1Var;
        this.f965s = atomicReference;
    }

    private final void a() {
        AtomicReference atomicReference = this.f965s;
        synchronized (atomicReference) {
            try {
                C0088z0 z0Var = (C0088z0) this.f966t.f768s;
                atomicReference.set(Double.valueOf(z0Var.f1412u.A(z0Var.q().x(), H.f707e0)));
                this.f965s.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void run() {
        switch (this.f964r) {
            case 0:
                AtomicReference atomicReference = this.f965s;
                synchronized (atomicReference) {
                    try {
                        C0088z0 z0Var = (C0088z0) this.f966t.f768s;
                        atomicReference.set(Boolean.valueOf(z0Var.f1412u.B(z0Var.q().x(), H.f695a0)));
                        this.f965s.notify();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.f965s;
                synchronized (atomicReference2) {
                    try {
                        C0088z0 z0Var2 = (C0088z0) this.f966t.f768s;
                        atomicReference2.set(z0Var2.f1412u.x(z0Var2.q().x(), H.f698b0));
                        this.f965s.notify();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 2:
                AtomicReference atomicReference3 = this.f965s;
                synchronized (atomicReference3) {
                    try {
                        C0088z0 z0Var3 = (C0088z0) this.f966t.f768s;
                        atomicReference3.set(Long.valueOf(z0Var3.f1412u.y(z0Var3.q().x(), H.f701c0)));
                        this.f965s.notify();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 3:
                AtomicReference atomicReference4 = this.f965s;
                synchronized (atomicReference4) {
                    try {
                        C0088z0 z0Var4 = (C0088z0) this.f966t.f768s;
                        atomicReference4.set(Integer.valueOf(z0Var4.f1412u.z(z0Var4.q().x(), H.f704d0)));
                        this.f965s.notify();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
            case 4:
                a();
                return;
            case 5:
                C0033g1 g1Var = this.f966t;
                C0047l0 l0Var = ((C0088z0) g1Var.f768s).f1413v;
                C0088z0.j(l0Var);
                Bundle D5 = l0Var.f1210F.D();
                C1 o6 = ((C0088z0) g1Var.f768s).o();
                o6.r();
                o6.s();
                o6.F(new H0(o6, this.f965s, o6.H(false), D5, 6));
                return;
            default:
                C1 o7 = ((C0088z0) this.f966t.f768s).o();
                S1 b6 = S1.b(C0054n1.SGTM_CLIENT);
                o7.r();
                o7.s();
                o7.F(new H0(o7, this.f965s, o7.H(false), b6));
                return;
        }
    }

    public C0015a1(C0033g1 g1Var, AtomicReference atomicReference, int i6) {
        this.f964r = i6;
        switch (i6) {
            case 1:
                this.f965s = atomicReference;
                Objects.requireNonNull(g1Var);
                this.f966t = g1Var;
                return;
            case 2:
                this.f965s = atomicReference;
                Objects.requireNonNull(g1Var);
                this.f966t = g1Var;
                return;
            case 3:
                this.f965s = atomicReference;
                Objects.requireNonNull(g1Var);
                this.f966t = g1Var;
                return;
            case 4:
                this.f965s = atomicReference;
                Objects.requireNonNull(g1Var);
                this.f966t = g1Var;
                return;
            default:
                this.f965s = atomicReference;
                Objects.requireNonNull(g1Var);
                this.f966t = g1Var;
                return;
        }
    }
}
