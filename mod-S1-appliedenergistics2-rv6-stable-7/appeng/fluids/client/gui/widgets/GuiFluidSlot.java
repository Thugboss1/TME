// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui.widgets;

import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketFluidSlot;
import java.util.Collections;
import appeng.core.sync.network.NetworkHandler;
import net.minecraftforge.fluids.FluidStack;
import appeng.fluids.util.AEFluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import appeng.fluids.util.IAEFluidTank;
import appeng.client.gui.widgets.GuiCustomSlot;

public class GuiFluidSlot extends GuiCustomSlot
{
    private final IAEFluidTank fluids;
    private final int slot;
    
    public GuiFluidSlot(final IAEFluidTank fluids, final int slot, final int id, final int x, final int y) {
        super(id, x, y);
        this.fluids = fluids;
        this.slot = slot;
    }
    
    @Override
    public void drawContent(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final IAEFluidStack fs = this.getFluidStack();
        if (fs != null) {
            GlStateManager.func_179140_f();
            GlStateManager.func_179084_k();
            final Fluid fluid = fs.getFluid();
            mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            final TextureAtlasSprite sprite = mc.func_147117_R().func_110572_b(fluid.getStill().toString());
            final float red = (fluid.getColor() >> 16 & 0xFF) / 255.0f;
            final float green = (fluid.getColor() >> 8 & 0xFF) / 255.0f;
            final float blue = (fluid.getColor() & 0xFF) / 255.0f;
            GlStateManager.func_179124_c(red, green, blue);
            this.func_175175_a(this.xPos(), this.yPos(), sprite, this.getWidth(), this.getHeight());
        }
    }
    
    @Override
    public boolean canClick(final EntityPlayer player) {
        final ItemStack mouseStack = player.field_71071_by.func_70445_o();
        return mouseStack.func_190926_b() || mouseStack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
    }
    
    @Override
    public void slotClicked(final ItemStack clickStack, final int mouseButton) {
        if (clickStack.func_190926_b() || mouseButton == 1) {
            this.setFluidStack(null);
        }
        else if (mouseButton == 0) {
            final FluidStack fluid = FluidUtil.getFluidContained(clickStack);
            if (fluid != null) {
                this.setFluidStack(AEFluidStack.fromFluidStack(fluid));
            }
        }
    }
    
    @Override
    public String getMessage() {
        final IAEFluidStack fluid = this.getFluidStack();
        if (fluid != null) {
            return fluid.getFluidStack().getLocalizedName();
        }
        return null;
    }
    
    @Override
    public boolean isVisible() {
        return true;
    }
    
    public IAEFluidStack getFluidStack() {
        return this.fluids.getFluidInSlot(this.slot);
    }
    
    public void setFluidStack(final IAEFluidStack stack) {
        this.fluids.setFluidInSlot(this.slot, stack);
        NetworkHandler.instance().sendToServer(new PacketFluidSlot(Collections.singletonMap(this.getId(), this.getFluidStack())));
    }
}
