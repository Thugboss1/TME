// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.lib;

import java.util.HashMap;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.settings.GameSettings;
import java.util.Map;
import net.minecraft.client.gui.FontRenderer;

public class BCFontRenderer extends FontRenderer
{
    private static boolean styleToggleMode;
    private static boolean colourSet;
    private static int prevFormat;
    private static boolean colourFormatSet;
    private static Map<FontRenderer, BCFontRenderer> cashedRenderers;
    int recurs;
    
    public BCFontRenderer(final GameSettings gameSettingsIn, final ResourceLocation location, final TextureManager textureManagerIn, final boolean unicode) {
        super(gameSettingsIn, location, textureManagerIn, unicode);
        this.recurs = 0;
    }
    
    public String func_78280_d(final String str, final int wrapWidth) {
        int i = this.func_78259_e(str, wrapWidth);
        if (i <= 0) {
            i = 1;
        }
        if (i <= 2 && str.startsWith("§")) {
            i = 3;
        }
        if (str.length() <= i) {
            this.recurs = 0;
            return str;
        }
        ++this.recurs;
        final String s = str.substring(0, i);
        final char c0 = str.charAt(i);
        final boolean flag = c0 == ' ' || c0 == '\n';
        final String s2 = func_78282_e(s) + str.substring(i + (flag ? 1 : 0));
        return s + "\n" + this.func_78280_d(s2, wrapWidth);
    }
    
    public void func_78255_a(final String text, final boolean shadow) {
        for (int index = 0; index < text.length(); ++index) {
            char c0 = text.charAt(index);
            if (c0 != '\\' || index + 1 >= text.length() || text.charAt(index + 1) != '§') {
                if (c0 == '§' && index + 1 < text.length() && (index == 0 || text.charAt(index - 1) != '\\')) {
                    int i1 = "0123456789abcdefklmnor".indexOf(String.valueOf(text.charAt(index + 1)).toLowerCase(Locale.ROOT).charAt(0));
                    if (i1 < 16) {
                        if (!BCFontRenderer.styleToggleMode) {
                            this.field_78303_s = false;
                            this.field_78302_t = false;
                            this.field_78299_w = false;
                            this.field_78300_v = false;
                            this.field_78301_u = false;
                        }
                        if (i1 < 0 || i1 > 15) {
                            i1 = 15;
                        }
                        if (shadow) {
                            i1 += 16;
                        }
                        final int j1 = this.field_78285_g[i1];
                        if (BCFontRenderer.styleToggleMode) {
                            if (BCFontRenderer.colourFormatSet && BCFontRenderer.prevFormat == j1) {
                                this.setColor(this.field_78291_n, this.field_78292_o, this.field_78306_p, this.field_78305_q);
                                BCFontRenderer.colourFormatSet = false;
                            }
                            else {
                                BCFontRenderer.colourFormatSet = true;
                                BCFontRenderer.prevFormat = j1;
                                this.field_78304_r = j1;
                                this.setColor((j1 >> 16) / 255.0f, (j1 >> 8 & 0xFF) / 255.0f, (j1 & 0xFF) / 255.0f, this.field_78305_q);
                            }
                        }
                        else {
                            this.field_78304_r = j1;
                            this.setColor((j1 >> 16) / 255.0f, (j1 >> 8 & 0xFF) / 255.0f, (j1 & 0xFF) / 255.0f, this.field_78305_q);
                        }
                    }
                    else if (i1 == 16) {
                        this.field_78303_s = (!BCFontRenderer.styleToggleMode || !this.field_78303_s);
                    }
                    else if (i1 == 17) {
                        this.field_78302_t = (!BCFontRenderer.styleToggleMode || !this.field_78302_t);
                    }
                    else if (i1 == 18) {
                        this.field_78299_w = (!BCFontRenderer.styleToggleMode || !this.field_78299_w);
                    }
                    else if (i1 == 19) {
                        this.field_78300_v = (!BCFontRenderer.styleToggleMode || !this.field_78300_v);
                    }
                    else if (i1 == 20) {
                        this.field_78301_u = (!BCFontRenderer.styleToggleMode || !this.field_78301_u);
                    }
                    else if (i1 == 21) {
                        this.field_78303_s = false;
                        this.field_78302_t = false;
                        this.field_78299_w = false;
                        this.field_78300_v = false;
                        this.field_78301_u = false;
                        this.setColor(this.field_78291_n, this.field_78292_o, this.field_78306_p, this.field_78305_q);
                    }
                    ++index;
                }
                else {
                    int k = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8£\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1ªº¿®¬½¼¡«»\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261±\u2265\u2264\u2320\u2321\u00f7\u2248°\u2219·\u221a\u207f²\u25a0\u0000".indexOf(c0);
                    if (this.field_78303_s && k != -1) {
                        final int l = this.func_78263_a(c0);
                        char c2;
                        do {
                            k = this.field_78289_c.nextInt("\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8£\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1ªº¿®¬½¼¡«»\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261±\u2265\u2264\u2320\u2321\u00f7\u2248°\u2219·\u221a\u207f²\u25a0\u0000".length());
                            c2 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8£\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1ªº¿®¬½¼¡«»\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261±\u2265\u2264\u2320\u2321\u00f7\u2248°\u2219·\u221a\u207f²\u25a0\u0000".charAt(k);
                        } while (l != this.func_78263_a(c2));
                        c0 = c2;
                    }
                    final float f1 = (k == -1 || this.field_78293_l) ? 0.5f : 1.0f;
                    final boolean flag = (c0 == '\0' || k == -1 || this.field_78293_l) && shadow;
                    if (flag) {
                        this.field_78295_j -= f1;
                        this.field_78296_k -= f1;
                    }
                    float f2 = this.func_181559_a(c0, this.field_78301_u);
                    if (flag) {
                        this.field_78295_j += f1;
                        this.field_78296_k += f1;
                    }
                    if (this.field_78302_t) {
                        this.field_78295_j += f1;
                        if (flag) {
                            this.field_78295_j -= f1;
                            this.field_78296_k -= f1;
                        }
                        this.func_181559_a(c0, this.field_78301_u);
                        this.field_78295_j -= f1;
                        if (flag) {
                            this.field_78295_j += f1;
                            this.field_78296_k += f1;
                        }
                        ++f2;
                    }
                    this.doDraw(f2);
                }
            }
        }
        if (!BCFontRenderer.styleToggleMode) {
            this.field_78303_s = false;
            this.field_78302_t = false;
            this.field_78299_w = false;
            this.field_78300_v = false;
            this.field_78301_u = false;
        }
    }
    
