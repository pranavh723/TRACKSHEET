package androidx.preference;

import F.b;
import android.content.Context;
import android.util.AttributeSet;
import com.stoopidideas.attendex.R;

public final class PreferenceScreen extends PreferenceGroup {
    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, b.a(context, R.attr.preferenceScreenStyle, 16842891));
    }
}
