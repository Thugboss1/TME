// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import thaumcraft.common.lib.utils.EntityUtils;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.common.entities.monster.EntityEldritchCrab;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileCrabVent extends TileEntity implements ITickable
{
    protected int ticks;
    protected int clientVenting;
    
    public TileCrabVent() {
        this.ticks = -1;
        this.clientVenting = -1;
    }
    
    protected boolean canSpawnCrab() {
        return this.field_145850_b.func_184137_a(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 16.0, false) != null && this.field_145850_b.func_72872_a((Class)EntityEldritchCrab.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(16.0)).size() < 5;
    }
    
    protected void makeVentParticles() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177227_a().contains(IDirectionalBlock.DIRECTION)) {
            final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
            final AxisAlignedBB box = state.func_185900_c((IBlockAccess)this.field_145850_b, this.field_174879_c);
            final Random rand = this.field_145850_b.field_73012_v;
            final double x = (face.func_176740_k() == EnumFacing.Axis.X) ? (((face.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? box.field_72336_d : box.field_72340_a) + (rand.nextFloat() - rand.nextFloat()) / 4.0) : (rand.nextFloat() / 2.0 + 0.25);
            final double y = (face.func_176740_k() == EnumFacing.Axis.Y) ? (((face.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? box.field_72337_e : box.field_72338_b) + (rand.nextFloat() - rand.nextFloat()) / 4.0) : (rand.nextFloat() / 2.0 + 0.25);
            final double z = (face.func_176740_k() == EnumFacing.Axis.Z) ? (((face.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? box.field_72334_f : box.field_72339_c) + (rand.nextFloat() - rand.nextFloat()) / 4.0) : (rand.nextFloat() / 2.0 + 0.25);
            ThaumicAugmentation.proxy.getRenderHelper().renderVent(this.field_174879_c.func_177958_n() + x, this.field_174879_c.func_177956_o() + y, this.field_174879_c.func_177952_p() + z, face.func_82601_c() * 0.25, face.func_96559_d() * 0.25, face.func_82599_e() * 0.25, 10061994, 2.0f);
        }
    }
    
    protected int getBaseSpawnDelay() {
        switch (this.field_145850_b.func_175659_aa()) {
            case HARD: {
                return 120;
            }
            case NORMAL: {
                return 150;
            }
            default: {
                return 200;
            }
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.ticks < 0) {
                this.ticks = this.field_145850_b.field_73012_v.nextInt(201);
            }
            --this.ticks;
            final boolean canSpawn = this.canSpawnCrab();
            if (this.ticks == 15 && canSpawn) {
                this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, 0);
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187659_cY, SoundCategory.BLOCKS, 0.5f, 1.1f);
            }
            else if (this.ticks == 0) {
                if (canSpawn) {
                    this.ticks = this.getBaseSpawnDelay() + this.field_145850_b.field_73012_v.nextInt(61);
                    final EnumFacing face = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
                    final EntityEldritchCrab crab = new EntityEldritchCrab(this.field_145850_b);
                    final double offsetX = (face.func_176740_k() == EnumFacing.Axis.X) ? (face.func_82601_c() * 0.33) : 0.5;
                    final double offsetY = (face.func_176740_k() == EnumFacing.Axis.Y) ? (face.func_96559_d() * 0.33) : (0.5 - crab.field_70131_O / 2.0);
                    final double offsetZ = (face.func_176740_k() == EnumFacing.Axis.Z) ? (face.func_82599_e() * 0.33) : 0.5;
                    crab.func_70012_b(this.field_174879_c.func_177958_n() + offsetX, this.field_174879_c.func_177956_o() + offsetY, this.field_174879_c.func_177952_p() + offsetZ, face.func_185119_l(), 0.0f);
                    crab.field_70159_w = face.func_82601_c() * 0.2f;
                    crab.field_70181_x = face.func_96559_d() * 0.2f;
                    crab.field_70179_y = face.func_82599_e() * 0.2f;
                    crab.func_180482_a(this.field_145850_b.func_175649_E(this.field_174879_c), (IEntityLivingData)null);
                    final int difficulty = Math.max((int)(this.field_145850_b.func_175659_aa().func_151525_a() + this.field_145850_b.func_175649_E(this.field_174879_c).func_180168_b()), 1);
                    crab.setHelm(this.field_145850_b.field_73012_v.nextInt(100 / difficulty) == 0);
                    if (this.field_145850_b.field_73012_v.nextInt(1000 / difficulty) == 0) {
                        EntityUtils.makeChampion((EntityMob)crab, false);
                    }
                    if (this.field_145850_b.func_72838_d((Entity)crab)) {
                        this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.gore, SoundCategory.BLOCKS, 0.5f, 1.0f);
                    }
                }
                else {
                    this.ticks = 60 + this.field_145850_b.field_73012_v.nextInt(101);
                }
            }
            else if (this.ticks % 5 == 0 && this.field_145850_b.field_73012_v.nextInt(20) == 0) {
                this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187621_J, SoundCategory.BLOCKS, 0.5f, 0.65f);
            }
        }
        else if (this.clientVenting > 0) {
            --this.clientVenting;
            for (int i = 0; i < 2 + this.field_145850_b.field_73012_v.nextInt(4); ++i) {
                this.makeVentParticles();
            }
        }
        else if (this.field_145850_b.field_73012_v.nextInt(20) == 0) {
            this.makeVentParticles();
        }
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 1) {
            this.clientVenting = 20;
            return true;
        }
        return false;
    }
}
