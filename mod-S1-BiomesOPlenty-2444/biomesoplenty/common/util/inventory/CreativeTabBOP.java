// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.inventory;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.init.Items;
import net.minecraft.entity.EntityList;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.NonNullList;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabBOP extends CreativeTabs
{
    public static final CreativeTabs instance;
    
    private CreativeTabBOP(final int index, final String label) {
        super(index, label);
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(BOPItems.earth);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_78018_a(final NonNullList<ItemStack> itemList) {
        super.func_78018_a((NonNullList)itemList);
        for (final Fluid bucketFluid : FluidRegistry.getBucketFluids()) {
            if (bucketFluid.getBlock() != null && bucketFluid.getBlock().getRegistryName().func_110624_b().equals("biomesoplenty")) {
                final ItemStack itemstack = UniversalBucket.getFilledBucket(ForgeModContainer.getInstance().universalBucket, bucketFluid);
                itemList.add((Object)itemstack);
            }
        }
        for (final EntityList.EntityEggInfo eggInfo : EntityList.field_75627_a.values()) {
            if (eggInfo.field_75613_a.func_110624_b().equals("biomesoplenty")) {
                final ItemStack itemstack = new ItemStack(Items.field_151063_bx, 1);
                ItemMonsterPlacer.func_185078_a(itemstack, eggInfo.field_75613_a);
                itemList.add((Object)itemstack);
            }
        }
    }
    
    static {
        instance = new CreativeTabBOP(CreativeTabs.getNextID(), "tabBiomesOPlenty");
    }
}
