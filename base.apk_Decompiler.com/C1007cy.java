package com.google.android.gms.internal.ads;

import Q2.k;
import Q2.m;

/* renamed from: com.google.android.gms.internal.ads.cy  reason: case insensitive filesystem */
public final class C1007cy extends m {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f13761c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1007cy(int i6, byte[] bArr) {
        super(3, bArr);
        this.f13761c = i6;
    }

    public final k g(int i6, byte[] bArr) {
        switch (this.f13761c) {
            case 0:
                return new C0918ay(bArr, i6, 0);
            default:
                return new C0918ay(bArr, i6, 1);
        }
    }
}
