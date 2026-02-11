package com.google.android.gms.internal.ads;

import java.util.Set;

public final class Bo implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9012a = 1;

    /* renamed from: b  reason: collision with root package name */
    public C1636rD f9013b;

    public /* synthetic */ Bo() {
    }

    public static void a(Bo bo, C1636rD rDVar) {
        if (bo.f9013b == null) {
            bo.f9013b = rDVar;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object e() {
        switch (this.f9012a) {
            case 0:
                return new C1611qo(1, (Set) this.f9013b.e());
            default:
                C1636rD rDVar = this.f9013b;
                if (rDVar != null) {
                    return rDVar.e();
                }
                throw new IllegalStateException();
        }
    }

    public Bo(C1636rD rDVar) {
        this.f9013b = rDVar;
    }
}
