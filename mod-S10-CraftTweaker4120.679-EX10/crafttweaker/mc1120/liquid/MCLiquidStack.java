// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.liquid;

import java.util.Objects;
import crafttweaker.api.item.IItemTransformer;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.item.Item;
import net.minecraftforge.common.ForgeHooks;
import crafttweaker.mc1120.item.MCItemStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraft.item.ItemBucket;
import crafttweaker.api.player.IPlayer;
import java.util.Iterator;
import crafttweaker.api.item.IItemCondition;
import crafttweaker.api.item.IngredientOr;
import crafttweaker.api.item.IIngredient;
import java.util.Collections;
import net.minecraft.util.text.translation.LanguageMap;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.fluids.FluidUtil;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.api.data.IData;
import crafttweaker.api.item.IItemTransformerNew;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.api.liquid.ILiquidStack;

public class MCLiquidStack implements ILiquidStack
{
    private final FluidStack stack;
    private final IItemTransformerNew transformerNew;
    private IData tag;
    
    public MCLiquidStack(final FluidStack stack) {
        this(stack, null, null);
    }
    
    private MCLiquidStack(final FluidStack stack, final IData tag, final IItemTransformerNew transformerNew) {
        this.stack = stack;
        this.tag = tag;
        this.transformerNew = transformerNew;
    }
    
    @Override
    public ILiquidDefinition getDefinition() {
        return new MCLiquidDefinition(this.stack.getFluid());
    }
    
    @Override
    public String getName() {
        return this.stack.getFluid().getName();
    }
    
    @Override
    public String getDisplayName() {
        return this.stack.getFluid().getLocalizedName(this.stack);
    }
    
    @Override
    public int getAmount() {
        return this.stack.amount;
    }
    
    @Override
    public IData getTag() {
        if (this.tag == null) {
            if (this.stack.tag == null) {
                return null;
            }
            this.tag = NBTConverter.from((NBTBase)this.stack.tag, true);
        }
        return this.tag;
    }
    
    @Override
    public ILiquidStack withTag(final IData data) {
        final FluidStack result = new FluidStack(this.stack.getFluid(), this.stack.amount);
        result.tag = (NBTTagCompound)NBTConverter.from(data);
        return new MCLiquidStack(result, data.immutable(), this.transformerNew);
    }
    
    @Override
    public ILiquidStack withAmount(final int amount) {
        final FluidStack result = new FluidStack(this.stack.getFluid(), amount);
        result.tag = this.stack.tag;
        return new MCLiquidStack(result, this.tag, this.transformerNew);
    }
    
    @Override
    public int getLuminosity() {
        return this.stack.getFluid().getLuminosity(this.stack);
    }
    
    @Override
    public int getDensity() {
        return this.stack.getFluid().getDensity(this.stack);
    }
    
    @Override
    public int getTemperature() {
        return this.stack.getFluid().getTemperature(this.stack);
    }
    
    @Override
    public int getViscosity() {
        return this.stack.getFluid().getViscosity(this.stack);
    }
    
    @Override
    public boolean isGaseous() {
        return this.stack.getFluid().isGaseous(this.stack);
    }
    
    @Override
    public Object getInternal() {
        return this.stack;
    }
    
    @Override
    public String getMark() {
        return null;
    }
    
    @Override
    public List<IItemStack> getItems() {
        final IItemStack stack = CraftTweakerMC.getIItemStack(FluidUtil.getFilledBucket(this.stack.copy()));
        if (stack != null) {
            final String name = LanguageMap.field_74817_a.func_74803_a("crafttweaker.any_liquid_container", new Object[] { this.stack.getLocalizedName(), this.getAmount() });
            return Collections.singletonList(stack.withDisplayName(name));
        }
        return Collections.emptyList();
    }
    
    @Override
    public IItemStack[] getItemArray() {
        return this.getItems().toArray(new IItemStack[0]);
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        return (List<ILiquidStack>)Collections.singletonList(this);
    }
    
    @Override
    public IIngredient amount(final int amount) {
        return this.withAmount(amount);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new MCLiquidStack(this.stack, this.tag, transformer);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        throw new UnsupportedOperationException("Liquid stack can't have conditions");
    }
    
    @Override
    public IIngredient marked(final String mark) {
        throw new UnsupportedOperationException("Liquid stack can't be marked");
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        final FluidStack fluidStack = FluidUtil.getFluidContained(CraftTweakerMC.getItemStack(item));
        return fluidStack != null && this.matches(CraftTweakerMC.getILiquidStack(fluidStack));
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        return this.matches(item);
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return liquid != null && this.getDefinition().equals(liquid.getDefinition()) && this.getAmount() <= liquid.getAmount();
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        if (ingredient == null) {
            return false;
        }
        for (final ILiquidStack liquid : ingredient.getLiquids()) {
            if (!this.matches(liquid)) {
                return false;
            }
        }
        return !ingredient.getLiquids().isEmpty();
    }
    
    @Override
    public IItemStack applyTransform(final IItemStack item, final IPlayer byPlayer) {
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(final IItemStack item) {
        if (this.transformerNew != null) {
            return this.transformerNew.transform(item);
        }
        final ItemStack itemStack = CraftTweakerMC.getItemStack(item);
        final Item item2 = itemStack.func_77973_b();
        if (item2 instanceof ItemBucket || item2 instanceof UniversalBucket || item2 == Items.field_151117_aB || item2 == Items.field_151131_as || item2 == Items.field_151129_at || item2 == ForgeModContainer.getInstance().universalBucket) {
            return new MCItemStack(new ItemStack(Items.field_151133_ar, 1));
        }
        final IFluidHandlerItem fluidHandler = FluidUtil.getFluidHandler(itemStack);
        if (fluidHandler == null) {
            return CraftTweakerMC.getIItemStack(ForgeHooks.getContainerItem(itemStack));
        }
        fluidHandler.drain(this.stack.copy(), true);
        return MCItemStack.createNonCopy(itemStack);
    }
    
    @Override
    public boolean hasNewTransformers() {
        return true;
    }
    
    @Override
    public boolean hasTransformers() {
        return false;
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        throw new UnsupportedOperationException("Liquid stack can't have transformers");
    }
    
    @Override
    public String toString() {
        return "<liquid:" + this.getName() + ">";
    }
    
    @Override
    public String toCommandString() {
        return this.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCLiquidStack that = (MCLiquidStack)o;
        return Objects.equals(this.stack, that.stack) && Objects.equals(this.tag, that.tag);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stack, this.tag);
    }
}
