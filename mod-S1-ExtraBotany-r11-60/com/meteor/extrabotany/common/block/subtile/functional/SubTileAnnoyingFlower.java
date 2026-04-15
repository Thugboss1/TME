// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.functional;

import vazkii.botania.api.subtile.RadiusDescriptor;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.List;
import java.util.Random;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.item.ItemFriedChicken;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileAnnoyingFlower extends SubTileFunctional
{
    private static final int COST;
    private static final int RANGE = 3;
    private static final int[][] OFFSETS;
    private static final String TAG_TIME = "times";
    int times;
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("times", this.times);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.times = cmp.func_74762_e("times");
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (this.redstoneSignal > 0) {
            return;
        }
        boolean hasWater = false;
        for (int x = -4; x < 4; ++x) {
            for (int z = -4; z < 4; ++z) {
                final BlockPos posi = new BlockPos((Vec3i)this.supertile.func_174877_v().func_177982_a(x, 0, z));
                if (this.supertile.func_145831_w().func_175625_s(posi) instanceof TilePedestal) {
                    final TilePedestal te = (TilePedestal)this.supertile.func_145831_w().func_175625_s(posi);
                    final Item i = te.getItem().func_77973_b();
                    if (i != null && i == Items.field_151131_as) {
                        hasWater = true;
                    }
                }
            }
        }
        for (final EntityItem item : this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-3, -3, -3), this.supertile.func_174877_v().func_177982_a(4, 4, 4)))) {
            if (item.func_92059_d().func_77973_b() instanceof ItemFriedChicken && item.func_92059_d().func_190916_E() > 0) {
                item.func_92059_d().func_190918_g(1);
                this.times += ConfigHandler.TIMES;
            }
        }
        final int cd = (this.times > 0) ? (ConfigHandler.TICKS * 2 / 5) : ConfigHandler.TICKS;
        if (this.redstoneSignal == 0 && this.ticksExisted % cd == 0 && this.mana >= SubTileAnnoyingFlower.COST && hasWater && !this.getWorld().field_72995_K) {
            final Random rand = this.supertile.func_145831_w().field_73012_v;
            ItemStack stack;
            do {
                if (this.times > 0) {
                    final LootContext.Builder lootcontext$builder = new LootContext.Builder((WorldServer)this.getWorld());
                    final List<ItemStack> rares = this.supertile.func_145831_w().func_184146_ak().func_186521_a(LootTableList.field_186389_an).func_186462_a(rand, lootcontext$builder.func_186471_a());
                    stack = rares.get(rand.nextInt(rares.size()));
                    --this.times;
                }
                else {
                    final LootContext.Builder lootcontext$builder = new LootContext.Builder((WorldServer)this.getWorld());
                    final List<ItemStack> items = this.supertile.func_145831_w().func_184146_ak().func_186521_a(LootTableList.field_186387_al).func_186462_a(rand, lootcontext$builder.func_186471_a());
                    stack = items.get(rand.nextInt(items.size()));
                }
            } while (stack == null);
            final int bound = 7;
            final EntityItem entity = new EntityItem(this.supertile.func_145831_w(), (double)(this.supertile.func_174877_v().func_177958_n() - 3 + rand.nextInt(bound)), (double)(this.supertile.func_174877_v().func_177956_o() + 2), (double)(this.supertile.func_174877_v().func_177952_p() - 3 + rand.nextInt(bound)), stack);
            entity.field_70159_w = 0.0;
            entity.field_70181_x = 0.0;
            entity.field_70179_y = 0.0;
            if (!this.supertile.func_145831_w().field_72995_K) {
                this.supertile.func_145831_w().func_72838_d((Entity)entity);
            }
            this.mana -= SubTileAnnoyingFlower.COST;
            this.sync();
        }
    }
    
    public int getColor() {
        return 0;
    }
    
    public int getMaxMana() {
        return 1000;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.annoyingflower;
    }
    
    public boolean acceptsRedstone() {
        return true;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 3);
    }
    
    static {
        COST = ConfigHandler.ANNOYINGFLOWER_COST;
        OFFSETS = new int[][] { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1, 1 }, { -1, -1 }, { 1, 1 }, { 1, -1 } };
    }
}
