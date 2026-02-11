package N;

import android.text.TextUtils;
import android.view.View;

/* renamed from: N.w  reason: case insensitive filesystem */
public final class C0224w extends C0226y {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f3340v;

    public C0224w(int i6, Class cls, int i7, int i8, int i9) {
        this.f3340v = i9;
        this.f3342r = i6;
        this.f3345u = cls;
        this.f3344t = i7;
        this.f3343s = i8;
    }

    public final Object c(View view) {
        switch (this.f3340v) {
            case 0:
                return D.a(view);
            default:
                return F.b(view);
        }
    }

    public final void d(View view, CharSequence charSequence) {
        switch (this.f3340v) {
            case 0:
                D.d(view, charSequence);
                return;
            default:
                F.c(view, charSequence);
                return;
        }
    }

    public final boolean g(Object obj, CharSequence charSequence) {
        switch (this.f3340v) {
            case 0:
                return !TextUtils.equals((CharSequence) obj, charSequence);
            default:
                return !TextUtils.equals((CharSequence) obj, charSequence);
        }
    }
}
