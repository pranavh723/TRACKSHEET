package com.google.android.gms.internal.ads;

import M1.C0159q;
import M1.r;
import N2.c;

/* renamed from: com.google.android.gms.internal.ads.u9  reason: case insensitive filesystem */
public final /* synthetic */ class C1764u9 implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16877a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0852Wf f16878b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f16879c;

    public /* synthetic */ C1764u9(C0852Wf wf, String str, int i6) {
        this.f16877a = i6;
        this.f16878b = wf;
        this.f16879c = str;
    }

    public final c k(Object obj) {
        String str = this.f16879c;
        C0852Wf wf = this.f16878b;
        switch (this.f16877a) {
            case 0:
                String str2 = (String) obj;
                C1676s9 s9Var = C1808v9.f17164a;
                if (!((Boolean) r.f3035d.f3038c.a(H7.L9)).booleanValue() || wf == null || !C0852Wf.b(str)) {
                    return C7.t0(str2);
                }
                return wf.a(str2, C0159q.f3029f.f3034e);
            default:
                wf.f12606e.a(new C0838Uf(wf, (Throwable) obj, 1));
                return C7.t0(str);
        }
    }
}
