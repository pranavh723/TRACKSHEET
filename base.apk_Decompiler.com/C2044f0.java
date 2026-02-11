package com.google.android.gms.internal.measurement;

import B2.C0058p;
import android.os.Parcel;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.f0  reason: case insensitive filesystem */
public final class C2044f0 extends C2132x implements N {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0058p f18428r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2044f0(C2024b0 b0Var, C0058p pVar) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f18428r = pVar;
        Objects.requireNonNull(b0Var);
    }

    public final boolean N(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            return false;
        }
        b();
        return true;
    }

    public final void b() {
        this.f18428r.run();
    }
}
