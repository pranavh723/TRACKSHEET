package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.dm  reason: case insensitive filesystem */
public final class C1040dm {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f13923a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f13924b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Jm f13925c;

    public C1040dm(Jm jm, UG ug, Executor executor) {
        this.f13925c = jm;
        this.f13923a = new WeakReference(ug);
        this.f13924b = executor;
    }
}
