package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.Callable;

public final class Fw extends C1750tw {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f9682t = 0;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Gw f9683u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f9684v;

    public Fw(Gw gw, C1049dw dwVar) {
        this.f9683u = gw;
        this.f9684v = dwVar;
    }

    public final Object a() {
        switch (this.f9682t) {
            case 0:
                C1049dw dwVar = (C1049dw) this.f9684v;
                c a6 = dwVar.a();
                if (a6 != null) {
                    return a6;
                }
                throw new NullPointerException(J7.A("AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", dwVar));
            default:
                return ((Callable) this.f9684v).call();
        }
    }

    public final String b() {
        switch (this.f9682t) {
            case 0:
                return ((C1049dw) this.f9684v).toString();
            default:
                return ((Callable) this.f9684v).toString();
        }
    }

    public final void d(Throwable th) {
        switch (this.f9682t) {
            case 0:
                this.f9683u.g(th);
                return;
            default:
                this.f9683u.g(th);
                return;
        }
    }

    public final void e(Object obj) {
        switch (this.f9682t) {
            case 0:
                this.f9683u.l((c) obj);
                return;
            default:
                this.f9683u.f(obj);
                return;
        }
    }

    public final boolean f() {
        switch (this.f9682t) {
            case 0:
                return this.f9683u.isDone();
            default:
                return this.f9683u.isDone();
        }
    }

    public Fw(Gw gw, Callable callable) {
        this.f9683u = gw;
        callable.getClass();
        this.f9684v = callable;
    }
}
