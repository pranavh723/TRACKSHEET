package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import m.g;
import m.i;
import m.j;

/* renamed from: n.i0  reason: case insensitive filesystem */
public final class C2458i0 extends C2434T {

    /* renamed from: D  reason: collision with root package name */
    public final int f20737D;
    public final int E;

    /* renamed from: F  reason: collision with root package name */
    public C2450e0 f20738F;

    /* renamed from: G  reason: collision with root package name */
    public j f20739G;

    public C2458i0(Context context, boolean z3) {
        super(context, z3);
        if (1 == C2456h0.a(context.getResources().getConfiguration())) {
            this.f20737D = 21;
            this.E = 22;
            return;
        }
        this.f20737D = 22;
        this.E = 21;
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int i6;
        g gVar;
        j jVar;
        int pointToPosition;
        int i7;
        if (this.f20738F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i6 = headerViewListAdapter.getHeadersCount();
                gVar = (g) headerViewListAdapter.getWrappedAdapter();
            } else {
                gVar = (g) adapter;
                i6 = 0;
            }
            if (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i7 = pointToPosition - i6) < 0 || i7 >= gVar.getCount()) {
                jVar = null;
            } else {
                jVar = gVar.getItem(i7);
            }
            j jVar2 = this.f20739G;
            if (jVar2 != jVar) {
                i iVar = gVar.f20447r;
                if (jVar2 != null) {
                    this.f20738F.e(iVar, jVar2);
                }
                this.f20739G = jVar;
                if (jVar != null) {
                    this.f20738F.d(iVar, jVar);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        g gVar;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i6 == this.f20737D) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        } else if (listMenuItemView == null || i6 != this.E) {
            return super.onKeyDown(i6, keyEvent);
        } else {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                gVar = (g) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            } else {
                gVar = (g) adapter;
            }
            gVar.f20447r.c(false);
            return true;
        }
    }

    public void setHoverListener(C2450e0 e0Var) {
        this.f20738F = e0Var;
    }

    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
