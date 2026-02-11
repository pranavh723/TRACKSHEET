package com.google.android.gms.internal.ads;

import P1.C0346o;
import P1.C0347p;
import android.os.ParcelFileDescriptor;

public final class Xl extends C1249ic {

    /* renamed from: r  reason: collision with root package name */
    public final C0731Fd f12739r;

    /* renamed from: s  reason: collision with root package name */
    public final C1423mc f12740s;

    public Xl(C0731Fd fd, C1423mc mcVar) {
        this.f12739r = fd;
        this.f12740s = mcVar;
    }

    public final void C2(ParcelFileDescriptor parcelFileDescriptor, C1423mc mcVar) {
        this.f12739r.b(new C1171gm(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), mcVar));
    }

    public final void F2(C0347p pVar) {
        pVar.getClass();
        this.f12739r.c(new C0346o(pVar.f4581r, pVar.f4582s));
    }

    public final void n0(ParcelFileDescriptor parcelFileDescriptor) {
        this.f12739r.b(new C1171gm(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.f12740s));
    }
}
