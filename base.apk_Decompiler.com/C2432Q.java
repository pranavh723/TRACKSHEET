package n;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: n.Q  reason: case insensitive filesystem */
public final class C2432Q extends Drawable implements Drawable.Callback {

    /* renamed from: r  reason: collision with root package name */
    public Drawable f20643r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f20644s;

    public final void a(Canvas canvas) {
        this.f20643r.draw(canvas);
    }

    public final void b(float f6, float f7) {
        this.f20643r.setHotspot(f6, f7);
    }

    public final void c(int i6, int i7, int i8, int i9) {
        this.f20643r.setHotspotBounds(i6, i7, i8, i9);
    }

    public final boolean d(boolean z3, boolean z6) {
        if (super.setVisible(z3, z6) || this.f20643r.setVisible(z3, z6)) {
            return true;
        }
        return false;
    }

    public final void draw(Canvas canvas) {
        if (this.f20644s) {
            a(canvas);
        }
    }

    public final int getChangingConfigurations() {
        return this.f20643r.getChangingConfigurations();
    }

    public final Drawable getCurrent() {
        return this.f20643r.getCurrent();
    }

    public final int getIntrinsicHeight() {
        return this.f20643r.getIntrinsicHeight();
    }

    public final int getIntrinsicWidth() {
        return this.f20643r.getIntrinsicWidth();
    }

    public final int getMinimumHeight() {
        return this.f20643r.getMinimumHeight();
    }

    public final int getMinimumWidth() {
        return this.f20643r.getMinimumWidth();
    }

    public final int getOpacity() {
        return this.f20643r.getOpacity();
    }

    public final boolean getPadding(Rect rect) {
        return this.f20643r.getPadding(rect);
    }

    public final int[] getState() {
        return this.f20643r.getState();
    }

    public final Region getTransparentRegion() {
        return this.f20643r.getTransparentRegion();
    }

    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public final boolean isAutoMirrored() {
        return this.f20643r.isAutoMirrored();
    }

    public final boolean isStateful() {
        return this.f20643r.isStateful();
    }

    public final void jumpToCurrentState() {
        this.f20643r.jumpToCurrentState();
    }

    public final void onBoundsChange(Rect rect) {
        this.f20643r.setBounds(rect);
    }

    public final boolean onLevelChange(int i6) {
        return this.f20643r.setLevel(i6);
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    public final void setAlpha(int i6) {
        this.f20643r.setAlpha(i6);
    }

    public final void setAutoMirrored(boolean z3) {
        this.f20643r.setAutoMirrored(z3);
    }

    public final void setChangingConfigurations(int i6) {
        this.f20643r.setChangingConfigurations(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f20643r.setColorFilter(colorFilter);
    }

    public final void setDither(boolean z3) {
        this.f20643r.setDither(z3);
    }

    public final void setFilterBitmap(boolean z3) {
        this.f20643r.setFilterBitmap(z3);
    }

    public final void setHotspot(float f6, float f7) {
        if (this.f20644s) {
            b(f6, f7);
        }
    }

    public final void setHotspotBounds(int i6, int i7, int i8, int i9) {
        if (this.f20644s) {
            c(i6, i7, i8, i9);
        }
    }

    public final boolean setState(int[] iArr) {
        if (this.f20644s) {
            return this.f20643r.setState(iArr);
        }
        return false;
    }

    public final void setTint(int i6) {
        this.f20643r.setTint(i6);
    }

    public final void setTintList(ColorStateList colorStateList) {
        this.f20643r.setTintList(colorStateList);
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        this.f20643r.setTintMode(mode);
    }

    public final boolean setVisible(boolean z3, boolean z6) {
        if (this.f20644s) {
            return d(z3, z6);
        }
        return false;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
