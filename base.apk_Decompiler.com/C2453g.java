package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.stoopidideas.attendex.R;
import m.C2394a;
import o2.C2502a;

/* renamed from: n.g  reason: case insensitive filesystem */
public final class C2453g extends C2471p implements C2457i {

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2455h f20716u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2453g(C2455h hVar, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.f20716u = hVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        C2502a.q(this, getContentDescription());
        setOnTouchListener(new C2394a(this, this));
    }

    public final boolean e() {
        return false;
    }

    public final boolean f() {
        return false;
    }

    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f20716u.k();
        return true;
    }

    public final boolean setFrame(int i6, int i7, int i8, int i9) {
        boolean frame = super.setFrame(i6, i7, i8, i9);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (!(drawable == null || background == null)) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
