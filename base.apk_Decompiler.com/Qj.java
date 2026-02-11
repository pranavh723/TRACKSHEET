package com.google.android.gms.internal.ads;

import N2.c;

public final /* synthetic */ class Qj implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11521a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Wv f11522b;

    public /* synthetic */ Qj(Wv wv, int i6) {
        this.f11521a = i6;
        this.f11522b = wv;
    }

    public final c k(Object obj) {
        C0767Ke ke = (C0767Ke) obj;
        switch (this.f11521a) {
            case 0:
                if (ke != null && ke.o() != null) {
                    return this.f11522b;
                }
                throw new Ll(1, "Retrieve video view in html5 ad response failed.");
            default:
                if (ke != null) {
                    return this.f11522b;
                }
                throw new Ll(1, "Retrieve Web View from image ad response failed.");
        }
    }
}
