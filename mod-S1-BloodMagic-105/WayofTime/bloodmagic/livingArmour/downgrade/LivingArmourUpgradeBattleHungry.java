// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeBattleHungry extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final float[] exhaustionAdded;
    public static final int[] delay;
    public int timer;
    
    public LivingArmourUpgradeBattleHungry(final int level) {
        super(level);
        this.timer = 0;
    }
    
    public void resetTimer() {
        this.timer = LivingArmourUpgradeBattleHungry.delay[this.level];
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (this.timer > 0) {
            --this.timer;
            return;
        }
        if (player.field_70173_aa % 20 == 0) {
            player.func_71020_j(LivingArmourUpgradeBattleHungry.exhaustionAdded[this.level]);
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.battleHunger";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeBattleHungry.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("timer", this.timer);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.timer = tag.func_74762_e("timer");
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeBattleHungry.tooltipBase + "battleHunger";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -10, -20, -35, -50, -75 };
        exhaustionAdded = new float[] { 0.02f, 0.04f, 0.06f, 0.08f, 0.1f };
        delay = new int[] { 600, 600, 600, 500, 400 };
    }
}
