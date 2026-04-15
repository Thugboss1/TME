// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.Validate;

public abstract class aJ extends S implements az
{
    private d g;
    private int h;
    private a i;
    private int j;
    private String k;
    private boolean l;
    protected int a;
    protected int d;
    protected int e;
    protected int f;
    
    public aJ() {
        this(new e());
    }
    
    public aJ(final a filter) {
        this.h = 32;
        this.j = 16777215;
        this.k = "";
        this.i = filter;
    }
    
    @Override
    public d c() {
        return this.g;
    }
    
    public aJ b(final d handler) {
        this.g = handler;
        return this;
    }
    
    @Override
    public int d() {
        return this.h;
    }
    
    public aJ j(final int length) {
        this.h = length;
        if (this.k.length() > length) {
            this.k = this.k.substring(0, length);
        }
        return this;
    }
    
    @Override
    public a p() {
        return this.i;
    }
    
    public aJ b(final a filter) {
        this.i = filter;
        return this;
    }
    
    public int s() {
        return this.j;
    }
    
    public void k(final int textColor) {
        this.j = textColor;
    }
    
    @Override
    public String q() {
        return this.k;
    }
    
    public aJ c(final String text) {
        Validate.notNull((Object)text, "Text field text cannot be null", new Object[0]);
        this.k = ((text.length() > this.h) ? text.substring(0, this.h) : text);
        this.g(this.k.length());
        return this;
    }
    
    public boolean c_() {
        return this.l;
    }
    
    @Override
    public String r() {
        final int start = (this.d < this.f) ? this.d : this.f;
        final int end = (this.d < this.f) ? this.f : this.d;
        return this.k.substring(start, end);
    }
    
    @Override
    public void b(String str) {
        String s1 = "";
        str = this.d(str);
        final int i = (this.d < this.f) ? this.d : this.f;
        final int j = (this.d < this.f) ? this.f : this.d;
        final int k = this.h - this.k.length() - (i - this.f);
        if (this.k.length() > 0) {
            s1 += this.k.substring(0, i);
        }
        int l;
        if (k < str.length()) {
            s1 += str.substring(0, k);
            l = k;
        }
        else {
            s1 += str;
            l = str.length();
        }
        if (this.k.length() > 0 && j < this.k.length()) {
            s1 += this.k.substring(j);
        }
        this.k = s1;
        this.h(i - this.f + l);
    }
    
