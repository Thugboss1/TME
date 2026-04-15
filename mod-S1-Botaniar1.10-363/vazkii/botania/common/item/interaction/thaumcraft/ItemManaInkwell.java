// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.interaction.thaumcraft;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Optional;
import thaumcraft.api.items.IScribeTools;
import vazkii.botania.api.mana.IManaItem;
import vazkii.botania.common.item.ItemMod;

@Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.items.IScribeTools")
public class ItemManaInkwell extends ItemMod implements IManaItem, IScribeTools
{
    private static final int COST_PER_USE = 50;
    private static final int USES = 150;
    protected static final int MAX_MANA = 7500;
    private static final String TAG_MANA = "mana";
    
    public ItemManaInkwell() {
        super("manaInkwell");
        this.func_77656_e(150);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this, 1, 150));
            final ItemStack full = new ItemStack((Item)this);
            setMana(full, 7500);
            list.add((Object)full);
        }
    }
    
    public int getDamage(final ItemStack stack) {
        final float mana = (float)this.getMana(stack);
        return 150 - (int)(mana / this.getMaxMana(stack) * 150.0f);
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
        final int currentDamage = stack.func_77952_i();
        if (damage > currentDamage) {
            final int cost = (damage - currentDamage) * 50;
            final int mana = this.getMana(stack);
            if (mana >= cost) {
                this.addMana(stack, -cost);
                return;
            }
        }
        super.setDamage(stack, damage);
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
        return 7500;
    }
    
    @Override
    public void addMana(final ItemStack stack, final int mana) {
        setMana(stack, Math.min(this.getMana(stack) + mana, this.getMaxMana(stack)));
        stack.func_77964_b(this.getDamage(stack));
    }
    
    @Override
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return true;
    }
    
    @Override
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return false;
    }
    
    @Override
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    @Override
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return false;
    }
    
    @Override
    public boolean isNoExport(final ItemStack stack) {
        return true;
    }
}
