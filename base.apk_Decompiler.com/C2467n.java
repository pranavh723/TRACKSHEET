package n;

import W1.l;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import i.a;
import x3.u0;

/* renamed from: n.n  reason: case insensitive filesystem */
public final class C2467n {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f20763a;

    /* renamed from: b  reason: collision with root package name */
    public final l f20764b;

    public C2467n(TextView textView) {
        this.f20763a = textView;
        this.f20764b = new l(textView);
    }

    /* JADX INFO: finally extract failed */
    public final void a(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f20763a.getContext().obtainStyledAttributes(attributeSet, a.f19785g, i6, 0);
        try {
            boolean z3 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z3 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            ((u0) this.f20764b.f6343s).A(z3);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
