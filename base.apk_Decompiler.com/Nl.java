package com.google.android.gms.internal.ads;

import N2.c;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final /* synthetic */ class Nl implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11141a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1423mc f11142b;

    public /* synthetic */ Nl(C1423mc mcVar, int i6) {
        this.f11141a = i6;
        this.f11142b = mcVar;
    }

    public final c k(Object obj) {
        InputStream inputStream = (InputStream) obj;
        switch (this.f11141a) {
            case 0:
                return C7.t0(new C1171gm(inputStream, this.f11142b));
            case 1:
                return C7.t0(new C1171gm(inputStream, this.f11142b));
            default:
                String str = new String(C1881wv.a(inputStream), StandardCharsets.UTF_8);
                C1423mc mcVar = this.f11142b;
                mcVar.f15201A = str;
                return C7.t0(mcVar);
        }
    }
}
