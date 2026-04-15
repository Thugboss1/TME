// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidUtil;
import blusunrize.immersiveengineering.common.crafting.IngredientFluidStack;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.item.crafting.Ingredient;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraft.item.ItemStack;

public class IngredientStack
{
    public ItemStack stack;
    public List<ItemStack> stackList;
    public String oreName;
    public FluidStack fluid;
    public int inputSize;
    public boolean useNBT;
    
    public IngredientStack(final ItemStack stack) {
        this.stack = ItemStack.field_190927_a;
        this.inputSize = 1;
        this.stack = stack;
        this.inputSize = stack.func_190916_E();
    }
    
    public IngredientStack(final String oreName, final int inputSize) {
        this.stack = ItemStack.field_190927_a;
        this.inputSize = 1;
        this.oreName = oreName;
        this.inputSize = inputSize;
    }
    
    public IngredientStack(final String oreName) {
        this(oreName, 1);
    }
    
    public IngredientStack(final List<ItemStack> stackList, final int inputSize) {
        this.stack = ItemStack.field_190927_a;
        this.inputSize = 1;
        this.stackList = stackList;
        this.inputSize = inputSize;
    }
    
    public IngredientStack(final List<ItemStack> stackList) {
        this(stackList, 1);
    }
    
    public IngredientStack(final FluidStack fluid) {
        this.stack = ItemStack.field_190927_a;
        this.inputSize = 1;
        this.fluid = fluid;
    }
    
    public IngredientStack(final IngredientStack ingr) {
        this.stack = ItemStack.field_190927_a;
        this.inputSize = 1;
        this.stack = ingr.stack;
        this.stackList = ingr.stackList;
        this.oreName = ingr.oreName;
        this.fluid = ingr.fluid;
        this.inputSize = ingr.inputSize;
        this.useNBT = ingr.useNBT;
    }
    
    public IngredientStack setUseNBT(final boolean useNBT) {
        this.useNBT = useNBT;
        return this;
    }
    
    public boolean matches(final Object input) {
        if (input == null) {
            return false;
        }
        if (input instanceof IngredientStack) {
            return this.equals(input) && this.inputSize <= ((IngredientStack)input).inputSize;
        }
        if (input instanceof ItemStack) {
            return this.matchesItemStack((ItemStack)input);
        }
        if (input instanceof ItemStack[]) {
            for (final ItemStack iStack : (ItemStack[])input) {
                if (this.matchesItemStack(iStack)) {
                    return true;
                }
            }
        }
        else if (input instanceof List) {
            for (final Object io : (List)input) {
                if (this.matches(io)) {
                    return true;
                }
            }
        }
        else if (input instanceof String) {
            if (this.oreName != null) {
                return this.oreName.equals(input);
            }
            return ApiUtils.compareToOreName(this.stack, (String)input);
        }
        return false;
    }
    
    public IngredientStack copyWithSize(final int size) {
        final IngredientStack is = new IngredientStack(this);
        is.inputSize = size;
        return is;
    }
    
    public IngredientStack copyWithMultipliedSize(final double multiplier) {
        return this.copyWithSize((int)Math.floor(this.inputSize * multiplier));
    }
    
    public List<ItemStack> getStackList() {
        if (this.stackList != null) {
            return this.stackList;
        }
        if (this.oreName != null) {
            return (List<ItemStack>)OreDictionary.getOres(this.oreName);
        }
        if (this.fluid != null && ForgeModContainer.getInstance().universalBucket != null) {
            return Collections.singletonList(UniversalBucket.getFilledBucket(ForgeModContainer.getInstance().universalBucket, this.fluid.getFluid()));
        }
        return Collections.singletonList(this.stack);
    }
    
