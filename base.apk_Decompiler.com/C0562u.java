package androidx.fragment.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.stoopidideas.attendex.R;
import e.m;
import n.C2477s;
import n5.h;

/* renamed from: androidx.fragment.app.u  reason: case insensitive filesystem */
public class C0562u extends H implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: A  reason: collision with root package name */
    public Dialog f8039A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f8040B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f8041C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f8042D;
    public boolean E = false;

    /* renamed from: r  reason: collision with root package name */
    public final C0559q f8043r = new C0559q(this);

    /* renamed from: s  reason: collision with root package name */
    public final r f8044s = new r(this);

    /* renamed from: t  reason: collision with root package name */
    public int f8045t = 0;

    /* renamed from: u  reason: collision with root package name */
    public int f8046u = 0;

    /* renamed from: v  reason: collision with root package name */
    public boolean f8047v = true;

    /* renamed from: w  reason: collision with root package name */
    public boolean f8048w = true;

    /* renamed from: x  reason: collision with root package name */
    public int f8049x = -1;

    /* renamed from: y  reason: collision with root package name */
    public boolean f8050y;

    /* renamed from: z  reason: collision with root package name */
    public final C0560s f8051z = new C0560s(this);

    public C0562u() {
        new C0558p(0, this);
    }

    public final P createFragmentContainer() {
        return new C0561t(this, super.createFragmentContainer());
    }

    public Dialog f() {
        if (h0.J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new m(requireContext(), this.f8046u);
    }

    public final void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().observeForever(this.f8051z);
        if (!this.f8042D) {
            this.f8041C = false;
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public final void onCreate(Bundle bundle) {
        boolean z3;
        super.onCreate(bundle);
        new Handler();
        if (this.mContainerId == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f8048w = z3;
        if (bundle != null) {
            this.f8045t = bundle.getInt("android:style", 0);
            this.f8046u = bundle.getInt("android:theme", 0);
            this.f8047v = bundle.getBoolean("android:cancelable", true);
            this.f8048w = bundle.getBoolean("android:showsDialog", this.f8048w);
            this.f8049x = bundle.getInt("android:backStackId", -1);
        }
    }

    public final void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f8039A;
        if (dialog != null) {
            this.f8040B = true;
            dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
            this.f8039A.dismiss();
            if (!this.f8041C) {
                onDismiss(this.f8039A);
            }
            this.f8039A = null;
            this.E = false;
        }
    }

    public final void onDetach() {
        super.onDetach();
        if (!this.f8042D && !this.f8041C) {
            this.f8041C = true;
        }
        getViewLifecycleOwnerLiveData().removeObserver(this.f8051z);
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.f8040B) {
            if (h0.J(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            if (!this.f8041C) {
                this.f8041C = true;
                this.f8042D = false;
                Dialog dialog = this.f8039A;
                if (dialog != null) {
                    dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
                    this.f8039A.dismiss();
                }
                this.f8040B = true;
                if (this.f8049x >= 0) {
                    h0 parentFragmentManager = getParentFragmentManager();
                    int i6 = this.f8049x;
                    parentFragmentManager.getClass();
                    if (i6 >= 0) {
                        parentFragmentManager.x(new C0547f0(parentFragmentManager, i6), true);
                        this.f8049x = -1;
                        return;
                    }
                    throw new IllegalArgumentException(C2477s.c(i6, "Bad id: "));
                }
                h0 parentFragmentManager2 = getParentFragmentManager();
                parentFragmentManager2.getClass();
                C0536a aVar = new C0536a(parentFragmentManager2);
                aVar.f7873o = true;
                h0 h0Var = this.mFragmentManager;
                if (h0Var == null || h0Var == aVar.f7874p) {
                    aVar.b(new r0(this, 3));
                    aVar.d(true);
                    return;
                }
                throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0046 A[Catch:{ all -> 0x004e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.LayoutInflater onGetLayoutInflater(android.os.Bundle r8) {
        /*
            r7 = this;
            android.view.LayoutInflater r8 = super.onGetLayoutInflater(r8)
            boolean r0 = r7.f8048w
            java.lang.String r1 = "FragmentManager"
            r2 = 2
            if (r0 == 0) goto L_0x009a
            boolean r3 = r7.f8050y
            if (r3 == 0) goto L_0x0011
            goto L_0x009a
        L_0x0011:
            if (r0 != 0) goto L_0x0014
            goto L_0x0071
        L_0x0014:
            boolean r0 = r7.E
            if (r0 != 0) goto L_0x0071
            r0 = 0
            r3 = 1
            r7.f8050y = r3     // Catch:{ all -> 0x004e }
            android.app.Dialog r4 = r7.f()     // Catch:{ all -> 0x004e }
            r7.f8039A = r4     // Catch:{ all -> 0x004e }
            boolean r5 = r7.f8048w     // Catch:{ all -> 0x004e }
            if (r5 == 0) goto L_0x0068
            int r5 = r7.f8045t     // Catch:{ all -> 0x004e }
            if (r5 == r3) goto L_0x003b
            if (r5 == r2) goto L_0x003b
            r6 = 3
            if (r5 == r6) goto L_0x0030
            goto L_0x003e
        L_0x0030:
            android.view.Window r5 = r4.getWindow()     // Catch:{ all -> 0x004e }
            if (r5 == 0) goto L_0x003b
            r6 = 24
            r5.addFlags(r6)     // Catch:{ all -> 0x004e }
        L_0x003b:
            r4.requestWindowFeature(r3)     // Catch:{ all -> 0x004e }
        L_0x003e:
            android.content.Context r4 = r7.getContext()     // Catch:{ all -> 0x004e }
            boolean r5 = r4 instanceof android.app.Activity     // Catch:{ all -> 0x004e }
            if (r5 == 0) goto L_0x0050
            android.app.Dialog r5 = r7.f8039A     // Catch:{ all -> 0x004e }
            android.app.Activity r4 = (android.app.Activity) r4     // Catch:{ all -> 0x004e }
            r5.setOwnerActivity(r4)     // Catch:{ all -> 0x004e }
            goto L_0x0050
        L_0x004e:
            r8 = move-exception
            goto L_0x006e
        L_0x0050:
            android.app.Dialog r4 = r7.f8039A     // Catch:{ all -> 0x004e }
            boolean r5 = r7.f8047v     // Catch:{ all -> 0x004e }
            r4.setCancelable(r5)     // Catch:{ all -> 0x004e }
            android.app.Dialog r4 = r7.f8039A     // Catch:{ all -> 0x004e }
            androidx.fragment.app.q r5 = r7.f8043r     // Catch:{ all -> 0x004e }
            r4.setOnCancelListener(r5)     // Catch:{ all -> 0x004e }
            android.app.Dialog r4 = r7.f8039A     // Catch:{ all -> 0x004e }
            androidx.fragment.app.r r5 = r7.f8044s     // Catch:{ all -> 0x004e }
            r4.setOnDismissListener(r5)     // Catch:{ all -> 0x004e }
            r7.E = r3     // Catch:{ all -> 0x004e }
            goto L_0x006b
        L_0x0068:
            r3 = 0
            r7.f8039A = r3     // Catch:{ all -> 0x004e }
        L_0x006b:
            r7.f8050y = r0
            goto L_0x0071
        L_0x006e:
            r7.f8050y = r0
            throw r8
        L_0x0071:
            boolean r0 = androidx.fragment.app.h0.J(r2)
            if (r0 == 0) goto L_0x008d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "get layout inflater for DialogFragment "
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r2 = " from dialog context"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L_0x008d:
            android.app.Dialog r0 = r7.f8039A
            if (r0 == 0) goto L_0x00d5
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r8 = r8.cloneInContext(r0)
            return r8
        L_0x009a:
            boolean r0 = androidx.fragment.app.h0.J(r2)
            if (r0 == 0) goto L_0x00d5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "getting layout inflater for DialogFragment "
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            boolean r2 = r7.f8048w
            if (r2 != 0) goto L_0x00c4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "mShowsDialog = false: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.util.Log.d(r1, r0)
            return r8
        L_0x00c4:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "mCreatingDialog = true: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.util.Log.d(r1, r0)
        L_0x00d5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0562u.onGetLayoutInflater(android.os.Bundle):android.view.LayoutInflater");
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Dialog dialog = this.f8039A;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i6 = this.f8045t;
        if (i6 != 0) {
            bundle.putInt("android:style", i6);
        }
        int i7 = this.f8046u;
        if (i7 != 0) {
            bundle.putInt("android:theme", i7);
        }
        boolean z3 = this.f8047v;
        if (!z3) {
            bundle.putBoolean("android:cancelable", z3);
        }
        boolean z6 = this.f8048w;
        if (!z6) {
            bundle.putBoolean("android:showsDialog", z6);
        }
        int i8 = this.f8049x;
        if (i8 != -1) {
            bundle.putInt("android:backStackId", i8);
        }
    }

    public final void onStart() {
        super.onStart();
        Dialog dialog = this.f8039A;
        if (dialog != null) {
            this.f8040B = false;
            dialog.show();
            View decorView = this.f8039A.getWindow().getDecorView();
            h.e("<this>", decorView);
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    public final void onStop() {
        super.onStop();
        Dialog dialog = this.f8039A;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public final void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f8039A != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f8039A.onRestoreInstanceState(bundle2);
        }
    }

    public final void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView == null && this.f8039A != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f8039A.onRestoreInstanceState(bundle2);
        }
    }
}
