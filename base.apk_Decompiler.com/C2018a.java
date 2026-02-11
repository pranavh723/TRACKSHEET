package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.a  reason: case insensitive filesystem */
public final /* synthetic */ class C2018a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18308a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ D f18309b;

    public /* synthetic */ C2018a(D d6, int i6) {
        this.f18308a = i6;
        this.f18309b = d6;
    }

    public final /* synthetic */ Object call() {
        switch (this.f18308a) {
            case 0:
                return new O1(this.f18309b.f18110c);
            default:
                return new O1(this.f18309b.f18111d);
        }
    }
}
