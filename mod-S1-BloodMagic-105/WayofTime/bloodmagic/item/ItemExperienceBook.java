// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.init.SoundEvents;
import WayofTime.bloodmagic.util.BMLog;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemExperienceBook extends Item implements IVariantProvider
{
    public ItemExperienceBook() {
        this.func_77655_b("bloodmagic.experienceTome");
        this.func_77625_d(1);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.experienceTome", new Object[0]));
        if (!stack.func_77942_o()) {
            return;
        }
        final double storedExp = getStoredExperience(stack);
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.experienceTome.exp", (int)storedExp));
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.experienceTome.expLevel", getLevelForExperience(storedExp)));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            if (player.func_70093_af()) {
                this.absorbOneLevelExpFromPlayer(stack, player);
            }
            else {
                this.giveOneLevelExpToPlayer(stack, player);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=experiencetome");
    }
    
    public void giveOneLevelExpToPlayer(final ItemStack stack, final EntityPlayer player) {
        final float progress = player.field_71106_cc;
        final int expToNext = getExperienceForNextLevel(player.field_71068_ca);
        final int neededExp = (int)Math.ceil((1.0f - progress) * expToNext);
        final float containedExp = (float)getStoredExperience(stack);
        BMLog.DEBUG.info("Needed: " + neededExp + ", contained: " + containedExp + ", exp to next: " + expToNext, new Object[0]);
        if (containedExp >= neededExp) {
            setStoredExperience(stack, containedExp - neededExp);
            addPlayerXP(player, neededExp);
            if (player.field_71068_ca % 5 == 0) {
                final float f = (player.field_71068_ca > 30) ? 1.0f : (player.field_71068_ca / 30.0f);
                player.func_130014_f_().func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187802_ec, player.func_184176_by(), f * 0.75f, 1.0f);
            }
        }
        else {
            setStoredExperience(stack, 0.0);
            addPlayerXP(player, (int)containedExp);
        }
    }
    
    public void absorbOneLevelExpFromPlayer(final ItemStack stack, final EntityPlayer player) {
        final float progress = player.field_71106_cc;
        if (progress > 0.0f) {
            final int expDeduction = (int)getExperienceAcquiredToNext(player);
            if (expDeduction > 0) {
                addPlayerXP(player, -expDeduction);
                addExperience(stack, expDeduction);
            }
        }
        else if (progress == 0.0f && player.field_71068_ca > 0) {
            final int expDeduction = getExperienceForNextLevel(player.field_71068_ca - 1);
            addPlayerXP(player, -expDeduction);
            addExperience(stack, expDeduction);
        }
    }
    
    public static int getPlayerXP(final EntityPlayer player) {
        return (int)(getExperienceForLevel(player.field_71068_ca) + player.field_71106_cc * player.func_71050_bK());
    }
    
    public static void addPlayerXP(final EntityPlayer player, final int amount) {
        final int experience = Math.max(0, getPlayerXP(player) + amount);
        player.field_71067_cb = experience;
        player.field_71068_ca = getLevelForExperience(experience);
        final int expForLevel = getExperienceForLevel(player.field_71068_ca);
        player.field_71106_cc = (experience - expForLevel) / (float)player.func_71050_bK();
    }
    
    public static void setStoredExperience(final ItemStack stack, final double exp) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("experience", exp);
    }
    
    public static double getStoredExperience(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("experience");
    }
    
    public static void addExperience(final ItemStack stack, final double exp) {
        setStoredExperience(stack, getStoredExperience(stack) + exp);
    }
    
    public static int getExperienceForNextLevel(final int currentLevel) {
        if (currentLevel < 16) {
            return 2 * currentLevel + 7;
        }
        if (currentLevel < 31) {
            return 5 * currentLevel - 38;
        }
        return 9 * currentLevel - 158;
    }
    
    public static int getExperienceForLevel(final int level) {
        if (level >= 21863) {
            return Integer.MAX_VALUE;
        }
        if (level == 0) {
            return 0;
        }
        int res = 0;
        for (int i = 0; i < level; ++i) {
            res += getExperienceForNextLevel(i);
        }
        return res;
    }
    
    public static double getExperienceAcquiredToNext(final EntityPlayer player) {
        return player.field_71106_cc * player.func_71050_bK();
    }
    
    public static int getLevelForExperience(final double exp) {
        if (exp <= 352.0) {
            return (int)Math.floor(solveParabola(1.0, 6.0, -exp));
        }
        if (exp <= 1507.0) {
            return (int)Math.floor(solveParabola(2.5, -40.5, 360.0 - exp));
        }
        return (int)Math.floor(solveParabola(4.5, -162.5, 2220.0 - exp));
    }
    
    public static double solveParabola(final double a, final double b, final double c) {
        return (-b + Math.sqrt(b * b - 4.0 * a * c)) / (2.0 * a);
    }
}
