package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.mB  reason: case insensitive filesystem */
public final class C1415mB extends C0520j {

    /* renamed from: c  reason: collision with root package name */
    public final Iterator f15181c;

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f15182d;

    /* renamed from: e  reason: collision with root package name */
    public int f15183e;

    /* renamed from: f  reason: collision with root package name */
    public int f15184f;

    /* renamed from: g  reason: collision with root package name */
    public int f15185g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    public int f15186h;

    /* renamed from: i  reason: collision with root package name */
    public int f15187i;
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public long f15188k;

    /* renamed from: l  reason: collision with root package name */
    public long f15189l;

    public /* synthetic */ C1415mB(int i6, ArrayList arrayList) {
        this.f15183e = i6;
        this.f15181c = arrayList.iterator();
        this.f15187i = 0;
        if (i6 == 0) {
            this.f15182d = GB.f9724c;
            this.j = 0;
            this.f15188k = 0;
            this.f15189l = 0;
            return;
        }
        g0();
    }

    public final boolean D() {
        return (((long) this.f15187i) + this.j) - this.f15188k == ((long) this.f15183e);
    }

    public final boolean E() {
        if (l0() != 0) {
            return true;
        }
        return false;
    }

    public final double I() {
        return Double.longBitsToDouble(k0());
    }

    public final float J() {
        return Float.intBitsToFloat(i0());
    }

    public final int K() {
        return (int) ((((long) this.f15187i) + this.j) - this.f15188k);
    }

