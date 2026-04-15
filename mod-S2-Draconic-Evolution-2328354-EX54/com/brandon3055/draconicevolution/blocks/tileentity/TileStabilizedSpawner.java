// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import com.brandon3055.draconicevolution.items.ItemCore;
import com.brandon3055.draconicevolution.DEConfig;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import com.brandon3055.draconicevolution.items.MobSoul;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedShort;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedStack;
import com.brandon3055.brandonscore.lib.datamanager.ManagedEnum;
import com.brandon3055.brandonscore.lib.IChangeListener;
import com.brandon3055.brandonscore.lib.IActivatableTile;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileStabilizedSpawner extends TileBCBase implements ITickable, IActivatableTile, IChangeListener
{
    public ManagedEnum<SpawnerTier> spawnerTier;
    public ManagedStack mobSoul;
    public ManagedBool isPowered;
    public ManagedShort spawnDelay;
    public ManagedInt startSpawnDelay;
    public StabilizedSpawnerLogic spawnerLogic;
    private int activatingRangeFromPlayer;
    public double mobRotation;
    
    public TileStabilizedSpawner() {
        this.spawnerTier = (ManagedEnum<SpawnerTier>)this.register("spawnerTier", (IManagedData)new ManagedEnum((Enum)SpawnerTier.BASIC)).saveToTile().saveToItem().syncViaTile().finish();
        this.mobSoul = (ManagedStack)this.register("mobSoul", (IManagedData)new ManagedStack(ItemStack.field_190927_a)).saveToTile().saveToItem().syncViaTile().finish();
        this.isPowered = (ManagedBool)this.register("isPowered", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().finish();
        this.spawnDelay = (ManagedShort)this.register("spawnDelay", (IManagedData)new ManagedShort(100)).saveToTile().syncViaTile().finish();
        this.startSpawnDelay = (ManagedInt)this.register("startSpawnDelay", (IManagedData)new ManagedInt(100)).saveToTile().syncViaTile().finish();
        this.spawnerLogic = new StabilizedSpawnerLogic(this);
        this.activatingRangeFromPlayer = 24;
    }
    
    public void func_73660_a() {
        super.update();
        this.spawnerLogic.func_98278_g();
    }
    
    public boolean isActive() {
        return !this.isPowered.value && !this.mobSoul.value.func_190926_b() && (!((SpawnerTier)this.spawnerTier.value).requiresPlayer || this.field_145850_b.func_175636_b(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, (double)this.activatingRangeFromPlayer));
    }
    
    public void onNeighborChange(final BlockPos changePos) {
        this.isPowered.value = this.field_145850_b.func_175640_z(this.field_174879_c);
    }
    
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() == DEFeatures.mobSoul) {
            if (!this.field_145850_b.field_72995_K) {
                (this.mobSoul.value = stack.func_77946_l()).func_190920_e(1);
                if (!player.func_184812_l_()) {
                    InventoryUtils.consumeHeldItem(player, stack, hand);
                }
            }
            return true;
        }
        if (stack.func_77973_b() == Items.field_151063_bx) {
            if (player.field_71075_bZ.field_75098_d) {
                final NBTTagCompound compound = stack.func_179543_a("EntityTag");
                if (compound != null && compound.func_74764_b("id")) {
                    final String name = compound.func_74779_i("id");
                    final ItemStack soul = new ItemStack((Item)DEFeatures.mobSoul);
                    DEFeatures.mobSoul.setEntity(MobSoul.getCachedRegName(name), soul);
                    this.mobSoul.value = soul;
                    if (!player.func_184812_l_()) {
                        InventoryUtils.consumeHeldItem(player, stack, hand);
                    }
                }
            }
            return true;
        }
        if (!stack.func_190926_b()) {
            final SpawnerTier prevTier = (SpawnerTier)this.spawnerTier.value;
            if (stack.func_77973_b() == DEFeatures.draconicCore) {
                if (this.spawnerTier.value == SpawnerTier.BASIC) {
                    return false;
                }
                this.spawnerTier.value = SpawnerTier.BASIC;
            }
            else if (stack.func_77973_b() == DEFeatures.wyvernCore) {
                if (this.spawnerTier.value == SpawnerTier.WYVERN) {
                    return false;
                }
                this.spawnerTier.value = SpawnerTier.WYVERN;
            }
            else if (stack.func_77973_b() == DEFeatures.awakenedCore) {
                if (this.spawnerTier.value == SpawnerTier.DRACONIC) {
                    return false;
                }
                this.spawnerTier.value = SpawnerTier.DRACONIC;
            }
            else {
                if (stack.func_77973_b() != DEFeatures.chaoticCore) {
                    return false;
                }
                if (this.spawnerTier.value == SpawnerTier.CHAOTIC) {
                    return false;
                }
                this.spawnerTier.value = SpawnerTier.CHAOTIC;
            }
            ItemStack dropStack = ItemStack.field_190927_a;
            switch (prevTier) {
                case BASIC: {
                    dropStack = new ItemStack((Item)DEFeatures.draconicCore);
                    break;
                }
                case WYVERN: {
                    dropStack = new ItemStack((Item)DEFeatures.wyvernCore);
                    break;
                }
                case DRACONIC: {
                    dropStack = new ItemStack((Item)DEFeatures.awakenedCore);
                    break;
                }
                case CHAOTIC: {
                    dropStack = new ItemStack((Item)DEFeatures.chaoticCore);
                    break;
                }
            }
            if (!this.field_145850_b.field_72995_K) {
                final EntityItem entityItem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, (double)(this.field_174879_c.func_177956_o() + 1), this.field_174879_c.func_177952_p() + 0.5, dropStack);
                entityItem.field_70181_x = 0.2;
                this.field_145850_b.func_72838_d((Entity)entityItem);
                InventoryUtils.consumeHeldItem(player, stack, hand);
            }
        }
        return false;
    }
    
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        if (willHarvest) {
            this.mobSoul.value = ItemStack.field_190927_a;
        }
        super.writeToItemStack(tileCompound, willHarvest);
    }
    
    protected Entity getRenderEntity() {
        if (this.mobSoul.value.func_190926_b()) {
            return null;
        }
        return DEFeatures.mobSoul.getRenderEntity(this.mobSoul.value);
    }
    
    public enum SpawnerTier
    {
        BASIC(4, true, false), 
        WYVERN(6, false, false), 
        DRACONIC(8, false, true), 
        CHAOTIC(12, false, true);
        
        private int spawnCount;
        private boolean requiresPlayer;
        private boolean ignoreSpawnReq;
        
        private SpawnerTier(final int spawnCount, final boolean requiresPlayer, final boolean ignoreSpawnReq) {
            this.spawnCount = spawnCount;
            this.requiresPlayer = requiresPlayer;
            this.ignoreSpawnReq = ignoreSpawnReq;
        }
        
        public int getRandomSpawnDelay(final Random random) {
            final int min = this.getMinDelay();
            final int max = this.getMaxDelay();
            return min + random.nextInt(max - min);
        }
        
        public int getMinDelay() {
            return DEConfig.spawnerDelays[this.ordinal() * 2];
        }
        
        public int getMaxDelay() {
            return DEConfig.spawnerDelays[this.ordinal() * 2 + 1];
        }
        
        public int getSpawnCount() {
            return this.spawnCount;
        }
        
        public boolean ignoreSpawnReq() {
            return this.ignoreSpawnReq;
        }
        
        public boolean requiresPlayer() {
            return this.requiresPlayer;
        }
        
        public int getMaxCluster() {
            return (int)(this.spawnCount * 3.0);
        }
        
        public static SpawnerTier getTierFromCore(final ItemCore core) {
            return (core == DEFeatures.chaoticCore) ? SpawnerTier.CHAOTIC : ((core == DEFeatures.wyvernCore) ? SpawnerTier.WYVERN : ((core == DEFeatures.awakenedCore) ? SpawnerTier.DRACONIC : SpawnerTier.BASIC));
        }
    }
}
