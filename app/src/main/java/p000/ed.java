package p000;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ed extends MessageBoxBase {

    /* renamed from: p */
    public View f1190p;

    /* renamed from: ed$a */
    public class C0288a extends ViewOutlineProvider {
        public C0288a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(new Rect(0, 0, ed.this.getWidth(), ed.this.getHeight()));
        }
    }

    /* renamed from: ed$b */
    public class ViewOnClickListenerC0289b implements View.OnClickListener {
        public ViewOnClickListenerC0289b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MessageBoxBase.InterfaceC0102b interfaceC0102b = ed.this.f471o;
            if (interfaceC0102b != null) {
                interfaceC0102b.mo473a();
            }
            view.setEnabled(false);
            ed.this.m578a();
        }
    }

    /* renamed from: ed$c */
    public class ViewOnClickListenerC0290c implements View.OnClickListener {
        public ViewOnClickListenerC0290c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MessageBoxBase.InterfaceC0102b interfaceC0102b = ed.this.f471o;
            if (interfaceC0102b != null) {
                interfaceC0102b.mo474b();
            }
            ed.this.m578a();
        }
    }

    /* renamed from: ed$d */
    public class ViewOnClickListenerC0291d implements View.OnClickListener {
        public ViewOnClickListenerC0291d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MessageBoxBase.InterfaceC0102b interfaceC0102b = ed.this.f471o;
            if (interfaceC0102b != null) {
                interfaceC0102b.mo474b();
            }
            ed.this.m578a();
        }
    }

    public ed(Context context, int i) {
        super(context);
        this.f469m = i;
        if (i != 3 && Build.VERSION.SDK_INT >= 21) {
            setElevation((int) getContext().getResources().getDimension(R.dimen.menu_shadow_elevation));
            setOutlineProvider(new C0288a());
        }
        this.f1190p = zh.m3761K().m3803q(getContext(), i);
        m578a();
    }

    /* renamed from: d */
    public void m1061d(FrameLayout frameLayout, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z) {
        CheckBox checkBox;
        removeAllViews();
        addView(this.f1190p);
        setVisibility(0);
        TextView textView = (TextView) this.f1190p.findViewById(R.id.message);
        View findViewById = findViewById(R.id.command_btn);
        TextView textView2 = findViewById != null ? (TextView) findViewById : null;
        if (textView2 != null && !TextUtils.isEmpty(charSequence2)) {
            textView2.setVisibility(0);
            textView2.setEnabled(true);
            textView2.setText(charSequence2);
            textView2.setOnClickListener(new ViewOnClickListenerC0289b());
        } else if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (z && (checkBox = (CheckBox) findViewById(R.id.check_do_not_show)) != null) {
            checkBox.setVisibility(0);
        }
        Button button = (Button) findViewById(R.id.command_btn2);
        if (button != null && !TextUtils.isEmpty(charSequence3)) {
            button.setText(charSequence3);
            button.setOnClickListener(new ViewOnClickListenerC0290c());
        } else if (button != null) {
            button.setVisibility(4);
        }
        View findViewById2 = this.f1190p.findViewById(R.id.btn_close);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new ViewOnClickListenerC0291d());
        }
        View findViewById3 = this.f1190p.findViewById(R.id.msg_icon);
        ImageView imageView = findViewById3 != null ? (ImageView) findViewById3 : null;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageResource(R.drawable.ic_info_outline);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
        }
        m580c(frameLayout);
    }
}
