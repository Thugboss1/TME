// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemCraftingMaterial extends ItemForestry
{
    private final String[] definition;
    
    public ItemCraftingMaterial() {
        this.definition = new String[] { "pulsating_dust", "pulsating_mesh", "silk_wisp", "woven_silk", "dissipation_charge", "ice_shard", "scented_paneling", "camouflaged_paneling" };
        this.func_77656_e(0);
        this.func_77627_a(true);
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77952_i() >= this.definition.length || stack.func_77952_i() < 0) {
            return "item.forestry.unknown";
        }
        return super.func_77667_c(stack) + "." + this.definition[stack.func_77952_i()];
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < this.definition.length; ++i) {
            manager.registerItemModel(item, i, this.definition[i]);
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.definition.length; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public ItemStack getPulsatingDust() {
        return new ItemStack((Item)this, 1, 0);
    }
    
    public ItemStack getPulsatingMesh() {
        return new ItemStack((Item)this, 1, 1);
    }
    
    public ItemStack getSilkWisp() {
        return new ItemStack((Item)this, 1, 2);
    }
    
    public ItemStack getWovenSilk() {
        return new ItemStack((Item)this, 1, 3);
    }
    
    public ItemStack getDissipationCharge() {
        return new ItemStack((Item)this, 1, 4);
    }
    
    public ItemStack getIceShard(final int amount) {
        return new ItemStack((Item)this, amount, 5);
    }
    
    public ItemStack getScentedPaneling() {
        return new ItemStack((Item)this, 1, 6);
    }
    
    public ItemStack getCamouflagedPaneling() {
        return this.getCamouflagedPaneling(1);
    }
    
    public ItemStack getCamouflagedPaneling(final int stackSize) {
        return new ItemStack((Item)this, stackSize, 7);
    }
}
