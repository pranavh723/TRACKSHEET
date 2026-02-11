package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.LinkedBlockingDeque;

public final class Mq {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedBlockingDeque f10866a = new LinkedBlockingDeque();

    /* renamed from: b  reason: collision with root package name */
    public final C1475nk f10867b;

    /* renamed from: c  reason: collision with root package name */
    public final C0710Cd f10868c;

    public Mq(C1475nk nkVar, C0710Cd cd) {
        this.f10867b = nkVar;
        this.f10868c = cd;
    }

    public final synchronized c a() {
        b(1);
        return (c) this.f10866a.poll();
    }

    public final synchronized void b(int i6) {
        int size = i6 - this.f10866a.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f10866a.add(this.f10868c.b(this.f10867b));
        }
    }
}
