package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public class c1 {

    /* renamed from: c1$a */
    public static class C0059a extends View.AccessibilityDelegate {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0060b f266a;

        public C0059a(InterfaceC0060b interfaceC0060b) {
            this.f266a = interfaceC0060b;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f266a.mo270a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f266a.mo274e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f266a.mo271b(view, accessibilityNodeInfo);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f266a.mo272c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f266a.mo275f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f266a.mo276g(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f266a.mo273d(view, accessibilityEvent);
        }
    }

    /* renamed from: c1$b */
    public interface InterfaceC0060b {
        /* renamed from: a */
        boolean mo270a(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: b */
        void mo271b(View view, Object obj);

        /* renamed from: c */
        void mo272c(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: d */
        void mo273d(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: e */
        void mo274e(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: f */
        boolean mo275f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: g */
        void mo276g(View view, int i);
    }

    /* renamed from: a */
    public static boolean m378a(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        return ((View.AccessibilityDelegate) obj).dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public static Object m379b(InterfaceC0060b interfaceC0060b) {
        return new C0059a(interfaceC0060b);
    }

    /* renamed from: c */
    public static Object m380c() {
        return new View.AccessibilityDelegate();
    }

    /* renamed from: d */
    public static void m381d(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        ((View.AccessibilityDelegate) obj).onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: e */
    public static void m382e(Object obj, View view, Object obj2) {
        ((View.AccessibilityDelegate) obj).onInitializeAccessibilityNodeInfo(view, (AccessibilityNodeInfo) obj2);
    }

    /* renamed from: f */
    public static void m383f(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        ((View.AccessibilityDelegate) obj).onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: g */
    public static boolean m384g(Object obj, ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return ((View.AccessibilityDelegate) obj).onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: h */
    public static void m385h(Object obj, View view, int i) {
        ((View.AccessibilityDelegate) obj).sendAccessibilityEvent(view, i);
    }

    /* renamed from: i */
    public static void m386i(Object obj, View view, AccessibilityEvent accessibilityEvent) {
        ((View.AccessibilityDelegate) obj).sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
