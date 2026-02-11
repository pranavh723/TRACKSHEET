package com.google.android.gms.internal.ads;

import android.os.Bundle;

public final class Zo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13101a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f13102b;

    public /* synthetic */ Zo(Boolean bool, int i6) {
        this.f13101a = i6;
        this.f13102b = bool;
    }

    public final /* synthetic */ void k(Object obj) {
        int i6 = this.f13101a;
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        switch (this.f13101a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                Boolean bool = this.f13102b;
                if (bool != null) {
                    lhVar.f15077a.putBoolean("hw_accel", bool.booleanValue());
                    return;
                }
                return;
            default:
                Bundle bundle = ((C1384lh) obj).f15077a;
                Boolean bool2 = this.f13102b;
                if (bool2 == null) {
                    bundle.putInt("lft", -1);
                    return;
                } else if (bool2.booleanValue()) {
                    bundle.putInt("lft", 1);
                    return;
                } else {
                    bundle.putInt("lft", 0);
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }
}
