package O4;

import M4.C0186i;
import M4.C0193p;
import M4.r;

/* renamed from: O4.z1  reason: case insensitive filesystem */
public final class C0329z1 implements E1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4318b;

    public /* synthetic */ C0329z1(int i6, Object obj) {
        this.f4317a = i6;
        this.f4318b = obj;
    }

    public final void a(K1 k12) {
        switch (this.f4317a) {
            case 0:
                k12.f3763a.a((C0186i) this.f4318b);
                return;
            case 1:
                k12.f3763a.i((C0193p) this.f4318b);
                return;
            default:
                k12.f3763a.d((r) this.f4318b);
                return;
        }
    }
}
