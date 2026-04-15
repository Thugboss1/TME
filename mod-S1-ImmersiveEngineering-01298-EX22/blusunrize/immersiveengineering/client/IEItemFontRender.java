// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import net.minecraft.client.renderer.GlStateManager;
import java.util.Arrays;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;

@SideOnly(Side.CLIENT)
public class IEItemFontRender extends FontRenderer
{
    static HashMap<Character, CharReplacement> unicodeReplacements;
    int[] backupColours;
    String colourFormattingKeys;
    public float customSpaceWidth;
    public float spacingModifier;
    public boolean verticalBoldness;
    
    public IEItemFontRender() {
        super(ClientUtils.mc().field_71474_y, new ResourceLocation("textures/font/ascii.png"), ClientUtils.mc().field_71446_o, false);
        this.colourFormattingKeys = "0123456789abcdef";
        this.customSpaceWidth = 4.0f;
        this.spacingModifier = 0.0f;
        this.verticalBoldness = false;
        if (Minecraft.func_71410_x().field_71474_y.field_74363_ab != null) {
            this.func_78264_a(ClientUtils.mc().func_135016_M().func_135042_a());
            this.func_78275_b(ClientUtils.mc().func_135016_M().func_135044_b());
        }
        ((IReloadableResourceManager)ClientUtils.mc().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this);
        this.createColourBackup();
    }
    
    public void createColourBackup() {
        this.backupColours = Arrays.copyOf(this.field_78285_g, 32);
    }
    
    public void func_78255_a(String text, final boolean shadow) {
        int idx = -1;
        int loop = 0;
        final HashMap<Integer, Integer> formattingReplacements = new HashMap<Integer, Integer>();
        while ((idx = text.indexOf("<hexcol=")) >= 0 && loop++ < 20) {
            final int end = text.indexOf(">", idx);
            if (end >= 0) {
                String rep = "ERROR";
                final String s = text.substring(idx, end + 1);
                final int formatEnd = s.indexOf(":");
                if (formatEnd >= 0) {
                    rep = s.substring(formatEnd + 1, s.length() - 1);
                    final String hex = s.substring("<hexcol=".length(), formatEnd);
                    try {
                        final int hexColour = Integer.parseInt(hex, 16);
                        int formatting = 0;
                        if (formattingReplacements.containsKey(hexColour)) {
                            formatting = formattingReplacements.get(hexColour);
                        }
                        else {
                            while (formatting < 16 && text.contains("§" + this.colourFormattingKeys.charAt(formatting))) {
                                ++formatting;
                            }
                        }
                        if (formatting < 16) {
                            rep = "§" + this.colourFormattingKeys.charAt(formatting) + rep + "§r";
                            this.field_78285_g[formatting] = hexColour;
                            this.field_78285_g[16 + formatting] = ClientUtils.getDarkenedTextColour(hexColour);
                        }
                        formattingReplacements.put(hexColour, formatting);
                    }
                    catch (final Exception ex) {}
                }
                text = text.replace(s, rep);
            }
        }
        if (this.verticalBoldness) {
            final float startX = this.field_78295_j;
            final float startY = this.field_78296_k;
            final float yOffset = this.func_82883_a() ? 0.5f : 1.0f;
            super.func_78255_a(text, shadow);
            this.field_78296_k = startY + yOffset;
            this.field_78295_j = startX;
            super.func_78255_a(text, shadow);
            this.field_78296_k -= yOffset;
        }
        else {
            super.func_78255_a(text, shadow);
        }
        this.field_78285_g = Arrays.copyOf(this.backupColours, 32);
    }
    
    protected float func_78277_a(final char ch, final boolean italic) {
        final CharReplacement cr = IEItemFontRender.unicodeReplacements.get(ch);
        if (cr != null) {
            return cr.replaceChar(this.field_78295_j, this.field_78296_k);
        }
        return super.func_78277_a(ch, italic);
    }
    
