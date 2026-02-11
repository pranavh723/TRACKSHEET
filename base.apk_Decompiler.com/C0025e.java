package B2;

import E2.b;
import E2.e;
import E2.f;
import I1.a;
import I1.d;
import P1.C0347p;
import Q.g;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.measurement.E1;
import io.flutter.Build;

/* renamed from: B2.e  reason: case insensitive filesystem */
public final class C0025e implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1024a;

    public /* synthetic */ C0025e(int i6) {
        this.f1024a = i6;
    }

    public static void a(C0081x xVar, Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, xVar.f1377r);
        E1.K(parcel, 3, xVar.f1378s, i6);
        E1.L(parcel, 4, xVar.f1379t);
        E1.V(parcel, 5, 8);
        parcel.writeLong(xVar.f1380u);
        E1.T(parcel, R6);
    }

    public static void b(c2 c2Var, Parcel parcel) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(c2Var.f1006r);
        E1.L(parcel, 2, c2Var.f1007s);
        E1.V(parcel, 3, 8);
        parcel.writeLong(c2Var.f1008t);
        Long l5 = c2Var.f1009u;
        if (l5 != null) {
            E1.V(parcel, 4, 8);
            parcel.writeLong(l5.longValue());
        }
        E1.L(parcel, 6, c2Var.f1010v);
        E1.L(parcel, 7, c2Var.f1011w);
        Double d6 = c2Var.f1012x;
        if (d6 != null) {
            E1.V(parcel, 8, 8);
            parcel.writeDouble(d6.doubleValue());
        }
        E1.T(parcel, R6);
    }

    /* JADX WARNING: type inference failed for: r3v99, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r2v23, types: [android.view.View$BaseSavedState, java.lang.Object, Q.g] */
    /* JADX WARNING: type inference failed for: r2v32, types: [android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r53) {
        /*
            r52 = this;
            r0 = r52
            r1 = r53
            int r2 = r0.f1024a
            switch(r2) {
                case 0: goto L_0x07eb;
                case 1: goto L_0x0763;
                case 2: goto L_0x073e;
                case 3: goto L_0x0719;
                case 4: goto L_0x06ce;
                case 5: goto L_0x0696;
                case 6: goto L_0x0640;
                case 7: goto L_0x061b;
                case 8: goto L_0x05f4;
                case 9: goto L_0x0569;
                case 10: goto L_0x0426;
                case 11: goto L_0x03eb;
                case 12: goto L_0x03bd;
                case 13: goto L_0x037d;
                case 14: goto L_0x0358;
                case 15: goto L_0x0320;
                case 16: goto L_0x031a;
                case 17: goto L_0x02be;
                case 18: goto L_0x0287;
                case 19: goto L_0x0225;
                case 20: goto L_0x0124;
                case 21: goto L_0x00f6;
                case 22: goto L_0x00ea;
                case 23: goto L_0x009f;
                case 24: goto L_0x0099;
                case 25: goto L_0x0033;
                case 26: goto L_0x002d;
                case 27: goto L_0x001f;
                case 28: goto L_0x0019;
                default: goto L_0x0009;
            }
        L_0x0009:
            android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper r2 = new android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper
            r2.<init>()
            android.os.Parcelable$Creator r3 = android.os.ResultReceiver.CREATOR
            java.lang.Object r1 = r3.createFromParcel(r1)
            android.os.ResultReceiver r1 = (android.os.ResultReceiver) r1
            r2.f7303r = r1
            return r2
        L_0x0019:
            android.support.v4.media.session.MediaSessionCompat$QueueItem r2 = new android.support.v4.media.session.MediaSessionCompat$QueueItem
            r2.<init>(r1)
            return r2
        L_0x001f:
            android.support.v4.media.RatingCompat r2 = new android.support.v4.media.RatingCompat
            int r3 = r1.readInt()
            float r1 = r1.readFloat()
            r2.<init>(r1, r3)
            return r2
        L_0x002d:
            android.support.v4.media.MediaMetadataCompat r2 = new android.support.v4.media.MediaMetadataCompat
            r2.<init>(r1)
            return r2
        L_0x0033:
            android.os.Parcelable$Creator r2 = android.media.MediaDescription.CREATOR
            java.lang.Object r1 = r2.createFromParcel(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0098
            android.media.MediaDescription r1 = (android.media.MediaDescription) r1
            java.lang.String r4 = r1.getMediaId()
            java.lang.CharSequence r5 = r1.getTitle()
            java.lang.CharSequence r6 = r1.getSubtitle()
            java.lang.CharSequence r7 = r1.getDescription()
            android.graphics.Bitmap r8 = r1.getIconBitmap()
            android.net.Uri r9 = r1.getIconUri()
            android.os.Bundle r3 = r1.getExtras()
            java.lang.String r10 = "android.support.v4.media.description.MEDIA_URI"
            if (r3 == 0) goto L_0x006e
            java.lang.Class<android.support.v4.media.session.b> r11 = android.support.v4.media.session.b.class
            java.lang.ClassLoader r11 = r11.getClassLoader()
            r3.setClassLoader(r11)
            android.os.Parcelable r11 = r3.getParcelable(r10)
            android.net.Uri r11 = (android.net.Uri) r11
            goto L_0x006f
        L_0x006e:
            r11 = r2
        L_0x006f:
            if (r11 == 0) goto L_0x0088
            java.lang.String r12 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r13 = r3.containsKey(r12)
            if (r13 == 0) goto L_0x0082
            int r13 = r3.size()
            r14 = 2
            if (r13 != r14) goto L_0x0082
            r10 = r2
            goto L_0x0089
        L_0x0082:
            r3.remove(r10)
            r3.remove(r12)
        L_0x0088:
            r10 = r3
        L_0x0089:
            if (r11 == 0) goto L_0x008c
            goto L_0x0090
        L_0x008c:
            android.net.Uri r11 = r1.getMediaUri()
        L_0x0090:
            android.support.v4.media.MediaDescriptionCompat r3 = new android.support.v4.media.MediaDescriptionCompat
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r3.f7297z = r1
            r2 = r3
        L_0x0098:
            return r2
        L_0x0099:
            android.support.v4.media.MediaBrowserCompat$MediaItem r2 = new android.support.v4.media.MediaBrowserCompat$MediaItem
            r2.<init>(r1)
            return r2
        L_0x009f:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r6 = r4
        L_0x00aa:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x00e1
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 2
            if (r4 == r5) goto L_0x00dc
            r5 = 3
            if (r4 == r5) goto L_0x00d7
            r5 = 4
            if (r4 == r5) goto L_0x00d2
            r5 = 5
            if (r4 == r5) goto L_0x00cd
            r5 = 6
            if (r4 == r5) goto L_0x00c8
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x00aa
        L_0x00c8:
            boolean r10 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00aa
        L_0x00cd:
            boolean r9 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00aa
        L_0x00d2:
            int r8 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x00aa
        L_0x00d7:
            int r7 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x00aa
        L_0x00dc:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x00aa
        L_0x00e1:
            android.support.v4.media.session.b.q(r1, r2)
            Q1.a r5 = new Q1.a
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L_0x00ea:
            Q.g r2 = new Q.g
            r2.<init>(r1)
            int r1 = r1.readInt()
            r2.f4990r = r1
            return r2
        L_0x00f6:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
        L_0x00fc:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x011b
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x0116
            r7 = 2
            if (r6 == r7) goto L_0x0111
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x00fc
        L_0x0111:
            int r3 = android.support.v4.media.session.b.F(r1, r5)
            goto L_0x00fc
        L_0x0116:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x00fc
        L_0x011b:
            android.support.v4.media.session.b.q(r1, r2)
            P1.p r1 = new P1.p
            r1.<init>(r4, r3)
            return r1
        L_0x0124:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r5 = 0
            r6 = 0
            r31 = r3
            r14 = r5
            r17 = r14
            r18 = r17
            r30 = r18
            r8 = r6
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r15 = r13
            r16 = r15
            r19 = r16
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r25 = r24
            r26 = r25
            r27 = r26
            r28 = r27
            r29 = r28
        L_0x0154:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x021c
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x0211;
                case 3: goto L_0x020a;
                case 4: goto L_0x0203;
                case 5: goto L_0x01fc;
                case 6: goto L_0x01f5;
                case 7: goto L_0x01ee;
                case 8: goto L_0x01e7;
                case 9: goto L_0x01e0;
                case 10: goto L_0x01d8;
                case 11: goto L_0x01d0;
                case 12: goto L_0x01c9;
                case 13: goto L_0x01c2;
                case 14: goto L_0x01b7;
                case 15: goto L_0x0162;
                case 16: goto L_0x01b0;
                case 17: goto L_0x01a5;
                case 18: goto L_0x019e;
                case 19: goto L_0x0197;
                case 20: goto L_0x0162;
                case 21: goto L_0x0162;
                case 22: goto L_0x0162;
                case 23: goto L_0x0162;
                case 24: goto L_0x0190;
                case 25: goto L_0x0189;
                case 26: goto L_0x0182;
                case 27: goto L_0x017b;
                case 28: goto L_0x0174;
                case 29: goto L_0x016d;
                case 30: goto L_0x0166;
                default: goto L_0x0162;
            }
        L_0x0162:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0154
        L_0x0166:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r31 = r3
            goto L_0x0154
        L_0x016d:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r30 = r3
            goto L_0x0154
        L_0x0174:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r29 = r3
            goto L_0x0154
        L_0x017b:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r28 = r3
            goto L_0x0154
        L_0x0182:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r27 = r3
            goto L_0x0154
        L_0x0189:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r26 = r3
            goto L_0x0154
        L_0x0190:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r25 = r3
            goto L_0x0154
        L_0x0197:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r24 = r3
            goto L_0x0154
        L_0x019e:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r23 = r3
            goto L_0x0154
        L_0x01a5:
            android.os.Parcelable$Creator<L1.f> r4 = L1.f.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            L1.f r3 = (L1.f) r3
            r22 = r3
            goto L_0x0154
        L_0x01b0:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r21 = r3
            goto L_0x0154
        L_0x01b7:
            android.os.Parcelable$Creator<Q1.a> r4 = Q1.a.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            Q1.a r3 = (Q1.a) r3
            r20 = r3
            goto L_0x0154
        L_0x01c2:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r19 = r3
            goto L_0x0154
        L_0x01c9:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r18 = r3
            goto L_0x0154
        L_0x01d0:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r17 = r3
            goto L_0x0154
        L_0x01d8:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r16 = r3
            goto L_0x0154
        L_0x01e0:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r15 = r3
            goto L_0x0154
        L_0x01e7:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r14 = r3
            goto L_0x0154
        L_0x01ee:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r13 = r3
            goto L_0x0154
        L_0x01f5:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r12 = r3
            goto L_0x0154
        L_0x01fc:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r11 = r3
            goto L_0x0154
        L_0x0203:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r10 = r3
            goto L_0x0154
        L_0x020a:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r3)
            r9 = r3
            goto L_0x0154
        L_0x0211:
            android.os.Parcelable$Creator<O1.e> r4 = O1.e.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            O1.e r3 = (O1.e) r3
            r8 = r3
            goto L_0x0154
        L_0x021c:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r7 = new com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return r7
        L_0x0225:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r15 = r3
            r6 = r4
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
        L_0x0235:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x027e
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x0279;
                case 3: goto L_0x0274;
                case 4: goto L_0x026f;
                case 5: goto L_0x026a;
                case 6: goto L_0x0265;
                case 7: goto L_0x0260;
                case 8: goto L_0x025b;
                case 9: goto L_0x0251;
                case 10: goto L_0x024c;
                case 11: goto L_0x0247;
                default: goto L_0x0243;
            }
        L_0x0243:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0235
        L_0x0247:
            boolean r15 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x0235
        L_0x024c:
            android.os.IBinder r14 = android.support.v4.media.session.b.D(r1, r3)
            goto L_0x0235
        L_0x0251:
            android.os.Parcelable$Creator r4 = android.content.Intent.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r13 = r3
            android.content.Intent r13 = (android.content.Intent) r13
            goto L_0x0235
        L_0x025b:
            java.lang.String r12 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x0260:
            java.lang.String r11 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x0265:
            java.lang.String r10 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x026a:
            java.lang.String r9 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x026f:
            java.lang.String r8 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x0274:
            java.lang.String r7 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x0279:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0235
        L_0x027e:
            android.support.v4.media.session.b.q(r1, r2)
            O1.e r5 = new O1.e
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r5
        L_0x0287:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x028e:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x02b5
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x02b0
            r8 = 2
            if (r7 == r8) goto L_0x02ab
            r8 = 3
            if (r7 == r8) goto L_0x02a6
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x028e
        L_0x02a6:
            java.lang.String r5 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x028e
        L_0x02ab:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x028e
        L_0x02b0:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x028e
        L_0x02b5:
            android.support.v4.media.session.b.q(r1, r2)
            N1.a r1 = new N1.a
            r1.<init>(r3, r4, r5)
            return r1
        L_0x02be:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = r3
            r8 = r7
            r10 = r8
            r12 = r10
            r13 = r12
            r14 = r13
            r15 = r14
            r11 = r4
            r9 = r5
        L_0x02ce:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0311
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x030c;
                case 3: goto L_0x0307;
                case 4: goto L_0x0302;
                case 5: goto L_0x02fd;
                case 6: goto L_0x02f4;
                case 7: goto L_0x02ef;
                case 8: goto L_0x02ea;
                case 9: goto L_0x02e5;
                case 10: goto L_0x02e0;
                default: goto L_0x02dc;
            }
        L_0x02dc:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x02ce
        L_0x02e0:
            boolean r15 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02ce
        L_0x02e5:
            boolean r14 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02ce
        L_0x02ea:
            boolean r13 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02ce
        L_0x02ef:
            int r12 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x02ce
        L_0x02f4:
            r4 = 4
            android.support.v4.media.session.b.R(r1, r3, r4)
            float r11 = r1.readFloat()
            goto L_0x02ce
        L_0x02fd:
            boolean r10 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02ce
        L_0x0302:
            java.lang.String r9 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x02ce
        L_0x0307:
            boolean r8 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02ce
        L_0x030c:
            boolean r7 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02ce
        L_0x0311:
            android.support.v4.media.session.b.q(r1, r2)
            L1.f r6 = new L1.f
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r6
        L_0x031a:
            androidx.versionedparcelable.ParcelImpl r2 = new androidx.versionedparcelable.ParcelImpl
            r2.<init>(r1)
            return r2
        L_0x0320:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
            r4 = r3
        L_0x0328:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x034f
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x034a
            r8 = 2
            if (r7 == r8) goto L_0x0345
            r8 = 3
            if (r7 == r8) goto L_0x0340
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x0328
        L_0x0340:
            android.os.IBinder r4 = android.support.v4.media.session.b.D(r1, r6)
            goto L_0x0328
        L_0x0345:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r6)
            goto L_0x0328
        L_0x034a:
            boolean r5 = android.support.v4.media.session.b.B(r1, r6)
            goto L_0x0328
        L_0x034f:
            android.support.v4.media.session.b.q(r1, r2)
            I1.d r1 = new I1.d
            r1.<init>(r5, r3, r4)
            return r1
        L_0x0358:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x035d:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x0374
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x036f
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x035d
        L_0x036f:
            boolean r3 = android.support.v4.media.session.b.B(r1, r4)
            goto L_0x035d
        L_0x0374:
            android.support.v4.media.session.b.q(r1, r2)
            I1.a r1 = new I1.a
            r1.<init>(r3)
            return r1
        L_0x037d:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
            r4 = r3
        L_0x0385:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x03b4
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x03af
            r8 = 2
            if (r7 == r8) goto L_0x03a6
            r8 = 3
            if (r7 == r8) goto L_0x039d
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x0385
        L_0x039d:
            android.os.Parcelable$Creator<i2.r> r4 = i2.r.CREATOR
            android.os.Parcelable r4 = android.support.v4.media.session.b.h(r1, r6, r4)
            i2.r r4 = (i2.r) r4
            goto L_0x0385
        L_0x03a6:
            android.os.Parcelable$Creator<f2.b> r3 = f2.C2267b.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r6, r3)
            f2.b r3 = (f2.C2267b) r3
            goto L_0x0385
        L_0x03af:
            int r5 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x0385
        L_0x03b4:
            android.support.v4.media.session.b.q(r1, r2)
            E2.f r1 = new E2.f
            r1.<init>(r5, r3, r4)
            return r1
        L_0x03bd:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x03c3:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x03e2
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x03dd
            r7 = 2
            if (r6 == r7) goto L_0x03d8
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x03c3
        L_0x03d8:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x03c3
        L_0x03dd:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r5)
            goto L_0x03c3
        L_0x03e2:
            android.support.v4.media.session.b.q(r1, r2)
            E2.e r1 = new E2.e
            r1.<init>(r4, r3)
            return r1
        L_0x03eb:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
        L_0x03f2:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x041d
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x0418
            r8 = 2
            if (r7 == r8) goto L_0x0413
            r8 = 3
            if (r7 == r8) goto L_0x040a
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x03f2
        L_0x040a:
            android.os.Parcelable$Creator r3 = android.content.Intent.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r6, r3)
            android.content.Intent r3 = (android.content.Intent) r3
            goto L_0x03f2
        L_0x0413:
            int r5 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x03f2
        L_0x0418:
            int r4 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x03f2
        L_0x041d:
            android.support.v4.media.session.b.q(r1, r2)
            E2.b r1 = new E2.b
            r1.<init>(r4, r5, r3)
            return r1
        L_0x0426:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            java.lang.String r6 = ""
            r7 = 0
            r8 = 100
            r9 = 1
            r10 = -2147483648(0xffffffff80000000, double:NaN)
            r23 = r3
            r29 = r23
            r31 = r29
            r39 = r31
            r44 = r39
            r51 = r44
            r17 = r4
            r19 = r17
            r27 = r19
            r33 = r27
            r40 = r33
            r45 = r40
            r49 = r45
            r36 = r6
            r37 = r36
            r43 = r37
            r48 = r43
            r13 = r7
            r14 = r13
            r15 = r14
            r16 = r15
            r21 = r16
            r26 = r21
            r32 = r26
            r35 = r32
            r38 = r35
            r47 = r38
            r42 = r8
            r22 = r9
            r30 = r22
            r24 = r10
        L_0x0471:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x0560
            int r4 = r1.readInt()
            char r5 = (char) r4
            switch(r5) {
                case 2: goto L_0x055a;
                case 3: goto L_0x0554;
                case 4: goto L_0x054e;
                case 5: goto L_0x0548;
                case 6: goto L_0x0540;
                case 7: goto L_0x0538;
                case 8: goto L_0x0532;
                case 9: goto L_0x052c;
                case 10: goto L_0x0526;
                case 11: goto L_0x051e;
                case 12: goto L_0x0518;
                case 13: goto L_0x047f;
                case 14: goto L_0x0510;
                case 15: goto L_0x050a;
                case 16: goto L_0x0504;
                case 17: goto L_0x047f;
                case 18: goto L_0x04fe;
                case 19: goto L_0x047f;
                case 20: goto L_0x047f;
                case 21: goto L_0x04e0;
                case 22: goto L_0x04d9;
                case 23: goto L_0x04d4;
                case 24: goto L_0x047f;
                case 25: goto L_0x04cd;
                case 26: goto L_0x04c6;
                case 27: goto L_0x04c1;
                case 28: goto L_0x04bc;
                case 29: goto L_0x04b5;
                case 30: goto L_0x04ae;
                case 31: goto L_0x04a7;
                case 32: goto L_0x04a2;
                case 33: goto L_0x047f;
                case 34: goto L_0x049b;
                case 35: goto L_0x0496;
                case 36: goto L_0x048f;
                case 37: goto L_0x0488;
                case 38: goto L_0x0483;
                default: goto L_0x047f;
            }
        L_0x047f:
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x0471
        L_0x0483:
            int r51 = android.support.v4.media.session.b.F(r1, r4)
            goto L_0x0471
        L_0x0488:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r49 = r4
            goto L_0x0471
        L_0x048f:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r4)
            r48 = r4
            goto L_0x0471
        L_0x0496:
            java.lang.String r47 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x049b:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r45 = r4
            goto L_0x0471
        L_0x04a2:
            int r44 = android.support.v4.media.session.b.F(r1, r4)
            goto L_0x0471
        L_0x04a7:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r4)
            r43 = r4
            goto L_0x0471
        L_0x04ae:
            int r4 = android.support.v4.media.session.b.F(r1, r4)
            r42 = r4
            goto L_0x0471
        L_0x04b5:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r40 = r4
            goto L_0x0471
        L_0x04bc:
            boolean r39 = android.support.v4.media.session.b.B(r1, r4)
            goto L_0x0471
        L_0x04c1:
            java.lang.String r38 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x04c6:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r4)
            r37 = r4
            goto L_0x0471
        L_0x04cd:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r4)
            r36 = r4
            goto L_0x0471
        L_0x04d4:
            java.util.ArrayList r35 = android.support.v4.media.session.b.k(r1, r4)
            goto L_0x0471
        L_0x04d9:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r33 = r4
            goto L_0x0471
        L_0x04e0:
            int r4 = android.support.v4.media.session.b.H(r1, r4)
            if (r4 != 0) goto L_0x04e9
            r32 = r7
            goto L_0x0471
        L_0x04e9:
            r5 = 4
            android.support.v4.media.session.b.Q(r1, r4, r5)
            int r4 = r1.readInt()
            if (r4 == 0) goto L_0x04f5
            r4 = r9
            goto L_0x04f6
        L_0x04f5:
            r4 = r3
        L_0x04f6:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r32 = r4
            goto L_0x0471
        L_0x04fe:
            boolean r31 = android.support.v4.media.session.b.B(r1, r4)
            goto L_0x0471
        L_0x0504:
            boolean r30 = android.support.v4.media.session.b.B(r1, r4)
            goto L_0x0471
        L_0x050a:
            int r29 = android.support.v4.media.session.b.F(r1, r4)
            goto L_0x0471
        L_0x0510:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r27 = r4
            goto L_0x0471
        L_0x0518:
            java.lang.String r26 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x051e:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r24 = r4
            goto L_0x0471
        L_0x0526:
            boolean r23 = android.support.v4.media.session.b.B(r1, r4)
            goto L_0x0471
        L_0x052c:
            boolean r22 = android.support.v4.media.session.b.B(r1, r4)
            goto L_0x0471
        L_0x0532:
            java.lang.String r21 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x0538:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r19 = r4
            goto L_0x0471
        L_0x0540:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r17 = r4
            goto L_0x0471
        L_0x0548:
            java.lang.String r16 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x054e:
            java.lang.String r15 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x0554:
            java.lang.String r14 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x055a:
            java.lang.String r13 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0471
        L_0x0560:
            android.support.v4.media.session.b.q(r1, r2)
            B2.h2 r12 = new B2.h2
            r12.<init>((java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (long) r17, (long) r19, (java.lang.String) r21, (boolean) r22, (boolean) r23, (long) r24, (java.lang.String) r26, (long) r27, (int) r29, (boolean) r30, (boolean) r31, (java.lang.Boolean) r32, (long) r33, (java.util.ArrayList) r35, (java.lang.String) r36, (java.lang.String) r37, (java.lang.String) r38, (boolean) r39, (long) r40, (int) r42, (java.lang.String) r43, (int) r44, (long) r45, (java.lang.String) r47, (java.lang.String) r48, (long) r49, (int) r51)
            return r12
        L_0x0569:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = 0
            r9 = r3
            r12 = r9
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r10 = r4
            r8 = r6
        L_0x057a:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x05eb
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 8
            switch(r5) {
                case 1: goto L_0x05e5;
                case 2: goto L_0x05e0;
                case 3: goto L_0x05da;
                case 4: goto L_0x05c5;
                case 5: goto L_0x05af;
                case 6: goto L_0x05aa;
                case 7: goto L_0x05a5;
                case 8: goto L_0x058e;
                default: goto L_0x058a;
            }
        L_0x058a:
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x057a
        L_0x058e:
            int r4 = android.support.v4.media.session.b.H(r1, r4)
            if (r4 != 0) goto L_0x0597
            r16 = r3
            goto L_0x057a
        L_0x0597:
            android.support.v4.media.session.b.Q(r1, r4, r6)
            double r4 = r1.readDouble()
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            r16 = r4
            goto L_0x057a
        L_0x05a5:
            java.lang.String r15 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x057a
        L_0x05aa:
            java.lang.String r14 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x057a
        L_0x05af:
            int r4 = android.support.v4.media.session.b.H(r1, r4)
            if (r4 != 0) goto L_0x05b7
            r13 = r3
            goto L_0x057a
        L_0x05b7:
            r5 = 4
            android.support.v4.media.session.b.Q(r1, r4, r5)
            float r4 = r1.readFloat()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r13 = r4
            goto L_0x057a
        L_0x05c5:
            int r4 = android.support.v4.media.session.b.H(r1, r4)
            if (r4 != 0) goto L_0x05cd
            r12 = r3
            goto L_0x057a
        L_0x05cd:
            android.support.v4.media.session.b.Q(r1, r4, r6)
            long r4 = r1.readLong()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r12 = r4
            goto L_0x057a
        L_0x05da:
            long r4 = android.support.v4.media.session.b.G(r1, r4)
            r10 = r4
            goto L_0x057a
        L_0x05e0:
            java.lang.String r9 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x057a
        L_0x05e5:
            int r4 = android.support.v4.media.session.b.F(r1, r4)
            r8 = r4
            goto L_0x057a
        L_0x05eb:
            android.support.v4.media.session.b.q(r1, r2)
            B2.c2 r7 = new B2.c2
            r7.<init>(r8, r9, r10, r12, r13, r14, r15, r16)
            return r7
        L_0x05f4:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x05f9:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x0612
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x060b
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x05f9
        L_0x060b:
            android.os.Parcelable$Creator<B2.R1> r3 = B2.R1.CREATOR
            java.util.ArrayList r3 = android.support.v4.media.session.b.m(r1, r4, r3)
            goto L_0x05f9
        L_0x0612:
            android.support.v4.media.session.b.q(r1, r2)
            B2.T1 r1 = new B2.T1
            r1.<init>(r3)
            return r1
        L_0x061b:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x0620:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x0637
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x0632
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x0620
        L_0x0632:
            java.util.ArrayList r3 = android.support.v4.media.session.b.g(r1, r4)
            goto L_0x0620
        L_0x0637:
            android.support.v4.media.session.b.q(r1, r2)
            B2.S1 r1 = new B2.S1
            r1.<init>(r3)
            return r1
        L_0x0640:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = 0
            r10 = r3
            r11 = r10
            r12 = r11
            r16 = r12
            r8 = r4
            r14 = r8
            r13 = r6
        L_0x0650:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x068d
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0687;
                case 2: goto L_0x0681;
                case 3: goto L_0x067b;
                case 4: goto L_0x0675;
                case 5: goto L_0x066f;
                case 6: goto L_0x0669;
                case 7: goto L_0x0662;
                default: goto L_0x065e;
            }
        L_0x065e:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0650
        L_0x0662:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r16 = r3
            goto L_0x0650
        L_0x0669:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r14 = r3
            goto L_0x0650
        L_0x066f:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r13 = r3
            goto L_0x0650
        L_0x0675:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r12 = r3
            goto L_0x0650
        L_0x067b:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r11 = r3
            goto L_0x0650
        L_0x0681:
            byte[] r3 = android.support.v4.media.session.b.f(r1, r3)
            r10 = r3
            goto L_0x0650
        L_0x0687:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r8 = r3
            goto L_0x0650
        L_0x068d:
            android.support.v4.media.session.b.q(r1, r2)
            B2.R1 r7 = new B2.R1
            r7.<init>(r8, r10, r11, r12, r13, r14, r16)
            return r7
        L_0x0696:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = 0
        L_0x069e:
            int r7 = r1.dataPosition()
            if (r7 >= r2) goto L_0x06c5
            int r7 = r1.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x06c0
            r9 = 2
            if (r8 == r9) goto L_0x06bb
            r9 = 3
            if (r8 == r9) goto L_0x06b6
            android.support.v4.media.session.b.J(r1, r7)
            goto L_0x069e
        L_0x06b6:
            int r3 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x069e
        L_0x06bb:
            long r4 = android.support.v4.media.session.b.G(r1, r7)
            goto L_0x069e
        L_0x06c0:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r7)
            goto L_0x069e
        L_0x06c5:
            android.support.v4.media.session.b.q(r1, r2)
            B2.O1 r1 = new B2.O1
            r1.<init>(r3, r6, r4)
            return r1
        L_0x06ce:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r5 = 0
            r10 = r3
            r7 = r5
            r8 = r7
            r9 = r8
        L_0x06d9:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0710
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 2
            if (r4 == r5) goto L_0x070a
            r5 = 3
            if (r4 == r5) goto L_0x0700
            r5 = 4
            if (r4 == r5) goto L_0x06fa
            r5 = 5
            if (r4 == r5) goto L_0x06f4
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x06d9
        L_0x06f4:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r10 = r3
            goto L_0x06d9
        L_0x06fa:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r9 = r3
            goto L_0x06d9
        L_0x0700:
            android.os.Parcelable$Creator<B2.w> r4 = B2.C0078w.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            B2.w r3 = (B2.C0078w) r3
            r8 = r3
            goto L_0x06d9
        L_0x070a:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r7 = r3
            goto L_0x06d9
        L_0x0710:
            android.support.v4.media.session.b.q(r1, r2)
            B2.x r6 = new B2.x
            r6.<init>(r7, r8, r9, r10)
            return r6
        L_0x0719:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x071e:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x0735
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 2
            if (r5 == r6) goto L_0x0730
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x071e
        L_0x0730:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r4)
            goto L_0x071e
        L_0x0735:
            android.support.v4.media.session.b.q(r1, r2)
            B2.w r1 = new B2.w
            r1.<init>(r3)
            return r1
        L_0x073e:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x0743:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x075a
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x0755
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x0743
        L_0x0755:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r4)
            goto L_0x0743
        L_0x075a:
            android.support.v4.media.session.b.q(r1, r2)
            B2.j r1 = new B2.j
            r1.<init>(r3)
            return r1
        L_0x0763:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = r3
            r9 = r8
            r10 = r9
            r14 = r10
            r15 = r14
            r18 = r15
            r21 = r18
            r11 = r4
            r16 = r11
            r19 = r16
            r13 = r6
        L_0x077a:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x07e2
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x07dc;
                case 3: goto L_0x07d6;
                case 4: goto L_0x07cc;
                case 5: goto L_0x07c6;
                case 6: goto L_0x07c0;
                case 7: goto L_0x07ba;
                case 8: goto L_0x07b0;
                case 9: goto L_0x07a9;
                case 10: goto L_0x079e;
                case 11: goto L_0x0797;
                case 12: goto L_0x078c;
                default: goto L_0x0788;
            }
        L_0x0788:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x077a
        L_0x078c:
            android.os.Parcelable$Creator<B2.x> r4 = B2.C0081x.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            B2.x r3 = (B2.C0081x) r3
            r21 = r3
            goto L_0x077a
        L_0x0797:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r19 = r3
            goto L_0x077a
        L_0x079e:
            android.os.Parcelable$Creator<B2.x> r4 = B2.C0081x.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            B2.x r3 = (B2.C0081x) r3
            r18 = r3
            goto L_0x077a
        L_0x07a9:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r16 = r3
            goto L_0x077a
        L_0x07b0:
            android.os.Parcelable$Creator<B2.x> r4 = B2.C0081x.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            B2.x r3 = (B2.C0081x) r3
            r15 = r3
            goto L_0x077a
        L_0x07ba:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r14 = r3
            goto L_0x077a
        L_0x07c0:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r13 = r3
            goto L_0x077a
        L_0x07c6:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r11 = r3
            goto L_0x077a
        L_0x07cc:
            android.os.Parcelable$Creator<B2.c2> r4 = B2.c2.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            B2.c2 r3 = (B2.c2) r3
            r10 = r3
            goto L_0x077a
        L_0x07d6:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r9 = r3
            goto L_0x077a
        L_0x07dc:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r8 = r3
            goto L_0x077a
        L_0x07e2:
            android.support.v4.media.session.b.q(r1, r2)
            B2.f r7 = new B2.f
            r7.<init>(r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r21)
            return r7
        L_0x07eb:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r5 = 0
            r8 = r3
            r10 = r8
            r7 = r5
        L_0x07f5:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x081f
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x0819
            r5 = 2
            if (r4 == r5) goto L_0x0813
            r5 = 3
            if (r4 == r5) goto L_0x080d
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x07f5
        L_0x080d:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r10 = r3
            goto L_0x07f5
        L_0x0813:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r7 = r3
            goto L_0x07f5
        L_0x0819:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r8 = r3
            goto L_0x07f5
        L_0x081f:
            android.support.v4.media.session.b.q(r1, r2)
            B2.d r6 = new B2.d
            r6.<init>(r7, r8, r10)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0025e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final Object[] newArray(int i6) {
        switch (this.f1024a) {
            case 0:
                return new C0022d[i6];
            case 1:
                return new C0028f[i6];
            case 2:
                return new C0040j[i6];
            case 3:
                return new C0078w[i6];
            case 4:
                return new C0081x[i6];
            case 5:
                return new O1[i6];
            case 6:
                return new R1[i6];
            case 7:
                return new S1[i6];
            case 8:
                return new T1[i6];
            case 9:
                return new c2[i6];
            case 10:
                return new h2[i6];
            case 11:
                return new b[i6];
            case 12:
                return new e[i6];
            case 13:
                return new f[i6];
            case 14:
                return new a[i6];
            case 15:
                return new d[i6];
            case 16:
                return new ParcelImpl[i6];
            case 17:
                return new L1.f[i6];
            case 18:
                return new N1.a[i6];
            case 19:
                return new O1.e[i6];
            case 20:
                return new AdOverlayInfoParcel[i6];
            case 21:
                return new C0347p[i6];
            case Build.API_LEVELS.API_22 /*22*/:
                return new g[i6];
            case Build.API_LEVELS.API_23 /*23*/:
                return new Q1.a[i6];
            case 24:
                return new MediaBrowserCompat$MediaItem[i6];
            case Build.API_LEVELS.API_25 /*25*/:
                return new MediaDescriptionCompat[i6];
            case Build.API_LEVELS.API_26 /*26*/:
                return new MediaMetadataCompat[i6];
            case Build.API_LEVELS.API_27 /*27*/:
                return new RatingCompat[i6];
            case Build.API_LEVELS.API_28 /*28*/:
                return new MediaSessionCompat$QueueItem[i6];
            default:
                return new MediaSessionCompat$ResultReceiverWrapper[i6];
        }
    }
}
