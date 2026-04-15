// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import thaumcraft.client.fx.FXDispatcher;
import java.util.List;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.EntityUtils;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketDimensionalRipperFx;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import net.minecraft.util.math.BlockPos;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import thaumcraft.common.blocks.IBlockEnabled;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.IBlockFacing;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileDimensionalRipper extends TileTW implements IAspectContainer, IEssentiaTransport, ITickable
{
    private static final int CAPACITY = 250;
    private static final int MIN_FUEL = 50;
    private static final int DISTANCE = 10;
    private static final int PLAY_LINK_EFFECTS = 5;
    protected int amount;
    protected int tickCounter;
    
    public TileDimensionalRipper() {
        this.amount = 0;
        this.tickCounter = 0;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.amount = compound.func_74765_d("essentia");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74777_a("essentia", (short)this.amount);
        return compound;
    }
    
    public int addEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        if (this.canInputFrom(face)) {
            return amt - this.addToContainer(aspect, amt);
        }
        return 0;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return this.isConnectable(face);
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return this.amount;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return Aspect.FLUX;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return (this.amount >= 250) ? 0 : 128;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return Aspect.FLUX;
    }
    
    public boolean isConnectable(final EnumFacing face) {
        if (this.func_145838_q() instanceof IBlockFacing) {
            final IBlockState blockState = this.field_145850_b.func_180495_p(this.field_174879_c);
            final EnumFacing blockFacing = (EnumFacing)blockState.func_177229_b((IProperty)IBlockFacing.FACING);
            return blockFacing.func_176734_d() == face;
        }
        return false;
    }
    
    public void setSuction(final Aspect aspect, final int amt) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return 0;
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        if (toAdd == 0) {
            return 0;
        }
        if (this.amount >= 250 || aspect != Aspect.FLUX) {
            this.syncTile(false);
            this.func_70296_d();
            return toAdd;
        }
        final int added = Math.min(toAdd, 250 - this.amount);
        this.amount += added;
        this.syncTile(false);
        this.func_70296_d();
        return toAdd - added;
    }
    
    public int containerContains(final Aspect aspect) {
        return (aspect == Aspect.FLUX) ? this.amount : 0;
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        return aspect == Aspect.FLUX;
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.doesContainerContainAmount(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        return aspect == Aspect.FLUX && this.amount >= amt;
    }
    
    public AspectList getAspects() {
        final AspectList list = new AspectList();
        if (this.amount > 0) {
            list.add(Aspect.FLUX, this.amount);
        }
        return list;
    }
    
    public void setAspects(final AspectList aspects) {
        if (aspects != null && aspects.size() > 0) {
            this.amount = aspects.getAmount(Aspect.FLUX);
        }
    }
    
    public boolean takeFromContainer(final AspectList aspectList) {
        if (!this.doesContainerContain(aspectList)) {
            return false;
        }
        boolean satisfied = true;
        for (final Aspect aspect : aspectList.getAspects()) {
            satisfied = (satisfied && this.takeFromContainer(aspect, aspectList.getAmount(aspect)));
        }
        return satisfied;
    }
    
    public boolean takeFromContainer(final Aspect aspect, final int amt) {
        if (aspect == Aspect.FLUX && this.amount >= amt) {
            this.amount -= amt;
            this.syncTile(false);
            this.func_70296_d();
            return true;
        }
        return false;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.tickCounter % 5 == 0) {
            if (this.amount < 250) {
                this.fill();
            }
            this.checkForActivation();
        }
    }
    
    protected void fill() {
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (this.canInputFrom(face)) {
                final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, face);
                if (te != null && te instanceof IEssentiaTransport) {
                    final IEssentiaTransport otherTile = (IEssentiaTransport)te;
                    if (otherTile.canOutputTo(face.func_176734_d())) {
                        if (otherTile.getEssentiaType(face.func_176734_d()) == Aspect.FLUX && otherTile.getEssentiaAmount(face.func_176734_d()) > 0 && this.getSuctionAmount(face) > otherTile.getSuctionAmount(face.func_176734_d()) && this.getSuctionAmount(face) >= otherTile.getMinimumSuction()) {
                            final int taken = otherTile.takeEssentia(Aspect.FLUX, 1, face.func_176734_d());
                            final int leftover = this.addToContainer(Aspect.FLUX, taken);
                            if (leftover > 0) {
                                ThaumicWonders.LOGGER.info("Ripper spilling {} essentia on fill", (Object)leftover);
                                AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)leftover, true);
                            }
                            this.syncTile(false);
                            this.func_70296_d();
                            if (this.amount >= 250) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    protected void checkForActivation() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        final EnumFacing blockFacing = (EnumFacing)state.func_177229_b((IProperty)IBlockFacing.FACING);
        final boolean blockEnabled = (boolean)state.func_177229_b((IProperty)IBlockEnabled.ENABLED);
        final BlockPos otherPos = this.field_174879_c.func_177967_a(blockFacing, 10);
        final TileEntity otherTe = this.field_145850_b.func_175625_s(otherPos);
        if (otherTe != null && otherTe instanceof TileDimensionalRipper) {
            final TileDimensionalRipper otherTile = (TileDimensionalRipper)otherTe;
            final IBlockState otherState = this.field_145850_b.func_180495_p(otherPos);
            final EnumFacing otherBlockFacing = (EnumFacing)otherState.func_177229_b((IProperty)IBlockFacing.FACING);
            final boolean otherBlockEnabled = (boolean)otherState.func_177229_b((IProperty)IBlockEnabled.ENABLED);
            if (otherBlockFacing == blockFacing.func_176734_d()) {
                this.field_145850_b.func_175641_c(this.func_174877_v(), BlocksTW.DIMENSIONAL_RIPPER, 5, 0);
                if (blockEnabled && otherBlockEnabled && this.amount >= 50 && otherTile.getAmount() >= 50) {
                    final BlockPos targetPos = new BlockPos((this.field_174879_c.func_177958_n() + otherPos.func_177958_n()) / 2, (this.field_174879_c.func_177956_o() + otherPos.func_177956_o()) / 2, (this.field_174879_c.func_177952_p() + otherPos.func_177952_p()) / 2);
                    final int fuel = Math.min(this.getAmount(), otherTile.getAmount());
                    this.takeFromContainer(Aspect.FLUX, fuel);
                    otherTile.takeFromContainer(Aspect.FLUX, fuel);
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketDimensionalRipperFx(this.field_174879_c, targetPos), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 32.0));
                    PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketDimensionalRipperFx(otherPos, targetPos), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)otherPos.func_177958_n(), (double)otherPos.func_177956_o(), (double)otherPos.func_177952_p(), 32.0));
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.zap, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    this.field_145850_b.func_184133_a((EntityPlayer)null, otherPos, SoundsTC.zap, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    this.createRift(targetPos, fuel);
                }
            }
        }
    }
    
    protected void createRift(final BlockPos pos, final int fuelUsed) {
        final List<EntityFluxRift> localRifts = EntityUtils.getEntitiesInRange(this.field_145850_b, pos, (Entity)null, (Class)EntityFluxRift.class, 2.0);
        if (localRifts.size() > 0) {
            final EntityFluxRift rift = localRifts.get(0);
            final int oldSize = rift.getRiftSize();
            final double oldFuel = oldSize * oldSize / 3.0;
            final int newSize = (int)Math.sqrt((oldFuel + 2 * fuelUsed) * 3.0);
            rift.setRiftSize(newSize);
            rift.setRiftStability(rift.getRiftStability() - (newSize - oldSize));
        }
        else if (EntityUtils.getEntitiesInRange(this.field_145850_b, pos, (Entity)null, (Class)EntityFluxRift.class, 32.0).size() == 0) {
            final EntityFluxRift rift = new EntityFluxRift(this.field_145850_b);
            rift.setRiftSeed(this.field_145850_b.field_73012_v.nextInt());
            rift.func_70012_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, (float)this.field_145850_b.field_73012_v.nextInt(360), 0.0f);
            final double size = Math.sqrt(2 * fuelUsed * 3.0);
            if (this.field_145850_b.func_72838_d((Entity)rift)) {
                rift.setRiftSize((int)size);
            }
        }
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 5) {
            if (this.field_145850_b.field_72995_K) {
                final EnumFacing blockFacing = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IBlockFacing.FACING);
                final BlockPos otherPos = this.field_174879_c.func_177967_a(blockFacing, 10);
                FXDispatcher.INSTANCE.visSparkle(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), otherPos.func_177958_n(), otherPos.func_177956_o(), otherPos.func_177952_p(), Aspect.FLUX.getColor());
            }
            return true;
        }
        return super.func_145842_c(id, type);
    }
}