    private String d(final String str) {
        final StringBuilder result = new StringBuilder();
        for (final char c : str.toCharArray()) {
            if (this.i.isAllowedCharacter(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }
    
    @Override
    public void f(final int offset) {
        if (this.k.length() > 0) {
            if (this.f != this.d) {
                this.b("");
            }
            else {
                final boolean flag = offset < 0;
                final int j = flag ? (this.d + offset) : this.d;
                final int k = flag ? this.d : (this.d + offset);
                String s = "";
                if (j >= 0) {
                    s = this.k.substring(0, j);
                }
                if (k < this.k.length()) {
                    s += this.k.substring(k);
                }
                this.k = s;
                if (flag) {
                    this.h(offset);
                }
            }
        }
    }
    
    @Override
    public void g(final int index) {
        this.i(this.d = MathHelper.func_76125_a(index, 0, this.k.length()));
    }
    
    @Override
    public void h(final int offset) {
        this.g(this.f + offset);
    }
    
    @Override
    public void i(int index) {
        index = MathHelper.func_76125_a(index, 0, this.k.length());
        this.f = index;
        if (this.e > index) {
            this.e = index;
        }
        final int width = this.v();
        final String s = aJ.b.field_71466_p.func_78269_a(this.k.substring(this.e), width);
        final int pos = s.length() + this.e;
        if (index == this.e) {
            this.e -= aJ.b.field_71466_p.func_78262_a(this.k, width, true).length();
        }
        if (index > pos) {
            this.e += index - 1;
        }
        else if (index <= this.e) {
            this.e = index;
        }
        this.e = MathHelper.func_76125_a(this.e, 0, this.k.length());
    }
    
    protected abstract int t();
    
    protected abstract int u();
    
    public abstract int v();
    
    protected abstract void w();
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        this.w();
        final int j = this.d - this.e;
        int k = this.f - this.e;
        final String s = aJ.b.field_71466_p.func_78269_a(this.k.substring(this.e), this.v());
        final boolean flag = j >= 0 && j <= s.length();
        final boolean cursor = this.l && this.a / 6 % 2 == 0 && flag;
        final int l = this.t();
        final int i1 = this.u();
        int j2 = l;
        if (k > s.length()) {
            k = s.length();
        }
        if (s.length() > 0) {
            final String s2 = flag ? s.substring(0, j) : s;
            j2 = aJ.b.field_71466_p.func_175063_a(s2, (float)l, (float)i1, this.j);
        }
        final boolean flag2 = this.d < this.k.length() || this.k.length() >= this.h;
        int k2 = j2;
        if (!flag) {
            k2 = ((j > 0) ? (l + this.i()) : l);
        }
        else if (flag2) {
            k2 = j2 - 1;
            --j2;
        }
        if (s.length() > 0 && flag && j < s.length()) {
            aJ.b.field_71466_p.func_175063_a(s.substring(j), (float)j2, (float)i1, this.j);
        }
        if (cursor) {
            if (flag2) {
                Gui.func_73734_a(k2, i1 - 1, k2 + 1, i1 + 1 + aJ.b.field_71466_p.field_78288_b, -3092272);
            }
            else {
                aJ.b.field_71466_p.func_175063_a("_", (float)k2, (float)i1, this.j);
            }
        }
        if (k != j) {
            final int l2 = l + aJ.b.field_71466_p.func_78256_a(s.substring(0, k));
            this.b(k2, i1 - 1, l2 - 1, i1 + 1 + aJ.b.field_71466_p.field_78288_b);
        }
    }
    
    protected void b(int x1, int y1, int x2, int y2) {
        if (x1 < x2) {
            final int temp = x1;
            x1 = x2;
            x2 = temp;
        }
        if (y1 < y2) {
            final int temp = y1;
            y1 = y2;
            y2 = temp;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder BufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        BufferBuilder.func_181662_b((double)x1, (double)y2, 0.0).func_181675_d();
        BufferBuilder.func_181662_b((double)x2, (double)y2, 0.0).func_181675_d();
        BufferBuilder.func_181662_b((double)x2, (double)y1, 0.0).func_181675_d();
        BufferBuilder.func_181662_b((double)x1, (double)y1, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
    
    @Override
    public void n() {
        ++this.a;
    }
    
    @Override
    public void a() {
        this.a = 0;
        this.l = true;
    }
    
    @Override
    public void b() {
        this.l = false;
    }
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT && this.b(viewport, lmx, lmy)) {
            int pos = lmx - this.f();
            pos -= Math.abs(this.v() - this.i()) / 2;
            final String s = aJ.b.field_71466_p.func_78269_a(this.k.substring(this.e), this.i());
            this.g(aJ.b.field_71466_p.func_78269_a(s, pos).length() + this.e);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean a(final char typedChar, final int keyCode) {
        if (!this.l) {
            return false;
        }
        final boolean result = this.b(typedChar, keyCode);
        if (this.g != null) {
            this.g.keyTyped(this, typedChar, keyCode);
        }
        return result;
    }
    
    private boolean b(final char typedChar, final int keyCode) {
        switch (typedChar) {
            case '\u0001': {
                this.g(this.k.length());
                this.i(0);
                return true;
            }
            case '\u0003': {
                GuiScreen.func_146275_d(this.r());
                return true;
            }
            case '\u0016': {
                this.b(GuiScreen.func_146277_j());
                return true;
            }
            case '\u0018': {
                GuiScreen.func_146275_d(this.r());
                this.b("");
                return true;
            }
            default: {
                switch (keyCode) {
                    case 14: {
                        this.f(-1);
                        return true;
                    }
                    case 199: {
                        this.i(0);
                        this.g(0);
                        return true;
                    }
                    case 203: {
                        if (GuiScreen.func_146272_n()) {
                            this.i(this.f - 1);
                        }
                        else {
                            this.h(-1);
                        }
                        return true;
                    }
                    case 205: {
                        if (GuiScreen.func_146272_n()) {
                            this.i(this.f + 1);
                        }
                        else {
                            this.h(1);
                        }
                        return true;
                    }
                    case 207: {
                        if (GuiScreen.func_146272_n()) {
                            this.i(this.k.length());
                        }
                        else {
                            this.g(this.k.length());
                        }
                        return true;
                    }
                    case 211: {
                        this.f(1);
                        return true;
                    }
                    default: {
                        if (this.i.isAllowedCharacter(typedChar)) {
                            this.b(Character.toString(typedChar));
                            return true;
                        }
                        return false;
                    }
                }
                break;
            }
        }
    }
}
