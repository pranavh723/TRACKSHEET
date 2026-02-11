package io.flutter.plugins.googlemobileads;

import A.d;
import K1.a;
import v.C2717e;

class FlutterAdapterStatus {
    final String description;
    final Number latency;
    final AdapterInitializationState state;

    /* renamed from: io.flutter.plugins.googlemobileads.FlutterAdapterStatus$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$gms$ads$initialization$AdapterStatus$State;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x000e */
        static {
            /*
                r0 = 2
                int[] r1 = v.C2717e.e(r0)
                int r1 = r1.length
                int[] r1 = new int[r1]
                $SwitchMap$com$google$android$gms$ads$initialization$AdapterStatus$State = r1
                r2 = 0
                r3 = 1
                r1[r2] = r3     // Catch:{ NoSuchFieldError -> 0x000e }
            L_0x000e:
                int[] r1 = $SwitchMap$com$google$android$gms$ads$initialization$AdapterStatus$State     // Catch:{ NoSuchFieldError -> 0x0012 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemobileads.FlutterAdapterStatus.AnonymousClass1.<clinit>():void");
        }
    }

    public enum AdapterInitializationState {
        NOT_READY,
        READY
    }

    public FlutterAdapterStatus(AdapterInitializationState adapterInitializationState, String str, Number number) {
        this.state = adapterInitializationState;
        this.description = str;
        this.latency = number;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlutterAdapterStatus)) {
            return false;
        }
        FlutterAdapterStatus flutterAdapterStatus = (FlutterAdapterStatus) obj;
        if (this.state == flutterAdapterStatus.state && this.description.equals(flutterAdapterStatus.description)) {
            return this.latency.equals(flutterAdapterStatus.latency);
        }
        return false;
    }

    public int hashCode() {
        return this.latency.hashCode() + d.f(this.state.hashCode() * 31, this.description, 31);
    }

    public FlutterAdapterStatus(a aVar) {
        int d6 = C2717e.d(aVar.a());
        if (d6 == 0) {
            this.state = AdapterInitializationState.NOT_READY;
        } else if (d6 == 1) {
            this.state = AdapterInitializationState.READY;
        } else {
            int a6 = aVar.a();
            throw new IllegalArgumentException("Unable to handle state: ".concat(a6 != 1 ? a6 != 2 ? "null" : "READY" : "NOT_READY"));
        }
        this.description = aVar.getDescription();
        this.latency = Integer.valueOf(aVar.b());
    }
}
