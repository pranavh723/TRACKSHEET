package com.google.android.gms.internal.ads;

public final class Mo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10855a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f10856b;

    public /* synthetic */ Mo(Integer num, int i6) {
        this.f10855a = i6;
        this.f10856b = num;
    }

    public final /* synthetic */ void k(Object obj) {
        int i6 = this.f10855a;
    }

    public final /* bridge */ /* synthetic */ void p(Object obj) {
        switch (this.f10855a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                Integer num = this.f10856b;
                if (num != null) {
                    lhVar.f15077a.putInt("aos", num.intValue());
                    return;
                }
                return;
            default:
                C1384lh lhVar2 = (C1384lh) obj;
                Integer num2 = this.f10856b;
                if (num2 != null) {
                    lhVar2.f15077a.putInt("dspct", Math.min(num2.intValue(), 20));
                    return;
                }
                return;
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }
}
