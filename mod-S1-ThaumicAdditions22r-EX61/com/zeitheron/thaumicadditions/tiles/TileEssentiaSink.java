// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.block.properties.IProperty;
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.util.EnumFacing;
import com.zeitheron.thaumicadditions.api.items.IAspectChargableItem;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.aspects.IEssentiaTransport;
import com.zeitheron.hammercore.tile.ITileDroppable;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileEssentiaSink extends TileSyncableTickable implements ITileDroppable, IEssentiaTransport, IAspectContainer
{
    public final InventoryDummy inventory;
    IAspectChargableItem aci;
    EnumFacing essentiaFace;
    
    public TileEssentiaSink() {
        this.inventory = new InventoryDummy(1);
        this.inventory.inventoryStackLimit = 1;
        this.essentiaFace = null;
    }
    
    public void tick() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() == BlocksTAR.ESSENTIA_SINK) {
            this.essentiaFace = ((EnumFacing)state.func_177229_b((IProperty)IBlockHorizontal.FACING)).func_176735_f();
            if (!this.field_145850_b.field_72995_K && this.essentiaFace != null && this.aci != null) {
                final EnumFacing rf = this.essentiaFace.func_176734_d();
                final IEssentiaTransport l = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, this.essentiaFace);
                if (l != null && l.canOutputTo(rf)) {
                    final Aspect lasp = l.getEssentiaType(rf);
                    if (lasp == Aspect.ELDRITCH && l.getEssentiaAmount(rf) > 0 && this.aci.canAcceptAspect(this.inventory.func_70301_a(0), lasp)) {
                        final int amt = this.aci.acceptAspect(this.inventory.func_70301_a(0), lasp, 1);
                        if (amt > 0 && l.takeEssentia(lasp, amt, rf) > 0) {
                            this.sendChangesToNearby();
                        }
                    }
                }
            }
            final ItemStack stack = this.inventory.func_70301_a(0);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IAspectChargableItem) {
                this.aci = (IAspectChargableItem)stack.func_77973_b();
            }
            else {
                this.aci = null;
            }
            return;
        }
        this.field_145850_b.func_175655_b(this.field_174879_c, true);
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Items", (NBTBase)this.inventory.writeToNBT(new NBTTagCompound()));
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.inventory.readFromNBT(nbt.func_74775_l("Items"));
    }
    
    public void createDrop(final EntityPlayer player, final World world, final BlockPos pos) {
        this.inventory.drop(world, pos);
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.essentiaFace == face;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return this.essentiaFace == face;
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public void setSuction(final Aspect var1, final int var2) {
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return (this.aci != null) ? this.aci.getCurrentRequest(this.inventory.func_70301_a(0)) : null;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return (this.getSuctionType(face) != null) ? 120 : 0;
    }
    
    public int takeEssentia(final Aspect var1, final int var2, final EnumFacing var3) {
        return 0;
    }
    
    public int addEssentia(final Aspect var1, final int var2, final EnumFacing var3) {
        return 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return (this.aci != null) ? this.aci.getCurrentRequest(this.inventory.func_70301_a(0)) : null;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return 0;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public AspectList getAspects() {
        return (this.aci != null) ? this.aci.getHeldAspects(this.inventory.func_70301_a(0)) : new AspectList();
    }
    
    public void setAspects(final AspectList var1) {
    }
    
    public boolean doesContainerAccept(final Aspect var1) {
        return false;
    }
    
    public int addToContainer(final Aspect var1, final int var2) {
        return 0;
    }
    
    public boolean takeFromContainer(final Aspect var1, final int var2) {
        return false;
    }
    
    public boolean takeFromContainer(final AspectList var1) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect var1, final int var2) {
        return this.getAspects().getAmount(var1) >= var2;
    }
    
    public boolean doesContainerContain(final AspectList var1) {
        return false;
    }
    
    public int containerContains(final Aspect var1) {
        return this.getAspects().getAmount(var1);
    }
}
