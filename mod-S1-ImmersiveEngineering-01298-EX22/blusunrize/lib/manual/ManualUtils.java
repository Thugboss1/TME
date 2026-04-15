// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual;

import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import java.nio.FloatBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.BufferUtils;
import net.minecraft.client.gui.FontRenderer;
import java.util.Locale;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;

public class ManualUtils
{
    static HashMap<String, ResourceLocation> resourceMap;
    
    public static boolean stackMatchesObject(final ItemStack stack, final Object o) {
        if (o instanceof String) {
            return compareToOreName(stack, (String)o);
        }
        return o instanceof ItemStack && OreDictionary.itemMatches((ItemStack)o, stack, false) && (stack.func_77952_i() == 32767 || !((ItemStack)o).func_77942_o() || ((ItemStack)o).func_77978_p().equals((Object)stack.func_77978_p()));
    }
    
    public static boolean compareToOreName(final ItemStack stack, final String oreName) {
        for (final int oid : OreDictionary.getOreIDs(stack)) {
            if (OreDictionary.getOreName(oid).equals(oreName)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isExistingOreName(final String name) {
        return OreDictionary.doesOreNameExist(name) && !OreDictionary.getOres(name).isEmpty();
    }
    
    public static void drawTexturedRect(final int x, final int y, final int w, final int h, final double... uv) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b((double)x, (double)(y + h), 0.0).func_187315_a(uv[0], uv[3]).func_181675_d();
        worldrenderer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a(uv[1], uv[3]).func_181675_d();
        worldrenderer.func_181662_b((double)(x + w), (double)y, 0.0).func_187315_a(uv[1], uv[2]).func_181675_d();
        worldrenderer.func_181662_b((double)x, (double)y, 0.0).func_187315_a(uv[0], uv[2]).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static ArrayList<String> getPrimitiveSpellingCorrections(final String query, final String[] valid, final int maxDistance) {
        final ArrayList<String> list = new ArrayList<String>();
        for (final String s : valid) {
            if (s != null && !s.trim().isEmpty() && getSpellingDistanceBetweenStrings(query, s) < maxDistance) {
                list.add(s);
            }
        }
        Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(final String s0, final String s1) {
                return ManualUtils.getSpellingDistanceBetweenStrings(s1, s0);
            }
        });
        return list;
    }
    
    public static int getSpellingDistanceBetweenStrings(String query, String target) {
        query = query.toLowerCase(Locale.ENGLISH);
        target = target.toLowerCase(Locale.ENGLISH);
        final String[] queryWords = query.split(" ");
        final String[] targetWords = target.split(" ");
        int distance = 0;
        for (int iWord = 0; iWord < queryWords.length; ++iWord) {
            if (iWord >= targetWords.length) {
                ++distance;
            }
            else {
                int wordDistance = 0;
                for (int iChar = 0; iChar < queryWords[iWord].length(); ++iChar) {
                    if (iChar >= targetWords[iWord].length()) {
                        ++distance;
                    }
                    else if (queryWords[iWord].charAt(iChar) != targetWords[iWord].charAt(iChar)) {
                        ++wordDistance;
                        if (iChar > 0 && queryWords[iWord].charAt(iChar - 1) == targetWords[iWord].charAt(iChar) && queryWords[iWord].charAt(iChar) == targetWords[iWord].charAt(iChar - 1)) {
                            wordDistance -= 2;
                        }
                    }
                }
                if (wordDistance > 0) {
                    wordDistance += targetWords[iWord].length() - queryWords[iWord].length();
                }
                distance += wordDistance;
            }
        }
        return distance;
    }
    
    public static void drawSplitString(final FontRenderer fontRenderer, final String string, final int x, int y, final int width, final int colour) {
        fontRenderer.func_78265_b();
        fontRenderer.field_78304_r = colour;
        final List<String> list = fontRenderer.func_78271_c(string, width);
        final FloatBuffer currentGLColor = BufferUtils.createFloatBuffer(16);
        final int line = 0;
        for (String next : list) {
            if (line > 0) {
                final int currentColour = fontRenderer.field_78304_r;
                GL11.glGetFloat(2816, currentGLColor);
                final int glColourRGBA = ((int)(currentGLColor.get(0) * 255.0f) << 16) + ((int)(currentGLColor.get(1) * 255.0f) << 8) + (int)(currentGLColor.get(2) * 255.0f);
                if (glColourRGBA != currentColour) {
                    for (int j = 0; j < fontRenderer.field_78285_g.length; ++j) {
                        if (fontRenderer.field_78285_g[j] == glColourRGBA) {
                            final String code = Integer.toHexString(j % 16);
                            next = '§' + code + next;
                            break;
                        }
                    }
                }
            }
            fontRenderer.func_175065_a(next, (float)x, (float)y, colour, false);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public static String attemptStringTranslation(final String tranlationKey, final String arg) {
        final String untranslated = String.format(tranlationKey, arg);
        final String translated = I18n.func_135052_a(untranslated, new Object[0]);
        if (!untranslated.equals(translated)) {
            return translated;
        }
        return arg;
    }
    
    public static Tessellator tes() {
        return Tessellator.func_178181_a();
    }
    
    public static Minecraft mc() {
        return Minecraft.func_71410_x();
    }
    
    public static void bindTexture(final String path) {
        mc().func_110434_K().func_110577_a(getResource(path));
    }
    
    public static ResourceLocation getResource(final String path) {
        final ResourceLocation rl = ManualUtils.resourceMap.containsKey(path) ? ManualUtils.resourceMap.get(path) : new ResourceLocation(path);
        if (!ManualUtils.resourceMap.containsKey(path)) {
            ManualUtils.resourceMap.put(path, rl);
        }
        return rl;
    }
    
    public static RenderItem renderItem() {
        return mc().func_175599_af();
    }
    
    static {
        ManualUtils.resourceMap = new HashMap<String, ResourceLocation>();
    }
}
