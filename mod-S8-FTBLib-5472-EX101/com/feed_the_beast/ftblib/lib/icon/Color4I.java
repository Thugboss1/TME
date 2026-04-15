// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import net.minecraft.util.math.MathHelper;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonNull;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.math.Vec3d;
import java.awt.Color;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.client.config.GuiUtils;
import com.feed_the_beast.ftblib.lib.ATHelper;
import net.minecraft.item.EnumDyeColor;
import javax.annotation.Nullable;
import net.minecraft.util.text.TextFormatting;

public class Color4I extends Icon
{
    private static final Color4I[] BLACK_A;
    private static final Color4I[] WHITE_A;
    public static final Color4I BLACK;
    public static final Color4I DARK_GRAY;
    public static final Color4I GRAY;
    public static final Color4I WHITE;
    public static final Color4I RED;
    public static final Color4I GREEN;
    public static final Color4I BLUE;
    public static final Color4I LIGHT_RED;
    public static final Color4I LIGHT_GREEN;
    public static final Color4I LIGHT_BLUE;
    private static final Color4I[] CHAT_FORMATTING_COLORS;
    private static final Color4I[] DYE_TEXT_FORMATTING_COLORS;
    private static final Color4I[] COLORS_256;
    int red;
    int green;
    int blue;
    int alpha;
    
    public static Color4I getChatFormattingColor(final int id) {
        return Color4I.CHAT_FORMATTING_COLORS[id & 0xF];
    }
    
    public static Color4I getChatFormattingColor(@Nullable final TextFormatting formatting) {
        return (formatting == null) ? Color4I.WHITE : getChatFormattingColor(formatting.ordinal());
    }
    
    public static Color4I getDyeColor(final EnumDyeColor color, final boolean isLighter) {
        final int id = color.ordinal();
        if (Color4I.DYE_TEXT_FORMATTING_COLORS[id] == null) {
            final char c = ATHelper.getTextFormattingChar(ATHelper.getTextFormattingFromDyeColor(color));
            Color4I.DYE_TEXT_FORMATTING_COLORS[id] = rgb(GuiUtils.getColorCode(c, true));
            Color4I.DYE_TEXT_FORMATTING_COLORS[id + 16] = rgb(GuiUtils.getColorCode(c, false));
        }
        return Color4I.DYE_TEXT_FORMATTING_COLORS[id + (isLighter ? 0 : 16)];
    }
    
    public static Color4I get256(final int id) {
        return Color4I.COLORS_256[id & 0xFF];
    }
    
    public static Color4I fromString(@Nullable final String s) {
        if (s == null || s.isEmpty()) {
            return Color4I.EMPTY;
        }
        if ((s.length() == 7 || s.length() == 9) && s.charAt(0) == '#') {
            final String hex = s.substring(1);
            return (hex.length() == 8) ? rgba((int)Long.parseLong(hex, 16)) : rgb((int)Long.parseLong(hex, 16));
        }
        if (s.equalsIgnoreCase("transparent")) {
            return Color4I.WHITE.withAlpha(0);
        }
        if (s.equalsIgnoreCase("black")) {
            return Color4I.BLACK;
        }
        if (s.equalsIgnoreCase("dark_gray")) {
            return Color4I.DARK_GRAY;
        }
        if (s.equalsIgnoreCase("gray")) {
            return Color4I.GRAY;
        }
        if (s.equalsIgnoreCase("white")) {
            return Color4I.WHITE;
        }
        if (s.equalsIgnoreCase("red")) {
            return Color4I.RED;
        }
        if (s.equalsIgnoreCase("green")) {
            return Color4I.GREEN;
        }
        if (s.equalsIgnoreCase("blue")) {
            return Color4I.BLUE;
        }
        if (s.equalsIgnoreCase("light_red")) {
            return Color4I.LIGHT_RED;
        }
        if (s.equalsIgnoreCase("light_green")) {
            return Color4I.LIGHT_GREEN;
        }
        if (s.equalsIgnoreCase("light_blue")) {
            return Color4I.LIGHT_BLUE;
        }
        return Color4I.EMPTY;
    }
    
