// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fluids.IFluidTank;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraftforge.fluids.FluidStack;

public abstract class WidgetFluidBase extends WidgetBase implements IWidgetServerNetwork, IWidgetCustomJEIIngredient
{
    public static final int[] ux2;
    public static final int[] uy2;
    public static final int[] uw2;
    public static final int[] ux;
    public static final int[] uy;
    public static final int[] uw;
    public static final int[] uh;
    FluidStack curFluid;
    int curCapacity;
    int shape;
    int level;
    
    public WidgetFluidBase(final int x, final int y) {
        this(x, y, 0);
    }
    
    public WidgetFluidBase(final int x, final int y, final int shape) {
        super(x, y, WidgetFluidBase.uw[shape], WidgetFluidBase.uh[shape]);
        this.curFluid = null;
        this.curCapacity = 0;
        this.shape = shape;
    }
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        packet.writeFluidStack(this.getCurrentFluid());
        packet.writeInt(this.getCapacity());
    }
    
    protected abstract int getCapacity();
    
    protected abstract FluidStack getCurrentFluid();
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.curFluid = packet.readFluidStack();
        this.curCapacity = packet.readInt();
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.curFluid != null && this.curFluid.getFluid() != null && this.curCapacity > 0) {
            final int a = this.curFluid.amount * (this.getH() - 2) / this.curCapacity;
            gui.renderFluidTiled(this.curFluid, manager, guiLeft + this.getX() + 1, guiTop + this.getY() - 1 + this.getH() - a, this.getW() - 2, a);
        }
        manager.func_110577_a(gui.getWidgetTexture());
        gui.func_73729_b(guiLeft + this.getX() + this.getW() - WidgetFluidBase.uw2[this.shape] - 1, guiTop + this.getY() + 1, WidgetFluidBase.ux2[this.shape] + WidgetFluidBase.uw2[this.shape], WidgetFluidBase.uy2[this.shape], WidgetFluidBase.uw2[this.shape], this.getH() - 2);
        gui.func_73729_b(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, WidgetFluidBase.ux2[this.shape], WidgetFluidBase.uy2[this.shape], WidgetFluidBase.uw2[this.shape], this.getH() - 2);
    }
    
    @Override
    public List<String> getToolTip() {
        if (this.curFluid == null || this.curFluid.getFluid() == null) {
            return (List<String>)ImmutableList.of((Object)Lang.translateArgs("%s of %s MB", 0, StringHelper.format(this.curCapacity)));
        }
        return (List<String>)ImmutableList.of((Object)this.curFluid.getLocalizedName(), (Object)Lang.translateArgs("%s of %s MB", StringHelper.format(this.curFluid.amount), StringHelper.format(this.curCapacity)));
    }
    
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), WidgetFluidBase.ux[this.shape], WidgetFluidBase.uy[this.shape], WidgetFluidBase.uw[this.shape], WidgetFluidBase.uh[this.shape]);
    }
    
    @Override
    public Object getJEIIngredient() {
        return this.curFluid;
    }
    
    static {
        ux2 = new int[] { 18, 18, 18 };
        uy2 = new int[] { 0, 0, 0 };
        uw2 = new int[] { 7, 7, 7 };
        ux = new int[] { 32, 0, 50 };
        uy = new int[] { 0, 0, 0 };
        uw = new int[] { 18, 18, 18 };
        uh = new int[] { 33, 18, 65 };
    }
    
    public static class Tank extends WidgetFluidBase
    {
        final IFluidTank fluidTank;
        
        public Tank(final IFluidTank fluidTank, final int x, final int y, final int shape) {
            super(x, y, shape);
            this.fluidTank = fluidTank;
        }
        
        @Override
        protected int getCapacity() {
            return this.fluidTank.getCapacity();
        }
        
        @Override
        protected FluidStack getCurrentFluid() {
            return this.fluidTank.getFluid();
        }
    }
}
