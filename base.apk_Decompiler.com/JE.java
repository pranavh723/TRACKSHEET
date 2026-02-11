package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

public final class JE extends AudioDeviceCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0862Yb f10428a;

    public /* synthetic */ JE(C0862Yb yb) {
        this.f10428a = yb;
    }

    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0862Yb yb = this.f10428a;
        yb.i(IE.b((Context) yb.f12872r, (C1960ym) yb.f12880z, (C1262iq) yb.f12879y));
    }

    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0862Yb yb = this.f10428a;
        C1262iq iqVar = (C1262iq) yb.f12879y;
        int i6 = So.f11890a;
        int length = audioDeviceInfoArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                break;
            } else if (Objects.equals(audioDeviceInfoArr[i7], iqVar)) {
                yb.f12879y = null;
                break;
            } else {
                i7++;
            }
        }
        yb.i(IE.b((Context) yb.f12872r, (C1960ym) yb.f12880z, (C1262iq) yb.f12879y));
    }
}