    public static Color4I fromJson(@Nullable final JsonElement element) {
        if (JsonUtils.isNull(element)) {
            return Color4I.EMPTY;
        }
        if (element.isJsonPrimitive()) {
            return fromString(element.getAsString());
        }
        if (element.isJsonArray()) {
            final JsonArray array = element.getAsJsonArray();
            if (array.size() >= 3) {
                final int r = array.get(0).getAsInt();
                final int g = array.get(1).getAsInt();
                final int b = array.get(2).getAsInt();
                int a = 255;
                if (array.size() >= 3) {
                    a = array.get(3).getAsInt();
                }
                return rgba(r, g, b, a);
            }
        }
        final JsonObject object = element.getAsJsonObject();
        if (object.has("red") && object.has("green") && object.has("blue")) {
            final int r = object.get("red").getAsInt();
            final int g = object.get("green").getAsInt();
            final int b = object.get("blue").getAsInt();
            int a = 255;
            if (object.has("alpha")) {
                a = object.get("alpha").getAsInt();
            }
            return rgba(r, g, b, a);
        }
        return Color4I.EMPTY;
    }
    
    public static Color4I rgba(int r, int g, int b, int a) {
        r &= 0xFF;
        g &= 0xFF;
        b &= 0xFF;
        a &= 0xFF;
        if (a == 0) {
            return Color4I.EMPTY;
        }
        if (r == 0 && g == 0 && b == 0) {
            return Color4I.BLACK_A[a];
        }
        if (r == 255 && g == 255 && b == 255) {
            return Color4I.WHITE_A[a];
        }
        return new Color4I(r, g, b, a);
    }
    
    public static Color4I rgb(final int r, final int g, final int b) {
        return rgba(r, g, b, 255);
    }
    
    public static Color4I hsb(final float h, final float s, final float b) {
        return rgb(Color.HSBtoRGB(h, s, b));
    }
    
    public static Color4I rgba(final int col) {
        return rgba(col >> 16, col >> 8, col, col >> 24);
    }
    
    public static Color4I rgb(final int col) {
        return rgb(col >> 16, col >> 8, col);
    }
    
    public static Color4I rgb(final Vec3d color) {
        return rgb((int)(color.field_72450_a * 255.0), (int)(color.field_72448_b * 255.0), (int)(color.field_72449_c * 255.0));
    }
    
    Color4I(final int r, final int g, final int b, final int a) {
        this.red = r;
        this.green = g;
        this.blue = b;
        this.alpha = a;
    }
    
    @Override
    public Color4I copy() {
        return this;
    }
    
    public boolean isMutable() {
        return false;
    }
    
    public MutableColor4I mutable() {
        return new MutableColor4I(this.redi(), this.greeni(), this.bluei(), this.alphai());
    }
    
    public Color4I whiteIfEmpty() {
        return this.isEmpty() ? Color4I.WHITE : this;
    }
    
    public int redi() {
        return this.red;
    }
    
    public int greeni() {
        return this.green;
    }
    
    public int bluei() {
        return this.blue;
    }
    
    public int alphai() {
        return this.alpha;
    }
    
    public float redf() {
        return this.redi() / 255.0f;
    }
    
    public float greenf() {
        return this.greeni() / 255.0f;
    }
    
    public float bluef() {
        return this.bluei() / 255.0f;
    }
    
    public float alphaf() {
        return this.alphai() / 255.0f;
    }
    
    public int rgba() {
        return this.alphai() << 24 | this.redi() << 16 | this.greeni() << 8 | this.bluei();
    }
    
    public int rgb() {
        return this.redi() << 16 | this.greeni() << 8 | this.bluei();
    }
    
