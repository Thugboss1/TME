// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.crafting;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.aspects.AspectList;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public class ShapelessArcaneRecipe extends ShapelessOreRecipe implements IArcaneRecipe
{
    private String research;
    private int vis;
    private AspectList crystals;
    
    public ShapelessArcaneRecipe(final ResourceLocation group, final String res, final int vis, final AspectList crystals, final Block result, final Object... recipe) {
        this(group, res, vis, crystals, new ItemStack(result), recipe);
    }
    
    public ShapelessArcaneRecipe(final ResourceLocation group, final String res, final int vis, final AspectList crystals, final Item result, final Object... recipe) {
        this(group, res, vis, crystals, new ItemStack(result), recipe);
    }
    
    public ShapelessArcaneRecipe(final ResourceLocation group, final String res, final int vis, final AspectList crystals, final NonNullList<Ingredient> input, @Nonnull final ItemStack result) {
        super(group, (NonNullList)input, result);
        this.research = res;
        this.vis = vis;
        this.crystals = crystals;
    }
    
    public ShapelessArcaneRecipe(final ResourceLocation group, final String res, final int vis, final AspectList crystals, final ItemStack result, final Object[] recipe) {
        super(group, result, recipe);
        this.research = res;
        this.vis = vis;
        this.crystals = crystals;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        if (!(var1 instanceof IArcaneWorkbench)) {
            return ItemStack.field_190927_a;
        }
        return super.func_77572_b(var1);
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        final InventoryCrafting dummy = new InventoryCrafting((Container)new ContainerDummy(), 3, 3);
        for (int a = 0; a < 9; ++a) {
            dummy.func_70299_a(a, inv.func_70301_a(a));
        }
        if (this.crystals != null && inv.func_70302_i_() >= 15) {
            for (final Aspect aspect : this.crystals.getAspects()) {
                final ItemStack cs = ThaumcraftApiHelper.makeCrystal(aspect, this.crystals.getAmount(aspect));
                boolean b = false;
                for (int i = 0; i < 6; ++i) {
                    final ItemStack itemstack1 = inv.func_70301_a(9 + i);
                    if (itemstack1 != null && itemstack1.func_77973_b() == ItemsTC.crystalEssence && itemstack1.func_190916_E() >= cs.func_190916_E() && ItemStack.func_77970_a(cs, itemstack1)) {
                        b = true;
                    }
                }
                if (!b) {
                    return false;
                }
            }
        }
        return inv instanceof IArcaneWorkbench && super.func_77569_a(dummy, world);
    }
    
    public int getVis() {
        return this.vis;
    }
    
    public String getResearch() {
        return this.research;
    }
    
    public AspectList getCrystals() {
        return this.crystals;
    }
}
