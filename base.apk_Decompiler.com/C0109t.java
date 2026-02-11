package C;

import A4.e;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.stoopidideas.attendex.R;

/* renamed from: C.t  reason: case insensitive filesystem */
public final class C0109t extends I {

    /* renamed from: e  reason: collision with root package name */
    public int f1639e;

    /* renamed from: f  reason: collision with root package name */
    public W f1640f;

    /* renamed from: g  reason: collision with root package name */
    public PendingIntent f1641g;

    /* renamed from: h  reason: collision with root package name */
    public PendingIntent f1642h;

    /* renamed from: i  reason: collision with root package name */
    public PendingIntent f1643i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public Integer f1644k;

    /* renamed from: l  reason: collision with root package name */
    public Integer f1645l;

    /* renamed from: m  reason: collision with root package name */
    public IconCompat f1646m;

    /* renamed from: n  reason: collision with root package name */
    public CharSequence f1647n;

    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", this.f1639e);
        bundle.putBoolean("android.callIsVideo", this.j);
        W w6 = this.f1640f;
        if (w6 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("android.callPerson", r.b(K.u(w6)));
            } else {
                bundle.putParcelable("android.callPersonCompat", w6.b());
            }
        }
        IconCompat iconCompat = this.f1646m;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", C0107q.a(iconCompat.h(((C0104n) this.f1540b).f1614a)));
        }
        bundle.putCharSequence("android.verificationText", this.f1647n);
        bundle.putParcelable("android.answerIntent", this.f1641g);
        bundle.putParcelable("android.declineIntent", this.f1642h);
        bundle.putParcelable("android.hangUpIntent", this.f1643i);
        Integer num = this.f1644k;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f1645l;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    public final void c(N n6) {
        CharSequence charSequence;
        Notification.CallStyle callStyle;
        int i6 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) n6.f1545c;
        Notification.CallStyle callStyle2 = null;
        if (i6 >= 31) {
            int i7 = this.f1639e;
            if (i7 == 1) {
                W w6 = this.f1640f;
                w6.getClass();
                callStyle2 = C0108s.a(K.u(w6), this.f1642h, this.f1641g);
            } else if (i7 == 2) {
                W w7 = this.f1640f;
                w7.getClass();
                callStyle2 = C0108s.b(K.u(w7), this.f1643i);
            } else if (i7 == 3) {
                W w8 = this.f1640f;
                w8.getClass();
                callStyle2 = C0108s.c(K.u(w8), this.f1643i, this.f1641g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f1639e));
            }
            if (callStyle2 != null) {
                callStyle2.setBuilder(builder);
                Integer num = this.f1644k;
                if (num != null) {
                    C0108s.d(callStyle2, num.intValue());
                }
                Integer num2 = this.f1645l;
                if (num2 != null) {
                    C0108s.e(callStyle2, num2.intValue());
                }
                C0108s.h(callStyle2, this.f1647n);
                IconCompat iconCompat = this.f1646m;
                if (iconCompat != null) {
                    C0108s.g(callStyle2, iconCompat.h(((C0104n) this.f1540b).f1614a));
                }
                C0108s.f(callStyle2, this.j);
                return;
            }
            return;
        }
        W w9 = this.f1640f;
        if (w9 != null) {
            charSequence = w9.f1570a;
        } else {
            charSequence = null;
        }
        builder.setContentTitle(charSequence);
        Bundle bundle = ((C0104n) this.f1540b).f1637y;
        if (bundle == null || !bundle.containsKey("android.text")) {
            callStyle = null;
        } else {
            callStyle = ((C0104n) this.f1540b).f1637y.getCharSequence("android.text");
        }
        if (callStyle == null) {
            int i8 = this.f1639e;
            if (i8 == 1) {
                callStyle2 = ((C0104n) this.f1540b).f1614a.getResources().getString(R.string.call_notification_incoming_text);
            } else if (i8 == 2) {
                callStyle2 = ((C0104n) this.f1540b).f1614a.getResources().getString(R.string.call_notification_ongoing_text);
            } else if (i8 == 3) {
                callStyle2 = ((C0104n) this.f1540b).f1614a.getResources().getString(R.string.call_notification_screening_text);
            }
            callStyle = callStyle2;
        }
        builder.setContentText(callStyle);
        W w10 = this.f1640f;
        if (w10 != null) {
            IconCompat iconCompat2 = w10.f1571b;
            if (iconCompat2 != null) {
                C0107q.b(builder, iconCompat2.h(((C0104n) this.f1540b).f1614a));
            }
            if (i6 >= 28) {
                W w11 = this.f1640f;
                w11.getClass();
                r.a(builder, K.u(w11));
            } else {
                C0106p.a(builder, this.f1640f.f1572c);
            }
        }
        C0106p.b(builder, "call");
    }

    public final String f() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    public final void h(Bundle bundle) {
        Integer num;
        super.h(bundle);
        this.f1639e = bundle.getInt("android.callType");
        this.j = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f1640f = K.d(e.d(bundle.getParcelable("android.callPerson")));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f1640f = W.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.f1646m = IconCompat.b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f1646m = IconCompat.a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f1647n = bundle.getCharSequence("android.verificationText");
        this.f1641g = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f1642h = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f1643i = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        Integer num2 = null;
        if (bundle.containsKey("android.answerColor")) {
            num = Integer.valueOf(bundle.getInt("android.answerColor"));
        } else {
            num = null;
        }
        this.f1644k = num;
        if (bundle.containsKey("android.declineColor")) {
            num2 = Integer.valueOf(bundle.getInt("android.declineColor"));
        }
        this.f1645l = num2;
    }

    public final C0098h k(int i6, int i7, Integer num, int i8, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(((C0104n) this.f1540b).f1614a.getColor(i8));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(((C0104n) this.f1540b).f1614a.getResources().getString(i7));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = ((C0104n) this.f1540b).f1614a;
        PorterDuff.Mode mode = IconCompat.f7571k;
        context.getClass();
        C0098h a6 = new C0097g(IconCompat.e(context.getResources(), context.getPackageName(), i6), spannableStringBuilder, pendingIntent).a();
        a6.f1592a.putBoolean("key_action_priority", true);
        return a6;
    }
}
