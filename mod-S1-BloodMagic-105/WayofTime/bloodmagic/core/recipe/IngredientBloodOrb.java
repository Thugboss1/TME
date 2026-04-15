// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.recipe;

import WayofTime.bloodmagic.orb.IBloodOrb;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Comparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.client.util.RecipeItemHelper;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import javax.annotation.Nonnull;
import java.util.List;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import WayofTime.bloodmagic.orb.BloodOrb;
import net.minecraft.item.crafting.Ingredient;

public class IngredientBloodOrb extends Ingredient
{
    private final BloodOrb orb;
    private NonNullList<ItemStack> orbs;
    private IntList itemIds;
    private ItemStack[] items;
    
    public IngredientBloodOrb(final BloodOrb orb) {
        super(new ItemStack[0]);
        this.itemIds = null;
        this.orb = orb;
        final List<ItemStack> orbGet = OrbRegistry.getOrbsDownToTier(orb.getTier());
        this.orbs = (NonNullList<ItemStack>)NonNullList.func_191197_a(orbGet.size(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < orbGet.size(); ++i) {
            this.orbs.set(i, (Object)orbGet.get(i));
        }
    }
    
    @Nonnull
    public ItemStack[] func_193365_a() {
        if (this.items == null) {
            this.items = (ItemStack[])this.orbs.toArray((Object[])new ItemStack[0]);
        }
        return this.items;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public IntList func_194139_b() {
        if (this.itemIds == null || this.itemIds.size() != this.orbs.size()) {
            this.itemIds = (IntList)new IntArrayList(this.orbs.size());
            for (final ItemStack itemstack : this.orbs) {
                this.itemIds.add(RecipeItemHelper.func_194113_b(itemstack));
            }
            this.itemIds.sort((Comparator)IntComparators.NATURAL_COMPARATOR);
        }
        return this.itemIds;
    }
    
    public boolean apply(@Nullable final ItemStack input) {
        if (input == null || input.func_190926_b()) {
            return false;
        }
        if (!input.func_77942_o()) {
            return false;
        }
        if (!(input.func_77973_b() instanceof IBloodOrb)) {
            return false;
        }
        final BloodOrb orb = ((IBloodOrb)input.func_77973_b()).getOrb(input);
        return orb != null && orb.getTier() >= this.orb.getTier();
    }
    
    protected void invalidate() {
        this.itemIds = null;
    }
}
