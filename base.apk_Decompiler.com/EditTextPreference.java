package androidx.preference;

import android.content.res.TypedArray;

public class EditTextPreference extends DialogPreference {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditTextPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130903257(0x7f0300d9, float:1.7413327E38)
            r1 = 16842898(0x1010092, float:2.3693967E-38)
            int r0 = F.b.a(r4, r0, r1)
            r3.<init>(r4, r5, r0)
            int[] r1 = l0.C2386b.f20384c
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r0, r2)
            boolean r5 = r4.getBoolean(r2, r2)
            boolean r5 = r4.getBoolean(r2, r5)
            if (r5 == 0) goto L_0x002f
            B2.B r5 = B2.B.f552D
            if (r5 != 0) goto L_0x002b
            B2.B r5 = new B2.B
            r0 = 29
            r5.<init>(r0)
            B2.B.f552D = r5
        L_0x002b:
            B2.B r5 = B2.B.f552D
            r3.f8289x = r5
        L_0x002f:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.EditTextPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final Object c(TypedArray typedArray, int i6) {
        return typedArray.getString(i6);
    }
}
