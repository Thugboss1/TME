// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import java.util.Iterator;
import java.util.LinkedList;
import net.minecraft.entity.EntityLiving;
import java.util.Random;
import net.minecraft.util.DamageSource;
import com.rwtema.extrautils2.eventhandlers.ItemCaptureHandler;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.world.WorldServer;
import java.util.List;
import net.minecraft.util.WeightedRandom;
import net.minecraft.entity.EnumCreatureType;
import com.google.common.collect.Iterables;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.tile.XUTile;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import net.minecraft.world.biome.Biome;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import com.rwtema.extrautils2.itemhandler.StackDump;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public class TilePeacefulTable extends TilePower implements ITickable
{
    public static final int ENERGY_PER_OPERATION = 32000;
    public static final int TICK_TIME = 20;
    private final ItemStackHandler contents;
    private final StackDump extraStacks;
    XUEnergyStorage energy;
    private Biome[] listToReuse;
    
    public TilePeacefulTable() {
        this.contents = this.registerNBT("contents", new XUTileItemStackHandler(9, this));
        this.extraStacks = this.registerNBT("extrastacks", new StackDump());
        this.energy = this.registerNBT("energy", new XUEnergyStorage(320000, 1600, 32000));
        this.listToReuse = new Biome[1];
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        return Iterables.concat((Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.contents), (Iterable)this.extraStacks);
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public float getPower() {
        return Float.NaN;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.energy.extractEnergy(32000, true) == 32000) {
            final Random rand = this.field_145850_b.field_73012_v;
            this.listToReuse = this.field_145850_b.func_72959_q().func_76931_a(this.listToReuse, rand.nextInt(65536), rand.nextInt(65536), 1, 1, false);
            final Biome biome = this.listToReuse[0];
            if (biome == null) {
                return;
            }
            final List<Biome.SpawnListEntry> spawnableList = biome.func_76747_a(EnumCreatureType.MONSTER);
            if (spawnableList.isEmpty()) {
                return;
            }
            final Biome.SpawnListEntry biome$spawnlistentry = (Biome.SpawnListEntry)WeightedRandom.func_76271_a(rand, (List)spawnableList);
            this.energy.extractEnergy(32000, false);
            final WorldServer worldServerIn = (WorldServer)this.field_145850_b;
            if (worldServerIn.func_175732_a(EnumCreatureType.MONSTER, biome$spawnlistentry, this.field_174879_c) && WorldEntitySpawner.func_180267_a(EntitySpawnPlacementRegistry.func_180109_a(biome$spawnlistentry.field_76300_b), (World)worldServerIn, this.field_174879_c)) {
                EntityLiving entityliving;
                try {
                    entityliving = biome$spawnlistentry.newInstance((World)worldServerIn);
                }
                catch (final Exception exception) {
                    exception.printStackTrace();
                    return;
                }
                final float x = this.field_174879_c.func_177958_n() + 0.5f;
                final float y = this.field_174879_c.func_177956_o() + 1.0f;
                final float z = this.field_174879_c.func_177952_p() + 0.5f;
                entityliving.func_70012_b((double)x, (double)y, (double)z, worldServerIn.field_73012_v.nextFloat() * 360.0f, 0.0f);
                final Event.Result canSpawn = CompatHelper.canSpawnEvent(worldServerIn, entityliving, x, y, z);
                if (canSpawn == Event.Result.ALLOW || (canSpawn == Event.Result.DEFAULT && entityliving.func_70601_bi() && entityliving.func_70058_J())) {
                    if (!ForgeEventFactory.doSpecialSpawn(entityliving, (World)worldServerIn, x, y, z)) {
                        final DifficultyInstance difficultyInstance = new DifficultyInstance(EnumDifficulty.HARD, this.field_145850_b.func_72820_D(), (long)rand.nextInt(100), rand.nextFloat());
                    }
                    entityliving.func_180482_a(worldServerIn.func_175649_E(new BlockPos((Entity)entityliving)), (IEntityLivingData)null);
                    worldServerIn.func_72838_d((Entity)entityliving);
                    ItemCaptureHandler.startCapturing();
                    LinkedList<ItemStack> stacks;
                    try {
                        entityliving.func_70645_a(DamageSource.field_76377_j);
                    }
                    finally {
                        stacks = ItemCaptureHandler.stopCapturing();
                    }
                    for (final ItemStack stack : stacks) {
                        InventoryHelper.insertWithRunoff((IItemHandler)this.contents, stack, this.extraStacks);
                    }
                    entityliving.func_70106_y();
                }
            }
        }
    }
}
