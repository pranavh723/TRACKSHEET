package androidx.preference;

import F.b;
import android.content.Context;
import android.util.AttributeSet;
import com.stoopidideas.attendex.R;

public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, b.a(context, R.attr.preferenceCategoryStyle, 16842892));
    }
}
