package com.google.android.gms.internal.ads;

import Q1.j;
import f2.C2267b;
import i2.C2339c;

public final class N9 implements C2339c, C1531ow {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0731Fd f11104r;

    public /* synthetic */ N9(C0731Fd fd) {
        this.f11104r = fd;
    }

    public void N(C2267b bVar) {
        this.f11104r.c(new RuntimeException("Connection failed."));
    }

    public void p(Object obj) {
        C0767Ke ke = (C0767Ke) obj;
        C0731Fd fd = this.f11104r;
        if (ke != null) {
            ke.l0("/video", new C1457n9(6, new Et(9, fd)));
            ke.a0();
            return;
        }
        fd.c(new Ll(1, "Missing webview from video view future."));
    }

    public void t(Throwable th) {
        j.f("Failed to load media data due to video view load failure.");
        this.f11104r.c(th);
    }
}
