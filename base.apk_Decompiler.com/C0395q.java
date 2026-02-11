package S3;

import A3.a;
import java.util.PriorityQueue;

/* renamed from: S3.q  reason: case insensitive filesystem */
public final class C0395q {

    /* renamed from: c  reason: collision with root package name */
    public static final a f5618c = new a(5);

    /* renamed from: a  reason: collision with root package name */
    public int f5619a;

    /* renamed from: b  reason: collision with root package name */
    public Object f5620b;

    public void a(Long l5) {
        PriorityQueue priorityQueue = (PriorityQueue) this.f5620b;
        if (priorityQueue.size() < this.f5619a) {
            priorityQueue.add(l5);
        } else if (l5.longValue() < ((Long) priorityQueue.peek()).longValue()) {
            priorityQueue.poll();
            priorityQueue.add(l5);
        }
    }
}
