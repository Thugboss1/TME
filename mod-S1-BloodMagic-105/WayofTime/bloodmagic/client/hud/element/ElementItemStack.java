// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemStack;

public class ElementItemStack extends HUDElement
{
    private ItemStack stack;
    
    public ElementItemStack(final ItemStack stack) {
        super(16, 16);
        this.stack = stack;
    }
    
    @Override
    public void draw(final ScaledResolution resolution, final float partialTicks, final int drawX, final int drawY) {
        RenderHelper.func_74520_c();
        Minecraft.func_71410_x().func_175599_af().func_175042_a(this.stack, drawX, drawY);
        RenderHelper.func_74518_a();
    }
}
