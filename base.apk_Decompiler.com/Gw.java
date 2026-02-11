package com.google.android.gms.internal.ads;

import A.d;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

public final class Gw extends C1399lw implements RunnableFuture {

    /* renamed from: y  reason: collision with root package name */
    public volatile C1750tw f9808y;

    public Gw(Callable callable) {
        this.f9808y = new Fw(this, callable);
    }

    public final String d() {
        C1750tw twVar = this.f9808y;
        if (twVar != null) {
            return d.k("task=[", twVar.toString(), "]");
        }
        return super.d();
    }

    public final void e() {
        C1750tw twVar;
        if (m() && (twVar = this.f9808y) != null) {
            twVar.g();
        }
        this.f9808y = null;
    }

    public final void run() {
        C1750tw twVar = this.f9808y;
        if (twVar != null) {
            twVar.run();
        }
        this.f9808y = null;
    }
}
