// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import com.verdantartifice.thaumicwonders.common.entities.monsters.EntityCorruptionAvatar;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.client.fx.FXDispatcher;
import java.awt.Color;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import thaumcraft.common.blocks.basic.BlockPillar;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.EntityUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.properties.IProperty;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockCoalescenceMatrix;
import net.minecraft.block.state.IBlockState;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.util.math.MathHelper;
import thaumcraft.api.casters.IInteractWithCaster;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileCoalescenceMatrix extends TileTW implements ITickable, IInteractWithCaster
{
    protected static final int PROGRESS_PER_CHARGE = 50;
    protected static final int MAX_CHARGE = 10;
    protected static final int PLAY_EFFECTS = 4;
    protected int tickCounter;
    protected int progress;
    
    public TileCoalescenceMatrix() {
        this.tickCounter = 0;
        this.progress = 0;
    }
    
    public int getProgress() {
        return this.progress;
    }
    
    public void incrementProgress(final int amount) {
        this.progress += amount;
        if (this.progress >= 50) {
            final int charge = this.getCharge();
            if (charge < 10) {
                this.setCharge(charge + 1);
                this.progress -= 50;
            }
        }
        this.progress = MathHelper.func_76125_a(this.progress, 0, 50);
    }
    
    public void decrementProgress(final int amount) {
        this.progress -= amount;
        if (this.progress < 0) {
            final int charge = this.getCharge();
            if (charge > 0) {
                this.setCharge(charge - 1);
                this.progress += 50;
            }
        }
        this.progress = MathHelper.func_76125_a(this.progress, 0, 50);
    }
    
    public int getCharge() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() == BlocksTW.COALESCENCE_MATRIX) {
            return state.func_177230_c().func_176201_c(state);
        }
        return 0;
    }
    
    public void setCharge(final int amount) {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() == BlocksTW.COALESCENCE_MATRIX) {
            this.field_145850_b.func_175656_a(this.field_174879_c, state.func_177226_a((IProperty)BlockCoalescenceMatrix.CHARGE, (Comparable)amount));
        }
    }
    
    public boolean isProgressFull() {
        return this.getCharge() >= 10 && this.progress >= 50;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.progress = compound.func_74765_d("progress");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74777_a("progress", (short)this.progress);
        return compound;
    }
    
    public void func_73660_a() {
        ++this.tickCounter;
        if (!this.field_145850_b.field_72995_K && this.tickCounter % 20 == 0) {
            if (this.canMakeProgress()) {
                this.drainRifts();
            }
            else {
                this.decrementProgress(1);
            }
        }
    }
    
    protected void drainRifts() {
        final List<EntityFluxRift> riftList = this.getValidRifts();
        boolean found = false;
        for (final EntityFluxRift rift : riftList) {
            final double drained = Math.sqrt(rift.getRiftSize());
            this.incrementProgress((int)drained);
            rift.setRiftStability(rift.getRiftStability() - (float)(drained / 15.0));
            if (this.field_145850_b.field_73012_v.nextInt(33) == 0) {
                rift.setRiftSize(rift.getRiftSize() - 1);
            }
            if (drained >= 1.0) {
                found = true;
            }
        }
        if (found) {
            this.syncTile(false);
            this.func_70296_d();
            if (this.tickCounter % 40 == 0) {
                this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 4, this.tickCounter);
            }
        }
    }
    
    protected List<EntityFluxRift> getValidRifts() {
        final List<EntityFluxRift> retVal = new ArrayList<EntityFluxRift>();
        final List<EntityFluxRift> riftList = EntityUtils.getEntitiesInRange(this.field_145850_b, this.field_174879_c, (Entity)null, (Class)EntityFluxRift.class, 16.0);
        for (final EntityFluxRift rift : riftList) {
            if (!rift.field_70128_L && rift.getRiftSize() > 1) {
                Vec3d v1 = new Vec3d(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.0, this.field_174879_c.func_177952_p() + 0.5);
                final Vec3d v2 = new Vec3d(rift.field_70165_t, rift.field_70163_u, rift.field_70161_v);
                v1 = v1.func_178787_e(v2.func_178788_d(v1).func_72432_b());
                if (!EntityUtils.canEntityBeSeen((Entity)rift, v1.field_72450_a, v1.field_72448_b, v1.field_72449_c)) {
                    continue;
                }
                retVal.add(rift);
            }
        }
        return retVal;
    }
    
    protected boolean canMakeProgress() {
        return this.isValidPlacement() && !this.isProgressFull() && this.getValidRifts().size() > 0;
    }
    
    protected boolean isValidPlacement() {
        for (int i = -2; i <= 2; ++i) {
            for (int k = -3; k <= 3; ++k) {
                if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(i, -1, k)).func_177230_c() != BlocksTC.metalBlockVoid) {
                    return false;
                }
            }
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-3, -1, i)).func_177230_c() != BlocksTC.metalBlockVoid) {
                return false;
            }
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(3, -1, i)).func_177230_c() != BlocksTC.metalBlockVoid) {
                return false;
            }
        }
        for (int i = -2; i <= 2; ++i) {
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(i, -1, -4)).func_177230_c() != BlocksTC.stoneArcaneBrick) {
                return false;
            }
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(i, -1, 4)).func_177230_c() != BlocksTC.stoneArcaneBrick) {
                return false;
            }
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-4, -1, i)).func_177230_c() != BlocksTC.stoneArcaneBrick) {
                return false;
            }
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(4, -1, i)).func_177230_c() != BlocksTC.stoneArcaneBrick) {
                return false;
            }
        }
        return this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-3, -1, -3)).func_177230_c() == BlocksTC.stoneArcaneBrick && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-3, -1, 3)).func_177230_c() == BlocksTC.stoneArcaneBrick && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(3, -1, -3)).func_177230_c() == BlocksTC.stoneArcaneBrick && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(3, -1, 3)).func_177230_c() == BlocksTC.stoneArcaneBrick && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-4, 0, -2)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-4, 0, 2)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(4, 0, -2)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(4, 0, 2)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-2, 0, -4)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(-2, 0, 4)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(2, 0, -4)).func_177230_c() instanceof BlockPillar && this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(2, 0, 4)).func_177230_c() instanceof BlockPillar;
    }
    
    public boolean onCasterRightClick(final World world, final ItemStack stack, final EntityPlayer player, final BlockPos pos, final EnumFacing facing, final EnumHand hand) {
        if (this.getCharge() >= 10) {
            final List<BlockPos> pillarList = new ArrayList<BlockPos>();
            pillarList.add(pos.func_177982_a(-4, 1, -2));
            pillarList.add(pos.func_177982_a(-4, 1, 2));
            pillarList.add(pos.func_177982_a(4, 1, -2));
            pillarList.add(pos.func_177982_a(4, 1, 2));
            pillarList.add(pos.func_177982_a(-2, 1, -4));
            pillarList.add(pos.func_177982_a(-2, 1, 4));
            pillarList.add(pos.func_177982_a(2, 1, -4));
            pillarList.add(pos.func_177982_a(2, 1, 4));
            if (this.field_145850_b.field_72995_K) {
                final Color color = new Color(Aspect.FLUX.getColor());
                final float r = color.getRed() / 255.0f;
                final float g = color.getGreen() / 255.0f;
                final float b = color.getBlue() / 255.0f;
                for (final BlockPos pillarPos : pillarList) {
                    FXDispatcher.INSTANCE.arcBolt(pillarPos.func_177958_n() + 0.5, pillarPos.func_177956_o() + 1.0, pillarPos.func_177952_p() + 0.5, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.0, pos.func_177952_p() + 0.5, r, g, b, 0.6f);
                }
            }
            else {
                world.func_184133_a((EntityPlayer)null, pos, SoundsTC.zap, SoundCategory.BLOCKS, 1.0f, 1.0f);
                world.func_175698_g(pos);
                world.func_72876_a((Entity)null, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, 2.0f, true);
                for (final BlockPos pillarPos2 : pillarList) {
                    world.func_72876_a((Entity)null, pillarPos2.func_177958_n() + 0.5, pillarPos2.func_177956_o() + 0.5, pillarPos2.func_177952_p() + 0.5, 2.0f, true);
                }
                final EntityCorruptionAvatar avatar = new EntityCorruptionAvatar(world);
                avatar.func_70012_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, (float)world.field_73012_v.nextInt(360), 0.0f);
                world.func_72838_d((Entity)avatar);
            }
        }
        return true;
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 4) {
            if (this.field_145850_b.field_72995_K) {
                final List<EntityFluxRift> riftList = this.getValidRifts();
                for (final EntityFluxRift rift : riftList) {
                    FXDispatcher.INSTANCE.voidStreak(rift.field_70165_t, rift.field_70163_u, rift.field_70161_v, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.0, this.field_174879_c.func_177952_p() + 0.5, type, 0.04f);
                }
            }
            return true;
        }
        return super.func_145842_c(id, type);
    }
}
