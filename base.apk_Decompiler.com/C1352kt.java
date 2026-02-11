package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.gms.internal.ads.kt  reason: case insensitive filesystem */
public final class C1352kt extends C1703st {

    /* renamed from: v  reason: collision with root package name */
    public final AssetManager f14901v;

    /* renamed from: w  reason: collision with root package name */
    public Uri f14902w;

    /* renamed from: x  reason: collision with root package name */
    public InputStream f14903x;

    /* renamed from: y  reason: collision with root package name */
    public long f14904y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f14905z;

    public C1352kt(Context context) {
        super(false);
        this.f14901v = context.getAssets();
    }

    public final long a(Dw dw) {
        int i6;
        try {
            Uri uri = dw.f9395a;
            long j = dw.f9397c;
            this.f14902w = uri;
            String path = uri.getPath();
            if (path != null) {
                if (path.startsWith("/android_asset/")) {
                    path = path.substring(15);
                } else if (path.startsWith("/")) {
                    path = path.substring(1);
                }
                g(dw);
                InputStream open = this.f14901v.open(path, 1);
                this.f14903x = open;
                if (open.skip(j) >= j) {
                    long j5 = dw.f9398d;
                    if (j5 != -1) {
                        this.f14904y = j5;
                    } else {
                        long available = (long) this.f14903x.available();
                        this.f14904y = available;
                        if (available == 2147483647L) {
                            this.f14904y = -1;
                        }
                    }
                    this.f14905z = true;
                    k(dw);
                    return this.f14904y;
                }
                throw new C1266iv(2008, (Exception) null);
            }
            throw null;
        } catch (C1046dt e4) {
            throw e4;
        } catch (IOException e6) {
            if (true != (e6 instanceof FileNotFoundException)) {
                i6 = 2000;
            } else {
                i6 = 2005;
            }
            throw new C1266iv(i6, (Exception) e6);
        }
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        long j = this.f14904y;
        if (j != 0) {
            if (j != -1) {
                try {
                    i7 = (int) Math.min(j, (long) i7);
                } catch (IOException e4) {
                    throw new C1266iv(2000, (Exception) e4);
                }
            }
            InputStream inputStream = this.f14903x;
            int i8 = So.f11890a;
            int read = inputStream.read(bArr, i6, i7);
            if (read != -1) {
                long j5 = this.f14904y;
                if (j5 != -1) {
                    this.f14904y = j5 - ((long) read);
                }
                w(read);
                return read;
            }
        }
        return -1;
    }

    public final void h() {
        this.f14902w = null;
        try {
            InputStream inputStream = this.f14903x;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f14903x = null;
            if (this.f14905z) {
                this.f14905z = false;
                f();
            }
        } catch (IOException e4) {
            throw new C1266iv(2000, (Exception) e4);
        } catch (Throwable th) {
            this.f14903x = null;
            if (this.f14905z) {
                this.f14905z = false;
                f();
            }
            throw th;
        }
    }

    public final Uri j() {
        return this.f14902w;
    }
}
