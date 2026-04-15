// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.ListIterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Arrays;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;

public class aL extends aB implements R, an
{
    public static final int a = 18;
    public static final RenderItem d;
    private ItemStack e;
    private bb f;
    
    public aL(final ItemStack itemStack, final am.a handler) {
        super(handler);
        this.field_73735_i = 100.0f;
        this.b(itemStack);
    }
    
    @Override
    public ItemStack c() {
        return this.e;
    }
    
    public aL b(final ItemStack itemStack) {
        this.e = itemStack;
        this.f = this.d();
        return this;
    }
    
    protected bb d() {
        FontRenderer font = aL.b.field_71466_p;
        List<String> tooltipLines;
        if (this.e.func_77973_b() == null) {
            tooltipLines = Arrays.asList(ak.a((Item)null));
        }
        else {
            tooltipLines = this.e.func_82840_a((EntityPlayer)aL.b.field_71439_g, (ITooltipFlag)(aL.b.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
            if (!tooltipLines.isEmpty()) {
                String line0 = tooltipLines.get(0);
                if (line0.startsWith("tile.null.name")) {
                    line0 = line0.replace("tile.null.name", ak.a(this.e.func_77973_b()));
                }
                tooltipLines.set(0, this.e.func_77953_t().field_77937_e + line0);
                final ListIterator<String> iter = tooltipLines.listIterator(1);
                while (iter.hasNext()) {
                    iter.set(ChatFormatting.GRAY + iter.next());
                }
            }
            if (this.e.func_77973_b() != null && this.e.func_77973_b().getFontRenderer(this.e) != null) {
                font = this.e.func_77973_b().getFontRenderer(this.e);
            }
        }
        return new bb(tooltipLines, font);
    }
    
    @Override
    protected void d_() {
        this.b(18, 18);
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        if (hover) {
            GlStateManager.func_179097_i();
            func_73734_a(this.f(), this.g(), this.j(), this.k(), 1435537552);
            GlStateManager.func_179126_j();
        }
        if (this.e.func_77973_b() != null) {
            RenderHelper.func_74520_c();
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
            GlStateManager.func_179091_B();
            aL.d.field_77023_b = this.field_73735_i;
            aL.d.func_180450_b(this.e, this.f() + 1, this.g() + 1);
            aL.d.field_77023_b = 0.0f;
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
        }
        else {
            this.func_73731_b(aL.b.field_71466_p, "Air", this.f() + 3, this.g() + 5, -1);
        }
    }
    
    @Override
    public K c(final int hoveredMillis) {
        return this.f;
    }
    
    static {
        d = aL.b.func_175599_af();
    }
}
