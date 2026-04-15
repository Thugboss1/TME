// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.recipes;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.NonNullList;
import scala.runtime.NonLocalReturnControl;
import net.bdew.gendustry.power.ItemPowered;
import scala.Function1;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.runtime.IntRef;
import scala.runtime.ObjectRef;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.config.Tuning$;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class ChargeRecipe$ extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public static final ChargeRecipe$ MODULE$;
    private int redstoneValue;
    private volatile boolean bitmap$0;
    
    static {
        new ChargeRecipe$();
    }
    
    private int redstoneValue$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.redstoneValue = Tuning$.MODULE$.getSection("Power").getSection("RedstoneCharging").getInt("RedstoneValue");
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.redstoneValue;
        }
    }
    
    public int redstoneValue() {
        return this.bitmap$0 ? this.redstoneValue : this.redstoneValue$lzycompute();
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        return !this.func_77572_b(inv).func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final Object o = new Object();
        ItemStack itemStack;
        try {
            final ObjectRef tool = ObjectRef.create((Object)ItemStack.field_190927_a);
            final IntRef redstone = IntRef.create(0);
            RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), inv.func_174922_i()).foreach$mVc$sp((Function1)new ChargeRecipe$$anonfun$getCraftingResult.ChargeRecipe$$anonfun$getCraftingResult$1(inv, tool, redstone, o));
            if (((ItemStack)tool.elem).func_190926_b() || redstone.elem == 0) {
                return ItemStack.field_190927_a;
            }
            final ItemPowered item = (ItemPowered)((ItemStack)tool.elem).func_77973_b();
            final int charge = item.getCharge((ItemStack)tool.elem);
            itemStack = ((item.maxCharge() - charge >= redstone.elem * this.redstoneValue()) ? item.stackWithCharge(charge + redstone.elem * this.redstoneValue()) : ItemStack.field_190927_a);
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            itemStack = (ItemStack)nonLocalReturnControl.value();
        }
        return itemStack;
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
    
    private ChargeRecipe$() {
        (MODULE$ = this).setRegistryName(new ResourceLocation("gendustry", "charging"));
    }
}
