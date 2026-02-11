package n;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: n.a  reason: case insensitive filesystem */
public final class C2441a extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final ActionBarContainer f20685a;

    public C2441a(ActionBarContainer actionBarContainer) {
        this.f20685a = actionBarContainer;
    }

    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f20685a;
        if (actionBarContainer.f7358x) {
            Drawable drawable = actionBarContainer.f7357w;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f7355u;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f7356v;
        if (drawable3 != null && actionBarContainer.f7359y) {
            drawable3.draw(canvas);
        }
    }

    public final int getOpacity() {
        return 0;
    }

    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f20685a;
        if (!actionBarContainer.f7358x) {
            Drawable drawable = actionBarContainer.f7355u;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        } else if (actionBarContainer.f7357w != null) {
            actionBarContainer.f7355u.getOutline(outline);
        }
    }

    public final void setAlpha(int i6) {
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
