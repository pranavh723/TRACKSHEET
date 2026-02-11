package O4;

import M4.C0195s;
import java.net.SocketAddress;
import java.util.List;

/* renamed from: O4.o0  reason: case insensitive filesystem */
public final class C0296o0 {

    /* renamed from: a  reason: collision with root package name */
    public List f4199a;

    /* renamed from: b  reason: collision with root package name */
    public int f4200b;

    /* renamed from: c  reason: collision with root package name */
    public int f4201c;

    public SocketAddress a() {
        if (c()) {
            return (SocketAddress) ((C0195s) this.f4199a.get(this.f4200b)).f3226a.get(this.f4201c);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public boolean b() {
        if (c()) {
            int i6 = this.f4201c + 1;
            this.f4201c = i6;
            if (i6 >= ((C0195s) this.f4199a.get(this.f4200b)).f3226a.size()) {
                int i7 = this.f4200b + 1;
                this.f4200b = i7;
                this.f4201c = 0;
                if (i7 < this.f4199a.size()) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.f4200b < this.f4199a.size()) {
            return true;
        }
        return false;
    }

    public void d() {
        this.f4200b = 0;
        this.f4201c = 0;
    }

    public boolean e(SocketAddress socketAddress) {
        int i6 = 0;
        while (i6 < this.f4199a.size()) {
            int indexOf = ((C0195s) this.f4199a.get(i6)).f3226a.indexOf(socketAddress);
            if (indexOf == -1) {
                i6++;
            } else {
                this.f4200b = i6;
                this.f4201c = indexOf;
                return true;
            }
        }
        return false;
    }
}
