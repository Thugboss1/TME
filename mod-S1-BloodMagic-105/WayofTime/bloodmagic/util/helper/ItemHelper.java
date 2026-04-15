// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmourHandler;
import WayofTime.bloodmagic.iface.IUpgradeTrainer;
import WayofTime.bloodmagic.item.ItemUpgradeTome;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.iface.IItemLPContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.altar.IBloodAltar;

public class ItemHelper
{
    public static class LPContainer
    {
        public static boolean tryAndFillAltar(final IBloodAltar altar, final ItemStack itemStack, final World world, final BlockPos altarPos) {
            if (itemStack.func_77973_b() instanceof IItemLPContainer && !altar.isActive()) {
                final IItemLPContainer fillable = (IItemLPContainer)itemStack.func_77973_b();
                int amount = fillable.getStoredLP(itemStack);
                if (amount > 0) {
                    final int filledAmount = altar.fillMainTank(amount);
                    amount -= filledAmount;
                    fillable.setStoredLP(itemStack, amount);
                    world.func_184138_a(altarPos, world.func_180495_p(altarPos), world.func_180495_p(altarPos), 3);
                    return true;
                }
            }
            return false;
        }
        
        public static boolean addLPToItem(ItemStack stack, int toAdd, final int maxCapacity) {
            if (stack.func_77973_b() instanceof IItemLPContainer) {
                final IItemLPContainer fillable = (IItemLPContainer)stack.func_77973_b();
                stack = NBTHelper.checkNBT(stack);
                if (toAdd < 0) {
                    toAdd = 0;
                }
                if (toAdd > maxCapacity) {
                    toAdd = maxCapacity;
                }
                fillable.setStoredLP(stack, Math.min(fillable.getStoredLP(stack) + toAdd, maxCapacity));
                return true;
            }
            return false;
        }
    }
    
    public static class LivingUpgrades
    {
        public static LivingArmourUpgrade getUpgrade(final ItemStack stack) {
            if (stack.func_77973_b() instanceof ItemUpgradeTome || stack.func_77973_b() instanceof IUpgradeTrainer) {
                final String key = getKey(stack);
                final int level = getLevel(stack);
                return LivingArmourHandler.generateUpgradeFromKey(key, level);
            }
            return null;
        }
        
        public static void setUpgrade(final ItemStack stack, final LivingArmourUpgrade upgrade) {
            if (stack.func_77973_b() instanceof ItemUpgradeTome || stack.func_77973_b() instanceof IUpgradeTrainer) {
                setKey(stack, upgrade.getUniqueIdentifier());
                setLevel(stack, upgrade.getUpgradeLevel());
            }
        }
        
        public static void setKey(final ItemStack stack, final String key) {
            if (stack.func_77973_b() instanceof ItemUpgradeTome || stack.func_77973_b() instanceof IUpgradeTrainer) {
                NBTHelper.checkNBT(stack);
                final NBTTagCompound tag = stack.func_77978_p();
                tag.func_74778_a("key", key);
            }
        }
        
        public static String getKey(final ItemStack stack) {
            if (stack.func_77973_b() instanceof ItemUpgradeTome || stack.func_77973_b() instanceof IUpgradeTrainer) {
                NBTHelper.checkNBT(stack);
                final NBTTagCompound tag = stack.func_77978_p();
                return tag.func_74779_i("key");
            }
            return "";
        }
        
        public static void setLevel(final ItemStack stack, final int level) {
            if (stack.func_77973_b() instanceof ItemUpgradeTome || stack.func_77973_b() instanceof IUpgradeTrainer) {
                NBTHelper.checkNBT(stack);
                final NBTTagCompound tag = stack.func_77978_p();
                tag.func_74768_a("level", level);
            }
        }
        
        public static int getLevel(final ItemStack stack) {
            if (stack.func_77973_b() instanceof ItemUpgradeTome || stack.func_77973_b() instanceof IUpgradeTrainer) {
                NBTHelper.checkNBT(stack);
                final NBTTagCompound tag = stack.func_77978_p();
                return tag.func_74762_e("level");
            }
            return 0;
        }
    }
}
