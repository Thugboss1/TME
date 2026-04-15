// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import java.util.HashMap;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;

public class MetalPressPackingRecipe extends MetalPressRecipe
{
    private final int gridSize;
    private final int totalAmount;
    private final int baseEnergy;
    private HashMap<ComparableItemStack, PackedDelegate> cache;
    
    public MetalPressPackingRecipe(final ComparableItemStack mold, final int energy, final int gridSize) {
        super(ItemStack.field_190927_a, ItemStack.field_190927_a, mold, energy);
        this.cache = new HashMap<ComparableItemStack, PackedDelegate>();
        this.gridSize = gridSize;
        this.totalAmount = gridSize * gridSize;
        this.baseEnergy = energy;
        MetalPressRecipe.deserializers.put("packing" + this.totalAmount, nbt -> {
            final ComparableItemStack comp = ComparableItemStack.readFromNBT(nbt.func_74775_l("mapKey"));
            if (this.cache.containsKey(comp)) {
                return (MetalPressRecipe)this.cache.get(comp);
            }
            else {
                new PackedDelegate(comp, new ItemStack(nbt.func_74775_l("output")), IngredientStack.readFromNBT(nbt.func_74775_l("input")), ComparableItemStack.readFromNBT(nbt.func_74775_l("mold")), nbt.func_74762_e("energy"));
                final PackedDelegate packedDelegate;
                final PackedDelegate delegate = packedDelegate;
                this.cache.put(comp, delegate);
                return delegate;
            }
        });
    }
    
    @Override
    public boolean listInJEI() {
        return false;
    }
    
    @Override
    public boolean matches(final ItemStack mold, final ItemStack input) {
        return input.func_190916_E() >= this.totalAmount && this.getOutputCached(input) != null;
    }
    
    @Override
    public MetalPressRecipe getActualRecipe(final ItemStack mold, final ItemStack input) {
        return this.getOutputCached(input);
    }
    
    private PackedDelegate getOutputCached(final ItemStack input) {
        final ComparableItemStack comp = new ComparableItemStack(input, true, false);
        if (this.cache.containsKey(comp)) {
            return this.cache.get(comp);
        }
        comp.copy();
        final ItemStack out = getPackedOutput(this.gridSize, this.totalAmount, input);
        if (out.func_190926_b()) {
            this.cache.put(comp, null);
            return null;
        }
        final PackedDelegate delegate = new PackedDelegate(comp, out, Utils.copyStackWithAmount(input, this.totalAmount), this.mold, this.baseEnergy);
        this.cache.put(comp, delegate);
        return delegate;
    }
    
    public static ItemStack getPackedOutput(final int gridSize, final int totalAmount, final ItemStack stack) {
        final InventoryCrafting invC = Utils.InventoryCraftingFalse.createFilledCraftingInventory(gridSize, gridSize, (NonNullList<ItemStack>)NonNullList.func_191197_a(totalAmount, (Object)stack.func_77946_l()));
        final IRecipe recipe = Utils.findRecipe(invC, FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_());
        if (recipe != null) {
            return recipe.func_77572_b(invC);
        }
        return ItemStack.field_190927_a;
    }
    
    public static class PackedDelegate extends MetalPressRecipe
    {
        private final ComparableItemStack mapKey;
        
        public PackedDelegate(final ComparableItemStack mapKey, final ItemStack output, final Object input, final ComparableItemStack mold, final int energy) {
            super(output, input, mold, energy);
            this.mapKey = mapKey;
        }
        
        @Override
        public boolean listInJEI() {
            return false;
        }
        
        @Override
        public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
            nbt.func_74778_a("type", "packing" + this.input.inputSize);
            nbt.func_74782_a("mapKey", (NBTBase)this.mapKey.writeToNBT(new NBTTagCompound()));
            nbt.func_74782_a("output", (NBTBase)this.output.func_77955_b(new NBTTagCompound()));
            nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
            nbt.func_74782_a("mold", (NBTBase)this.mold.writeToNBT(new NBTTagCompound()));
            nbt.func_74768_a("energy", (int)(this.getTotalProcessEnergy() / PackedDelegate.energyModifier));
            return nbt;
        }
    }
}
