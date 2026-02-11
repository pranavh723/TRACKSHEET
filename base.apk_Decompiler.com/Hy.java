package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public final class Hy extends C1703st {

    /* renamed from: v  reason: collision with root package name */
    public RandomAccessFile f10236v;

    /* renamed from: w  reason: collision with root package name */
    public Uri f10237w;

    /* renamed from: x  reason: collision with root package name */
    public long f10238x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f10239y;

    public final long a(Dw dw) {
        Uri uri = dw.f9395a;
        long j = dw.f9397c;
        this.f10237w = uri;
        g(dw);
        int i6 = 2006;
        try {
            String path = uri.getPath();
            if (path != null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
                this.f10236v = randomAccessFile;
                try {
                    randomAccessFile.seek(j);
                    long j5 = dw.f9398d;
                    if (j5 == -1) {
                        j5 = this.f10236v.length() - j;
                    }
                    this.f10238x = j5;
                    if (j5 >= 0) {
                        this.f10239y = true;
                        k(dw);
                        return this.f10238x;
                    }
                    throw new C1266iv(2008, (String) null, (Exception) null);
                } catch (IOException e4) {
                    throw new C1266iv(2000, (Exception) e4);
                }
            } else {
                throw null;
            }
        } catch (FileNotFoundException e6) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new C1266iv(1004, "uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=" + uri.getPath() + ",query=" + uri.getQuery() + ",fragment=" + uri.getFragment(), e6);
            }
            if (!(e6.getCause() instanceof ErrnoException) || ((ErrnoException) e6.getCause()).errno != OsConstants.EACCES) {
                i6 = 2005;
            }
            throw new C1266iv(i6, (Exception) e6);
        } catch (SecurityException e7) {
            throw new C1266iv(2006, (Exception) e7);
        } catch (RuntimeException e8) {
            throw new C1266iv(2000, (Exception) e8);
        }
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        long j = this.f10238x;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f10236v;
            int i8 = So.f11890a;
            int read = randomAccessFile.read(bArr, i6, (int) Math.min(j, (long) i7));
            if (read > 0) {
                this.f10238x -= (long) read;
                w(read);
            }
            return read;
        } catch (IOException e4) {
            throw new C1266iv(2000, (Exception) e4);
        }
    }

    public final void h() {
        this.f10237w = null;
        try {
            RandomAccessFile randomAccessFile = this.f10236v;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.f10236v = null;
            if (this.f10239y) {
                this.f10239y = false;
                f();
            }
        } catch (IOException e4) {
            throw new C1266iv(2000, (Exception) e4);
        } catch (Throwable th) {
            this.f10236v = null;
            if (this.f10239y) {
                this.f10239y = false;
                f();
            }
            throw th;
        }
    }

    public final Uri j() {
        return this.f10237w;
    }
}
