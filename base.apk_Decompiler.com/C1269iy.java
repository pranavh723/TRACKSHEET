package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.iy  reason: case insensitive filesystem */
public abstract class C1269iy {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f14615a = Logger.getLogger(C1269iy.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicBoolean f14616b = new AtomicBoolean(false);

    public static boolean a() {
        if (f14616b.get()) {
            return true;
        }
        return false;
    }
}
