package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: n.G  reason: case insensitive filesystem */
public abstract class C2422G {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C2423H.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
