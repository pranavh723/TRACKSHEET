package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import n.C2477s;

public final class K7 {

    /* renamed from: b  reason: collision with root package name */
    public static final K7 f10519b = new K7(0);

    /* renamed from: c  reason: collision with root package name */
    public static final K7 f10520c = new K7(1);

    /* renamed from: d  reason: collision with root package name */
    public static final K7 f10521d = new K7(2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10522a;

    public /* synthetic */ K7(int i6) {
        this.f10522a = i6;
    }

    public static final String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < str.length() && str.charAt(i7) == ',') {
            i7++;
        }
        while (length > 0) {
            int i8 = length - 1;
            if (str.charAt(i8) != ',') {
                break;
            }
            length = i8;
        }
        if (length < i7) {
            return null;
        }
        if (i7 != 0) {
            i6 = i7;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i6, length);
    }

    public final String a(String str, String str2) {
        switch (this.f10522a) {
            case 0:
                return str2;
            case 1:
                if (str != null) {
                    return str;
                }
                return str2;
            default:
                String b6 = b(str);
                String b7 = b(str2);
                if (TextUtils.isEmpty(b6)) {
                    return b7;
                }
                if (TextUtils.isEmpty(b7)) {
                    return b6;
                }
                return C2477s.e(b6, ",", b7);
        }
    }
}
