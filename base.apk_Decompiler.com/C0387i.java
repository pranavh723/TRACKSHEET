package S3;

import U3.i;
import X3.o;
import com.google.android.gms.internal.ads.C0986cd;
import x3.u0;

/* renamed from: S3.i  reason: case insensitive filesystem */
public final /* synthetic */ class C0387i implements o {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0391m f5587r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f5588s;

    public /* synthetic */ C0387i(C0391m mVar, int i6) {
        this.f5587r = mVar;
        this.f5588s = i6;
    }

    public final Object get() {
        boolean z3;
        C0391m mVar = this.f5587r;
        y yVar = mVar.f5602c;
        int i6 = this.f5588s;
        i f6 = yVar.f(i6);
        if (f6 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Attempt to reject nonexistent batch!", z3, new Object[0]);
        mVar.f5602c.i(f6);
        mVar.f5602c.a();
        mVar.f5603d.y(i6);
        C0986cd cdVar = mVar.f5605f;
        cdVar.l(((E) cdVar.f13671s).F(f6.b()));
        return mVar.f5605f.e(f6.b());
    }
}
