package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.eD  reason: case insensitive filesystem */
public abstract class C1067eD implements T3 {

    /* renamed from: y  reason: collision with root package name */
    public static final J7 f13998y = J7.x(C1067eD.class);

    /* renamed from: r  reason: collision with root package name */
    public final String f13999r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f14000s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f14001t;

    /* renamed from: u  reason: collision with root package name */
    public ByteBuffer f14002u;

    /* renamed from: v  reason: collision with root package name */
    public long f14003v;

    /* renamed from: w  reason: collision with root package name */
    public long f14004w = -1;

    /* renamed from: x  reason: collision with root package name */
    public C1075ee f14005x;

    public C1067eD(String str) {
        this.f13999r = str;
        this.f14001t = true;
        this.f14000s = true;
    }

    public final void a(C1075ee eeVar, ByteBuffer byteBuffer, long j, R3 r32) {
        this.f14003v = eeVar.b();
        byteBuffer.remaining();
        this.f14004w = j;
        this.f14005x = eeVar;
        eeVar.f14020r.position((int) (eeVar.b() + j));
        this.f14001t = false;
        this.f14000s = false;
        d();
    }

    public final synchronized void b() {
        String str;
        try {
            if (!this.f14001t) {
                J7 j7 = f13998y;
                String str2 = this.f13999r;
                if (str2.length() != 0) {
                    str = "mem mapping ".concat(str2);
                } else {
                    str = new String("mem mapping ");
                }
                j7.p(str);
                C1075ee eeVar = this.f14005x;
                long j = this.f14003v;
                long j5 = this.f14004w;
                ByteBuffer byteBuffer = eeVar.f14020r;
                int position = byteBuffer.position();
                byteBuffer.position((int) j);
                ByteBuffer slice = byteBuffer.slice();
                slice.limit((int) j5);
                byteBuffer.position(position);
                this.f14002u = slice;
                this.f14001t = true;
            }
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public abstract void c(ByteBuffer byteBuffer);

    public final synchronized void d() {
        String str;
        try {
            b();
            J7 j7 = f13998y;
            String str2 = this.f13999r;
            if (str2.length() != 0) {
                str = "parsing details of ".concat(str2);
            } else {
                str = new String("parsing details of ");
            }
            j7.p(str);
            ByteBuffer byteBuffer = this.f14002u;
            if (byteBuffer != null) {
                this.f14000s = true;
                byteBuffer.rewind();
                c(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.f14002u = null;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
