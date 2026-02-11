package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class Jo implements ThreadFactory {
    public final Thread newThread(Runnable runnable) {
        int i6 = So.f11890a;
        return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
    }
}
