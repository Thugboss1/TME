// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile;

import net.minecraft.util.math.AxisAlignedBB;
import net.ndrei.teslacorelib.render.WorkingAreaRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import com.buuz135.industrial.item.addon.RangeAddonItem;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.ndrei.teslacorelib.utils.BlockCube;
import org.jetbrains.annotations.NotNull;
import java.util.Collections;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.gui.ToggleButtonPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.proxy.CommonProxy;
import net.ndrei.teslacorelib.render.IWorkAreaProvider;

public abstract class WorkingAreaElectricMachine extends CustomElectricMachine implements IWorkAreaProvider
{
    private int color;
    private boolean showArea;
    
    protected WorkingAreaElectricMachine(final int typeId) {
        super(typeId);
        this.color = CommonProxy.random.nextInt();
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> list = super.getGuiContainerPieces((BasicTeslaGuiContainer<?>)container);
        list.add((IGuiContainerPiece)new ToggleButtonPiece(136, 84, 13, 13, 0) {
            protected int getCurrentState() {
                return WorkingAreaElectricMachine.this.showArea ? 1 : 0;
            }
            
            protected void renderState(final BasicTeslaGuiContainer container, final int state, final BoundingRectangle box) {
            }
            
            public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
                super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
                if (this.getCurrentState() == 0) {
                    container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
                    container.drawTexturedRect(this.getLeft() - 1, this.getTop() - 1, 78, 1, 16, 16);
                }
                else {
                    container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
                    container.drawTexturedRect(this.getLeft() - 1, this.getTop() - 1, 78, 17, 16, 16);
                }
            }
            
            protected void clicked() {
                WorkingAreaElectricMachine.this.showArea = !WorkingAreaElectricMachine.this.showArea;
            }
            
            @NotNull
            protected List<String> getStateToolTip(final int state) {
                return Collections.singletonList((state == 0) ? new TextComponentTranslation("text.industrialforegoing.button.show_area", new Object[0]).func_150254_d() : new TextComponentTranslation("text.industrialforegoing.button.hide_area", new Object[0]).func_150254_d());
            }
        });
        return list;
    }
    
    public abstract float work();
    
    protected float performWork() {
        float work = 0.0f;
        for (int i = 0; i < this.getActionsWork(); ++i) {
            final float temp = this.work();
            if (temp < 0.0f) {
                return 1.0f;
            }
            if (temp > work) {
                work = temp;
            }
        }
        return work;
    }
    
    public BlockCube getWorkArea() {
        return new BlockCube(new BlockPos(this.getWorkingArea().field_72340_a, this.getWorkingArea().field_72338_b, this.getWorkingArea().field_72339_c), new BlockPos(this.getWorkingArea().field_72336_d - 1.0, this.getWorkingArea().field_72337_e - 1.0, this.getWorkingArea().field_72334_f - 1.0));
    }
    
    @SideOnly(Side.CLIENT)
    public int getWorkAreaColor() {
        return this.color;
    }
    
    public int getRadius() {
        return Math.min(WorkUtils.getMachineWidth(this.field_145850_b, this.field_174879_c) + 1, this.hasAddon((Class)RangeAddonItem.class) ? (this.getAddonStack((Class)RangeAddonItem.class).func_77960_j() + 1) : 0);
    }
    
    public int getHeight() {
        return WorkUtils.getMachineHeight(this.field_145850_b, this.field_174879_c);
    }
    
    public boolean canAcceptRangeUpgrades() {
        return WorkUtils.acceptsRangeAddons(this.field_145850_b, this.field_174879_c);
    }
    
    public int getActionsWork() {
        return 1 + this.getRadius() / 4 * this.speedUpgradeLevel();
    }
    
    public List<TileEntitySpecialRenderer<TileEntity>> getRenderers() {
        final List<TileEntitySpecialRenderer<TileEntity>> renderers = super.getRenderers();
        if (this.showArea) {
            renderers.add((TileEntitySpecialRenderer<TileEntity>)WorkingAreaRenderer.INSTANCE);
        }
        return renderers;
    }
    
    public AxisAlignedBB getWorkingArea() {
        return WorkUtils.getMachineWorkingArea(this.field_145850_b, this.field_174879_c, this.getRadius(), this.getHeight(), this.getFacing());
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return this.getWorkingArea();
    }
}
