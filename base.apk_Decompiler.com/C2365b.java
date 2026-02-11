package j0;

import androidx.fragment.app.C0564w;
import androidx.fragment.app.k0;
import androidx.lifecycle.Y;
import s.k;

/* renamed from: j0.b  reason: case insensitive filesystem */
public class C2365b extends Y {

    /* renamed from: e  reason: collision with root package name */
    public static final k0 f20175e = new k0(1);

    /* renamed from: d  reason: collision with root package name */
    public final k f20176d = new k();

    public final void b() {
        k kVar = this.f20176d;
        int i6 = kVar.f21309t;
        if (i6 <= 0) {
            Object[] objArr = kVar.f21308s;
            for (int i7 = 0; i7 < i6; i7++) {
                objArr[i7] = null;
            }
            kVar.f21309t = 0;
            return;
        }
        throw C0564w.l(kVar.f21308s[0]);
    }
}
