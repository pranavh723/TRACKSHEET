package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.n3  reason: case insensitive filesystem */
public final class C1451n3 {

    /* renamed from: a  reason: collision with root package name */
    public long f15329a;

    /* renamed from: b  reason: collision with root package name */
    public long f15330b;

    /* renamed from: c  reason: collision with root package name */
    public long f15331c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f15332d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f15333e;

    public /* synthetic */ C1451n3(ByteBuffer byteBuffer, long j, long j5, long j6, ByteBuffer byteBuffer2) {
        this.f15332d = byteBuffer;
        this.f15329a = j;
        this.f15330b = j5;
        this.f15331c = j6;
        this.f15333e = byteBuffer2;
    }

    public C1451n3(AudioTrack audioTrack) {
        this.f15332d = audioTrack;
        this.f15333e = new AudioTimestamp();
    }
}
