package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.f0  reason: case insensitive filesystem */
public final class C0547f0 implements C0545e0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7906a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h0 f7907b;

    public C0547f0(h0 h0Var, int i6) {
        this.f7907b = h0Var;
        this.f7906a = i6;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        h0 h0Var = this.f7907b;
        H h6 = h0Var.f7952y;
        int i6 = this.f7906a;
        if (h6 == null || i6 >= 0 || !h6.getChildFragmentManager().P()) {
            return h0Var.Q(arrayList, arrayList2, i6, 1);
        }
        return false;
    }
}
