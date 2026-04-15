// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.recipes;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.NonNullList;
import scala.runtime.NonLocalReturnControl;
import scala.Function1;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.Seq$;
import scala.collection.Seq;
import scala.runtime.ObjectRef;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class GeneRecipe$ extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public static final GeneRecipe$ MODULE$;
    
    static {
        new GeneRecipe$();
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        return !this.func_77572_b(inv).func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final Object o = new Object();
        try {
            final ObjectRef template = ObjectRef.create((Object)ItemStack.field_190927_a);
            final ObjectRef samples = ObjectRef.create((Object)Seq$.MODULE$.empty());
            RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), inv.func_174922_i()).foreach$mVc$sp((Function1)new GeneRecipe$$anonfun$getCraftingResult.GeneRecipe$$anonfun$getCraftingResult$1(inv, template, samples, o));
            if (((Seq)samples.elem).isEmpty() || ((ItemStack)template.elem).func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            final ItemStack out = ((ItemStack)template.elem).func_77946_l();
            ((Seq)samples.elem).foreach((Function1)new GeneRecipe$$anonfun$getCraftingResult.GeneRecipe$$anonfun$getCraftingResult$2(out, o));
            return out;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() == o) {
                return (ItemStack)nonLocalReturnControl.value();
            }
            throw nonLocalReturnControl;
        }
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width > 1 || height > 1;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    private GeneRecipe$() {
        (MODULE$ = this).setRegistryName(new ResourceLocation("gendustry", "gene"));
    }
}