    @Override
    public int hashCode() {
        return this.rgba();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof Color4I && o.hashCode() == this.rgba());
    }
    
    @Override
    public String toString() {
        final int a = this.alphai();
        char[] chars;
        if (a < 255) {
            chars = new char[9];
            chars[1] = StringUtils.HEX[(a & 0xF0) >> 4];
            chars[2] = StringUtils.HEX[a & 0xF];
            final int r = this.redi();
            chars[3] = StringUtils.HEX[(r & 0xF0) >> 4];
            chars[4] = StringUtils.HEX[r & 0xF];
            final int g = this.greeni();
            chars[5] = StringUtils.HEX[(g & 0xF0) >> 4];
            chars[6] = StringUtils.HEX[g & 0xF];
            final int b = this.bluei();
            chars[7] = StringUtils.HEX[(b & 0xF0) >> 4];
            chars[8] = StringUtils.HEX[b & 0xF];
        }
        else {
            chars = new char[7];
            final int r = this.redi();
            chars[1] = StringUtils.HEX[(r & 0xF0) >> 4];
            chars[2] = StringUtils.HEX[r & 0xF];
            final int g = this.greeni();
            chars[3] = StringUtils.HEX[(g & 0xF0) >> 4];
            chars[4] = StringUtils.HEX[g & 0xF];
            final int b = this.bluei();
            chars[5] = StringUtils.HEX[(b & 0xF0) >> 4];
            chars[6] = StringUtils.HEX[b & 0xF];
        }
        chars[0] = '#';
        return new String(chars);
    }
    
    @Override
    public JsonElement getJson() {
        return (JsonElement)(this.isEmpty() ? JsonNull.INSTANCE : new JsonPrimitive(this.toString()));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        if (w <= 0 || h <= 0) {
            return;
        }
        GlStateManager.func_179090_x();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        GuiHelper.addRectToBuffer(buffer, x, y, w, h, this);
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
    }
    
    @Override
    public Icon withColor(final Color4I color) {
        return color;
    }
    
    @Override
    public Color4I withTint(final Color4I col) {
        if (this.isEmpty()) {
            return this;
        }
        if (col.isEmpty()) {
            return Color4I.EMPTY;
        }
        if (col.redi() == 255 && col.greeni() == 255 && col.bluei() == 255) {
            return this;
        }
        final double a = col.alphaf();
        final double r = MathUtils.lerp(this.redi(), col.redi(), a);
        final double g = MathUtils.lerp(this.greeni(), col.greeni(), a);
        final double b = MathUtils.lerp(this.bluei(), col.bluei(), a);
        return rgba((int)r, (int)g, (int)b, this.alpha);
    }
    
    public Color4I withAlpha(final int a) {
        return (this.alpha == a) ? this : rgba(this.redi(), this.greeni(), this.bluei(), a);
    }
    
    public final Color4I withAlphaf(final float alpha) {
        return this.withAlpha((int)(alpha * 255.0f));
    }
    
    public Color4I lerp(final Color4I col, float m) {
        m = MathHelper.func_76131_a(m, 0.0f, 1.0f);
        final float r = MathUtils.lerp(this.redf(), col.redf(), m);
        final float g = MathUtils.lerp(this.greenf(), col.greenf(), m);
        final float b = MathUtils.lerp(this.bluef(), col.bluef(), m);
        final float a = MathUtils.lerp(this.alphaf(), col.alphaf(), m);
        return rgba((int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), (int)(a * 255.0f));
    }
    
    public Color4I addBrightness(final float percent) {
        final float[] hsb = new float[3];
        Color.RGBtoHSB(this.redi(), this.greeni(), this.bluei(), hsb);
        return rgb(Color.HSBtoRGB(hsb[0], hsb[1], MathHelper.func_76131_a(hsb[2] + percent, 0.0f, 1.0f))).withAlpha(this.alphai());
    }
    
    @Override
    public boolean hasPixelBuffer() {
        return true;
    }
    
    @Nullable
    @Override
    public IPixelBuffer createPixelBuffer() {
        final IPixelBuffer buffer = new PixelBuffer(1, 1);
        buffer.setRGB(0, 0, this.rgba());
        return buffer;
    }
    
    static {
        BLACK_A = new Color4I[256];
        WHITE_A = new Color4I[256];
        for (int i = 0; i < 256; ++i) {
            Color4I.BLACK_A[i] = new Color4I(0, 0, 0, i) {
                @Override
                public Color4I withAlpha(final int a) {
                    return (this.alpha == a) ? this : Color4I.BLACK_A[a & 0xFF];
                }
            };
            Color4I.WHITE_A[i] = new Color4I(255, 255, 255, i) {
                @Override
                public Color4I withAlpha(final int a) {
                    return (this.alpha == a) ? this : Color4I.WHITE_A[a & 0xFF];
                }
            };
        }
        BLACK = rgb(0);
        DARK_GRAY = rgb(2171169);
        GRAY = rgb(10066329);
        WHITE = rgb(16777215);
        RED = rgb(16711680);
        GREEN = rgb(65280);
        BLUE = rgb(255);
        LIGHT_RED = rgb(16733782);
        LIGHT_GREEN = rgb(5701462);
        LIGHT_BLUE = rgb(5658367);
        CHAT_FORMATTING_COLORS = new Color4I[16];
        DYE_TEXT_FORMATTING_COLORS = new Color4I[32];
        COLORS_256 = new Color4I[256];
        for (int i = 0; i < 16; ++i) {
            final int j = (i >> 3 & 0x1) * 85;
            final int r = (i >> 2 & 0x1) * 170 + j;
            final int g = (i >> 1 & 0x1) * 170 + j;
            final int b = (i & 0x1) * 170 + j;
            Color4I.CHAT_FORMATTING_COLORS[i] = rgb((i == 6) ? (r + 85) : r, g, b);
        }
        final int[] colors256 = { 0, 2434341, 3421236, 5131854, 6842472, 7697781, 9342606, 10790052, 12105912, 12961221, 13684944, 14145495, 14803425, 15395562, 16053492, 16777215, 4268032, 5515264, 7747328, 10113024, 12806150, 14973703, 16748826, 16755485, 16762143, 16764987, 16767052, 16770641, 16774230, 16775536, 16777104, 16777130, 4528388, 7478801, 10429470, 11745824, 13127968, 14903584, 16548128, 16616485, 16685100, 16756280, 16759110, 16760657, 16762477, 16766343, 16770200, 16770731, 6102796, 8004621, 9972750, 11546383, 12531236, 13848106, 15163966, 15953482, 16611412, 16747114, 16750716, 16753803, 16757662, 16761522, 16765123, 16767696, 4855552, 7479040, 11014912, 13115658, 14624018, 15481636, 16405046, 16539976, 16740447, 16744062, 16748431, 16752030, 16755629, 16759229, 16762830, 16763614, 4784182, 6684747, 8389471, 9768820, 11149960, 12205465, 13258153, 14113462, 14968771, 15692494, 16482010, 16748001, 16752101, 16754151, 16756714, 16759020, 4719468, 6030472, 6622608, 8070055, 9649087, 10307017, 10964947, 11688670, 12412393, 12938737, 13530874, 13992959, 14323967, 14589183, 14854655, 15120127, 335489, 403109, 536522, 2506196, 4476126, 5200620, 5925119, 6649343, 7439359, 8425983, 9478399, 9939455, 10466047, 11517695, 12635135, 13489151, 722809, 2104462, 3486115, 4604596, 5723077, 6381007, 7170523, 8091625, 9012727, 9539071, 10262783, 10986751, 11710463, 12302591, 12829183, 13881855, 1911130, 1914998, 1919122, 1924268, 1929670, 3311311, 4758489, 5155052, 5617407, 6933247, 7654399, 8573951, 9296639, 10474751, 11854591, 12643327, 19289, 23918, 28548, 33948, 39359, 43978, 48350, 53493, 1105151, 4121087, 6612991, 7793407, 9170431, 10153983, 11662335, 13104895, 18432, 21504, 224003, 947726, 1605656, 2593319, 3580982, 5159246, 5360977, 7527026, 8184956, 8777093, 10089113, 11794355, 12843459, 13499597, 1458176, 1856256, 2319872, 2652160, 3050496, 3840012, 4695321, 5353251, 6076974, 7458627, 8774487, 9300831, 9958761, 10550898, 11665290, 12386202, 2897152, 3687424, 4477440, 4806144, 6320384, 7110400, 7965962, 9150236, 10400303, 11255612, 12110921, 12768851, 13492563, 14413676, 15268985, 15925163, 4602377, 5062409, 5522697, 7100425, 9467401, 11242250, 12689696, 13676591, 14597693, 15124037, 15584588, 16111714, 16507510, 16576152, 16642985, 16643006, 4200962, 5775109, 7349256, 9255443, 11227423, 11887655, 12547888, 13665594, 14783300, 15573070, 16362840, 16562012, 16761184, 16763497, 16764798, 16767638 };
        for (int k = 0; k < 256; ++k) {
            Color4I.COLORS_256[k] = rgb(colors256[k]);
        }
    }
}
