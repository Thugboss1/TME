// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile;

import com.buuz135.industrial.item.addon.movility.TransferAddon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.compatibility.FontRendererUtil;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.gui.SideDrawerPiece;
import com.buuz135.industrial.jei.JEIHelper;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import java.util.List;
import net.minecraft.item.EnumDyeColor;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import com.buuz135.industrial.tile.api.IAcceptsTransferAddons;
import net.ndrei.teslacorelib.tileentities.ElectricGenerator;

public abstract class CustomGeneratorMachine extends ElectricGenerator implements IAcceptsTransferAddons
{
    private int tick;
    
    protected CustomGeneratorMachine(final int typeId) {
        super(typeId);
        this.tick = 0;
    }
    
    protected void initializeInventories() {
        super.initializeInventories();
        final List<EnumFacing> facings = new ArrayList<EnumFacing>();
        facings.addAll(Arrays.asList(EnumFacing.values()));
        Arrays.stream(EnumDyeColor.values()).forEach(enumDyeColor -> this.getSideConfig().setSidesForColor(enumDyeColor, facings));
    }
    
    protected long getEnergyOutputRate() {
        return 2147483647L;
    }
    
    @NotNull
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer)container);
        if (JEIHelper.isInstalled()) {
            pieces.add((IGuiContainerPiece)new SideDrawerPiece(1) {
                protected void renderState(final BasicTeslaGuiContainer<?> basicTeslaGuiContainer, final int i, final BoundingRectangle boundingRectangle) {
                    container.bindDefaultTexture();
                    FontRendererUtil.INSTANCE.getFontRenderer().func_78276_b("J", boundingRectangle.getLeft() + 6, boundingRectangle.getTop() + 4, 4210751);
                }
                
                protected void clicked() {
                    JEIHelper.openBlockUses(new ItemStack(CustomGeneratorMachine.this.func_145838_q()));
                }
            });
        }
        return pieces;
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(@NotNull NBTTagCompound compound) {
        compound = super.func_189515_b(compound);
        compound.func_74768_a("Tick", this.tick);
        return compound;
    }
    
    public void func_145839_a(@NotNull final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.tick = compound.func_74762_e("Tick");
    }
    
    public void protectedUpdate() {
        super.protectedUpdate();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.tick % 10 == 0 && this.getAddonItems() != null) {
            this.workTransferAddon((TileEntity)this, this.getAddonItems());
        }
        ++this.tick;
        if (this.tick >= 20) {
            this.tick = 0;
        }
    }
    
    public boolean canAcceptAddon(final TransferAddon addon) {
        return !this.hasAddon((Class)addon.getClass()) || (this.getAddon((Class)addon.getClass()) != null && ((TransferAddon)this.getAddon((Class)addon.getClass())).getMode() != addon.getMode());
    }
}
