package com.google.android.gms.internal.ads;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;

public abstract class Cs extends AsyncTask {

    /* renamed from: a  reason: collision with root package name */
    public Kq f9234a;

    /* renamed from: b  reason: collision with root package name */
    public final C0956br f9235b;

    public Cs(C0956br brVar) {
        this.f9235b = brVar;
    }

    /* renamed from: a */
    public void onPostExecute(String str) {
        Kq kq = this.f9234a;
        if (kq != null) {
            kq.f10600u = null;
            Cs cs = (Cs) ((ArrayDeque) kq.f10599t).poll();
            kq.f10600u = cs;
            if (cs != null) {
                cs.executeOnExecutor((ThreadPoolExecutor) kq.f10598s, new Object[0]);
            }
        }
    }
}
