package h2;

import V4.i;
import f2.d;
import i2.y;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;

/* renamed from: h2.l  reason: case insensitive filesystem */
public final class C2332l {

    /* renamed from: a  reason: collision with root package name */
    public final C2321a f19728a;

    /* renamed from: b  reason: collision with root package name */
    public final d f19729b;

    public /* synthetic */ C2332l(C2321a aVar, d dVar) {
        this.f19728a = aVar;
        this.f19729b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C2332l)) {
            C2332l lVar = (C2332l) obj;
            if (!y.l(this.f19728a, lVar.f19728a) || !y.l(this.f19729b, lVar.f19729b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19728a, this.f19729b});
    }

    public final String toString() {
        i iVar = new i((Object) this);
        iVar.c(Constants.KEY, this.f19728a);
        iVar.c("feature", this.f19729b);
        return iVar.toString();
    }
}
