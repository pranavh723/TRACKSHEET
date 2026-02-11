package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.p3  reason: case insensitive filesystem */
public final class C1539p3 extends X509Certificate {

    /* renamed from: r  reason: collision with root package name */
    public final X509Certificate f15750r;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f15751s;

    public C1539p3(X509Certificate x509Certificate, byte[] bArr) {
        this.f15750r = x509Certificate;
        this.f15751s = bArr;
    }

    public final void checkValidity() {
        this.f15750r.checkValidity();
    }

    public final int getBasicConstraints() {
        return this.f15750r.getBasicConstraints();
    }

    public final Set getCriticalExtensionOIDs() {
        return this.f15750r.getCriticalExtensionOIDs();
    }

    public final byte[] getEncoded() {
        return this.f15751s;
    }

    public final byte[] getExtensionValue(String str) {
        return this.f15750r.getExtensionValue(str);
    }

    public final Principal getIssuerDN() {
        return this.f15750r.getIssuerDN();
    }

    public final boolean[] getIssuerUniqueID() {
        return this.f15750r.getIssuerUniqueID();
    }

    public final boolean[] getKeyUsage() {
        return this.f15750r.getKeyUsage();
    }

    public final Set getNonCriticalExtensionOIDs() {
        return this.f15750r.getNonCriticalExtensionOIDs();
    }

    public final Date getNotAfter() {
        return this.f15750r.getNotAfter();
    }

    public final Date getNotBefore() {
        return this.f15750r.getNotBefore();
    }

    public final PublicKey getPublicKey() {
        return this.f15750r.getPublicKey();
    }

    public final BigInteger getSerialNumber() {
        return this.f15750r.getSerialNumber();
    }

    public final String getSigAlgName() {
        return this.f15750r.getSigAlgName();
    }

    public final String getSigAlgOID() {
        return this.f15750r.getSigAlgOID();
    }

    public final byte[] getSigAlgParams() {
        return this.f15750r.getSigAlgParams();
    }

    public final byte[] getSignature() {
        return this.f15750r.getSignature();
    }

    public final Principal getSubjectDN() {
        return this.f15750r.getSubjectDN();
    }

    public final boolean[] getSubjectUniqueID() {
        return this.f15750r.getSubjectUniqueID();
    }

    public final byte[] getTBSCertificate() {
        return this.f15750r.getTBSCertificate();
    }

    public final int getVersion() {
        return this.f15750r.getVersion();
    }

    public final boolean hasUnsupportedCriticalExtension() {
        return this.f15750r.hasUnsupportedCriticalExtension();
    }

    public final String toString() {
        return this.f15750r.toString();
    }

    public final void verify(PublicKey publicKey) {
        this.f15750r.verify(publicKey);
    }

    public final void checkValidity(Date date) {
        this.f15750r.checkValidity(date);
    }

    public final void verify(PublicKey publicKey, String str) {
        this.f15750r.verify(publicKey, str);
    }
}
