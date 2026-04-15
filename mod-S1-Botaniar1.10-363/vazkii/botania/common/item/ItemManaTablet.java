// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.util.math.MathHelper;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.mana.IManaTooltipDisplay;
import vazkii.botania.api.mana.ICreativeManaProvider;
import vazkii.botania.api.mana.IManaItem;

public class ItemManaTablet extends ItemMod implements IManaItem, ICreativeManaProvider, IManaTooltipDisplay
{
    public static final int MAX_MANA = 500000;
    private static final String TAG_MANA = "mana";
    private static final String TAG_CREATIVE = "creative";
    private static final String TAG_ONE_USE = "oneUse";
    
    public ItemManaTablet() {
        super("manaTablet");
        this.func_77625_d(1);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            stacks.add((Object)new ItemStack((Item)this));
            final ItemStack fullPower = new ItemStack((Item)this);
            setMana(fullPower, 500000);
            stacks.add((Object)fullPower);
            final ItemStack creative = new ItemStack((Item)this);
            setMana(creative, 500000);
            setStackCreative(creative);
            stacks.add((Object)creative);
        }
    }
    
    public int getDamage(final ItemStack stack) {
        if (super.getDamage(stack) != 0) {
            super.setDamage(stack, 0);
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        if (isStackCreative(par1ItemStack)) {
            stacks.add(I18n.func_135052_a("botaniamisc.creative", new Object[0]));
        }
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public static void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", mana);
    }
    
    public static void setStackCreative(final ItemStack stack) {
        ItemNBTHelper.setBoolean(stack, "creative", true);
    }
    
    public static boolean isStackCreative(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "creative", false);
    }
    
    @Override
    public int getMana(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    @Override
    public int getMaxMana(final ItemStack stack) {
        return isStackCreative(stack) ? 501000 : 500000;
    }
    
    @Override
    public void addMana(final ItemStack stack, final int mana) {
        if (!isStackCreative(stack)) {
            setMana(stack, Math.min(this.getMana(stack) + mana, 500000));
        }
    }
    
    @Override
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return !ItemNBTHelper.getBoolean(stack, "oneUse", false);
    }
    
    @Override
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return !this.isCreative(stack);
    }
    
    @Override
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    @Override
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return true;
    }
    
    @Override
    public boolean isNoExport(final ItemStack stack) {
        return false;
    }
    
    @Override
    public boolean isCreative(final ItemStack stack) {
        return isStackCreative(stack);
    }
    
    @Override
    public float getManaFractionForDisplay(final ItemStack stack) {
        return this.getMana(stack) / (float)this.getMaxMana(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return !isStackCreative(stack);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getManaFractionForDisplay(stack);
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return MathHelper.func_181758_c(this.getManaFractionForDisplay(stack) / 3.0f, 1.0f, 1.0f);
    }
}
