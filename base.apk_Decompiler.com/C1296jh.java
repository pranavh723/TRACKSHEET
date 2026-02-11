package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

/* renamed from: com.google.android.gms.internal.ads.jh  reason: case insensitive filesystem */
public final class C1296jh implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14698a;

    /* renamed from: b  reason: collision with root package name */
    public final C0825Sg f14699b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f14700c;

    public C1296jh(C0825Sg sg, C1417mD mDVar) {
        this.f14698a = 1;
        this.f14699b = sg;
        this.f14700c = mDVar;
    }

    public final Object e() {
        switch (this.f14698a) {
            case 0:
                Context context = (Context) this.f14700c.e();
                return new C1253ih(this.f14699b.a());
            case 1:
                return new Ei(this.f14699b.a(), (Qr) this.f14700c.e());
            case 2:
                return new Ai((Context) this.f14700c.e(), new HashSet(), this.f14699b.a());
            default:
                return new C1782uk((Hh) this.f14700c.e(), this.f14699b.a());
        }
    }

    public /* synthetic */ C1296jh(C1417mD mDVar, C0825Sg sg, int i6) {
        this.f14698a = i6;
        this.f14700c = mDVar;
        this.f14699b = sg;
    }
}