    public final int L(int i6) {
        if (i6 >= 0) {
            int K4 = K() + i6;
            int i7 = this.f15185g;
            if (K4 <= i7) {
                this.f15185g = K4;
                int i8 = this.f15183e + this.f15184f;
                this.f15183e = i8;
                if (i8 > K4) {
                    int i9 = i8 - K4;
                    this.f15184f = i9;
                    this.f15183e = i8 - i9;
                    return i7;
                }
                this.f15184f = 0;
                return i7;
            }
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int M() {
        return j0();
    }

    public final int N() {
        return i0();
    }

    public final int O() {
        return j0();
    }

    public final int P() {
        return i0();
    }

    public final int Q() {
        return C0520j.F(j0());
    }

    public final int R() {
        if (D()) {
            this.f15186h = 0;
            return 0;
        }
        int j02 = j0();
        this.f15186h = j02;
        if ((j02 >>> 3) != 0) {
            return j02;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public final int S() {
        return j0();
    }

    public final long T() {
        return k0();
    }

    public final long U() {
        return l0();
    }

    public final long V() {
        return k0();
    }

    public final long W() {
        return C0520j.G(l0());
    }

    public final long X() {
        return l0();
    }

    public final C1197hB Y() {
        int j02 = j0();
        if (j02 > 0) {
            long j5 = this.f15189l;
            long j6 = this.j;
            long j7 = (long) j02;
            if (j7 <= j5 - j6) {
                byte[] bArr = new byte[j02];
                C1460nC.f15353c.b1(j6, bArr, 0, j7);
                this.j += j7;
                C1197hB hBVar = C1283jB.f14671s;
                return new C1197hB(bArr);
            }
        }
        if (j02 > 0 && j02 <= e0()) {
            byte[] bArr2 = new byte[j02];
            f0(j02, bArr2);
            C1197hB hBVar2 = C1283jB.f14671s;
            return new C1197hB(bArr2);
        } else if (j02 == 0) {
            return C1283jB.f14671s;
        } else {
            if (j02 < 0) {
                throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final String Z() {
        int j02 = j0();
        if (j02 > 0) {
            long j5 = this.f15189l;
            long j6 = this.j;
            long j7 = (long) j02;
            if (j7 <= j5 - j6) {
                byte[] bArr = new byte[j02];
                C1460nC.f15353c.b1(j6, bArr, 0, j7);
                String str = new String(bArr, GB.f9722a);
                this.j += j7;
                return str;
            }
        }
        if (j02 > 0 && j02 <= e0()) {
            byte[] bArr2 = new byte[j02];
            f0(j02, bArr2);
            return new String(bArr2, GB.f9722a);
        } else if (j02 == 0) {
            return "";
        } else {
            if (j02 < 0) {
                throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final String a0() {
        String str;
        int j02 = j0();
        if (j02 > 0) {
            long j5 = this.f15189l;
            long j6 = this.j;
            long j7 = (long) j02;
            if (j7 <= j5 - j6) {
                long j8 = j6 - this.f15188k;
                ByteBuffer byteBuffer = this.f15182d;
                int i6 = (int) j8;
                C1578pz pzVar = C1548pC.f15768a;
                if (byteBuffer.hasArray()) {
                    int arrayOffset = byteBuffer.arrayOffset();
                    C1548pC.f15768a.getClass();
                    str = C1578pz.m(byteBuffer.array(), arrayOffset + i6, j02);
                } else if (byteBuffer.isDirect()) {
                    str = C1578pz.n(i6, byteBuffer, j02);
                } else {
                    str = C1578pz.n(i6, byteBuffer, j02);
                }
                this.j += j7;
                return str;
            }
        }
        if (j02 >= 0 && j02 <= e0()) {
            byte[] bArr = new byte[j02];
            f0(j02, bArr);
            C1548pC.f15768a.getClass();
            return C1578pz.m(bArr, 0, j02);
        } else if (j02 == 0) {
            return "";
        } else {
            if (j02 <= 0) {
                throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final void b0() {
        if (this.f15186h != 0) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final void c0(int i6) {
        this.f15185g = i6;
        int i7 = this.f15183e + this.f15184f;
        this.f15183e = i7;
        if (i7 > i6) {
            int i8 = i7 - i6;
            this.f15184f = i8;
            this.f15183e = i7 - i8;
            return;
        }
        this.f15184f = 0;
    }

    public final long d0() {
        long j5 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            byte h02 = h0();
            j5 |= ((long) (h02 & Byte.MAX_VALUE)) << i6;
            if ((h02 & 128) == 0) {
                return j5;
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }

    public final int e0() {
        return (int) ((((long) (this.f15183e - this.f15187i)) - this.j) + this.f15188k);
    }

    public final void f0(int i6, byte[] bArr) {
        if (i6 <= e0()) {
            int i7 = i6;
            while (i7 > 0) {
                if (this.f15189l - this.j == 0) {
                    if (this.f15181c.hasNext()) {
                        g0();
                    } else {
                        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                }
                int min = Math.min(i7, (int) (this.f15189l - this.j));
                long j5 = (long) min;
                byte[] bArr2 = bArr;
                C1460nC.f15353c.b1(this.j, bArr2, (long) (i6 - i7), j5);
                i7 -= min;
                this.j += j5;
                bArr = bArr2;
            }
        } else if (i6 > 0) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final void g0() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f15181c.next();
        this.f15182d = byteBuffer;
        this.f15187i += (int) (this.j - this.f15188k);
        long position = (long) byteBuffer.position();
        this.j = position;
        this.f15188k = position;
        this.f15189l = (long) this.f15182d.limit();
        long f6 = C1460nC.f(this.f15182d);
        this.j += f6;
        this.f15188k += f6;
        this.f15189l += f6;
    }

    public final byte h0() {
        if (this.f15189l - this.j == 0) {
            if (this.f15181c.hasNext()) {
                g0();
            } else {
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        long j5 = this.j;
        this.j = 1 + j5;
        return C1460nC.f15353c.W0(j5);
    }

    public final int i0() {
        long j5 = this.f15189l;
        long j6 = this.j;
        if (j5 - j6 >= 4) {
            this.j = 4 + j6;
            C1416mC mCVar = C1460nC.f15353c;
            return ((mCVar.W0(j6 + 3) & 255) << 24) | (mCVar.W0(j6) & 255) | ((mCVar.W0(1 + j6) & 255) << 8) | ((mCVar.W0(2 + j6) & 255) << 16);
        }
        return (h0() & 255) | ((h0() & 255) << 8) | ((h0() & 255) << 16) | ((h0() & 255) << 24);
    }

    public final int j0() {
        byte b6;
        byte b7;
        long j5 = this.j;
        if (this.f15189l != j5) {
            long j6 = j5 + 1;
            C1416mC mCVar = C1460nC.f15353c;
            byte W02 = mCVar.W0(j5);
            if (W02 >= 0) {
                this.j++;
                return W02;
            } else if (this.f15189l - this.j >= 10) {
                long j7 = 2 + j5;
                byte W03 = (mCVar.W0(j6) << 7) ^ W02;
                if (W03 < 0) {
                    b6 = W03 ^ Byte.MIN_VALUE;
                } else {
                    long j8 = 3 + j5;
                    byte W04 = (mCVar.W0(j7) << 14) ^ W03;
                    if (W04 >= 0) {
                        b7 = W04 ^ 16256;
                    } else {
                        long j9 = 4 + j5;
                        byte W05 = W04 ^ (mCVar.W0(j8) << 21);
                        if (W05 < 0) {
                            b6 = -2080896 ^ W05;
                        } else {
                            j8 = 5 + j5;
                            byte W06 = mCVar.W0(j9);
                            byte b8 = (W05 ^ (W06 << 28)) ^ 266354560;
                            if (W06 < 0) {
                                j9 = 6 + j5;
                                if (mCVar.W0(j8) < 0) {
                                    j8 = 7 + j5;
                                    if (mCVar.W0(j9) < 0) {
                                        j9 = 8 + j5;
                                        if (mCVar.W0(j8) < 0) {
                                            j8 = 9 + j5;
                                            if (mCVar.W0(j9) < 0) {
                                                long j10 = j5 + 10;
                                                if (mCVar.W0(j8) >= 0) {
                                                    long j11 = j10;
                                                    b6 = b8;
                                                    j7 = j11;
                                                }
                                            }
                                        }
                                    }
                                }
                                b6 = b8;
                            }
                            b7 = b8;
                        }
                        j7 = j9;
                    }
                    j7 = j8;
                }
                this.j = j7;
                return b6;
            }
        }
        return (int) d0();
    }

    public final long k0() {
        long j5 = this.f15189l;
        long j6 = this.j;
        if (j5 - j6 >= 8) {
            this.j = 8 + j6;
            C1416mC mCVar = C1460nC.f15353c;
            long j7 = j6;
            return (((long) mCVar.W0(j6)) & 255) | ((((long) mCVar.W0(j7 + 1)) & 255) << 8) | ((((long) mCVar.W0(j7 + 2)) & 255) << 16) | ((((long) mCVar.W0(j7 + 3)) & 255) << 24) | ((((long) mCVar.W0(j7 + 4)) & 255) << 32) | ((((long) mCVar.W0(j7 + 5)) & 255) << 40) | ((((long) mCVar.W0(j7 + 6)) & 255) << 48) | ((((long) mCVar.W0(j7 + 7)) & 255) << 56);
        }
        return ((((long) h0()) & 255) << 56) | (((long) h0()) & 255) | ((((long) h0()) & 255) << 8) | ((((long) h0()) & 255) << 16) | ((((long) h0()) & 255) << 24) | ((((long) h0()) & 255) << 32) | ((((long) h0()) & 255) << 40) | ((((long) h0()) & 255) << 48);
    }

    public final long l0() {
        long j5;
        long j6;
        long j7;
        long j8 = this.j;
        if (this.f15189l != j8) {
            long j9 = j8 + 1;
            C1416mC mCVar = C1460nC.f15353c;
            byte W02 = mCVar.W0(j8);
            if (W02 >= 0) {
                this.j++;
                return (long) W02;
            } else if (this.f15189l - this.j >= 10) {
                long j10 = 2 + j8;
                byte W03 = (mCVar.W0(j9) << 7) ^ W02;
                if (W03 < 0) {
                    j5 = (long) (W03 ^ Byte.MIN_VALUE);
                } else {
                    long j11 = 3 + j8;
                    byte W04 = (mCVar.W0(j10) << 14) ^ W03;
                    if (W04 >= 0) {
                        j5 = (long) (W04 ^ 16256);
                    } else {
                        long j12 = 4 + j8;
                        byte W05 = W04 ^ (mCVar.W0(j11) << 21);
                        if (W05 < 0) {
                            j5 = (long) (-2080896 ^ W05);
                            j10 = j12;
                        } else {
                            j11 = 5 + j8;
                            long W06 = (((long) mCVar.W0(j12)) << 28) ^ ((long) W05);
                            if (W06 >= 0) {
                                j7 = 266354560;
                            } else {
                                long j13 = 6 + j8;
                                long W07 = W06 ^ (((long) mCVar.W0(j11)) << 35);
                                if (W07 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    j11 = 7 + j8;
                                    W06 = W07 ^ (((long) mCVar.W0(j13)) << 42);
                                    if (W06 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        j13 = 8 + j8;
                                        W07 = W06 ^ (((long) mCVar.W0(j11)) << 49);
                                        if (W07 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            j11 = 9 + j8;
                                            long W08 = (W07 ^ (((long) mCVar.W0(j13)) << 56)) ^ 71499008037633920L;
                                            if (W08 < 0) {
                                                long j14 = j8 + 10;
                                                if (((long) mCVar.W0(j11)) >= 0) {
                                                    long j15 = W08;
                                                    j10 = j14;
                                                    j5 = j15;
                                                }
                                            } else {
                                                j5 = W08;
                                            }
                                        }
                                    }
                                }
                                j5 = j6 ^ W07;
                                j10 = j13;
                            }
                            j5 = j7 ^ W06;
                        }
                    }
                    j10 = j11;
                }
                this.j = j10;
                return j5;
            }
        }
        return d0();
    }
}
