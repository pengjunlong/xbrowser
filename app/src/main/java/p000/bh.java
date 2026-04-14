package p000;

import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.controllers.WebViewBrowserController;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class bh implements View.OnFocusChangeListener, View.OnClickListener, TextWatcher {

    /* renamed from: a */
    public BrowserActivity f239a;

    /* renamed from: b */
    public View f240b;

    /* renamed from: c */
    public WebView f241c = null;

    /* renamed from: d */
    public EditText f242d;

    /* renamed from: e */
    public InputMethodManager f243e;

    public bh(BrowserActivity browserActivity) {
        this.f239a = null;
        this.f240b = null;
        this.f242d = null;
        this.f243e = null;
        this.f239a = browserActivity;
        View findViewById = browserActivity.findViewById(R.id.find_in_page_box);
        this.f240b = findViewById;
        EditText editText = (EditText) findViewById.findViewById(R.id.find_box_editor);
        this.f242d = editText;
        editText.setFocusable(true);
        this.f242d.setOnFocusChangeListener(this);
        this.f242d.addTextChangedListener(this);
        ImageButton imageButton = (ImageButton) this.f240b.findViewById(R.id.find_next_btn);
        ImageButton imageButton2 = (ImageButton) this.f240b.findViewById(R.id.find_back_btn);
        ImageButton imageButton3 = (ImageButton) this.f240b.findViewById(R.id.find_close_btn);
        imageButton.setOnFocusChangeListener(this);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        imageButton3.setOnClickListener(this);
        imageButton2.setOnFocusChangeListener(this);
        this.f243e = (InputMethodManager) this.f239a.getSystemService("input_method");
    }

    /* renamed from: a */
    public void m324a() {
        this.f240b.setVisibility(4);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WebView webView = this.f241c;
        if (webView != null) {
            int i = Build.VERSION.SDK_INT;
            String obj = editable.toString();
            if (i >= 17) {
                webView.findAllAsync(obj);
            } else {
                webView.findAll(obj);
            }
        }
    }

    /* renamed from: b */
    public void m325b() {
        ld m2075p = this.f239a.l0().m2075p();
        if (!(m2075p instanceof WebViewBrowserController)) {
            Toast.makeText(this.f239a, "Not support find on this page", 0).show();
            return;
        }
        this.f241c = ((WebViewBrowserController) m2075p).z0();
        this.f240b.setVisibility(0);
        this.f242d.requestFocus();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.find_back_btn) {
            WebView webView = this.f241c;
            if (webView != null) {
                webView.findNext(false);
            }
        } else if (view.getId() == R.id.find_next_btn) {
            WebView webView2 = this.f241c;
            if (webView2 != null) {
                webView2.findNext(true);
            }
        } else if (view.getId() == R.id.find_close_btn) {
            m324a();
        }
        this.f243e.hideSoftInputFromWindow(this.f242d.getWindowToken(), 0);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (view.getId() != R.id.find_box_editor) {
            this.f243e.hideSoftInputFromWindow(this.f242d.getWindowToken(), 0);
            return;
        }
        if (z) {
            this.f243e.showSoftInput(this.f242d, 0);
            WebView webView = this.f241c;
            if (webView != null) {
                if (Build.VERSION.SDK_INT >= 17) {
                    webView.findAllAsync(this.f242d.getText().toString());
                } else {
                    webView.findAll(this.f242d.getText().toString());
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
