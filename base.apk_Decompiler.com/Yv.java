package com.google.android.gms.internal.ads;

import A.d;
import N2.c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

public abstract class Yv extends C1399lw implements Runnable {

    /* renamed from: A  reason: collision with root package name */
    public static final /* synthetic */ int f12979A = 0;

    /* renamed from: y  reason: collision with root package name */
    public c f12980y;

    /* renamed from: z  reason: collision with root package name */
    public Object f12981z;

    public Yv(c cVar, Object obj) {
        cVar.getClass();
        this.f12980y = cVar;
        this.f12981z = obj;
    }

    public final String d() {
        String str;
        c cVar = this.f12980y;
        Object obj = this.f12981z;
        String d6 = super.d();
        if (cVar != null) {
            str = d.k("inputFuture=[", cVar.toString(), "], ");
        } else {
            str = "";
        }
        if (obj != null) {
            String obj2 = obj.toString();
            return str + "function=[" + obj2 + "]";
        } else if (d6 != null) {
            return str.concat(d6);
        } else {
            return null;
        }
    }

    public final void e() {
        k(this.f12980y);
        this.f12980y = null;
        this.f12981z = null;
    }

    public final void run() {
        boolean z3;
        c cVar = this.f12980y;
        Object obj = this.f12981z;
        boolean z6 = this.f11915r instanceof Iv;
        boolean z7 = true;
        if (cVar == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z8 = z6 | z3;
        if (obj != null) {
            z7 = false;
        }
        if (!z8 && !z7) {
            this.f12980y = null;
            if (!cVar.isCancelled()) {
                try {
                    try {
                        Object s6 = s(obj, C7.G0(cVar));
                        this.f12981z = null;
                        t(s6);
                    } catch (Throwable th) {
                        this.f12981z = null;
                        throw th;
                    }
                } catch (CancellationException unused) {
                    cancel(false);
                } catch (ExecutionException e4) {
                    g(e4.getCause());
                } catch (Exception e6) {
                    g(e6);
                } catch (Error e7) {
                    g(e7);
                }
            } else {
                l(cVar);
            }
        }
    }

    public abstract Object s(Object obj, Object obj2);

    public abstract void t(Object obj);
}
