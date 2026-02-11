package r0;

import A.d;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Objects;
import v5.C2760a;

/* renamed from: r0.a  reason: case insensitive filesystem */
public final class C2618a {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f21238a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21239b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f21240c;

    public C2618a(byte[] bArr, String str, byte[] bArr2) {
        this.f21238a = bArr;
        this.f21239b = str;
        this.f21240c = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2618a)) {
            return false;
        }
        C2618a aVar = (C2618a) obj;
        if (!Arrays.equals(this.f21238a, aVar.f21238a) || !this.f21239b.contentEquals(aVar.f21239b) || !Arrays.equals(this.f21240c, aVar.f21240c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(Arrays.hashCode(this.f21238a)), this.f21239b, Integer.valueOf(Arrays.hashCode(this.f21240c))});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EncryptedTopic=");
        byte[] bArr = this.f21238a;
        Charset charset = C2760a.f22122a;
        sb.append(new String(bArr, charset));
        sb.append(", KeyIdentifier=");
        sb.append(this.f21239b);
        sb.append(", EncapsulatedKey=");
        sb.append(new String(this.f21240c, charset));
        sb.append(" }");
        return d.j("EncryptedTopic { ", sb.toString());
    }
}
