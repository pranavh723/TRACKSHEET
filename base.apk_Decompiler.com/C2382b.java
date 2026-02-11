package k3;

import B2.Q0;
import B2.R0;
import K2.g;
import V4.i;
import W1.l;
import android.os.Bundle;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashSet;
import java.util.Objects;

/* renamed from: k3.b  reason: case insensitive filesystem */
public final class C2382b implements R0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20268a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f20269b;

    public C2382b(i iVar) {
        Objects.requireNonNull(iVar);
        this.f20269b = iVar;
    }

    public final void a(long j, Bundle bundle, String str, String str2) {
        Object obj = this.f20269b;
        switch (this.f20268a) {
            case 0:
                i iVar = (i) obj;
                if (((HashSet) iVar.f6147s).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    g gVar = C2381a.f20262a;
                    String g6 = Q0.g(str2, Q0.f827c, Q0.f825a);
                    if (g6 != null) {
                        str2 = g6;
                    }
                    bundle2.putString("events", str2);
                    ((i) iVar.f6148t).C(2, bundle2);
                    return;
                }
                return;
            default:
                if (str != null && !C2381a.f20262a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(Constants.NAME, str2);
                    bundle3.putLong("timestampInMillis", j);
                    bundle3.putBundle("params", bundle);
                    ((i) ((l) obj).f6343s).C(3, bundle3);
                    return;
                }
                return;
        }
    }

    public C2382b(l lVar) {
        Objects.requireNonNull(lVar);
        this.f20269b = lVar;
    }
}
