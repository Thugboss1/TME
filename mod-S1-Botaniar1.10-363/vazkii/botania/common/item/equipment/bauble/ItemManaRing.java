// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.util.math.MathHelper;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaTooltipDisplay;
import vazkii.botania.api.mana.IManaItem;

public class ItemManaRing extends ItemBauble implements IManaItem, IManaTooltipDisplay
{
    protected static final int MAX_MANA = 500000;
    private static final String TAG_MANA = "mana";
    
    public ItemManaRing() {
        this("manaRing");
    }
    
    public ItemManaRing(final String name) {
        super(name);
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.RING;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            stacks.add((Object)new ItemStack((Item)this));
            final ItemStack full = new ItemStack((Item)this);
            setMana(full, this.getMaxMana(full));
            stacks.add((Object)full);
        }
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public static void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", mana);
    }
    
    @Override
    public int getMana(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    @Override
    public int getMaxMana(final ItemStack stack) {
        return 500000;
    }
    
    @Override
    public void addMana(final ItemStack stack, final int mana) {
        setMana(stack, Math.min(this.getMana(stack) + mana, this.getMaxMana(stack)));
    }
    
    @Override
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    @Override
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return true;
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
    public float getManaFractionForDisplay(final ItemStack stack) {
        return this.getMana(stack) / (float)this.getMaxMana(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getManaFractionForDisplay(stack);
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return MathHelper.func_181758_c(this.getManaFractionForDisplay(stack) / 3.0f, 1.0f, 1.0f);
    }
}
