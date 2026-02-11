package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.pE  reason: case insensitive filesystem */
public final class C1550pE extends MF {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f15770c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final Object f15771d;

    public C1550pE(C1597qa qaVar) {
        super(qaVar);
        this.f15771d = new C1115fa();
    }

    public Q9 d(int i6, Q9 q9, boolean z3) {
        switch (this.f15770c) {
            case 0:
                C1597qa qaVar = this.f10804b;
                Q9 d6 = qaVar.d(i6, q9, z3);
                if (qaVar.e(d6.f11488c, (C1115fa) this.f15771d, 0).b()) {
                    Integer num = q9.f11486a;
                    Object obj = q9.f11487b;
                    int i7 = q9.f11488c;
                    long j = q9.f11489d;
                    C1410m6 m6Var = C1410m6.f15174b;
                    d6.b(num, obj, i7, j, true);
                } else {
                    d6.f11490e = true;
                }
                return d6;
            default:
                return super.d(i6, q9, z3);
        }
    }

    public C1115fa e(int i6, C1115fa faVar, long j) {
        switch (this.f15770c) {
            case 1:
                this.f10804b.e(i6, faVar, j);
                B3 b32 = (B3) this.f15771d;
                faVar.f14143b = b32;
                X1 x12 = b32.f8944b;
                return faVar;
            default:
                return super.e(i6, faVar, j);
        }
    }

    public C1550pE(C1597qa qaVar, B3 b32) {
        super(qaVar);
        this.f15771d = b32;
    }
}
