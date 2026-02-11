package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.s5  reason: case insensitive filesystem */
public final class C1672s5 extends C1980z5 {

    /* renamed from: h  reason: collision with root package name */
    public final long f16416h;

    public C1672s5(C1191h5 h5Var, C1190h4 h4Var, long j, int i6) {
        super(h5Var, "ZFQ8Usl03GVbm6FFMmeSH7p/f/dDlZfuQw0gtftw4j1XaHWjVibn46gmN/WjoCN2", "nES3L8mGkoWrH5JqEq3hlXv3CaWWC5TytOWxYGABsdE=", h4Var, i6, 25);
        this.f16416h = j;
    }

    public final void a() {
        long longValue = ((Long) this.f17970e.invoke((Object) null, new Object[0])).longValue();
        synchronized (this.f17969d) {
            try {
                C1190h4 h4Var = this.f17969d;
                h4Var.d();
                C1627r4.F0((C1627r4) h4Var.f17338s, longValue);
                long j = this.f16416h;
                if (j != 0) {
                    C1190h4 h4Var2 = this.f17969d;
                    h4Var2.d();
                    C1627r4.U((C1627r4) h4Var2.f17338s, longValue - j);
                    C1190h4 h4Var3 = this.f17969d;
                    long j5 = this.f16416h;
                    h4Var3.d();
                    C1627r4.V((C1627r4) h4Var3.f17338s, j5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
