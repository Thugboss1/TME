// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import vazkii.botania.common.Botania;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IManaReceiver;

public class TileSpawnerClaw extends TileMod implements IManaReceiver, ITickable
{
    private static final String TAG_MANA = "mana";
    int mana;
    
    public TileSpawnerClaw() {
        this.mana = 0;
    }
    
    public void func_73660_a() {
        final TileEntity tileBelow = this.field_145850_b.func_175625_s(this.field_174879_c.func_177977_b());
        if (this.mana >= 5 && tileBelow instanceof TileEntityMobSpawner) {
            final TileEntityMobSpawner spawner = (TileEntityMobSpawner)tileBelow;
            final MobSpawnerBaseLogic logic = spawner.func_145881_a();
            final BlockPos blockpos = logic.func_177221_b();
            if (!logic.func_98279_f()) {
                if (!this.field_145850_b.field_72995_K) {
                    this.mana -= 6;
                }
                if (logic.func_98271_a().field_72995_K) {
                    if (logic.field_98286_b > 0) {
                        final MobSpawnerBaseLogic mobSpawnerBaseLogic = logic;
                        --mobSpawnerBaseLogic.field_98286_b;
                    }
                    if (Math.random() > 0.5) {
                        Botania.proxy.wispFX(this.func_174877_v().func_177958_n() + 0.3 + Math.random() * 0.5, this.func_174877_v().func_177956_o() - 0.3 + Math.random() * 0.25, this.func_174877_v().func_177952_p() + Math.random(), 0.6f - (float)Math.random() * 0.3f, 0.1f, 0.6f - (float)Math.random() * 0.3f, (float)Math.random() / 3.0f, -0.025f - 0.005f * (float)Math.random(), 2.0f);
                    }
                    logic.field_98284_d = logic.field_98287_c;
                    logic.field_98287_c = (logic.field_98287_c + 1000.0f / (logic.field_98286_b + 200.0f)) % 360.0;
                }
                else {
                    if (logic.field_98286_b == -1) {
                        logic.func_98273_j();
                    }
                    if (logic.field_98286_b > 0) {
                        final MobSpawnerBaseLogic mobSpawnerBaseLogic2 = logic;
                        --mobSpawnerBaseLogic2.field_98286_b;
                        return;
                    }
                    boolean flag = false;
                    for (int i = 0; i < logic.field_98294_i; ++i) {
                        final NBTTagCompound nbttagcompound = logic.field_98282_f.func_185277_b();
                        final NBTTagList nbttaglist = nbttagcompound.func_150295_c("Pos", 6);
                        final World world = logic.func_98271_a();
                        final int j = nbttaglist.func_74745_c();
                        final double d0 = (j >= 1) ? nbttaglist.func_150309_d(0) : (blockpos.func_177958_n() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * logic.field_98290_m + 0.5);
                        final double d2 = (j >= 2) ? nbttaglist.func_150309_d(1) : (blockpos.func_177956_o() + world.field_73012_v.nextInt(3) - 1);
                        final double d3 = (j >= 3) ? nbttaglist.func_150309_d(2) : (blockpos.func_177952_p() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * logic.field_98290_m + 0.5);
                        final Entity entity = AnvilChunkLoader.func_186054_a(nbttagcompound, world, d0, d2, d3, false);
                        if (entity == null) {
                            return;
                        }
                        final int k = world.func_72872_a((Class)entity.getClass(), new AxisAlignedBB((double)blockpos.func_177958_n(), (double)blockpos.func_177956_o(), (double)blockpos.func_177952_p(), (double)(blockpos.func_177958_n() + 1), (double)(blockpos.func_177956_o() + 1), (double)(blockpos.func_177952_p() + 1)).func_186662_g((double)logic.field_98290_m)).size();
                        if (k >= logic.field_98292_k) {
                            logic.func_98273_j();
                            return;
                        }
                        final EntityLiving entityliving = (entity instanceof EntityLiving) ? entity : null;
                        entity.func_70012_b(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                        if (entityliving == null || ForgeEventFactory.canEntitySpawnSpawner(entityliving, world, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v)) {
                            if (logic.field_98282_f.func_185277_b().func_186856_d() == 1 && logic.field_98282_f.func_185277_b().func_150297_b("id", 8) && entity instanceof EntityLiving && !ForgeEventFactory.doSpecialSpawn(entityliving, logic.func_98271_a(), (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v)) {
                                ((EntityLiving)entity).func_180482_a(world.func_175649_E(new BlockPos(entity)), (IEntityLivingData)null);
                            }
                            AnvilChunkLoader.func_186052_a(entity, world);
                            world.func_175718_b(2004, blockpos, 0);
                            if (entityliving != null) {
                                entityliving.func_70656_aK();
                            }
                            flag = true;
                        }
                    }
                    if (flag) {
                        logic.func_98273_j();
                    }
                }
            }
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    @Override
    public boolean isFull() {
        return this.mana >= 160;
    }
    
    @Override
    public void recieveMana(final int mana) {
        this.mana = Math.min(160, this.mana + mana);
    }
    
    @Override
    public boolean canRecieveManaFromBursts() {
        return true;
    }
}
