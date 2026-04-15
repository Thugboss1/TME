// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile;

import com.buuz135.industrial.item.addon.movility.TransferAddon;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3d;
import com.buuz135.industrial.tile.world.EnergyFieldProviderTile;
import com.buuz135.industrial.tile.block.EnergyFieldProviderBlock;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import com.buuz135.industrial.item.addon.EnergyFieldAddon;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.compatibility.FontRendererUtil;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.gui.SideDrawerPiece;
import com.buuz135.industrial.jei.JEIHelper;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.items.SpeedUpgradeTier1;
import net.ndrei.teslacorelib.items.SpeedUpgradeTier2;
import com.buuz135.industrial.tile.block.CustomOrientedBlock;
import java.util.List;
import net.minecraft.item.EnumDyeColor;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import com.buuz135.industrial.tile.api.IAcceptsTransferAddons;
import net.ndrei.teslacorelib.tileentities.ElectricMachine;

public abstract class CustomElectricMachine extends ElectricMachine implements IAcceptsTransferAddons
{
    protected CustomElectricMachine(final int typeId) {
        super(typeId);
    }
    
    protected void initializeInventories() {
        super.initializeInventories();
        final List<EnumFacing> facings = new ArrayList<EnumFacing>();
        facings.addAll(Arrays.asList(EnumFacing.values()));
        Arrays.stream(EnumDyeColor.values()).forEach(enumDyeColor -> this.getSideConfig().setSidesForColor(enumDyeColor, facings));
    }
    
    protected int getEnergyForWork() {
        return (this.func_145838_q() instanceof CustomOrientedBlock) ? ((CustomOrientedBlock)this.func_145838_q()).getEnergyForWork() : Integer.MAX_VALUE;
    }
    
    protected int getEnergyForWorkRate() {
        return (this.func_145838_q() instanceof CustomOrientedBlock) ? ((CustomOrientedBlock)this.func_145838_q()).getEnergyRate() : Integer.MAX_VALUE;
    }
    
    protected long getMaxEnergy() {
        return (this.func_145838_q() instanceof CustomOrientedBlock) ? ((CustomOrientedBlock)this.func_145838_q()).getEnergyBuffer() : 50000L;
    }
    
    protected long getEnergyInputRate() {
        return 4000L;
    }
    
    public int speedUpgradeLevel() {
        if (this.hasAddon((Class)SpeedUpgradeTier2.class)) {
            return 2;
        }
        if (this.hasAddon((Class)SpeedUpgradeTier1.class)) {
            return 1;
        }
        return 0;
    }
    
    protected int getMinimumWorkTicks() {
        return 4;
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
                    JEIHelper.openBlockUses(new ItemStack(CustomElectricMachine.this.func_145838_q()));
                }
            });
        }
        return pieces;
    }
    
    public void protectedUpdate() {
        super.protectedUpdate();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.field_145850_b.func_82737_E() % 2L == 0L && this.hasAddon((Class)EnergyFieldAddon.class)) {
            final ItemStack addon = this.getAddonStack((Class)EnergyFieldAddon.class);
            if (addon.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                final IEnergyStorage storage = (IEnergyStorage)addon.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                storage.extractEnergy((int)this.getEnergyStorage().givePower((long)storage.extractEnergy(512, true)), false);
                final BlockPos pos = ItemRegistry.energyFieldAddon.getLinkedBlockPos(addon);
                if (this.field_145850_b.func_180495_p(pos).func_177230_c() instanceof EnergyFieldProviderBlock && this.field_145850_b.func_175707_a(pos, pos)) {
                    final EnergyFieldProviderTile tile = (EnergyFieldProviderTile)this.field_145850_b.func_175625_s(pos);
                    if (tile.getWorkingArea().func_186662_g(1.0).func_72318_a(new Vec3d((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p()))) {
                        final float pull = tile.consumeWorkEnergy(Math.min(storage.getMaxEnergyStored() - storage.getEnergyStored(), 1000));
                        storage.receiveEnergy((int)pull, false);
                    }
                }
                this.forceSync();
            }
        }
        if (this.field_145850_b.func_82737_E() % 10L == 0L && this.getAddonItems() != null) {
            this.workTransferAddon((TileEntity)this, this.getAddonItems());
        }
    }
    
    public boolean canAcceptEnergyFieldAddon() {
        return !this.hasAddon((Class)EnergyFieldAddon.class);
    }
    
    public boolean canAcceptAddon(final TransferAddon addon) {
        return !this.hasAddon((Class)addon.getClass()) || (this.getAddon((Class)addon.getClass()) != null && ((TransferAddon)this.getAddon((Class)addon.getClass())).getMode() != addon.getMode());
    }
}
