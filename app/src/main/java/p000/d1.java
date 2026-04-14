package p000;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

/* loaded from: classes.dex */
public class d1 {

    /* renamed from: d1$a */
    public static class C0220a extends View.AccessibilityDelegate {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0221b f914a;

        public C0220a(InterfaceC0221b interfaceC0221b) {
            this.f914a = interfaceC0221b;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f914a.mo279a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            return (AccessibilityNodeProvider) this.f914a.mo286h(view);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f914a.mo283e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f914a.mo280b(view, accessibilityNodeInfo);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f914a.mo281c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f914a.mo284f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f914a.mo287i(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f914a.mo285g(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f914a.mo282d(view, accessibilityEvent);
        }
    }

    /* renamed from: d1$b */
    public interface InterfaceC0221b {
        /* renamed from: a */
        boolean mo279a(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: b */
        void mo280b(View view, Object obj);

        /* renamed from: c */
        void mo281c(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: d */
        void mo282d(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: e */
        void mo283e(View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: f */
        boolean mo284f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent);

        /* renamed from: g */
        void mo285g(View view, int i);

        /* renamed from: h */
        Object mo286h(View view);

        /* renamed from: i */
        boolean mo287i(View view, int i, Bundle bundle);
    }

    /* renamed from: a */
    public static Object m903a(Object obj, View view) {
        return ((View.AccessibilityDelegate) obj).getAccessibilityNodeProvider(view);
    }

    /* renamed from: b */
    public static Object m904b(InterfaceC0221b interfaceC0221b) {
        return new C0220a(interfaceC0221b);
    }

    /* renamed from: c */
    public static boolean m905c(Object obj, View view, int i, Bundle bundle) {
        return ((View.AccessibilityDelegate) obj).performAccessibilityAction(view, i, bundle);
    }
}
