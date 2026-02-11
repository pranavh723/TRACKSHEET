package u3;

import B2.C0044k0;
import android.content.Context;
import android.util.Log;

/* renamed from: u3.p  reason: case insensitive filesystem */
public final /* synthetic */ class C2701p implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21784r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ r f21785s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f21786t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ String f21787u;

    public /* synthetic */ C2701p(r rVar, String str, String str2, int i6) {
        this.f21784r = i6;
        this.f21785s = rVar;
        this.f21786t = str;
        this.f21787u = str2;
    }

    public final void run() {
        switch (this.f21784r) {
            case 0:
                String str = this.f21786t;
                String str2 = this.f21787u;
                C2697l lVar = this.f21785s.f21796h;
                lVar.getClass();
                try {
                    ((C0044k0) lVar.f21759d.f292u).i(str, str2);
                    return;
                } catch (IllegalArgumentException e4) {
                    Context context = lVar.f21756a;
                    if (context == null || (context.getApplicationInfo().flags & 2) == 0) {
                        Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", (Throwable) null);
                        return;
                    }
                    throw e4;
                }
            default:
                this.f21785s.f21796h.i(this.f21786t, this.f21787u);
                return;
        }
    }
}
