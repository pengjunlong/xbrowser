package p000;

/* loaded from: classes.dex */
public class vi extends ki {
    @Override // p000.ki
    /* renamed from: a */
    public boolean mo1927a(int i, String str, Object obj) {
        long intValue;
        cj m496z;
        StringBuilder sb;
        String str2;
        if (i == 3) {
            String str3 = "连续两天打开浏览器赠送特权流量" + oc.m2535l(10485760L);
            cj.m496z().m498B().m355y(10485760L);
            cj.m496z().m504H(0, 3, str3);
        } else if (i == 4) {
            if (cj.m496z().m498B().m331C() < 20) {
                cj.m496z().m504H(0, 1, "使用搜索框搜索赠送特权流量:" + oc.m2535l(2097152L));
                cj.m496z().m498B().m355y(2097152L);
            }
            cj.m496z().m498B().m340L();
        } else {
            if (i == 5) {
                if (!cj.m496z().m498B().m346R()) {
                    sb = new StringBuilder();
                    str2 = "应用市场五星好评,赠送特权流量";
                }
            } else if (i == 8) {
                sb = new StringBuilder();
                str2 = "参与应用市场五星好评,赠送特权流量";
            } else {
                if (i != 6) {
                    if (i == 9) {
                        cj.m496z().m508L();
                    } else if (i == 10) {
                        if (!cj.m496z().m498B().m347S()) {
                            cj.m496z().m504H(0, 6, "首次设置为默认浏览器赠送特权流量" + oc.m2535l(52428800L));
                            cj.m496z().m498B().m355y(52428800L);
                            cj.m496z().m498B().m344P();
                        }
                    } else if (i == 7) {
                        if (!cj.m496z().m498B().m348T()) {
                            cj.m496z().m504H(0, 4, "首次分享赠送特权流量" + oc.m2535l(524288000L));
                            cj.m496z().m498B().m355y(524288000L);
                            cj.m496z().m498B().m345Q();
                        }
                    } else if (i == 11) {
                        cj.m496z().m504H(0, 4, "参与分享送特权流量" + oc.m2535l(524288000L));
                        cj.m496z().m498B().m355y(524288000L);
                    } else if (i != 6) {
                        if (i == 12) {
                            cj.m496z().m505I(0, 7, "分享链接被打开,赠送特权流量" + oc.m2535l(104857600L), oc.m2546w(str));
                            cj.m496z().m498B().m355y(104857600L);
                        } else if (i != 13) {
                            try {
                                if (i == 14) {
                                    intValue = Integer.valueOf(str).intValue() * 1024 * 1024;
                                    cj.m496z().m505I(0, 13, "分享的兑换码被使用赠送您特权流量" + oc.m2535l(intValue), System.currentTimeMillis());
                                    m496z = cj.m496z();
                                } else if (i == 15) {
                                    intValue = Integer.valueOf(str).intValue() * 1024 * 1024;
                                    cj.m496z().m505I(0, 13, "收到用户分享兑换码，兑换特权流量:" + oc.m2535l(intValue), System.currentTimeMillis());
                                    m496z = cj.m496z();
                                } else if (i == 16) {
                                    intValue = Integer.valueOf(str).intValue() * 1024 * 1024;
                                    cj.m496z().m505I(0, 13, "收到官方发放兑换码,兑换特权流量" + oc.m2535l(intValue), System.currentTimeMillis());
                                    m496z = cj.m496z();
                                } else if (i == 17) {
                                    cj.m496z().m505I(0, 17, "试用推荐应用，赠送特权流量" + oc.m2535l(1073741824L), System.currentTimeMillis());
                                    cj.m496z().m498B().m355y(1073741824L);
                                    cj.m496z().m498B().m341M();
                                }
                                m496z.m498B().m355y(intValue);
                            } catch (Exception unused) {
                            }
                        } else if (!rd.m2851M().m2880U("shared_to_webchat", false)) {
                            cj.m496z().m505I(0, 13, "首次分享X浏览器到朋友圈" + oc.m2535l(524288000L), System.currentTimeMillis());
                            cj.m496z().m498B().m355y(524288000L);
                            rd.m2851M().w0("shared_to_webchat", true);
                        }
                    }
                }
                cj.m496z().m498B().m342N();
            }
            sb.append(str2);
            sb.append(oc.m2535l(104857600L));
            cj.m496z().m504H(0, 5, sb.toString());
            cj.m496z().m498B().m355y(104857600L);
        }
        return true;
    }
}
