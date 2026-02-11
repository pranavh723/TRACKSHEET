package B2;

import i2.y;

public final class Y1 {

    /* renamed from: a  reason: collision with root package name */
    public final Z1 f899a;

    /* renamed from: b  reason: collision with root package name */
    public int f900b = 1;

    /* renamed from: c  reason: collision with root package name */
    public long f901c = a();

    public Y1(Z1 z12) {
        this.f899a = z12;
    }

    public final long a() {
        Z1 z12 = this.f899a;
        y.h(z12);
        long longValue = ((Long) H.f743v.a((Object) null)).longValue();
        long longValue2 = ((Long) H.f745w.a((Object) null)).longValue();
        for (int i6 = 1; i6 < this.f900b; i6++) {
            longValue += longValue;
            if (longValue >= longValue2) {
                break;
            }
        }
        z12.e().getClass();
        return Math.min(longValue, longValue2) + System.currentTimeMillis();
    }
}
