package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

public final class WB extends C1703st {

    /* renamed from: A  reason: collision with root package name */
    public InetAddress f12518A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f12519B;

    /* renamed from: C  reason: collision with root package name */
    public int f12520C;

    /* renamed from: v  reason: collision with root package name */
    public final byte[] f12521v;

    /* renamed from: w  reason: collision with root package name */
    public final DatagramPacket f12522w;

    /* renamed from: x  reason: collision with root package name */
    public Uri f12523x;

    /* renamed from: y  reason: collision with root package name */
    public DatagramSocket f12524y;

    /* renamed from: z  reason: collision with root package name */
    public MulticastSocket f12525z;

    public WB() {
        super(true);
        byte[] bArr = new byte[2000];
        this.f12521v = bArr;
        this.f12522w = new DatagramPacket(bArr, 0, 2000);
    }

    public final long a(Dw dw) {
        Uri uri = dw.f9395a;
        this.f12523x = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f12523x.getPort();
        g(dw);
        try {
            this.f12518A = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f12518A, port);
            if (this.f12518A.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f12525z = multicastSocket;
                multicastSocket.joinGroup(this.f12518A);
                this.f12524y = this.f12525z;
            } else {
                this.f12524y = new DatagramSocket(inetSocketAddress);
            }
            this.f12524y.setSoTimeout(8000);
            this.f12519B = true;
            k(dw);
            return -1;
        } catch (SecurityException e4) {
            throw new C1266iv(2006, (Exception) e4);
        } catch (IOException e6) {
            throw new C1266iv(2001, (Exception) e6);
        }
    }

    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f12520C;
        DatagramPacket datagramPacket = this.f12522w;
        if (i8 == 0) {
            try {
                DatagramSocket datagramSocket = this.f12524y;
                if (datagramSocket != null) {
                    datagramSocket.receive(datagramPacket);
                    int length = datagramPacket.getLength();
                    this.f12520C = length;
                    w(length);
                } else {
                    throw null;
                }
            } catch (SocketTimeoutException e4) {
                throw new C1266iv(2002, (Exception) e4);
            } catch (IOException e6) {
                throw new C1266iv(2001, (Exception) e6);
            }
        }
        int length2 = datagramPacket.getLength();
        int i9 = this.f12520C;
        int min = Math.min(i9, i7);
        System.arraycopy(this.f12521v, length2 - i9, bArr, i6, min);
        this.f12520C -= min;
        return min;
    }

    public final void h() {
        this.f12523x = null;
        MulticastSocket multicastSocket = this.f12525z;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f12518A;
                if (inetAddress != null) {
                    multicastSocket.leaveGroup(inetAddress);
                    this.f12525z = null;
                } else {
                    throw null;
                }
            } catch (IOException unused) {
            }
        }
        DatagramSocket datagramSocket = this.f12524y;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f12524y = null;
        }
        this.f12518A = null;
        this.f12520C = 0;
        if (this.f12519B) {
            this.f12519B = false;
            f();
        }
    }

    public final Uri j() {
        return this.f12523x;
    }
}
