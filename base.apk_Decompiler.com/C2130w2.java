package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w2  reason: case insensitive filesystem */
public final class C2130w2 extends C2053h {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f18630t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2130w2(String str, int i6) {
        super(str);
        this.f18630t = i6;
    }

    public final C2083n a(D0 d02, List list) {
        switch (this.f18630t) {
            case 0:
                return C2083n.f18489f;
            case 1:
            case 2:
                return this;
            case 3:
                return new C2048g(Double.valueOf(0.0d));
            default:
                return C2083n.f18489f;
        }
    }
}