    public static BCFontRenderer convert(final FontRenderer fontRenderer) {
        if (!BCFontRenderer.cashedRenderers.containsKey(fontRenderer)) {
            final BCFontRenderer fr = new BCFontRenderer(Minecraft.func_71410_x().field_71474_y, fontRenderer.field_111273_g, fontRenderer.field_78298_i, fontRenderer.func_82883_a());
            fr.func_110549_a((IResourceManager)null);
            ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)fr);
            BCFontRenderer.cashedRenderers.put(fontRenderer, fr);
        }
        return BCFontRenderer.cashedRenderers.get(fontRenderer);
    }
    
    public void func_78265_b() {
        if (BCFontRenderer.styleToggleMode) {
            return;
        }
        BCFontRenderer.colourFormatSet = false;
        super.func_78265_b();
    }
    
    public int func_180455_b(String text, final float x, final float y, int color, final boolean dropShadow) {
        if (text == null) {
            return 0;
        }
        if (this.field_78294_m) {
            text = this.func_147647_b(text);
        }
        if ((color & 0xFC000000) == 0x0) {
            color |= 0xFF000000;
        }
        if (dropShadow) {
            color = ((color & 0xFCFCFC) >> 2 | (color & 0xFF000000));
        }
        if ((!BCFontRenderer.colourSet && !dropShadow) || !BCFontRenderer.styleToggleMode) {
            this.field_78291_n = (color >> 16 & 0xFF) / 255.0f;
            this.field_78292_o = (color >> 8 & 0xFF) / 255.0f;
            this.field_78306_p = (color & 0xFF) / 255.0f;
            this.field_78305_q = (color >> 24 & 0xFF) / 255.0f;
            this.setColor(this.field_78291_n, this.field_78292_o, this.field_78306_p, this.field_78305_q);
            BCFontRenderer.colourSet = true;
        }
        else if (dropShadow) {
            color = ((color & 0xFCFCFC) >> 2 | (color & 0xFF000000));
            final float red = (color >> 16 & 0xFF) / 255.0f;
            final float blue = (color >> 8 & 0xFF) / 255.0f;
            final float green = (color & 0xFF) / 255.0f;
            final float alpha = (color >> 24 & 0xFF) / 255.0f;
            this.setColor(red, blue, green, alpha);
        }
        this.field_78295_j = x;
        this.field_78296_k = y;
        this.func_78255_a(text, dropShadow);
        if (dropShadow && BCFontRenderer.styleToggleMode) {
            this.setColor(this.field_78291_n, this.field_78292_o, this.field_78306_p, this.field_78305_q);
        }
        return (int)this.field_78295_j;
    }
    
    public int func_78256_a(final String text) {
        if (text == null) {
            return 0;
        }
        int width = 0;
        boolean bold = this.field_78302_t && BCFontRenderer.styleToggleMode;
        for (int index = 0; index < text.length(); ++index) {
            char charAtIndex = text.charAt(index);
            int charWidth = this.func_78263_a(charAtIndex);
            if (charAtIndex == '§' && index > 0 && text.charAt(index - 1) == '\\') {
                charWidth = 6;
            }
            if (text.charAt(index) != '\\' || index + 1 >= text.length() || text.charAt(index + 1) != '§') {
                if (charWidth < 0 && index < text.length() - 1) {
                    ++index;
                    charAtIndex = text.charAt(index);
                    if (charAtIndex != 'l' && charAtIndex != 'L') {
                        if (charAtIndex == 'r' || charAtIndex == 'R') {
                            final boolean field_78302_t = false;
                            this.field_78302_t = field_78302_t;
                            bold = field_78302_t;
                        }
                    }
                    else {
                        final boolean field_78302_t2 = !BCFontRenderer.styleToggleMode || !this.field_78302_t;
                        this.field_78302_t = field_78302_t2;
                        bold = field_78302_t2;
                    }
                    charWidth = 0;
                }
                width += charWidth;
                if (bold && charWidth > 0) {
                    ++width;
                }
            }
        }
        return width;
    }
    
    public int func_78259_e(final String str, final int wrapWidth) {
        final int totalLength = str.length();
        int currentWidth = 0;
        int index = 0;
        int lastWord = -1;
        boolean bold = this.field_78302_t && BCFontRenderer.styleToggleMode;
        while (index < totalLength) {
            final char charAtIndex = str.charAt(index);
            Label_0180: {
                switch (charAtIndex) {
                    case '\n': {
                        --index;
                        break Label_0180;
                    }
                    case ' ': {
                        lastWord = index;
                        break;
                    }
                    case '§': {
                        if (index >= totalLength - 1) {
                            break Label_0180;
                        }
                        ++index;
                        final char c1 = str.charAt(index);
                        if (c1 == 'l' || c1 == 'L') {
                            bold = true;
                            break Label_0180;
                        }
                        if (c1 == 'r' || c1 == 'R' || func_78272_b(c1)) {
                            bold = false;
                        }
                        break Label_0180;
                    }
                }
                currentWidth += this.func_78263_a(charAtIndex);
                if (bold) {
                    ++currentWidth;
                }
            }
            if (charAtIndex == '\n') {
                lastWord = ++index;
                break;
            }
            if (currentWidth > wrapWidth) {
                break;
            }
            ++index;
        }
        return (index != totalLength && lastWord != -1 && lastWord < index) ? lastWord : index;
    }
    
    public static void setStyleToggleMode(final boolean enabled) {
        BCFontRenderer.styleToggleMode = enabled;
        BCFontRenderer.colourSet = false;
    }
    
    public static boolean isStyleToggleMode() {
        return BCFontRenderer.styleToggleMode;
    }
    
    public FontState getState() {
        return new FontState(this);
    }
    
    public void loadState(final FontState state) {
        state.apply(this);
    }
    
    static /* synthetic */ void access$200(final BCFontRenderer x0, final float x1, final float x2, final float x3, final float x4) {
        x0.setColor(x1, x2, x3, x4);
    }
    
    static {
        BCFontRenderer.styleToggleMode = false;
        BCFontRenderer.colourSet = false;
        BCFontRenderer.prevFormat = -1;
        BCFontRenderer.colourFormatSet = false;
        BCFontRenderer.cashedRenderers = new HashMap<FontRenderer, BCFontRenderer>();
    }
    
    public static class FontState
    {
        public boolean unicodeFlag;
        public boolean bidiFlag;
        public float red;
        public float blue;
        public float green;
        public float alpha;
        public int textColor;
        public boolean randomStyle;
        public boolean boldStyle;
        public boolean italicStyle;
        public boolean underlineStyle;
        public boolean colourFormatSet;
        public boolean strikethroughStyle;
        
        protected FontState(final BCFontRenderer font) {
            this.unicodeFlag = font.field_78293_l;
            this.bidiFlag = font.field_78294_m;
            this.red = font.field_78291_n;
            this.blue = font.field_78292_o;
            this.green = font.field_78306_p;
            this.alpha = font.field_78305_q;
            this.textColor = font.field_78304_r;
            this.boldStyle = font.field_78302_t;
            this.italicStyle = font.field_78301_u;
            this.underlineStyle = font.field_78300_v;
            this.colourFormatSet = BCFontRenderer.colourFormatSet;
            this.strikethroughStyle = font.field_78299_w;
        }
        
        private void apply(final BCFontRenderer font) {
            font.field_78293_l = this.unicodeFlag;
            font.field_78294_m = this.bidiFlag;
            font.field_78291_n = this.red;
            font.field_78292_o = this.blue;
            font.field_78306_p = this.green;
            font.field_78305_q = this.alpha;
            font.field_78304_r = this.textColor;
            font.field_78302_t = this.boldStyle;
            font.field_78301_u = this.italicStyle;
            font.field_78300_v = this.underlineStyle;
            BCFontRenderer.colourFormatSet = this.colourFormatSet;
            font.field_78299_w = this.strikethroughStyle;
            BCFontRenderer.access$200(font, this.red, this.green, this.blue, this.alpha);
        }
    }
}
