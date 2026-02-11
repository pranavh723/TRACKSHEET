package com.google.android.gms.internal.ads;

import M1.r;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public final class Iq {

    /* renamed from: a  reason: collision with root package name */
    public final Pattern f10363a;

    public Iq() {
        Pattern pattern;
        try {
            pattern = Pattern.compile((String) r.f3035d.f3038c.a(H7.A6));
        } catch (PatternSyntaxException unused) {
            pattern = null;
        }
        this.f10363a = pattern;
    }
}
