package com.google.android.gms.internal.ads;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.google.android.gms.internal.ads.te  reason: case insensitive filesystem */
public final class C1732te extends SSLSocketFactory {

    /* renamed from: a  reason: collision with root package name */
    public final SSLSocketFactory f16723a = ((SSLSocketFactory) SSLSocketFactory.getDefault());

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1776ue f16724b;

    public C1732te(C1776ue ueVar) {
        this.f16724b = ueVar;
    }

    public final void a(Socket socket) {
        C1776ue ueVar = this.f16724b;
        int i6 = ueVar.I;
        if (i6 > 0) {
            socket.setReceiveBufferSize(i6);
        }
        ueVar.f16945J.add(socket);
    }

    public final Socket createSocket(String str, int i6) {
        Socket createSocket = this.f16723a.createSocket(str, i6);
        a(createSocket);
        return createSocket;
    }

    public final String[] getDefaultCipherSuites() {
        return this.f16723a.getDefaultCipherSuites();
    }

    public final String[] getSupportedCipherSuites() {
        return this.f16723a.getSupportedCipherSuites();
    }

    public final Socket createSocket(String str, int i6, InetAddress inetAddress, int i7) {
        Socket createSocket = this.f16723a.createSocket(str, i6, inetAddress, i7);
        a(createSocket);
        return createSocket;
    }

    public final Socket createSocket(InetAddress inetAddress, int i6) {
        Socket createSocket = this.f16723a.createSocket(inetAddress, i6);
        a(createSocket);
        return createSocket;
    }

    public final Socket createSocket(InetAddress inetAddress, int i6, InetAddress inetAddress2, int i7) {
        Socket createSocket = this.f16723a.createSocket(inetAddress, i6, inetAddress2, i7);
        a(createSocket);
        return createSocket;
    }

    public final Socket createSocket(Socket socket, String str, int i6, boolean z3) {
        Socket createSocket = this.f16723a.createSocket(socket, str, i6, z3);
        a(createSocket);
        return createSocket;
    }
}
