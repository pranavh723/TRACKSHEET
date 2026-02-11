package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.internal.measurement.L1;
import java.io.PushbackInputStream;

/* renamed from: com.google.android.gms.internal.ads.v6  reason: case insensitive filesystem */
public final class C1805v6 extends PushbackInputStream {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Kq f17158r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1805v6(Kq kq, ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream) {
        super(autoCloseInputStream, 1);
        this.f17158r = kq;
    }

    public final synchronized void close() {
        L1.x((L1) this.f17158r.f10600u);
        super.close();
    }
}
