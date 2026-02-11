package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.qs  reason: case insensitive filesystem */
public final class C1615qs {

    /* renamed from: a  reason: collision with root package name */
    public final Fs f16178a;

    /* renamed from: b  reason: collision with root package name */
    public final String f16179b;

    /* renamed from: c  reason: collision with root package name */
    public final C1221hs f16180c;

    /* renamed from: d  reason: collision with root package name */
    public final String f16181d = "Ad overlay";

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Fs, java.lang.ref.WeakReference] */
    public C1615qs(View view, C1221hs hsVar) {
        this.f16178a = new WeakReference(view);
        this.f16179b = view.getClass().getCanonicalName();
        this.f16180c = hsVar;
    }
}
