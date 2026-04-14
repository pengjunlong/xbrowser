package p000;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ff extends ye implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public BrowserActivity f1310a;

    /* renamed from: b */
    public CharSequence f1311b;

    /* renamed from: c */
    public ArrayList<C0305b> f1312c;

    /* renamed from: ff$a */
    public class C0304a implements RadioGroup.OnCheckedChangeListener {
        public C0304a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            ff ffVar = ff.this;
            ffVar.f1311b = ffVar.f1312c.get(i).f1315b;
        }
    }

    /* renamed from: ff$b */
    public class C0305b {

        /* renamed from: a */
        public CharSequence f1314a;

        /* renamed from: b */
        public CharSequence f1315b;

        public C0305b(ff ffVar) {
        }
    }

    public ff(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f1310a = null;
        this.f1311b = null;
        this.f1312c = new ArrayList<>();
        this.f1310a = browserActivity;
        setOnDismissListener(this);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_change_language);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.radioGroup);
        int dimension = (int) this.f1310a.getResources().getDimension(R.dimen.std_margin);
        Resources resources = getContext().getResources();
        CharSequence[] textArray = resources.getTextArray(R.array.settings_language_list);
        CharSequence[] textArray2 = resources.getTextArray(R.array.settings_language_code);
        this.f1311b = rd.m2851M().d0;
        int i = 0;
        for (int i2 = 0; i2 < textArray.length; i2++) {
            C0305b c0305b = new C0305b(this);
            c0305b.f1314a = textArray[i2];
            c0305b.f1315b = textArray2[i2];
            this.f1312c.add(c0305b);
            if (!TextUtils.isEmpty(this.f1311b) && this.f1311b.equals(c0305b.f1315b)) {
                i = i2;
            }
        }
        for (int i3 = 0; i3 < this.f1312c.size(); i3++) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            RadioButton radioButton = new RadioButton(getContext());
            radioButton.setTextColor(-16777216);
            radioButton.setText(this.f1312c.get(i3).f1314a);
            radioButton.setId(i3);
            layoutParams.topMargin = dimension;
            layoutParams.bottomMargin = dimension;
            radioButton.setLayoutParams(layoutParams);
            radioGroup.addView(radioButton);
        }
        radioGroup.check(i);
        radioGroup.setOnCheckedChangeListener(new C0304a());
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        CharSequence charSequence = this.f1311b;
        if (charSequence == null || charSequence.equals(rd.m2851M().d0)) {
            return;
        }
        if ((TextUtils.isEmpty(rd.m2851M().d0) && TextUtils.isEmpty(this.f1311b)) || this.f1311b.equals(rd.m2851M().d0)) {
            return;
        }
        String charSequence2 = this.f1311b.toString();
        rd.m2851M().d0 = charSequence2;
        rd.m2851M().A0("default_lang_code", charSequence2);
        rd.m2851M().G0();
        Toast.makeText(this.f1310a, R.string.toast_change_language, 1).show();
    }
}
