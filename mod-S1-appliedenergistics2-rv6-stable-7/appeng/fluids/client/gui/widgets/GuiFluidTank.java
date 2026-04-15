// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui.widgets;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraft.client.renderer.texture.TextureMap;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import appeng.fluids.util.IAEFluidTank;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.client.gui.widgets.ITooltip;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiFluidTank extends GuiButton implements ITooltip
{
    private final IAEFluidTank tank;
    private final int slot;
    
    public GuiFluidTank(final IAEFluidTank tank, final int slot, final int id, final int x, final int y, final int w, final int h) {
        super(id, x, y, w, h, "");
        this.tank = tank;
        this.slot = slot;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            GlStateManager.func_179084_k();
            GlStateManager.func_179140_f();
            func_73734_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, AEColor.GRAY.blackVariant | 0xFF000000);
            final IAEFluidStack fluid = this.tank.getFluidInSlot(this.slot);
            if (fluid != null && fluid.getStackSize() > 0L) {
                mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
                final float red = (fluid.getFluid().getColor() >> 16 & 0xFF) / 255.0f;
                final float green = (fluid.getFluid().getColor() >> 8 & 0xFF) / 255.0f;
                final float blue = (fluid.getFluid().getColor() & 0xFF) / 255.0f;
                GlStateManager.func_179124_c(red, green, blue);
                final TextureAtlasSprite sprite = mc.func_147117_R().func_110572_b(fluid.getFluid().getStill().toString());
                final int scaledHeight = (int)(this.field_146121_g * (fluid.getStackSize() / (float)this.tank.getTankProperties()[this.slot].getCapacity()));
                final int iconHeightRemainder = scaledHeight % 16;
                if (iconHeightRemainder > 0) {
                    this.func_175175_a(this.field_146128_h, this.field_146129_i + this.field_146121_g - iconHeightRemainder, sprite, 16, iconHeightRemainder);
                }
                for (int i = 0; i < scaledHeight / 16; ++i) {
                    this.func_175175_a(this.field_146128_h, this.field_146129_i + this.field_146121_g - iconHeightRemainder - (i + 1) * 16, sprite, 16, 16);
                }
            }
        }
    }
    
    public String getMessage() {
        final IAEFluidStack fluid = this.tank.getFluidInSlot(this.slot);
        if (fluid != null && fluid.getStackSize() > 0L) {
            final String desc = fluid.getFluid().getLocalizedName(fluid.getFluidStack());
            final String amountToText = fluid.getStackSize() + "mB";
            return desc + "\n" + amountToText;
        }
        return null;
    }
    
    public int xPos() {
        return this.field_146128_h - 2;
    }
    
    public int yPos() {
        return this.field_146129_i - 2;
    }
    
    public int getWidth() {
        return this.field_146120_f + 4;
    }
    
    public int getHeight() {
        return this.field_146121_g + 4;
    }
    
    public boolean isVisible() {
        return true;
    }
}
