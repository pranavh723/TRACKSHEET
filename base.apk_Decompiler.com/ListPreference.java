package androidx.preference;

import B2.C;
import F.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import com.stoopidideas.attendex.R;
import l0.C2385a;
import l0.C2386b;

public class ListPreference extends DialogPreference {

    /* renamed from: y  reason: collision with root package name */
    public final CharSequence[] f8281y;

    /* renamed from: z  reason: collision with root package name */
    public final String f8282z;

    public ListPreference(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2386b.f20385d, i6, 0);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(2);
        this.f8281y = textArray == null ? obtainStyledAttributes.getTextArray(0) : textArray;
        if (obtainStyledAttributes.getTextArray(3) == null) {
            obtainStyledAttributes.getTextArray(1);
        }
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            if (C.f570C == null) {
                C.f570C = new C(29);
            }
            this.f8289x = C.f570C;
            b();
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C2386b.f20387f, i6, 0);
        String string = obtainStyledAttributes2.getString(33);
        this.f8282z = string == null ? obtainStyledAttributes2.getString(7) : string;
        obtainStyledAttributes2.recycle();
    }

    public final CharSequence a() {
        C2385a aVar = this.f8289x;
        if (aVar != null) {
            return aVar.c(this);
        }
        CharSequence a6 = super.a();
        String str = this.f8282z;
        if (str != null) {
            String format = String.format(str, new Object[]{""});
            if (!TextUtils.equals(format, a6)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return format;
            }
        }
        return a6;
    }

    public final Object c(TypedArray typedArray, int i6) {
        return typedArray.getString(i6);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a(context, R.attr.dialogPreferenceStyle, 16842897));
    }
}
