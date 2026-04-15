// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;

public abstract class WidgetFluidIndicator extends WidgetBase implements IWidgetServerNetwork
{
    private final int u;
    private final int v;
    @SideOnly(Side.CLIENT)
    private FluidStack renderStack;
    @SideOnly(Side.CLIENT)
    private float renderPercent;
    
    public WidgetFluidIndicator(final int x, final int y) {
        this(x, y, 18, 18, 0, 0);
    }
    
    public WidgetFluidIndicator(final int x, final int y, final int w, final int h, final int u, final int v) {
        super(x, y, w, h);
        this.u = u;
        this.v = v;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        final int h2 = this.getH() - 2;
        final int h3 = Math.round(MathHelper.func_76131_a(this.renderPercent, 0.0f, 1.0f) * h2);
        if (this.renderStack == null || h3 == 0) {
            return;
        }
        final Fluid fluid = this.renderStack.getFluid();
        if (fluid == null) {
            return;
        }
        final ResourceLocation still = fluid.getStill(this.renderStack);
        manager.func_110577_a(TextureMap.field_110575_b);
        final TextureAtlasSprite sprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(still.toString());
        gui.drawTexturedModalRect(guiLeft + this.getX() + 1, guiTop + this.getY() + 1 + h2 - h3, (float)(this.getW() - 2), (float)h3, sprite.func_94209_e(), sprite.func_94207_b((double)(16.0f - h3 * 16.0f / h2)), sprite.func_94212_f(), sprite.func_94210_h());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), this.u, this.v, this.getW(), this.getH());
    }
    
    public abstract FluidStack getFluid();
    
    public abstract float getFillPercent();
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        packet.writeFluidStack(this.getFluid());
        packet.writeFloat(this.getFillPercent());
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.renderStack = packet.readFluidStack();
        this.renderPercent = packet.readFloat();
    }
}
