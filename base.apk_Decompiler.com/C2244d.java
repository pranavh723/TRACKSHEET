package e2;

import G2.a;
import G2.h;
import G2.i;
import W5.b;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;

/* renamed from: e2.d  reason: case insensitive filesystem */
public final /* synthetic */ class C2244d implements a, h {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ C2244d f19345s = new C2244d(0);

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ C2244d f19346t = new C2244d(1);

    /* renamed from: u  reason: collision with root package name */
    public static final /* synthetic */ C2244d f19347u = new C2244d(2);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f19348r;

    public /* synthetic */ C2244d(int i6) {
        this.f19348r = i6;
    }

    public Object i(i iVar) {
        switch (this.f19348r) {
            case 0:
                if (iVar.m()) {
                    return (Bundle) iVar.i();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(iVar.h())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", iVar.h());
            default:
                Intent intent = (Intent) ((Bundle) iVar.i()).getParcelable("notification_data");
                if (intent != null) {
                    return new C2241a(intent);
                }
                return null;
        }
    }

    public i m(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i6 = C2242b.f19335h;
        if (bundle == null || !bundle.containsKey("google.messenger")) {
            return b.p(bundle);
        }
        return b.p((Object) null);
    }
}
