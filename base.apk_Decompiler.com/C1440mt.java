package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.google.android.gms.internal.ads.mt  reason: case insensitive filesystem */
public class C1440mt extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15311a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1440mt(Looper looper, int i6, boolean z3) {
        super(looper);
        this.f15311a = i6;
    }

    public void a(Message message) {
        super.dispatchMessage(message);
    }

    public void dispatchMessage(Message message) {
        switch (this.f15311a) {
            case 0:
                a(message);
                return;
            default:
                super.dispatchMessage(message);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1440mt(Looper looper, Handler.Callback callback, int i6) {
        super(looper, callback);
        this.f15311a = i6;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1440mt(Looper looper, int i6) {
        super(looper);
        this.f15311a = i6;
        switch (i6) {
            case 1:
                super(looper);
                Looper.getMainLooper();
                return;
            case 2:
                super(looper);
                Looper.getMainLooper();
                return;
            case 4:
                super(looper);
                Looper.getMainLooper();
                return;
            default:
                Looper.getMainLooper();
                return;
        }
    }
}
