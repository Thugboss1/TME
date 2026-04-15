// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockFurnace;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.subtile.functional.SubTileExoflame;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TileBellows extends TileMod implements ITickable
{
    private static final String TAG_ACTIVE = "active";
    public float movePos;
    public boolean active;
    public float moving;
    
    public TileBellows() {
        this.active = false;
        this.moving = 0.0f;
    }
    
    public void interact() {
        if (this.moving == 0.0f) {
            this.setActive(true);
        }
    }
    
    public void func_73660_a() {
        boolean disable = true;
        final TileEntity tile = this.getLinkedTile();
        if (!this.active && tile instanceof TilePool) {
            final TilePool pool = (TilePool)tile;
            final boolean transfer = pool.isDoingTransfer;
            if (transfer) {
                if (!this.active && pool.ticksDoingTransfer >= this.func_145832_p() * 2 - 2) {
                    this.setActive(true);
                }
                disable = false;
            }
        }
        final float max = 0.9f;
        final float min = 0.0f;
        final float incr = max / 20.0f;
        if (this.movePos < max && this.active && this.moving >= 0.0f) {
            if (this.moving == 0.0f) {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.bellows, SoundCategory.BLOCKS, 0.1f, 3.0f);
            }
            if (tile instanceof TileEntityFurnace) {
                final TileEntityFurnace furnace = (TileEntityFurnace)tile;
                if (SubTileExoflame.canFurnaceSmelt(furnace)) {
                    furnace.func_174885_b(2, Math.min(199, furnace.func_174887_a_(2) + 20));
                    furnace.func_174885_b(0, Math.max(0, furnace.func_174887_a_(0) - 10));
                }
                if (furnace.func_145830_o() && furnace.func_145838_q() == Blocks.field_150470_am) {
                    final EnumFacing enumfacing = (EnumFacing)this.field_145850_b.func_180495_p(furnace.func_174877_v()).func_177229_b((IProperty)BlockFurnace.field_176447_a);
                    final double d0 = this.field_174879_c.func_177958_n() + 0.5;
                    final double d2 = this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextDouble() * 6.0 / 16.0;
                    final double d3 = this.field_174879_c.func_177952_p() + 0.5;
                    final double d4 = 0.52;
                    final double d5 = this.field_145850_b.field_73012_v.nextDouble() * 0.6 - 0.3;
                    switch (enumfacing) {
                        case WEST: {
                            this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 - d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                            this.field_145850_b.func_175688_a(EnumParticleTypes.FLAME, d0 - d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                            break;
                        }
                        case EAST: {
                            this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 + d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                            this.field_145850_b.func_175688_a(EnumParticleTypes.FLAME, d0 + d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                            break;
                        }
                        case NORTH: {
                            this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 + d5, d2, d3 - d4, 0.0, 0.0, 0.0, new int[0]);
                            this.field_145850_b.func_175688_a(EnumParticleTypes.FLAME, d0 + d5, d2, d3 - d4, 0.0, 0.0, 0.0, new int[0]);
                            break;
                        }
                        case SOUTH: {
                            this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 + d5, d2, d3 + d4, 0.0, 0.0, 0.0, new int[0]);
                            this.field_145850_b.func_175688_a(EnumParticleTypes.FLAME, d0 + d5, d2, d3 + d4, 0.0, 0.0, 0.0, new int[0]);
                            break;
                        }
                    }
                }
            }
            this.movePos += incr * 3.0f;
            this.moving = incr * 3.0f;
            if (this.movePos >= max) {
                this.movePos = Math.min(max, this.movePos);
                this.moving = 0.0f;
                if (disable) {
                    this.setActive(false);
                }
            }
        }
        else if (this.movePos > min) {
            this.movePos -= incr;
            this.moving = -incr;
            if (this.movePos <= min) {
                this.movePos = Math.max(min, this.movePos);
                this.moving = 0.0f;
            }
        }
    }
    
    public TileEntity getLinkedTile() {
        final EnumFacing side = (EnumFacing)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.CARDINALS);
        return this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(side));
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74757_a("active", this.active);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.active = cmp.func_74767_n("active");
    }
    
    public void setActive(final boolean active) {
        if (!this.field_145850_b.field_72995_K) {
            final boolean diff = this.active != active;
            this.active = active;
            if (diff) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
            }
        }
    }
}
