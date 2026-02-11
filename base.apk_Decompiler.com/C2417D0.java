package n;

import a.C0491a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import i.a;

/* renamed from: n.D0  reason: case insensitive filesystem */
public abstract class C2417D0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f20575a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f20576b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f20577c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f20578d = {16842919};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f20579e = {16842912};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f20580f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f20581g = new int[1];

    public static void a(Context context, View view) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a.f19786h);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i6) {
        ColorStateList d6 = d(context, i6);
        if (d6 != null && d6.isStateful()) {
            return d6.getColorForState(f20576b, d6.getDefaultColor());
        }
        ThreadLocal threadLocal = f20575a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f6 = typedValue.getFloat();
        int c2 = c(context, i6);
        int round = Math.round(((float) Color.alpha(c2)) * f6);
        int i7 = G.a.f2079a;
        if (round >= 0 && round <= 255) {
            return (c2 & 16777215) | (round << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    public static int c(Context context, int i6) {
        int[] iArr = f20581g;
        iArr[0] = i6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList d(Context context, int i6) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f20581g;
        iArr[0] = i6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = C0491a.m(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
