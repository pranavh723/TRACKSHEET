package m;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import n.C2460j0;

/* renamed from: m.c  reason: case insensitive filesystem */
public final class C2396c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20417r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ k f20418s;

    public /* synthetic */ C2396c(k kVar, int i6) {
        this.f20417r = i6;
        this.f20418s = kVar;
    }

    public final void onGlobalLayout() {
        switch (this.f20417r) {
            case 0:
                f fVar = (f) this.f20418s;
                if (fVar.h()) {
                    ArrayList arrayList = fVar.f20445y;
                    if (arrayList.size() > 0 && !((e) arrayList.get(0)).f20421a.f20702L) {
                        View view = fVar.f20428F;
                        if (view == null || !view.isShown()) {
                            fVar.dismiss();
                            return;
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((e) it.next()).f20421a.show();
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                s sVar = (s) this.f20418s;
                if (sVar.h()) {
                    C2460j0 j0Var = sVar.f20528y;
                    if (!j0Var.f20702L) {
                        View view2 = sVar.f20516D;
                        if (view2 == null || !view2.isShown()) {
                            sVar.dismiss();
                            return;
                        } else {
                            j0Var.show();
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
