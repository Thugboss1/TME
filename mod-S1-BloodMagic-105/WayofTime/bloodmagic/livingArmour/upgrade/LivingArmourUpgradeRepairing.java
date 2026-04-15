// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeRepairing extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] repairDelay;
    int maxRepair;
    int delay;
    
    public LivingArmourUpgradeRepairing(final int level) {
        super(level);
        this.maxRepair = 1;
        this.delay = 0;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (this.delay <= 0) {
            this.delay = LivingArmourUpgradeRepairing.repairDelay[this.level];
            final EntityEquipmentSlot randomSlot = EntityEquipmentSlot.values()[2 + world.field_73012_v.nextInt(4)];
            final ItemStack repairStack = player.func_184582_a(randomSlot);
            if (!repairStack.func_190926_b() && repairStack.func_77984_f() && repairStack.func_77951_h()) {
                final int toRepair = Math.min(this.maxRepair, repairStack.func_77952_i());
                if (toRepair > 0) {
                    repairStack.func_77964_b(repairStack.func_77952_i() - toRepair);
                }
            }
        }
        else {
            --this.delay;
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.repair";
    }
    
    @Override
    public int getMaxTier() {
        return 1;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeRepairing.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("repairingDelay", this.delay);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.delay = tag.func_74762_e("repairingDelay");
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeRepairing.tooltipBase + "repair";
    }
    
    static {
        costs = new int[] { 15 };
        repairDelay = new int[] { 200 };
    }
}
