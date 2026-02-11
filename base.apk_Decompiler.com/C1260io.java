package com.google.android.gms.internal.ads;

import M1.C0156o0;
import M1.f1;
import Q1.j;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.io  reason: case insensitive filesystem */
public final class C1260io implements Th {

    /* renamed from: r  reason: collision with root package name */
    public final AtomicReference f14600r = new AtomicReference();

    public final void e(f1 f1Var) {
        Object obj = this.f14600r.get();
        if (obj != null) {
            try {
                ((C0156o0) obj).o1(f1Var);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            } catch (NullPointerException e6) {
                j.j("NullPointerException occurs when invoking a method from a delegating listener.", e6);
            }
        }
    }
}
