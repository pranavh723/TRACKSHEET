package com.google.android.gms.internal.ads;

import H2.h;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

public final /* synthetic */ class Rj implements Handler.Callback {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Nk f11645r;

    public /* synthetic */ Rj(Nk nk) {
        this.f11645r = nk;
    }

    public final boolean handleMessage(Message message) {
        Nk nk = this.f11645r;
        Iterator it = nk.f11135d.iterator();
        while (it.hasNext()) {
            Hk hk = (Hk) it.next();
            if (!hk.f10198d && hk.f10197c) {
                C0892aG c2 = hk.f10196b.c();
                hk.f10196b = new h();
                hk.f10197c = false;
                nk.f11134c.e(hk.f10195a, c2);
            }
            if (nk.f11133b.f12948a.hasMessages(1)) {
                break;
            }
        }
        return true;
    }
}
