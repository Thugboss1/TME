// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import cofh.core.proxy.ProxyClient;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.item.ItemStack;
import cofh.core.render.font.RenderPlayerFace;
import cofh.core.render.font.RenderSprite;
import net.minecraft.client.gui.Gui;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.settings.GameSettings;
import cofh.core.render.font.ICustomCharRenderer;
import gnu.trove.map.hash.TCharObjectHashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;

@SideOnly(Side.CLIENT)
public class FontRendererCore extends FontRenderer
{
    private float r;
    private float g;
    private float b;
    private float a;
    public final TCharObjectHashMap<ICustomCharRenderer> renderOverrides;
    private char n;
    
    public FontRendererCore(final GameSettings gameSettings, final ResourceLocation location, final TextureManager textureManager, final boolean unicode) {
        super(gameSettings, location, textureManager, unicode);
        this.renderOverrides = (TCharObjectHashMap<ICustomCharRenderer>)new TCharObjectHashMap();
        this.n = '\u0378';
    }
    
    public int func_78256_a(final String text) {
        if (text == null) {
            return 0;
        }
        int i = 0;
        boolean flag = false;
        for (int j = 0; j < text.length(); ++j) {
            char c0 = text.charAt(j);
            int k = this.func_78263_a(c0);
            if (k < 0 && j < text.length() - 1) {
                ++j;
                c0 = text.charAt(j);
                if (c0 != 'l' && c0 != 'L') {
                    if (c0 == 'r' || c0 == 'R') {
                        flag = false;
                    }
                }
                else {
                    flag = true;
                }
                k = 0;
            }
            i += k;
            if (flag) {
                ++i;
            }
        }
        return i;
    }
    
    public String func_78269_a(final String text, final int width) {
        return this.func_78262_a(text, width, false);
    }
    
    public List<String> func_78271_c(final String str, final int wrapWidth) {
        return Arrays.asList(this.func_78280_d(str, wrapWidth).split("\n"));
    }
    
    public String func_78280_d(final String str, final int wrapWidth) {
        final int j = this.func_78259_e(str, wrapWidth);
        if (str.length() <= j) {
            return str;
        }
        final String s1 = str.substring(0, j);
        final char c0 = str.charAt(j);
        final boolean flag = c0 == ' ' || c0 == '\n';
        final String s2 = getFormatFromString(s1) + str.substring(j + (flag ? 1 : 0));
        return s1 + "\n" + this.func_78280_d(s2, wrapWidth);
    }
    
    public int func_78259_e(final String str, final int width) {
        final int j = str.length();
        int k = 0;
        int l = 0;
        int i1 = -1;
        boolean flag = false;
        while (l < j) {
            final char c0 = str.charAt(l);
            Label_0164: {
                switch (c0) {
                    case '\n': {
                        --l;
                        break Label_0164;
                    }
                    case '§': {
                        if (l < j - 1) {
                            ++l;
                            final char c2 = str.charAt(l);
                            if (c2 != 'l' && c2 != 'L') {
                                if (c2 == 'r' || c2 == 'R' || isFormatColor(c2)) {
                                    flag = false;
                                }
                            }
                            else {
                                flag = true;
                            }
                        }
                        break Label_0164;
                    }
                    case ' ': {
                        i1 = l;
                        break;
                    }
                }
                k += this.func_78263_a(c0);
                if (flag) {
                    ++k;
                }
            }
            if (c0 == '\n') {
                i1 = ++l;
                break;
            }
            if (k > width) {
                break;
            }
            ++l;
        }
        return (l != j && i1 != -1 && i1 < l) ? i1 : l;
    }
    
    public static String getFormatFromString(final String str) {
        String s1 = "";
        int i = -1;
        final int j = str.length();
        while ((i = str.indexOf(167, i + 1)) != -1) {
            if (i < j - 1) {
                final char c0 = str.charAt(i + 1);
                if (isFormatColor(c0)) {
                    s1 = "§" + c0;
                }
                else {
                    if (!isFormatSpecial(c0)) {
                        continue;
                    }
                    s1 = s1 + "§" + c0;
                }
            }
        }
        return s1;
    }
    
    public static boolean isFormatColor(final char par0) {
        return (par0 >= '0' && par0 <= '9') || (par0 >= 'a' && par0 <= 'f') || (par0 >= 'A' && par0 <= 'F');
    }
    
    public static boolean isFormatSpecial(final char par0) {
        return (par0 >= 'k' && par0 <= 'o') || (par0 >= 'K' && par0 <= 'O') || par0 == 'r' || par0 == 'R';
    }
    
    public void resetColor() {
        super.setColor(this.r, this.g, this.b, this.a);
    }
    
    public void setColor(final float r, final float g, final float b, final float a) {
        super.setColor(this.r = r, this.g = g, this.b = b, this.a = a);
    }
    
    public float func_78277_a(final char ch, final boolean italic) {
        final ICustomCharRenderer iCustomCharRenderer = (ICustomCharRenderer)this.renderOverrides.get(ch);
        if (iCustomCharRenderer != null) {
            final float v = iCustomCharRenderer.renderChar(ch, italic, this.field_78295_j, this.field_78296_k, this);
            if (v != -2.0f) {
                return v;
            }
        }
        return super.func_78277_a(ch, italic);
    }
    
    public int func_78263_a(final char c) {
        final ICustomCharRenderer iCustomCharRenderer = (ICustomCharRenderer)this.renderOverrides.get(c);
        if (iCustomCharRenderer != null) {
            final int width = iCustomCharRenderer.getCharWidth(c, this);
            if (width != -2) {
                return width;
            }
        }
        return super.func_78263_a(c);
    }
    
    public void initSpecialCharacters() {
        RenderSprite.addRenderer('\u2661', Gui.field_110324_m, 52, 0, 9, 9, this);
        RenderSprite.addRenderer('\u2665', Gui.field_110324_m, 124, 0, 9, 9, this);
        RenderSprite.addRenderer('\u2314', Gui.field_110324_m, 34, 9, 9, 9, this);
        RenderSprite.addRenderer('\u25cb', Gui.field_110324_m, 16, 18, 9, 9, this);
        RenderSprite.addRenderer('\u25cc', Gui.field_110324_m, 25, 18, 9, 9, this);
        RenderSprite.addRenderer('\u29f0', Gui.field_110324_m, 52, 27, 9, 9, this);
        RenderSprite.addRenderer('\u2763', Gui.field_110324_m, 52, 45, 9, 9, this);
        final ResourceLocation beacon = new ResourceLocation("textures/gui/container/beacon.png");
        RenderSprite.addRenderer('\u2715', beacon, 113, 222, 15, 15, this);
        RenderSprite.addRenderer('\u2714', beacon, 90, 223, 16, 14, this);
        RenderPlayerFace.init(this);
    }
    
    public void bindTexture(final ResourceLocation location) {
        super.bindTexture(location);
    }
    
    public static FontRenderer loadFontRendererStack(final ItemStack stack) {
        if (SecurityHelper.isSecure(stack)) {
            return RenderPlayerFace.loadProfile(stack);
        }
        return ProxyClient.fontRenderer;
    }
    
    public char getNextBlankChar() {
        ++this.n;
        while (this.field_78287_e[this.n] != 0 && this.renderOverrides.containsKey(this.n)) {
            ++this.n;
        }
        return this.n;
    }
}
