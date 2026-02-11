package com.google.android.gms.internal.ads;

import N2.c;

public final class To implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12019a;

    /* renamed from: b  reason: collision with root package name */
    public final C0710Cd f12020b;

    public /* synthetic */ To(C0710Cd cd, int i6) {
        this.f12019a = i6;
        this.f12020b = cd;
    }

    public final int a() {
        switch (this.f12019a) {
            case 0:
                return 55;
            case 1:
                return 20;
            case 2:
                return 24;
            case 3:
                return 45;
            default:
                return 51;
        }
    }

    public final c e() {
        switch (this.f12019a) {
            case 0:
                return this.f12020b.b(new A7(1));
            case 1:
                return this.f12020b.b(new A7(2));
            case 2:
                return this.f12020b.b(new A7(3));
            case 3:
                return this.f12020b.b(new A7(4));
            default:
                return this.f12020b.b(new A7(5));
        }
    }
}
