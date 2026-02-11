package com.google.android.gms.internal.ads;

import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.uw  reason: case insensitive filesystem */
public final class C1794uw {

    /* renamed from: a  reason: collision with root package name */
    public final C1179gu f17112a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final String f17113b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Logger f17114c;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.gu] */
    public C1794uw(Class cls) {
        this.f17113b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f17114c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f17112a) {
            try {
                Logger logger2 = this.f17114c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f17113b);
                this.f17114c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
