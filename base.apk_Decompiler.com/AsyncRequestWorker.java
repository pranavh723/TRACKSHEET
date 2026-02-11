package androidx.glance.appwidget;

import C5.o;
import E5.e;
import Y0.C0465h;
import Y0.C0468k;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c5.C0686c;
import e0.C2236b;
import g0.k;
import x5.C2927q;
import x5.C2931v;
import x5.E;
import y5.d;

public final class AsyncRequestWorker extends CoroutineWorker {

    /* renamed from: x  reason: collision with root package name */
    public final d f8070x = o.f1735a;

    /* renamed from: y  reason: collision with root package name */
    public final k f8071y;

    public AsyncRequestWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        byte[] bArr;
        Object[] objArr;
        e eVar = E.f22977a;
        C0468k kVar = workerParameters.f8384b;
        kVar.getClass();
        Object obj = kVar.f6837a.get("request");
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            bArr = null;
        } else {
            int length = objArr.length;
            bArr = new byte[length];
            int i6 = 0;
            while (i6 < length) {
                Object obj2 = objArr[i6];
                if (obj2 != null) {
                    bArr[i6] = ((Byte) obj2).byteValue();
                    i6++;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
                }
            }
        }
        this.f8071y = k.y(bArr);
    }

    public final Object a(C0465h hVar) {
        return C2931v.f(new C2236b(this, (C0686c) null), hVar);
    }

    public final C2927q b() {
        return this.f8070x;
    }
}
