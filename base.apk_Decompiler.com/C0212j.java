package N;

import android.view.MenuItem;
import androidx.fragment.app.Z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: N.j  reason: case insensitive filesystem */
public final class C0212j {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f3318a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f3319b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f3320c = new HashMap();

    public C0212j(Runnable runnable) {
        this.f3318a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.f3319b.iterator();
        while (it.hasNext()) {
            if (((Z) ((C0213k) it.next())).f7859a.p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(C0213k kVar) {
        this.f3319b.remove(kVar);
        C0211i iVar = (C0211i) this.f3320c.remove(kVar);
        if (iVar != null) {
            iVar.f3316a.b(iVar.f3317b);
            iVar.f3317b = null;
        }
        this.f3318a.run();
    }
}
