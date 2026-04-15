// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import net.minecraft.init.Enchantments;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Arrays;
import de.teamlapen.lib.lib.util.ItemStackUtil;
import net.minecraft.init.Items;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.util.FluidLib;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;

public class AlchemicalCauldronRecipe implements IAlchemicalCauldronRecipe
{
    private static final ISkill[] EMPTY_SKILLS;
    @Nonnull
    private final ItemStack output;
    @Nonnull
    private final ItemStack ingredient;
    private final FluidStack fluidStack;
    private final ItemStack fluidItem;
    @Nullable
    private ISkill[] skills;
    private int reqLevel;
    private int cookingTime;
    private float experience;
    @Nonnull
    private ItemStack descriptiveStack;
    
    AlchemicalCauldronRecipe(@Nonnull final ItemStack output, final ItemStack liquid, @Nonnull final ItemStack ingredient) {
        this.skills = null;
        this.reqLevel = 0;
        this.cookingTime = 400;
        this.experience = 0.2f;
        this.descriptiveStack = ItemStack.field_190927_a;
        if (FluidLib.hasFluidItemCap(liquid)) {
            final IFluidHandler handler = FluidLib.getFluidItemCap(liquid);
            final FluidStack stack = handler.drain(Integer.MAX_VALUE, false);
            if (stack != null) {
                VampirismMod.log.d("AlchemicalCauldron", "Replaced %s liquid item with %s fluid stack", liquid, stack);
                this.fluidStack = stack;
                this.fluidItem = ItemStack.field_190927_a;
                this.descriptiveStack = liquid;
            }
            else {
                VampirismMod.log.d("AlchemicalCauldron", "Could not extract fluid from fluid container item %s", liquid);
                this.fluidStack = null;
                this.fluidItem = liquid;
            }
        }
        else {
            this.fluidItem = liquid;
            this.fluidStack = null;
        }
        this.ingredient = ingredient;
        if (output.func_190926_b()) {
            throw new IllegalArgumentException("AlchemicalCauldron: Output cannot be empty (" + liquid + "," + ingredient + ")");
        }
        this.output = output;
    }
    
    AlchemicalCauldronRecipe(@Nonnull final ItemStack output, final FluidStack fluidStack, @Nonnull final ItemStack ingredient) {
        this.skills = null;
        this.reqLevel = 0;
        this.cookingTime = 400;
        this.experience = 0.2f;
        this.descriptiveStack = ItemStack.field_190927_a;
        this.fluidStack = fluidStack;
        this.fluidItem = ItemStack.field_190927_a;
        this.ingredient = ingredient;
        if (output.func_190926_b()) {
            throw new IllegalArgumentException("AlchemicalCauldron: Output cannot be empty (" + fluidStack + "," + ingredient + ")");
        }
        this.output = output;
    }
    
