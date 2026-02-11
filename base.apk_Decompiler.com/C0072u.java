package B2;

import i2.y;

/* renamed from: B2.u  reason: case insensitive filesystem */
public final class C0072u {

    /* renamed from: a  reason: collision with root package name */
    public final String f1340a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1341b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1342c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1343d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1344e;

    /* renamed from: f  reason: collision with root package name */
    public final long f1345f;

    /* renamed from: g  reason: collision with root package name */
    public final long f1346g;

    /* renamed from: h  reason: collision with root package name */
    public final Long f1347h;

    /* renamed from: i  reason: collision with root package name */
    public final Long f1348i;
    public final Long j;

    /* renamed from: k  reason: collision with root package name */
    public final Boolean f1349k;

    public C0072u(String str, String str2, long j5, long j6, long j7, long j8, long j9, Long l5, Long l6, Long l7, Boolean bool) {
        boolean z3;
        boolean z6;
        boolean z7;
        long j10 = j5;
        long j11 = j6;
        long j12 = j7;
        long j13 = j9;
        y.e(str);
        y.e(str2);
        boolean z8 = false;
        if (j10 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        y.b(z3);
        if (j11 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        y.b(z6);
        if (j12 >= 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        y.b(z7);
        y.b(j13 >= 0 ? true : z8);
        this.f1340a = str;
        this.f1341b = str2;
        this.f1342c = j10;
        this.f1343d = j11;
        this.f1344e = j12;
        this.f1345f = j8;
        this.f1346g = j13;
        this.f1347h = l5;
        this.f1348i = l6;
        this.j = l7;
        this.f1349k = bool;
    }

    public final C0072u a(long j5) {
        long j6 = this.f1343d;
        long j7 = this.f1344e;
        return new C0072u(this.f1340a, this.f1341b, this.f1342c, j6, j7, j5, this.f1346g, this.f1347h, this.f1348i, this.j, this.f1349k);
    }

    public final C0072u b(Long l5, Long l6, Boolean bool) {
        return new C0072u(this.f1340a, this.f1341b, this.f1342c, this.f1343d, this.f1344e, this.f1345f, this.f1346g, this.f1347h, l5, l6, bool);
    }
}
