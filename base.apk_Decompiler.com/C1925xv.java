package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.xv  reason: case insensitive filesystem */
public final class C1925xv implements FilenameFilter {

    /* renamed from: a  reason: collision with root package name */
    public final Pattern f17665a;

    public C1925xv(Pattern pattern) {
        pattern.getClass();
        this.f17665a = pattern;
    }

    public final boolean accept(File file, String str) {
        return this.f17665a.matcher(str).matches();
    }
}
