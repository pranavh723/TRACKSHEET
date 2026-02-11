package k;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: k.a  reason: case insensitive filesystem */
public final class C2376a implements TransformationMethod {

    /* renamed from: a  reason: collision with root package name */
    public Locale f20258a;

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.f20258a);
        }
        return null;
    }

    public final void onFocusChanged(View view, CharSequence charSequence, boolean z3, int i6, Rect rect) {
    }
}