    public List<ItemStack> getSizedStackList() {
        List<ItemStack> list;
        if (this.oreName != null) {
            list = new ArrayList<ItemStack>();
            for (final ItemStack stack : OreDictionary.getOres(this.oreName)) {
                list.add(ApiUtils.copyStackWithAmount(stack, this.inputSize));
            }
        }
        else if (this.fluid != null && ForgeModContainer.getInstance().universalBucket != null) {
            list = Collections.singletonList(UniversalBucket.getFilledBucket(ForgeModContainer.getInstance().universalBucket, this.fluid.getFluid()));
        }
        else if (this.stackList != null) {
            list = this.stackList;
        }
        else {
            list = Collections.singletonList(ApiUtils.copyStackWithAmount(this.stack, this.inputSize));
        }
        return list;
    }
    
    public ItemStack getRandomizedExampleStack(final long rand) {
        ItemStack ret = this.stack;
        if (ret.func_190926_b() && this.stackList != null && this.stackList.size() > 0) {
            ret = this.stackList.get((int)(rand / 20L) % this.stackList.size());
        }
        if (ret.func_190926_b() && this.oreName != null) {
            final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(this.oreName);
            if (ores != null && ores.size() > 0) {
                ret = ores.get((int)(rand / 20L) % ores.size());
            }
        }
        if (ret.func_190926_b() && this.fluid != null && ForgeModContainer.getInstance().universalBucket != null) {
            ret = UniversalBucket.getFilledBucket(ForgeModContainer.getInstance().universalBucket, this.fluid.getFluid());
        }
        return ret;
    }
    
    public ItemStack getExampleStack() {
        ItemStack ret = this.stack;
        if (ret.func_190926_b() && this.stackList != null && this.stackList.size() > 0) {
            ret = this.stackList.get(0);
        }
        if (ret.func_190926_b() && this.oreName != null) {
            final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(this.oreName);
            if (ores != null && ores.size() > 0) {
                ret = ores.get(0);
            }
        }
        if (ret.func_190926_b() && this.fluid != null && ForgeModContainer.getInstance().universalBucket != null) {
            ret = UniversalBucket.getFilledBucket(ForgeModContainer.getInstance().universalBucket, this.fluid.getFluid());
        }
        return ret;
    }
    
    public Ingredient toRecipeIngredient() {
        Ingredient ret = (this.stack != null) ? Ingredient.func_193369_a(new ItemStack[] { this.stack }) : null;
        if (ret == null && this.stackList != null && this.stackList.size() > 0) {
            ret = ApiUtils.createIngredientFromList(this.stackList);
        }
        if (ret == null && this.oreName != null) {
            ret = (Ingredient)new OreIngredient(this.oreName);
        }
        if (ret == null && this.fluid != null && ForgeModContainer.getInstance().universalBucket != null) {
            ret = new IngredientFluidStack(this.fluid);
        }
        return ret;
    }
    
    public boolean matchesItemStack(final ItemStack input) {
        if (input.func_190926_b()) {
            return false;
        }
        if (this.fluid != null) {
            final FluidStack fs = FluidUtil.getFluidContained(input);
            if (fs != null && fs.containsFluid(this.fluid)) {
                return true;
            }
        }
        if (this.oreName != null) {
            return ApiUtils.compareToOreName(input, this.oreName) && this.inputSize <= input.func_190916_E();
        }
        if (this.stackList != null) {
            for (final ItemStack iStack : this.stackList) {
                if (OreDictionary.itemMatches(iStack, input, false) && this.inputSize <= input.func_190916_E()) {
                    return true;
                }
            }
        }
        return OreDictionary.itemMatches(this.stack, input, false) && this.inputSize <= input.func_190916_E() && (!this.useNBT || (this.stack.func_77942_o() == input.func_77942_o() && ((!this.stack.func_77942_o() && !input.func_77942_o()) || this.stack.func_77978_p().equals((Object)input.func_77978_p()))));
    }
    
