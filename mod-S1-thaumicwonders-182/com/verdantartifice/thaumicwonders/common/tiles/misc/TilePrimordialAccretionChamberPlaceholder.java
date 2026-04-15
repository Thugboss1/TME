// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.misc;

import thaumcraft.api.aspects.AspectList;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccretionChamber;
import net.minecraft.util.ITickable;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TilePrimordialAccretionChamberPlaceholder extends TileTW implements IAspectContainer, IEssentiaTransport, ITickable
{
    protected int tickCounter;
    
    public TilePrimordialAccretionChamberPlaceholder() {
        this.tickCounter = 0;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && ++this.tickCounter % 5 == 0) {
            final TilePrimordialAccretionChamber tile = this.findCentralChamber();
            if (tile != null && !tile.isEssentiaFull()) {
                this.fill();
            }
        }
    }
    
    protected void fill() {
        final TilePrimordialAccretionChamber centralTile = this.findCentralChamber();
        if (centralTile == null) {
            return;
        }
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (this.canInputFrom(face)) {
                final TileEntity te = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, face);
                if (te != null && te instanceof IEssentiaTransport) {
                    final IEssentiaTransport otherTile = (IEssentiaTransport)te;
                    if (otherTile.canOutputTo(face.func_176734_d())) {
                        final Aspect currentSuction = centralTile.getCurrentSuction();
                        if (otherTile.getEssentiaType(face.func_176734_d()) == currentSuction && otherTile.getEssentiaAmount(face.func_176734_d()) > 0 && this.getSuctionAmount(face) > otherTile.getSuctionAmount(face.func_176734_d()) && this.getSuctionAmount(face) >= otherTile.getMinimumSuction()) {
                            final int taken = otherTile.takeEssentia(currentSuction, 1, face.func_176734_d());
                            final int leftover = this.addToContainer(currentSuction, taken);
                            if (leftover > 0) {
                                ThaumicWonders.LOGGER.info("Primordial accretion chamber spilling {} essentia on fill", (Object)leftover);
                                AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)leftover, true);
                            }
                            centralTile.syncTile(false);
                            centralTile.func_70296_d();
                            if (centralTile.isEssentiaFull()) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Nullable
    protected TilePrimordialAccretionChamber findCentralChamber() {
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                for (int k = -1; k <= 1; ++k) {
                    final BlockPos searchPos = this.field_174879_c.func_177982_a(i, j, k);
                    final TileEntity tile = this.field_145850_b.func_175625_s(searchPos);
                    if (tile instanceof TilePrimordialAccretionChamber) {
                        return (TilePrimordialAccretionChamber)tile;
                    }
                }
            }
        }
        return null;
    }
    
    protected boolean isEssentiaPort(final EnumFacing face) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        if (tile == null) {
            return false;
        }
        final EnumFacing facing = tile.getFacing();
        for (int offset = -1; offset <= 1; ++offset) {
            final EnumFacing leftFace = facing.func_176735_f();
            final BlockPos leftPos = tile.func_174877_v().func_177967_a(facing, offset).func_177972_a(leftFace);
            if (leftPos.equals((Object)this.field_174879_c)) {
                return face == leftFace;
            }
            final EnumFacing rightFace = facing.func_176746_e();
            final BlockPos rightPos = tile.func_174877_v().func_177967_a(facing, offset).func_177972_a(rightFace);
            if (rightPos.equals((Object)this.field_174879_c)) {
                return face == rightFace;
            }
        }
        return false;
    }
    
    public int addToContainer(final Aspect aspect, final int toAdd) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return (tile == null) ? 0 : tile.addToContainer(aspect, toAdd);
    }
    
    public int containerContains(final Aspect aspect) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return (tile == null) ? 0 : tile.containerContains(aspect);
    }
    
    public boolean doesContainerAccept(final Aspect aspect) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return tile != null && tile.doesContainerAccept(aspect);
    }
    
    public boolean doesContainerContain(final AspectList aspectList) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return tile != null && tile.doesContainerContain(aspectList);
    }
    
    public boolean doesContainerContainAmount(final Aspect aspect, final int amt) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return tile != null && tile.doesContainerContainAmount(aspect, amt);
    }
    
    public AspectList getAspects() {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return (tile == null) ? new AspectList() : tile.getAspects();
    }
    
    public void setAspects(final AspectList aspects) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        if (tile != null) {
            tile.setAspects(aspects);
        }
    }
    
    public boolean takeFromContainer(final AspectList aspectList) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return tile != null && tile.takeFromContainer(aspectList);
    }
    
    public boolean takeFromContainer(final Aspect aspect, final int amt) {
        final TilePrimordialAccretionChamber tile = this.findCentralChamber();
        return tile != null && tile.takeFromContainer(aspect, amt);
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
        final Aspect type = this.getEssentiaType(face);
        if (type == null) {
            return 0;
        }
        return this.getAspects().getAmount(type);
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        final AspectList aspects = this.getAspects();
        if (aspects == null || aspects.size() == 0) {
            return null;
        }
        return aspects.getAspectsSortedByAmount()[0];
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        if (this.isEssentiaPort(face)) {
            final Aspect type = this.getSuctionType(face);
            return (type == null) ? 0 : 128;
        }
        return 0;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        if (this.isEssentiaPort(face)) {
            final TilePrimordialAccretionChamber tile = this.findCentralChamber();
            return (tile == null) ? null : tile.getCurrentSuction();
        }
        return null;
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.isEssentiaPort(face);
    }
    
    public void setSuction(final Aspect aspect, final int amt) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amt, final EnumFacing face) {
        return 0;
    }
}
