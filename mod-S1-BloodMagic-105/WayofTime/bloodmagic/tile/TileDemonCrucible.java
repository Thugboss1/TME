// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.soul.IDiscreteDemonWill;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.soul.IDemonWillGem;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.HashMap;
import net.minecraft.inventory.ISidedInventory;
import WayofTime.bloodmagic.soul.IDemonWillConduit;
import net.minecraft.util.ITickable;

public class TileDemonCrucible extends TileInventory implements ITickable, IDemonWillConduit, ISidedInventory
{
    public final int maxWill = 100;
    public final double gemDrainRate = 10.0;
    public HashMap<EnumDemonWillType, Double> willMap;
    public int internalCounter;
    
    public TileDemonCrucible() {
        super(1, "demonCrucible");
        this.willMap = new HashMap<EnumDemonWillType, Double>();
        this.internalCounter = 0;
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        ++this.internalCounter;
        if (this.func_145831_w().func_175640_z(this.func_174877_v())) {
            final ItemStack stack = this.func_70301_a(0);
            if (stack.func_77973_b() instanceof IDemonWillGem) {
                final IDemonWillGem gemItem = (IDemonWillGem)stack.func_77973_b();
                for (final EnumDemonWillType type : EnumDemonWillType.values()) {
                    if (this.willMap.containsKey(type)) {
                        final double current = this.willMap.get(type);
                        double fillAmount = Math.min(10.0, current);
                        if (fillAmount > 0.0) {
                            fillAmount = gemItem.fillWill(type, stack, fillAmount, true);
                            if (this.willMap.get(type) - fillAmount <= 0.0) {
                                this.willMap.remove(type);
                            }
                            else {
                                this.willMap.put(type, this.willMap.get(type) - fillAmount);
                            }
                        }
                    }
                }
            }
        }
        else {
            final ItemStack stack = this.func_70301_a(0);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IDemonWillGem) {
                    final IDemonWillGem gemItem = (IDemonWillGem)stack.func_77973_b();
                    for (final EnumDemonWillType type : EnumDemonWillType.values()) {
                        final double currentAmount = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, type);
                        final double drainAmount = Math.min(100.0 - currentAmount, 10.0);
                        double filled = WorldDemonWillHandler.fillWillToMaximum(this.func_145831_w(), this.field_174879_c, type, drainAmount, 100.0, false);
                        filled = gemItem.drainWill(type, stack, filled, false);
                        if (filled > 0.0) {
                            filled = gemItem.drainWill(type, stack, filled, true);
                            WorldDemonWillHandler.fillWillToMaximum(this.func_145831_w(), this.field_174879_c, type, filled, 100.0, true);
                        }
                    }
                }
                else if (stack.func_77973_b() instanceof IDiscreteDemonWill) {
                    final IDiscreteDemonWill willItem = (IDiscreteDemonWill)stack.func_77973_b();
                    final EnumDemonWillType type2 = willItem.getType(stack);
                    final double currentAmount2 = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, type2);
                    final double needed = 100.0 - currentAmount2;
                    final double discreteAmount = willItem.getDiscretization(stack);
                    if (needed >= discreteAmount) {
                        final double filled2 = willItem.drainWill(stack, discreteAmount);
                        if (filled2 > 0.0) {
                            WorldDemonWillHandler.fillWillToMaximum(this.func_145831_w(), this.field_174879_c, type2, filled2, 100.0, true);
                            if (stack.func_190916_E() <= 0) {
                                this.func_70299_a(0, ItemStack.field_190927_a);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.willMap.clear();
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            final double amount = tag.func_74769_h("EnumWill" + type.func_176610_l());
            if (amount > 0.0) {
                this.willMap.put(type, amount);
            }
        }
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        for (final Map.Entry<EnumDemonWillType, Double> entry : this.willMap.entrySet()) {
            tag.func_74780_a("EnumWill" + entry.getKey().func_176610_l(), (double)entry.getValue());
        }
        return tag;
    }
    
    public int getWeight() {
        return 10;
    }
    
    public double fillDemonWill(final EnumDemonWillType type, final double amount, final boolean doFill) {
        if (amount <= 0.0) {
            return 0.0;
        }
        if (!this.canFill(type)) {
            return 0.0;
        }
        if (!doFill) {
            if (!this.willMap.containsKey(type)) {
                return Math.min(100.0, amount);
            }
            return Math.min(100.0 - this.willMap.get(type), amount);
        }
        else {
            if (!this.willMap.containsKey(type)) {
                final double max = Math.min(100.0, amount);
                this.willMap.put(type, max);
                return max;
            }
            final double current = this.willMap.get(type);
            double filled = 100.0 - current;
            if (amount < filled) {
                this.willMap.put(type, current + amount);
                filled = amount;
            }
            else {
                this.willMap.put(type, 100.0);
            }
            return filled;
        }
    }
    
    public double drainDemonWill(final EnumDemonWillType type, final double amount, final boolean doDrain) {
        if (!this.willMap.containsKey(type)) {
            return 0.0;
        }
        double drained = amount;
        double current = this.willMap.get(type);
        if (current < drained) {
            drained = current;
        }
        if (doDrain) {
            current -= drained;
            if (current <= 0.0) {
                this.willMap.remove(type);
            }
            else {
                this.willMap.put(type, current);
            }
        }
        return drained;
    }
    
    public boolean canFill(final EnumDemonWillType type) {
        return true;
    }
    
    public boolean canDrain(final EnumDemonWillType type) {
        return true;
    }
    
    public double getCurrentWill(final EnumDemonWillType type) {
        return this.willMap.containsKey(type) ? this.willMap.get(type) : 0.0;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return new int[] { 0 };
    }
    
    public boolean func_180462_a(final int index, final ItemStack stack, final EnumFacing direction) {
        return !stack.func_190926_b() && ((ItemStack)this.inventory.get(0)).func_190926_b() && (stack.func_77973_b() instanceof IDemonWillGem || stack.func_77973_b() instanceof IDiscreteDemonWill);
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return true;
    }
}