    protected float func_78266_a(final int ch, final boolean italic) {
        if (ch == 32) {
            return this.customSpaceWidth;
        }
        return super.func_78266_a(ch, italic) + this.spacingModifier;
    }
    
    public float getCharWidthIEFloat(final char character) {
        if (character == ' ') {
            return this.customSpaceWidth;
        }
        return super.func_78263_a(character) + this.spacingModifier;
    }
    
    public int func_78263_a(final char character) {
        return (int)this.getCharWidthIEFloat(character);
    }
    
    public int func_78256_a(final String text) {
        if (text == null) {
            return 0;
        }
        float i = 0.0f;
        boolean flag = false;
        for (int j = 0; j < text.length(); ++j) {
            char c0 = text.charAt(j);
            float k = this.getCharWidthIEFloat(c0);
            if (k < 0.0f && j < text.length() - 1) {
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
                k = 0.0f;
            }
            i += k;
            if (flag && k > 0.0f) {
                ++i;
            }
        }
        return (int)i;
    }
    
    public int func_78259_e(final String str, final int wrapWidth) {
        final int i = str.length();
        float j = 0.0f;
        int k = 0;
        int l = -1;
        boolean flag = false;
        while (k < i) {
            final char c0 = str.charAt(k);
            Label_0201: {
                switch (c0) {
                    case '\n': {
                        --k;
                        break Label_0201;
                    }
                    case ' ': {
                        l = k;
                        break;
                    }
                    case '§': {
                        if (k >= i - 1) {
                            break Label_0201;
                        }
                        ++k;
                        final char c2 = str.charAt(k);
                        if (c2 == 'l' || c2 == 'L') {
                            flag = true;
                            break Label_0201;
                        }
                        if (c2 == 'r' || c2 == 'R' || (c2 >= '0' && c2 <= '9') || (c2 >= 'a' && c2 <= 'f') || (c2 >= 'A' && c2 <= 'F')) {
                            flag = false;
                        }
                        break Label_0201;
                    }
                }
                j += this.getCharWidthIEFloat(c0);
                if (flag) {
                    ++j;
                }
            }
            if (c0 == '\n') {
                l = ++k;
                break;
            }
            if (j > wrapWidth) {
                break;
            }
            ++k;
        }
        return (k != i && l != -1 && l < k) ? l : k;
    }
    
    static {
        (IEItemFontRender.unicodeReplacements = new HashMap<Character, CharReplacement>()).put((char)Integer.parseInt("260E", 16), new CharReplacement("immersiveengineering:textures/gui/hud_elements.png", 0.5f, 0.75f, 0.5625f, 0.8125f));
    }
    
    static class CharReplacement
    {
        private final String textureSheet;
        private final float uMin;
        private final float vMin;
        private final float uMax;
        private final float vMax;
        
        public CharReplacement(final String textureSheet, final float uMin, final float vMin, final float uMax, final float vMax) {
            this.textureSheet = textureSheet;
            this.uMin = uMin;
            this.vMin = vMin;
            this.uMax = uMax;
            this.vMax = vMax;
        }
        
        float replaceChar(final float posX, final float posY) {
            ClientUtils.bindTexture(this.textureSheet);
            GlStateManager.func_187447_r(5);
            GlStateManager.func_187426_b(this.uMin, this.vMin);
            GlStateManager.func_187435_e(posX, posY, 0.0f);
            GlStateManager.func_187426_b(this.uMin, this.vMax);
            GlStateManager.func_187435_e(posX, posY + 7.99f, 0.0f);
            GlStateManager.func_187426_b(this.uMax, this.vMin);
            GlStateManager.func_187435_e(posX + 7.99f, posY, 0.0f);
            GlStateManager.func_187426_b(this.uMax, this.vMax);
            GlStateManager.func_187435_e(posX + 7.99f, posY + 7.99f, 0.0f);
            GlStateManager.func_187437_J();
            return 8.02f;
        }
    }
}
