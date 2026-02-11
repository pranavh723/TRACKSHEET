package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

public final class XE extends AudioTrack$StreamEventCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1663rx f12700a;

    public XE(C1663rx rxVar) {
        this.f12700a = rxVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i6) {
        audioTrack.equals(((YE) this.f12700a.f16343s).f12850p);
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(((YE) this.f12700a.f16343s).f12850p)) {
            ((YE) this.f12700a.f16343s).f12824M = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        audioTrack.equals(((YE) this.f12700a.f16343s).f12850p);
    }
}
