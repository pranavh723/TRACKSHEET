package J0;

import android.view.View;

/* renamed from: J0.h  reason: case insensitive filesystem */
public final class C0126h extends u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2427a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2428b;

    public /* synthetic */ C0126h() {
        this.f2427a = 2;
    }

    public void b(t tVar) {
        switch (this.f2427a) {
            case 2:
                y yVar = (y) this.f2428b;
                if (!yVar.f2480P) {
                    yVar.F();
                    yVar.f2480P = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void e(t tVar) {
        switch (this.f2427a) {
            case 0:
                C c2 = B.f2387a;
                c2.s((View) this.f2428b, 1.0f);
                c2.getClass();
                tVar.w(this);
                return;
            case 1:
                ((t) this.f2428b).z();
                tVar.w(this);
                return;
            default:
                y yVar = (y) this.f2428b;
                int i6 = yVar.f2479O - 1;
                yVar.f2479O = i6;
                if (i6 == 0) {
                    yVar.f2480P = false;
                    yVar.n();
                }
                tVar.w(this);
                return;
        }
    }

    public /* synthetic */ C0126h(int i6, Object obj) {
        this.f2427a = i6;
        this.f2428b = obj;
    }
}
