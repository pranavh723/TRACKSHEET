package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.stoopidideas.attendex.R;
import l0.C2386b;

public class SeekBarPreference extends Preference {

    /* renamed from: y  reason: collision with root package name */
    public final int f8290y;

    /* renamed from: z  reason: collision with root package name */
    public final int f8291z;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2386b.f20390i, R.attr.seekBarPreferenceStyle, 0);
        int i6 = obtainStyledAttributes.getInt(3, 0);
        int i7 = obtainStyledAttributes.getInt(1, 100);
        i7 = i7 < i6 ? i6 : i7;
        if (i7 != this.f8290y) {
            this.f8290y = i7;
        }
        int i8 = obtainStyledAttributes.getInt(4, 0);
        if (i8 != this.f8291z) {
            this.f8291z = Math.min(this.f8290y - i6, Math.abs(i8));
        }
        obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    public final Object c(TypedArray typedArray, int i6) {
        return Integer.valueOf(typedArray.getInt(i6, 0));
    }
}
