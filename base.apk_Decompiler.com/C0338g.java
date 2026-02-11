package P1;

import L1.m;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: P1.g  reason: case insensitive filesystem */
public final /* synthetic */ class C0338g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4548b;

    public /* synthetic */ C0338g(int i6, Object obj) {
        this.f4547a = i6;
        this.f4548b = obj;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f4547a) {
            case 0:
                ((AtomicInteger) this.f4548b).set(i6);
                return;
            case 1:
                ((C0341j) this.f4548b).b();
                return;
            default:
                K k5 = m.f2706B.f2710c;
                K.q((Context) this.f4548b, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
                return;
        }
    }
}
