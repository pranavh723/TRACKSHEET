package O4;

import M4.C0188k;
import M4.C0199w;

/* renamed from: O4.k1  reason: case insensitive filesystem */
public final class C0285k1 {

    /* renamed from: a  reason: collision with root package name */
    public final C0199w f4168a;

    /* renamed from: b  reason: collision with root package name */
    public C0188k f4169b;

    /* renamed from: c  reason: collision with root package name */
    public final C0276h1 f4170c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4171d = false;

    public C0285k1(C0199w wVar, C0276h1 h1Var) {
        C0188k kVar = C0188k.f3167u;
        this.f4168a = wVar;
        this.f4169b = kVar;
        this.f4170c = h1Var;
    }

    public static void a(C0285k1 k1Var, C0188k kVar) {
        k1Var.f4169b = kVar;
        if (kVar == C0188k.f3165s || kVar == C0188k.f3166t) {
            k1Var.f4171d = true;
        } else if (kVar == C0188k.f3167u) {
            k1Var.f4171d = false;
        }
    }
}
