package androidx.preference;

import F.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.stoopidideas.attendex.R;
import l0.C2385a;
import l0.C2386b;

public class Preference implements Comparable<Preference> {

    /* renamed from: r  reason: collision with root package name */
    public final Context f8283r;

    /* renamed from: s  reason: collision with root package name */
    public final int f8284s;

    /* renamed from: t  reason: collision with root package name */
    public final CharSequence f8285t;

    /* renamed from: u  reason: collision with root package name */
    public final CharSequence f8286u;

    /* renamed from: v  reason: collision with root package name */
    public final String f8287v;

    /* renamed from: w  reason: collision with root package name */
    public final Object f8288w;

    /* renamed from: x  reason: collision with root package name */
    public C2385a f8289x;

    public Preference(Context context, AttributeSet attributeSet, int i6) {
        this.f8284s = Integer.MAX_VALUE;
        this.f8283r = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2386b.f20387f, i6, 0);
        obtainStyledAttributes.getResourceId(23, obtainStyledAttributes.getResourceId(0, 0));
        String string = obtainStyledAttributes.getString(26);
        this.f8287v = string == null ? obtainStyledAttributes.getString(6) : string;
        CharSequence text = obtainStyledAttributes.getText(34);
        this.f8285t = text == null ? obtainStyledAttributes.getText(4) : text;
        CharSequence text2 = obtainStyledAttributes.getText(33);
        this.f8286u = text2 == null ? obtainStyledAttributes.getText(7) : text2;
        this.f8284s = obtainStyledAttributes.getInt(28, obtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        if (obtainStyledAttributes.getString(22) == null) {
            obtainStyledAttributes.getString(13);
        }
        obtainStyledAttributes.getResourceId(27, obtainStyledAttributes.getResourceId(3, R.layout.preference));
        obtainStyledAttributes.getResourceId(35, obtainStyledAttributes.getResourceId(9, 0));
        obtainStyledAttributes.getBoolean(21, obtainStyledAttributes.getBoolean(2, true));
        boolean z3 = obtainStyledAttributes.getBoolean(30, obtainStyledAttributes.getBoolean(5, true));
        obtainStyledAttributes.getBoolean(29, obtainStyledAttributes.getBoolean(1, true));
        if (obtainStyledAttributes.getString(19) == null) {
            obtainStyledAttributes.getString(10);
        }
        obtainStyledAttributes.getBoolean(16, obtainStyledAttributes.getBoolean(16, z3));
        obtainStyledAttributes.getBoolean(17, obtainStyledAttributes.getBoolean(17, z3));
        if (obtainStyledAttributes.hasValue(18)) {
            this.f8288w = c(obtainStyledAttributes, 18);
        } else if (obtainStyledAttributes.hasValue(11)) {
            this.f8288w = c(obtainStyledAttributes, 11);
        }
        obtainStyledAttributes.getBoolean(31, obtainStyledAttributes.getBoolean(12, true));
        if (obtainStyledAttributes.hasValue(32)) {
            obtainStyledAttributes.getBoolean(32, obtainStyledAttributes.getBoolean(14, true));
        }
        obtainStyledAttributes.getBoolean(24, obtainStyledAttributes.getBoolean(15, false));
        obtainStyledAttributes.getBoolean(25, obtainStyledAttributes.getBoolean(25, true));
        obtainStyledAttributes.getBoolean(20, obtainStyledAttributes.getBoolean(20, false));
        obtainStyledAttributes.recycle();
    }

    public CharSequence a() {
        C2385a aVar = this.f8289x;
        if (aVar != null) {
            return aVar.c(this);
        }
        return this.f8286u;
    }

    public void b() {
    }

    public Object c(TypedArray typedArray, int i6) {
        return null;
    }

    public final int compareTo(Object obj) {
        Preference preference = (Preference) obj;
        int i6 = preference.f8284s;
        int i7 = this.f8284s;
        if (i7 != i6) {
            return i7 - i6;
        }
        CharSequence charSequence = preference.f8285t;
        CharSequence charSequence2 = this.f8285t;
        if (charSequence2 == charSequence) {
            return 0;
        }
        if (charSequence2 == null) {
            return 1;
        }
        if (charSequence == null) {
            return -1;
        }
        return charSequence2.toString().compareToIgnoreCase(charSequence.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f8285t;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence a6 = a();
        if (!TextUtils.isEmpty(a6)) {
            sb.append(a6);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a(context, R.attr.preferenceStyle, 16842894));
    }
}
