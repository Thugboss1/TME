// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.internal.CommonInternals;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.EntityEntry;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.world.WorldServer;
import java.util.UUID;
import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.common.lib.events.EssentiaHandler;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import java.util.ArrayList;
import com.zeitheron.hammercore.utils.FrictionRotator;
import java.util.List;
import net.minecraft.entity.Entity;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.tile.ITileDroppable;
import thaumcraft.api.aspects.IAspectContainer;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileEntitySummoner extends TileSyncableTickable implements IAspectContainer, ITileDroppable
{
    public ItemStack sample;
    public AspectList accumulated;
    public AspectList missing;
    public int cooldown;
    private Entity cachedEntity;
    public final List<Entity> entities;
    public final FrictionRotator rotator;
    
    public TileEntitySummoner() {
        this.sample = ItemStack.field_190927_a;
        this.accumulated = new AspectList();
        this.missing = new AspectList();
        this.cooldown = 0;
        this.entities = new ArrayList<Entity>();
        this.rotator = new FrictionRotator();
    }
    
    @SideOnly(Side.CLIENT)
    public Entity getCachedEntity() {
        final boolean cs = this.canSpawn();
        if (this.cachedEntity == null && cs) {
            final NBTTagCompound nbt = this.sample.func_77978_p().func_74775_l("Entity").func_74775_l("Data");
            nbt.func_82580_o("Pos");
            nbt.func_82580_o("Motion");
            nbt.func_82580_o("Rotation");
            nbt.func_82580_o("FallDistance");
            nbt.func_82580_o("Fire");
            nbt.func_82580_o("UUID");
            nbt.func_82580_o("Health");
            nbt.func_82580_o("Leashed");
            nbt.func_82580_o("Leash");
            nbt.func_74778_a("id", this.sample.func_77978_p().func_74775_l("Entity").func_74779_i("Id"));
            this.cachedEntity = AnvilChunkLoader.func_186051_a(nbt, this.field_145850_b, false);
            if (nbt.func_186856_d() == 1 && this.cachedEntity instanceof EntityLiving) {
                ((EntityLiving)this.cachedEntity).func_180482_a(this.field_145850_b.func_175649_E(new BlockPos(this.cachedEntity)), (IEntityLivingData)null);
            }
        }
        if (!cs) {
            this.cachedEntity = null;
        }
        return this.cachedEntity;
    }
    
    public void tick() {
        this.rotator.friction = 0.25f;
        this.rotator.update();
        this.entities.removeIf(e -> e.field_70128_L);
        if (this.cooldown > 0) {
            --this.cooldown;
        }
        if (this.accumulated == null) {
            this.accumulated = new AspectList();
        }
        AspectList requirements = null;
        this.rotator.speedup(0.2f);
        if (this.canSpawn() && (requirements = getAspectsForDNA(this.sample)).visSize() > 0) {
            this.missing = AspectUtil.getMissing(this.accumulated, requirements);
            if (this.missing.visSize() == 0) {
                if (this.cooldown == 0 && !this.field_145850_b.field_72995_K && this.atTickRate(20) && this.performSpawn()) {
                    this.cooldown += 80 + this.getRNG().nextInt(50);
                    this.accumulated.remove(requirements);
                    this.rotator.speedup(10.0f);
                    this.sendChangesToNearby();
                }
            }
            else if (!this.field_145850_b.field_72995_K && this.missing != null && this.missing.size() > 0 && this.atTickRate(3)) {
                final Aspect[] as = this.missing.getAspects();
                final Aspect a = as[as.length - 1];
                if (EssentiaHandler.drainEssentia((TileEntity)this, a, (EnumFacing)null, 8, 1)) {
                    this.accumulated.add(a, 1);
                    this.rotator.speedup(1.0f);
                    this.sendChangesToNearby();
                }
            }
        }
        else {
            this.missing = new AspectList();
        }
    }
    
    public void createDrop(final EntityPlayer player, final World world, final BlockPos pos) {
        if (!this.sample.func_190926_b()) {
            WorldUtil.spawnItemStack(world, pos, this.sample);
        }
        AuraHelper.polluteAura(world, pos, (float)this.accumulated.visSize(), true);
    }
    
    public boolean performSpawn() {
        final int spawnCount = 1 + this.getRNG().nextInt(4);
        final double spawnRange = 4.0;
        final int maxNearbyEntities = 4;
        int spawned = 0;
        for (int i = 0; i < spawnCount && this.entities.size() < 10; ++i) {
            final NBTTagCompound nbttagcompound = this.sample.func_77978_p().func_74775_l("Entity").func_74775_l("Data");
            nbttagcompound.func_82580_o("Pos");
            nbttagcompound.func_82580_o("Motion");
            nbttagcompound.func_82580_o("Rotation");
            nbttagcompound.func_82580_o("FallDistance");
            nbttagcompound.func_82580_o("Fire");
            nbttagcompound.func_82580_o("UUID");
            nbttagcompound.func_82580_o("Health");
            nbttagcompound.func_74778_a("id", this.sample.func_77978_p().func_74775_l("Entity").func_74779_i("Id"));
            final UUID uuid = UUID.randomUUID();
            nbttagcompound.func_74778_a("UUID", uuid.toString());
            final NBTTagList nbttaglist = nbttagcompound.func_150295_c("Pos", 6);
            final int j = nbttaglist.func_74745_c();
            final double d0 = (j >= 1) ? nbttaglist.func_150309_d(0) : (this.field_174879_c.func_177958_n() + (this.field_145850_b.field_73012_v.nextDouble() - this.field_145850_b.field_73012_v.nextDouble()) * spawnRange + 0.5);
            final double d2 = (j >= 2) ? nbttaglist.func_150309_d(1) : (this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextInt(3));
            final double d3 = (j >= 3) ? nbttaglist.func_150309_d(2) : (this.field_174879_c.func_177952_p() + (this.field_145850_b.field_73012_v.nextDouble() - this.field_145850_b.field_73012_v.nextDouble()) * spawnRange + 0.5);
            final Entity entity = AnvilChunkLoader.func_186054_a(nbttagcompound, this.field_145850_b, d0, d2, d3, false);
            if (entity == null) {
                return false;
            }
            entity.func_184221_a(uuid);
            final WorldServer ws = (WorldServer)Cast.cast((Object)this.field_145850_b, (Class)WorldServer.class);
            for (int k = 0; k < 16 && ws != null && ws.func_175733_a(entity.func_110124_au()) != null; ++k) {
                entity.func_184221_a(UUID.randomUUID());
            }
            int k = this.field_145850_b.func_72872_a((Class)entity.getClass(), new AxisAlignedBB(this.field_174879_c).func_186662_g(spawnRange)).size();
            if (k >= maxNearbyEntities) {
                break;
            }
            final EntityLiving entityliving = (entity instanceof EntityLiving) ? entity : null;
            entity.func_70012_b(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, this.field_145850_b.field_73012_v.nextFloat() * 360.0f, 0.0f);
            if (entityliving != null) {
                entityliving.func_70656_aK();
            }
            if (!this.field_145850_b.field_72995_K) {
                AnvilChunkLoader.func_186052_a(entity, this.field_145850_b);
                this.entities.add(entity);
                ++spawned;
            }
        }
        if (spawned > 0) {
            this.field_145850_b.func_175718_b(2004, this.field_174879_c, 0);
        }
        return spawned > 0;
    }
    
    public static AspectList getAspectsForDNA(final ItemStack sample) {
        if (!sample.func_190926_b() && sample.func_77973_b() == ItemsTAR.ENTITY_CELL && sample.func_77942_o() && sample.func_77978_p().func_150297_b("Entity", 10)) {
            final NBTTagCompound nbt = sample.func_77978_p().func_74775_l("Entity");
            final EntityEntry entry = (EntityEntry)GameRegistry.findRegistry((Class)EntityEntry.class).getValue(new ResourceLocation(nbt.func_74779_i("Id")));
            final NBTTagCompound tc = nbt.func_74775_l("Data");
            AspectList tags = new AspectList();
            if (entry != null) {
                for (final ThaumcraftApi.EntityTags et : CommonInternals.scanEntities) {
                    if (!et.entityName.equals(entry.getName())) {
                        continue;
                    }
                    if (et.nbts == null || et.nbts.length == 0) {
                        tags = et.aspects;
                    }
                    else {
                        for (final ThaumcraftApi.EntityTagsNBT enbt : et.nbts) {
                            if (!tc.func_74764_b(enbt.name) || !ThaumcraftApiHelper.getNBTDataFromId(tc, tc.func_150299_b(enbt.name), enbt.name).equals(enbt.value)) {}
                        }
                        tags.add(et.aspects);
                    }
                }
            }
            return tags;
        }
        return new AspectList();
    }
    
    public boolean canSpawn() {
        return this.field_145850_b.func_175687_A(this.field_174879_c) <= 0 && !this.sample.func_190926_b() && this.sample.func_77973_b() == ItemsTAR.ENTITY_CELL && this.sample.func_77942_o() && this.sample.func_77978_p().func_150297_b("Entity", 10);
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Accum", (NBTBase)AspectUtil.writeALToNBT(this.accumulated, new NBTTagCompound()));
        nbt.func_74782_a("Sample", (NBTBase)this.sample.serializeNBT());
        nbt.func_74768_a("Cooldown", this.cooldown);
        nbt.func_74782_a("Rotator", (NBTBase)writeFrictionRotatorToNBT(this.rotator, new NBTTagCompound()));
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        readFrictionRotatorFromNBT(nbt.func_74775_l("Rotator"), this.rotator);
        this.cooldown = nbt.func_74762_e("Cooldown");
        this.accumulated = new AspectList();
        if (nbt.func_74764_b("Accum")) {
            this.accumulated.readFromNBT(nbt.func_74775_l("Accum"));
        }
        this.sample = new ItemStack(nbt.func_74775_l("Sample"));
    }
    
    public AspectList getAspects() {
        return (this.missing != null && this.missing.size() > 0) ? this.missing : null;
    }
    
    public void setAspects(final AspectList var1) {
    }
    
    public boolean doesContainerAccept(final Aspect var1) {
        return false;
    }
    
    public int addToContainer(final Aspect a, final int q) {
        if (this.missing != null) {
            final int max = Math.min(this.missing.getAmount(a), q);
            if (this.accumulated != null) {
                this.accumulated.add(a, max);
                return max;
            }
        }
        return 0;
    }
    
    public boolean takeFromContainer(final Aspect var1, final int var2) {
        return false;
    }
    
    public boolean takeFromContainer(final AspectList var1) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect var1, final int var2) {
        return false;
    }
    
    public boolean doesContainerContain(final AspectList var1) {
        return false;
    }
    
    public int containerContains(final Aspect var1) {
        return 0;
    }
    
    public static FrictionRotator readFrictionRotatorFromNBT(final NBTTagCompound nbt, final FrictionRotator rotator) {
        rotator.currentSpeed = nbt.func_74760_g("CurrentSpeed");
        rotator.degree = nbt.func_74760_g("Degree");
        rotator.friction = nbt.func_74760_g("Friction");
        rotator.prevDegree = nbt.func_74760_g("PrevDegree");
        rotator.speed = nbt.func_74760_g("Speed");
        return rotator;
    }
    
    public static NBTTagCompound writeFrictionRotatorToNBT(final FrictionRotator rotator, final NBTTagCompound nbt) {
        nbt.func_74776_a("CurrentSpeed", rotator.currentSpeed);
        nbt.func_74776_a("Degree", rotator.degree);
        nbt.func_74776_a("Friction", rotator.friction);
        nbt.func_74776_a("PrevDegree", rotator.prevDegree);
        nbt.func_74776_a("Speed", rotator.speed);
        return nbt;
    }
}
