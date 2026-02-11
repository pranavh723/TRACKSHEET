package S3;

import F3.d;
import P3.i;
import T3.n;
import android.util.SparseArray;
import com.google.protobuf.C2201l;

/* renamed from: S3.l  reason: case insensitive filesystem */
public final /* synthetic */ class C0390l implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0391m f5594r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ i f5595s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ X f5596t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int f5597u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ d f5598v;

    public /* synthetic */ C0390l(C0391m mVar, i iVar, X x6, int i6, d dVar) {
        this.f5594r = mVar;
        this.f5595s = iVar;
        this.f5596t = x6;
        this.f5597u = i6;
        this.f5598v = dVar;
    }

    public final void run() {
        C0391m mVar = this.f5594r;
        i iVar = this.f5595s;
        n nVar = iVar.f4786c;
        X x6 = this.f5596t;
        if (nVar.compareTo(x6.f5566e) > 0) {
            X a6 = x6.a(C2201l.f19059s, nVar);
            SparseArray sparseArray = mVar.f5609k;
            int i6 = this.f5597u;
            sparseArray.append(i6, a6);
            W w6 = mVar.f5608i;
            w6.g(a6);
            w6.e(i6);
            w6.f(this.f5598v, i6);
        }
        mVar.j.e(iVar);
    }
}
