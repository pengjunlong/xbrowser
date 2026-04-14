package p000;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class rf extends ye implements View.OnClickListener {

    /* renamed from: a */
    public String f2857a;

    /* renamed from: b */
    public String f2858b;

    /* renamed from: rf$a */
    public class ViewOnClickListenerC0565a implements View.OnClickListener {
        public ViewOnClickListenerC0565a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            rf.this.dismiss();
        }
    }

    /* renamed from: rf$b */
    public class ViewOnClickListenerC0566b implements View.OnClickListener {
        public ViewOnClickListenerC0566b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            rf.this.dismiss();
            rf.this.mo685d();
        }
    }

    /* renamed from: rf$c */
    public class C0567c extends URLSpan {
        public C0567c(String str) {
            super(str);
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            rf.this.mo686e(this);
        }
    }

    public rf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f2857a = null;
        this.f2858b = null;
        setCancelable(false);
    }

    public rf(BrowserActivity browserActivity, String str, String str2) {
        super(browserActivity);
        this.f2857a = null;
        this.f2858b = null;
        setCancelable(false);
        this.f2857a = str;
        this.f2858b = str2;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_elua_info);
        TextView textView = (TextView) findViewById(R.id.title_info);
        if (!TextUtils.isEmpty(this.f2857a)) {
            textView.setText(this.f2857a);
        }
        TextView textView2 = (TextView) findViewById(R.id.elua_info);
        String string = getContext().getString(R.string.str_elua_info);
        if (TextUtils.isEmpty(this.f2858b)) {
            this.f2858b = string;
        } else {
            textView2.setText(this.f2858b);
        }
        textView2.setText(Html.fromHtml(this.f2858b));
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = textView2.getText();
        int length = text.length();
        Spannable spannable = (Spannable) textView2.getText();
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, length, URLSpan.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        spannableStringBuilder.clearSpans();
        for (URLSpan uRLSpan : uRLSpanArr) {
            spannableStringBuilder.setSpan(new C0567c(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
        }
        textView2.setText(spannableStringBuilder);
        Button button = (Button) findViewById(R.id.btn_cancel);
        String m2904b = m2904b();
        if (!TextUtils.isEmpty(m2904b)) {
            button.setText(m2904b);
        }
        button.setOnClickListener(new ViewOnClickListenerC0565a());
        Button button2 = (Button) findViewById(R.id.btn_ok);
        String mo684c = mo684c();
        if (!TextUtils.isEmpty(mo684c)) {
            button2.setText(mo684c);
        }
        button2.setOnClickListener(new ViewOnClickListenerC0566b());
    }

    /* renamed from: b */
    public String m2904b() {
        return "";
    }

    /* renamed from: c */
    public String mo684c() {
        return "";
    }

    /* renamed from: d */
    public abstract void mo685d();

    /* renamed from: e */
    public void mo686e(URLSpan uRLSpan) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(uRLSpan.getURL()));
        getContext().startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
