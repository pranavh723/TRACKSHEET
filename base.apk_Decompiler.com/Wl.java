package com.google.android.gms.internal.ads;

import P1.C0346o;
import P1.C0347p;
import android.os.ParcelFileDescriptor;

public final class Wl extends C1249ic {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Yl f12635r;

    public Wl(Yl yl) {
        this.f12635r = yl;
    }

    public final void C2(ParcelFileDescriptor parcelFileDescriptor, C1423mc mcVar) {
        this.f12635r.f12932r.b(new C1171gm(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), mcVar));
    }

    public final void F2(C0347p pVar) {
        C0731Fd fd = this.f12635r.f12932r;
        pVar.getClass();
        fd.c(new C0346o(pVar.f4581r, pVar.f4582s));
    }

    public final void n0(ParcelFileDescriptor parcelFileDescriptor) {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        Yl yl = this.f12635r;
        yl.f12932r.b(new C1171gm(autoCloseInputStream, yl.f12936v));
    }
}
