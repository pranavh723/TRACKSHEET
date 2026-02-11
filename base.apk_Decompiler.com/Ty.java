package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class Ty implements Xy {

    /* renamed from: a  reason: collision with root package name */
    public final String f12056a;

    /* renamed from: b  reason: collision with root package name */
    public final C0932bB f12057b;

    /* renamed from: c  reason: collision with root package name */
    public final C1283jB f12058c;

    /* renamed from: d  reason: collision with root package name */
    public final int f12059d;

    /* renamed from: e  reason: collision with root package name */
    public final HA f12060e;

    /* renamed from: f  reason: collision with root package name */
    public final Integer f12061f;

    public Ty(String str, C0932bB bBVar, C1283jB jBVar, int i6, HA ha, Integer num) {
        this.f12056a = str;
        this.f12057b = bBVar;
        this.f12058c = jBVar;
        this.f12059d = i6;
        this.f12060e = ha;
        this.f12061f = num;
    }

    public static Ty a(String str, C1283jB jBVar, int i6, HA ha, Integer num) {
        if (ha == HA.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new Ty(str, C0963bz.a(str), jBVar, i6, ha, num);
    }
}
