// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.tile;

import java.util.List;
import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.common.block.tile.TileMod;

public class TileQuantumManaBuffer extends TileMod implements IManaReceiver, ISparkAttachable, ITickable
{
    private static final BlockPos[] POOL_LOCATIONS;
    private static final BlockPos[] POOL_LOCATIONS2;
    private static final String TAG_MANA = "mana";
    private static final String TAG_MANA_CAP = "manaCap";
    int mana;
    public int manaCap;
    
    public TileQuantumManaBuffer() {
        this.manaCap = 1024000000;
    }
    
    public boolean canRecieveManaFromBursts() {
        return true;
    }
    
    public boolean isFull() {
        return this.mana >= this.manaCap;
    }
    
    public int getMaxMana() {
        return this.manaCap;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(this.getMaxMana(), this.mana + mana);
    }
    
    public static int calculateComparatorLevel(final int mana, final int max) {
        int val = (int)(mana / (double)max * 15.0);
        if (mana > 0) {
            val = Math.max(val, 1);
        }
        return val;
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public void func_73660_a() {
        final int speed = 5000;
        for (final BlockPos o : TileQuantumManaBuffer.POOL_LOCATIONS) {
            if (this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o)) instanceof TilePool) {
                final TilePool p = (TilePool)this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o));
                final int manaToGet = Math.min(speed, p.getCurrentMana());
                final int space = Math.max(0, this.getMaxMana() - this.getCurrentMana());
                final int current = Math.min(space, manaToGet);
                p.recieveMana(-current);
                this.recieveMana(current);
            }
            else if (this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o)) instanceof TileManaBuffer) {
                final TileManaBuffer p2 = (TileManaBuffer)this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o));
                final int manaToGet = Math.min(speed, p2.getCurrentMana());
                final int space = Math.max(0, this.getMaxMana() - this.getCurrentMana());
                final int current = Math.min(space, manaToGet);
                p2.recieveMana(-current);
                this.recieveMana(current);
            }
            else if (this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o)) instanceof TileQuantumManaBuffer) {
                final TileQuantumManaBuffer p3 = (TileQuantumManaBuffer)this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o));
                final int manaToGet = Math.min(speed, p3.getCurrentMana());
                final int space = Math.max(0, this.getMaxMana() - this.getCurrentMana());
                final int current = Math.min(space, manaToGet);
                p3.recieveMana(-current);
                this.recieveMana(current);
            }
        }
        for (final BlockPos o : TileQuantumManaBuffer.POOL_LOCATIONS2) {
            if (this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o)) instanceof TilePool) {
                final TilePool p = (TilePool)this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(0, 1, 0));
                final int manaToGet = Math.min(speed, this.getCurrentMana());
                final int space = Math.max(0, p.manaCap - p.getCurrentMana());
                final int current = Math.min(space, manaToGet);
                p.recieveMana(current);
                this.recieveMana(-current);
            }
            else if (this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o)) instanceof TileManaBuffer) {
                final TileManaBuffer p2 = (TileManaBuffer)this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o));
                final int manaToGet = Math.min(speed, this.getCurrentMana());
                final int space = Math.max(0, p2.manaCap - p2.getCurrentMana());
                final int current = Math.min(space, manaToGet);
                p2.recieveMana(current);
                this.recieveMana(-current);
            }
            else if (this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o)) instanceof TileQuantumManaBuffer) {
                final TileQuantumManaBuffer p3 = (TileQuantumManaBuffer)this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)o));
                final int manaToGet = Math.min(speed, this.getCurrentMana());
                final int space = Math.max(0, p3.manaCap - p3.getCurrentMana());
                final int current = Math.min(space, manaToGet);
                p3.recieveMana(current);
                this.recieveMana(-current);
            }
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound cmp) {
        super.func_189515_b(cmp);
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74768_a("manaCap", this.getMaxMana());
        return cmp;
    }
    
    public void func_145839_a(final NBTTagCompound cmp) {
        super.func_145839_a(cmp);
        this.mana = cmp.func_74762_e("mana");
        this.manaCap = cmp.func_74762_e("manaCap");
    }
    
    public boolean areIncomingTranfersDone() {
        return false;
    }
    
    public void attachSpark(final ISparkEntity arg0) {
    }
    
    public boolean canAttachSpark(final ItemStack arg0) {
        return true;
    }
    
    public ISparkEntity getAttachedSpark() {
        final List sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    public int getAvailableSpaceForMana() {
        final int space = Math.max(0, this.getMaxMana() - this.getCurrentMana());
        if (space > 0) {
            return space;
        }
        return 0;
    }
    
    static {
        POOL_LOCATIONS = new BlockPos[] { new BlockPos(1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 0), new BlockPos(0, 0, -1), new BlockPos(0, -1, 0) };
        POOL_LOCATIONS2 = new BlockPos[] { new BlockPos(0, 1, 0) };
    }
}
