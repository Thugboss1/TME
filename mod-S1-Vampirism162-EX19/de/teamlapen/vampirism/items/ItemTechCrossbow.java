// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.init.Enchantments;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemTechCrossbow extends ItemSimpleCrossbow
{
    public static final int MAX_ARROW_COUNT = 12;
    
    private static int getArrowsLeft(@Nonnull final ItemStack bowStack) {
        final NBTTagCompound nbt = bowStack.func_77978_p();
        if (nbt == null || !nbt.func_74764_b("arrows")) {
            return 0;
        }
        return nbt.func_74762_e("arrows");
    }
    
    private static ItemStack setArrowsLeft(@Nonnull final ItemStack bowStack, final int arrows) {
        final int i = Math.max(-1, Math.min(12, arrows));
        final NBTTagCompound nbt = bowStack.func_77942_o() ? bowStack.func_77978_p() : new NBTTagCompound();
        nbt.func_74768_a("arrows", i);
        bowStack.func_77982_d(nbt);
        return bowStack;
    }
    
    private static boolean reduceArrowCount(@Nonnull final ItemStack bowStack, final Random rnd) {
        final NBTTagCompound nbt = bowStack.func_77978_p();
        if (nbt == null || !nbt.func_74764_b("arrows")) {
            return false;
        }
        final int count = nbt.func_74762_e("arrows");
        if (count == -1) {
            return true;
        }
        if (count == 0) {
            return false;
        }
        final int frugal = VampirismItemCrossbow.isCrossbowFrugal(bowStack);
        if (frugal > 0 && rnd.nextInt(Math.max(2, 4 - frugal)) == 0) {
            return true;
        }
        nbt.func_74768_a("arrows", count - 1);
        bowStack.func_77982_d(nbt);
        return true;
    }
    
    public static ItemStack getLoadedItemStack(final ItemTechCrossbow crossbow) {
        return setArrowsLeft(new ItemStack((Item)crossbow, 1), 12);
    }
    
    public static ItemStack getUnLoadedItemStack(final ItemTechCrossbow crossbow) {
        return setArrowsLeft(new ItemStack((Item)crossbow, 1), 0);
    }
    
    public ItemTechCrossbow(final String regName, final float speed, final int cooldown, final int maxDamage) {
        super(regName, speed, cooldown, maxDamage);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final int arrows = getArrowsLeft(stack);
        if (arrows == -1) {
            tooltip.add(TextFormatting.DARK_GRAY + UtilLib.translate(Enchantments.field_185312_x.func_77320_a()));
        }
        else if (arrows == 0) {
            tooltip.add(TextFormatting.DARK_GRAY + UtilLib.translate("text.vampirism.crossbow.not_loaded"));
        }
        else {
            tooltip.add(TextFormatting.DARK_GRAY + UtilLib.translateFormatted("text.vampirism.crossbow.loaded_arrow_count", arrows));
        }
    }
    
    @Nullable
    @Override
    public ISkill getRequiredSkill(@Nonnull final ItemStack stack) {
        return HunterSkills.tech_weapons;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)setArrowsLeft(new ItemStack((Item)this), 0));
            items.add((Object)setArrowsLeft(new ItemStack((Item)this), 12));
        }
    }
    
    @Nonnull
    @Override
    protected ItemStack findAmmo(final EntityPlayer player, final ItemStack bowStack) {
        final boolean arrow = reduceArrowCount(bowStack, player.func_70681_au());
        if (!arrow) {
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
                if (!itemstack.func_190926_b() && this.isArrowPackage(itemstack)) {
                    setArrowsLeft(bowStack, 12);
                    if (!player.field_71075_bZ.field_75098_d) {
                        player.field_71071_by.func_70298_a(i, 1);
                    }
                    player.func_184811_cZ().func_185145_a(bowStack.func_77973_b(), this.getReloadCooldown(player, bowStack));
                }
            }
            return ItemStack.field_190927_a;
        }
        return new ItemStack((Item)ModItems.crossbow_arrow);
    }
    
    @Override
    protected float getArrowVelocity() {
        return 1.7f;
    }
    
    @Override
    protected int getCooldown(final EntityPlayer player, final ItemStack stack) {
        return 2;
    }
    
    @Override
    protected boolean isCrossbowInfinite(final ItemStack stack, final EntityPlayer player) {
        return false;
    }
    
    @Override
    protected boolean shouldConsumeArrow(final Random rnd, final ItemStack arrowStack, final boolean playerCreative, final boolean bowInfinite, final int frugal) {
        return false;
    }
    
    private int getReloadCooldown(final EntityPlayer player, final ItemStack bowStack) {
        return 100;
    }
    
    private boolean isArrowPackage(@Nonnull final ItemStack stack) {
        return ModItems.tech_crossbow_ammo_package.equals(stack.func_77973_b());
    }
}
