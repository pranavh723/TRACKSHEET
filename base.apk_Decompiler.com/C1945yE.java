package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Base64;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.android.gms.internal.ads.yE  reason: case insensitive filesystem */
public final /* synthetic */ class C1945yE implements C1343kk, C0959bu, BF, AF, Hi {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f17720r;

    public /* synthetic */ C1945yE(int i6) {
        this.f17720r = i6;
    }

    public MediaCodecInfo A(int i6) {
        return MediaCodecList.getCodecInfoAt(i6);
    }

    public int a() {
        return MediaCodecList.getCodecCount();
    }

    public boolean b() {
        return false;
    }

    public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if (!"secure-playback".equals(str) || !"video/avc".equals(str2)) {
            return false;
        }
        return true;
    }

    public boolean e(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m39k(Object obj) {
        switch (this.f17720r) {
            case 0:
                C1857wE wEVar = (C1857wE) obj;
                return;
            case 1:
                C1857wE wEVar2 = (C1857wE) obj;
                return;
            case 2:
                C1857wE wEVar3 = (C1857wE) obj;
                return;
            case 3:
                C1857wE wEVar4 = (C1857wE) obj;
                return;
            case 4:
                C1857wE wEVar5 = (C1857wE) obj;
                return;
            case 5:
                C1857wE wEVar6 = (C1857wE) obj;
                return;
            case 6:
                C1857wE wEVar7 = (C1857wE) obj;
                return;
            case 7:
                C1857wE wEVar8 = (C1857wE) obj;
                return;
            case 8:
                C1857wE wEVar9 = (C1857wE) obj;
                return;
            case 9:
                C1857wE wEVar10 = (C1857wE) obj;
                return;
            case 10:
                C1857wE wEVar11 = (C1857wE) obj;
                return;
            case 16:
                ((C1552pG) obj).getClass();
                return;
            default:
                ((ExecutorService) obj).shutdown();
                return;
        }
    }

    public C1945yE(Context context) {
        this.f17720r = 15;
        new Xr(context, 3);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap.clear();
        hashMap2.clear();
    }

    /* renamed from: a  reason: collision with other method in class */
    public Object m38a() {
        byte[] bArr = new byte[12];
        CE.f9101h.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    public int k(Object obj) {
        HashMap hashMap = CF.f9109a;
        String str = ((C1770uF) obj).f16909a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (So.f11890a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
