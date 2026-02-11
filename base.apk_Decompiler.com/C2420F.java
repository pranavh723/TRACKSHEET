package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: n.F  reason: case insensitive filesystem */
public final class C2420F extends C2418E {
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
