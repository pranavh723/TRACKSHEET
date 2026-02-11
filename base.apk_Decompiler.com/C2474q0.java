package n;

import R.c;
import android.database.Cursor;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.q0  reason: case insensitive filesystem */
public final class C2474q0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20780r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ SearchView f20781s;

    public /* synthetic */ C2474q0(SearchView searchView, int i6) {
        this.f20780r = i6;
        this.f20781s = searchView;
    }

    public final void run() {
        switch (this.f20780r) {
            case 0:
                this.f20781s.q();
                return;
            default:
                c cVar = this.f20781s.f7443i0;
                if (cVar instanceof C2413B0) {
                    cVar.e((Cursor) null);
                    return;
                }
                return;
        }
    }
}
