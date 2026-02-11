package n;

import H2.a;
import Q3.L;
import S3.B;
import a.C0491a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.stoopidideas.attendex.R;

/* renamed from: n.o  reason: case insensitive filesystem */
public final class C2469o extends ImageButton {

    /* renamed from: r  reason: collision with root package name */
    public final L f20773r;

    /* renamed from: s  reason: collision with root package name */
    public final a f20774s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f20775t = false;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2469o(Context context) {
        super(context, (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
        C2419E0.a(context);
        C2417D0.a(getContext(), this);
        L l5 = new L((View) this);
        this.f20773r = l5;
        l5.p((AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
        a aVar = new a((ImageView) this);
        this.f20774s = aVar;
        aVar.e(R.attr.toolbarNavigationButtonStyle);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        L l5 = this.f20773r;
        if (l5 != null) {
            l5.m();
        }
        a aVar = this.f20774s;
        if (aVar != null) {
            aVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        B b6;
        L l5 = this.f20773r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (ColorStateList) b6.f5493c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        B b6;
        L l5 = this.f20773r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (PorterDuff.Mode) b6.f5494d;
    }

    public ColorStateList getSupportImageTintList() {
        B b6;
        a aVar = this.f20774s;
        if (aVar == null || (b6 = (B) aVar.f2153d) == null) {
            return null;
        }
        return (ColorStateList) b6.f5493c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        B b6;
        a aVar = this.f20774s;
        if (aVar == null || (b6 = (B) aVar.f2153d) == null) {
            return null;
        }
        return (PorterDuff.Mode) b6.f5494d;
    }

    public final boolean hasOverlappingRendering() {
        if ((((ImageView) this.f20774s.f2152c).getBackground() instanceof RippleDrawable) || !super.hasOverlappingRendering()) {
            return false;
        }
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        L l5 = this.f20773r;
        if (l5 != null) {
            l5.q();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        L l5 = this.f20773r;
        if (l5 != null) {
            l5.r(i6);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        a aVar = this.f20774s;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        a aVar = this.f20774s;
        if (!(aVar == null || drawable == null || this.f20775t)) {
            aVar.f2151b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (aVar != null) {
            aVar.a();
            if (!this.f20775t) {
                ImageView imageView = (ImageView) aVar.f2152c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(aVar.f2151b);
                }
            }
        }
    }

    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f20775t = true;
    }

    public void setImageResource(int i6) {
        a aVar = this.f20774s;
        ImageView imageView = (ImageView) aVar.f2152c;
        if (i6 != 0) {
            Drawable o6 = C0491a.o(imageView.getContext(), i6);
            if (o6 != null) {
                C2428M.a(o6);
            }
            imageView.setImageDrawable(o6);
        } else {
            imageView.setImageDrawable((Drawable) null);
        }
        aVar.a();
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a aVar = this.f20774s;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        L l5 = this.f20773r;
        if (l5 != null) {
            l5.u(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        L l5 = this.f20773r;
        if (l5 != null) {
            l5.v(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        a aVar = this.f20774s;
        if (aVar != null) {
            if (((B) aVar.f2153d) == null) {
                aVar.f2153d = new Object();
            }
            B b6 = (B) aVar.f2153d;
            b6.f5493c = colorStateList;
            b6.f5492b = true;
            aVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        a aVar = this.f20774s;
        if (aVar != null) {
            if (((B) aVar.f2153d) == null) {
                aVar.f2153d = new Object();
            }
            B b6 = (B) aVar.f2153d;
            b6.f5494d = mode;
            b6.f5491a = true;
            aVar.a();
        }
    }
}