    @Override
    public boolean areSameIngredients(final IAlchemicalCauldronRecipe recipe) {
        if (recipe instanceof AlchemicalCauldronRecipe) {
            final AlchemicalCauldronRecipe r2 = (AlchemicalCauldronRecipe)recipe;
            if (ItemStack.func_77989_b(r2.fluidItem, this.fluidItem) && ItemStack.func_77989_b(r2.ingredient, this.ingredient) && FluidLib.areFluidStacksEqual(r2.fluidStack, this.fluidStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean canBeCooked(final int level, final ISkillHandler<IHunterPlayer> skillHandler) {
        if (level < this.reqLevel) {
            return false;
        }
        if (this.skills == null) {
            return true;
        }
        for (final ISkill s : this.skills) {
            if (!skillHandler.isSkillEnabled(s)) {
                return false;
            }
        }
        return true;
    }
    
    @SafeVarargs
    @Override
    public final IAlchemicalCauldronRecipe configure(final int ticks, final float exp, final int reqLevel, @Nullable final ISkill... reqSkills) {
        return this.setCookingTime(ticks).setExperience(exp).setRequirements(reqLevel, reqSkills);
    }
    
    @Override
    public int getCookingTime() {
        return this.cookingTime;
    }
    
    @Nonnull
    @Override
    public ItemStack getDescriptiveFluidStack() {
        if (!this.descriptiveStack.func_190926_b()) {
            return this.descriptiveStack;
        }
        if (!this.fluidItem.func_190926_b()) {
            return this.fluidItem;
        }
        this.addFluidStackDescription(this.descriptiveStack = new ItemStack(Items.field_151133_ar), this.fluidStack);
        return this.descriptiveStack;
    }
    
    @Override
    public float getExperience() {
        return this.experience;
    }
    
    @Nonnull
    @Override
    public ItemStack getIngredient() {
        return this.ingredient;
    }
    
    @Nonnull
    @Override
    public ItemStack getOutput() {
        return this.output;
    }
    
    @Override
    public int getRequiredLevel() {
        return this.reqLevel;
    }
    
    @Nonnull
    @Override
    public ISkill[] getRequiredSkills() {
        return (this.skills == null) ? AlchemicalCauldronRecipe.EMPTY_SKILLS : this.skills;
    }
    
    @Nullable
    @Override
    public FluidStack isValidFluidItem(@Nonnull final ItemStack stack) {
        if (this.fluidStack == null) {
            return null;
        }
        if (!FluidLib.hasFluidItemCap(stack)) {
            return null;
        }
        final IFluidHandler handler = FluidLib.getFluidItemCap(stack);
        final FluidStack drained = handler.drain(this.fluidStack, false);
        if (drained == null || !drained.isFluidStackIdentical(this.fluidStack)) {
            return null;
        }
        return this.fluidStack.copy();
    }
    
    @Nullable
    @Override
    public FluidStack isValidFluidStack(final FluidStack stack) {
        return (this.fluidStack != null && stack != null && stack.containsFluid(this.fluidStack)) ? this.fluidStack.copy() : null;
    }
    
    @Override
    public boolean isValidLiquidItem(@Nonnull final ItemStack stack) {
        return !this.fluidItem.func_190926_b() && !stack.func_190926_b() && ItemStackUtil.doesStackContain(stack, this.fluidItem);
    }
    
    @Override
    public IAlchemicalCauldronRecipe setCookingTime(final int ticks) {
        this.cookingTime = ticks;
        return this;
    }
    
    @Override
    public IAlchemicalCauldronRecipe setExperience(final float exp) {
        this.experience = exp;
        return this;
    }
    
    @Override
    public IAlchemicalCauldronRecipe setRequirements(final int reqLevel, @Nullable final ISkill... reqSkills) {
        this.reqLevel = reqLevel;
        this.skills = reqSkills;
        return this;
    }
    
    @Override
    public String toString() {
        return "AlchemicalCauldronRecipe{cookingTime=" + this.cookingTime + ", skills=" + Arrays.toString(this.skills) + ", output=" + this.output + ", ingredient=" + this.ingredient + ", reqLevel=" + this.reqLevel + ", experience=" + this.experience + ", fluidStack=" + this.fluidStack + ", fluidItem=" + this.fluidItem + '}';
    }
    
    private void addFluidStackDescription(final ItemStack stack, final FluidStack fluidStack) {
        NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            nbt = new NBTTagCompound();
        }
        final NBTTagCompound display = nbt.func_150297_b("display", 10) ? nbt.func_74775_l("display") : new NBTTagCompound();
        final NBTTagList lore = nbt.func_150297_b("Lore", 0) ? nbt.func_150295_c("Lore", 9) : new NBTTagList();
        lore.func_74742_a((NBTBase)new NBTTagString(UtilLib.translate("text.vampirism.liquid_container")));
        display.func_74782_a("Lore", (NBTBase)lore);
        nbt.func_74782_a("display", (NBTBase)display);
        stack.func_77982_d(nbt);
        stack.func_77966_a(Enchantments.field_185307_s, 1);
        stack.func_151001_c(fluidStack.getLocalizedName() + ": " + fluidStack.amount + "mB");
    }
    
    static {
        EMPTY_SKILLS = new ISkill[0];
    }
}
