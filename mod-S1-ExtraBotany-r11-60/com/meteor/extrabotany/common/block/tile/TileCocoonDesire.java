// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.tile;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.init.Blocks;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.init.Items;
import java.util.Iterator;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TileCocoonDesire extends TileMod implements ITickable
{
    private static final String TAG_TIME_PASSED = "timePassed";
    public static final int TIME = 1200;
    public int timePassed;
    public int timeExisted;
    private ItemStack item;
    private int rot;
    private boolean isDirty;
    private static Item[] items;
    
    public TileCocoonDesire() {
        this.item = ItemStack.field_190927_a;
    }
    
    public void func_73660_a() {
        ++this.timeExisted;
        if (this.getItem() != ItemStack.field_190927_a) {
            ++this.timePassed;
        }
        if (this.timePassed >= 1200) {
            this.hatch();
            this.timePassed = 0;
        }
        if (this.getItem() == ItemStack.field_190927_a && !this.field_145850_b.field_72995_K) {
            for (final EntityItem e : this.getItemsAround()) {
                final ItemStack stack = e.func_92059_d();
                for (int i = 0; i < TileCocoonDesire.items.length; ++i) {
                    if (stack.func_77973_b().equals(TileCocoonDesire.items[i])) {
                        final ItemStack newItem = stack.func_77946_l();
                        newItem.func_190920_e(1);
                        this.setItem(newItem);
                        stack.func_190918_g(1);
                    }
                }
            }
        }
        if (this.isDirty) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 2);
            this.isDirty = false;
        }
        if (this.rot == 360) {
            this.rot = 0;
        }
        if (!this.item.func_190926_b()) {
            ++this.rot;
        }
    }
    
    private void hatch() {
        if (!this.field_145850_b.field_72995_K) {
            EntityLiving entity = null;
            final float specialChance = 0.05f;
            if (this.getItem() != ItemStack.field_190927_a) {
                final Item i = this.getItem().func_77973_b();
                if (i == Items.field_185161_cS) {
                    entity = (EntityLiving)new EntityShulker(this.field_145850_b);
                }
                if (i == Item.func_150898_a(Blocks.field_150402_ci)) {
                    entity = (EntityLiving)new EntityWitherSkeleton(this.field_145850_b);
                }
                if (i == Item.func_150898_a(Blocks.field_150325_L)) {
                    entity = (EntityLiving)new EntitySheep(this.field_145850_b);
                }
                if (i == Items.field_151116_aA) {
                    entity = (EntityLiving)new EntityCow(this.field_145850_b);
                }
                if (i == Items.field_151103_aS) {
                    entity = (EntityLiving)new EntitySkeleton(this.field_145850_b);
                }
                if (i == Items.field_151078_bh) {
                    entity = (EntityLiving)new EntityZombie(this.field_145850_b);
                }
                if (i == Items.field_151014_N || i == Items.field_151008_G || i == Items.field_185163_cU || i == Items.field_151081_bc || i == Items.field_151080_bb) {
                    entity = (EntityLiving)new EntityChicken(this.field_145850_b);
                }
                if (i == Items.field_151015_O) {
                    entity = (EntityLiving)new EntityPig(this.field_145850_b);
                }
                if (i == Items.field_151079_bi) {
                    entity = (EntityLiving)new EntityEnderman(this.field_145850_b);
                }
                if (i == Items.field_151016_H) {
                    entity = (EntityLiving)new EntityCreeper(this.field_145850_b);
                }
                if (i == Items.field_151072_bj) {
                    entity = (EntityLiving)new EntityBlaze(this.field_145850_b);
                }
                if (i == Items.field_151043_k) {
                    entity = (EntityLiving)new EntityPigZombie(this.field_145850_b);
                }
                if (i == Items.field_151073_bk) {
                    entity = (EntityLiving)new EntityGhast(this.field_145850_b);
                }
                if (i == Item.func_150898_a(Blocks.field_150475_bE)) {
                    entity = (EntityLiving)new EntityVillager(this.field_145850_b);
                }
                if (entity != null) {
                    this.setItem(ItemStack.field_190927_a);
                }
            }
            if (entity != null) {
                entity.func_70107_b(this.field_174879_c.func_177958_n() + 0.5, (double)(this.field_174879_c.func_177956_o() + 1), this.field_174879_c.func_177952_p() + 0.5);
                if (entity instanceof EntityAgeable) {
                    ((EntityAgeable)entity).func_70873_a(-24000);
                }
                entity.func_180482_a(this.field_145850_b.func_175649_E(this.func_174877_v()), (IEntityLivingData)null);
                this.field_145850_b.func_72838_d((Entity)entity);
                entity.func_70656_aK();
            }
        }
    }
    
    private List<EntityItem> getItemsAround() {
        final BlockPos source = this.field_174879_c;
        final float range = 1.0f;
        return this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    public int getRotation() {
        return this.rot;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public void setItem(final ItemStack item) {
        this.item = item;
        this.isDirty = true;
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        final NBTTagCompound nbtItem = nbttagcompound.func_74775_l("Item");
        this.item = new ItemStack(nbtItem);
        this.rot = nbttagcompound.func_74762_e("Rot");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbttagcompound) {
        super.func_189515_b(nbttagcompound);
        final NBTTagCompound nbtItem = new NBTTagCompound();
        if (!this.item.func_190926_b()) {
            this.item.func_77955_b(nbtItem);
        }
        nbttagcompound.func_74782_a("Item", (NBTBase)nbtItem);
        nbttagcompound.func_74768_a("Rot", this.rot);
        return nbttagcompound;
    }
    
    static {
        TileCocoonDesire.items = new Item[] { Items.field_185161_cS, Item.func_150898_a(Blocks.field_150402_ci), Item.func_150898_a(Blocks.field_150325_L), Items.field_151116_aA, Items.field_151103_aS, Items.field_151078_bh, Items.field_151014_N, Items.field_151008_G, Items.field_185163_cU, Items.field_151081_bc, Items.field_151080_bb, Items.field_151015_O, Items.field_151079_bi, Items.field_151016_H, Items.field_151043_k, Items.field_151072_bj, Items.field_151073_bk, Item.func_150898_a(Blocks.field_150475_bE) };
    }
}
