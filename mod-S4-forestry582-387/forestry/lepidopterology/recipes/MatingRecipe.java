// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.recipes;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import forestry.api.lepidopterology.IButterfly;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import forestry.api.genetics.ISpeciesType;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.ButterflyManager;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;

public class MatingRecipe implements IRecipe
{
    private final ItemStack unknown;
    @Nullable
    private ItemStack cached;
    
    public MatingRecipe() {
        this.unknown = ButterflyManager.butterflyRoot.getMemberStack(ButterflyManager.butterflyRoot.getIndividualTemplates().get(0), EnumFlutterType.BUTTERFLY);
    }
    
    public boolean func_77569_a(final InventoryCrafting crafting, final World world) {
        boolean mated = true;
        int butterflies = 0;
        int sera = 0;
        for (int i = 0; i < crafting.func_70302_i_(); ++i) {
            if (ButterflyManager.butterflyRoot.isMember(crafting.func_70301_a(i), EnumFlutterType.BUTTERFLY)) {
                ++butterflies;
                mated = ButterflyManager.butterflyRoot.isMated(crafting.func_70301_a(i));
                this.cached = crafting.func_70301_a(i);
            }
            else if (ButterflyManager.butterflyRoot.isMember(crafting.func_70301_a(i), EnumFlutterType.SERUM)) {
                ++sera;
            }
        }
        return !mated && butterflies == 1 && sera == 1;
    }
    
    public ItemStack func_77571_b() {
        if (this.cached != null) {
            return this.cached;
        }
        return this.unknown;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting crafting) {
        IButterfly butterfly = null;
        IButterfly serum = null;
        for (int i = 0; i < crafting.func_70302_i_(); ++i) {
            if (ButterflyManager.butterflyRoot.isMember(crafting.func_70301_a(i), EnumFlutterType.BUTTERFLY)) {
                butterfly = ButterflyManager.butterflyRoot.getMember(crafting.func_70301_a(i));
            }
            else if (ButterflyManager.butterflyRoot.isMember(crafting.func_70301_a(i), EnumFlutterType.SERUM)) {
                serum = ButterflyManager.butterflyRoot.getMember(crafting.func_70301_a(i));
            }
        }
        if (butterfly == null || serum == null) {
            return ItemStack.field_190927_a;
        }
        final IButterfly mated = butterfly.copy();
        mated.mate(serum);
        return ButterflyManager.butterflyRoot.getMemberStack(mated, EnumFlutterType.BUTTERFLY);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> aitemstack = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack itemstack = inv.func_70301_a(i);
            aitemstack.set(i, (Object)ForgeHooks.getContainerItem(itemstack));
        }
        return aitemstack;
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        throw new IllegalStateException();
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return new ResourceLocation("forestry", "butterflyMating");
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
}
