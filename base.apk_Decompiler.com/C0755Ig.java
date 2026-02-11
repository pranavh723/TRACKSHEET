package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Ig  reason: case insensitive filesystem */
public final class C0755Ig implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10287a;

    /* renamed from: b  reason: collision with root package name */
    public final Xi f10288b;

    public /* synthetic */ C0755Ig(Xi xi, int i6) {
        this.f10287a = i6;
        this.f10288b = xi;
    }

    public final Object e() {
        C2000zi ziVar;
        switch (this.f10287a) {
            case 0:
                C1123fi fiVar = (C1123fi) this.f10288b.f12734t;
                if (fiVar != null) {
                    C0710Cd cd = C0724Ed.f9487g;
                } else {
                    ziVar = new C2000zi(new Object(), C0724Ed.f9487g);
                }
                return ziVar;
            case 1:
                return (C1123fi) this.f10288b.f12734t;
            default:
                return (Wh) this.f10288b.f12733s;
        }
    }
}