    public boolean matchesItemStackIgnoringSize(final ItemStack input) {
        if (input.func_190926_b()) {
            return false;
        }
        if (this.fluid != null) {
            final FluidStack fs = FluidUtil.getFluidContained(input);
            if (fs != null && fs.containsFluid(this.fluid)) {
                return true;
            }
        }
        if (this.oreName != null) {
            return ApiUtils.compareToOreName(input, this.oreName);
        }
        if (this.stackList != null) {
            for (final ItemStack iStack : this.stackList) {
                if (OreDictionary.itemMatches(iStack, input, false)) {
                    return true;
                }
            }
        }
        return OreDictionary.itemMatches(this.stack, input, false) && (!this.useNBT || (this.stack.func_77942_o() == input.func_77942_o() && ((!this.stack.func_77942_o() && !input.func_77942_o()) || this.stack.func_77978_p().equals((Object)input.func_77978_p()))));
    }
    
    @Override
    public boolean equals(final Object object) {
        if (!(object instanceof IngredientStack)) {
            return false;
        }
        final IngredientStack otherIngredient = (IngredientStack)object;
        if (this.fluid != null && otherIngredient.fluid != null) {
            return this.fluid.equals((Object)otherIngredient.fluid);
        }
        if (this.oreName != null && otherIngredient.oreName != null) {
            return this.oreName.equals(otherIngredient.oreName);
        }
        if (this.stackList != null && otherIngredient.stackList != null) {
            for (final ItemStack iStack : this.stackList) {
                for (final ItemStack iStack2 : otherIngredient.stackList) {
                    if (OreDictionary.itemMatches(iStack, iStack2, false)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (!this.stack.func_190926_b() && !otherIngredient.stack.func_190926_b()) {
            final ItemStack otherStack = otherIngredient.stack;
            return OreDictionary.itemMatches(this.stack, otherStack, false) && (!this.useNBT || (this.stack.func_77942_o() == otherStack.func_77942_o() && ((!this.stack.func_77942_o() && !otherStack.func_77942_o()) || this.stack.func_77978_p().equals((Object)otherStack.func_77978_p()))));
        }
        return false;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.fluid != null) {
            nbt.func_74778_a("fluid", FluidRegistry.getFluidName(this.fluid));
            nbt.func_74768_a("fluidAmount", this.fluid.amount);
            nbt.func_74768_a("nbtType", 3);
        }
        else if (this.oreName != null) {
            nbt.func_74778_a("oreName", this.oreName);
            nbt.func_74768_a("nbtType", 2);
        }
        else if (this.stackList != null) {
            final NBTTagList list = new NBTTagList();
            for (final ItemStack stack : this.stackList) {
                if (!stack.func_190926_b()) {
                    list.func_74742_a((NBTBase)stack.func_77955_b(new NBTTagCompound()));
                }
            }
            nbt.func_74782_a("stackList", (NBTBase)list);
            nbt.func_74768_a("nbtType", 1);
        }
        else {
            nbt.func_74782_a("stack", (NBTBase)this.stack.func_77955_b(new NBTTagCompound()));
            nbt.func_74768_a("nbtType", 0);
            nbt.func_74757_a("useNBT", this.useNBT);
        }
        nbt.func_74768_a("inputSize", this.inputSize);
        return nbt;
    }
    
    public static IngredientStack readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("nbtType")) {
            switch (nbt.func_74762_e("nbtType")) {
                case 0: {
                    final ItemStack stack = new ItemStack(nbt.func_74775_l("stack"));
                    stack.func_190920_e(nbt.func_74762_e("inputSize"));
                    final IngredientStack ingr = new IngredientStack(stack);
                    ingr.useNBT = nbt.func_74767_n("useNBT");
                    return ingr;
                }
                case 1: {
                    final NBTTagList list = nbt.func_150295_c("stackList", 10);
                    final List<ItemStack> stackList = new ArrayList<ItemStack>();
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        stackList.add(new ItemStack(list.func_150305_b(i)));
                    }
                    return new IngredientStack(stackList, nbt.func_74762_e("inputSize"));
                }
                case 2: {
                    return new IngredientStack(nbt.func_74779_i("oreName"), nbt.func_74762_e("inputSize"));
                }
                case 3: {
                    final FluidStack fs = new FluidStack(FluidRegistry.getFluid(nbt.func_74779_i("fluid")), nbt.func_74762_e("fluidAmount"));
                    return new IngredientStack(fs);
                }
            }
        }
        return null;
    }
}
