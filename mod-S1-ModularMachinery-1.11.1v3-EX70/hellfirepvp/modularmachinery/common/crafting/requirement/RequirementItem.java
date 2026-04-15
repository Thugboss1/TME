// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement;

import com.google.common.collect.Iterables;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import hellfirepvp.modularmachinery.common.util.CopyHandlerHelper;
import net.minecraftforge.items.IItemHandlerModifiable;
import hellfirepvp.modularmachinery.common.util.ItemUtils;
import hellfirepvp.modularmachinery.common.util.IOInventory;
import hellfirepvp.modularmachinery.common.crafting.helper.CraftCheck;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentOutputRestrictor;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import hellfirepvp.modularmachinery.common.lib.ComponentTypesMM;
import hellfirepvp.modularmachinery.common.crafting.helper.ProcessingComponent;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.util.ResultChance;
import hellfirepvp.modularmachinery.common.crafting.requirement.jei.JEIComponentItem;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import java.util.List;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import hellfirepvp.modularmachinery.common.machine.IOType;
import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementTypeItem;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class RequirementItem extends ComponentRequirement<ItemStack, RequirementTypeItem> implements ChancedRequirement
{
    public final ItemRequirementType requirementType;
    public final ItemStack required;
    public final String oreDictName;
    public final int oreDictItemAmount;
    public final int fuelBurntime;
    public int countIOBuffer;
    public NBTTagCompound tag;
    public NBTTagCompound previewDisplayTag;
    public float chance;
    
    public RequirementItem(final IOType ioType, final ItemStack item) {
        super(RequirementTypesMM.REQUIREMENT_ITEM, ioType);
        this.countIOBuffer = 0;
        this.tag = null;
        this.previewDisplayTag = null;
        this.chance = 1.0f;
        this.requirementType = ItemRequirementType.ITEMSTACKS;
        this.required = item.func_77946_l();
        this.oreDictName = null;
        this.oreDictItemAmount = 0;
        this.fuelBurntime = 0;
    }
    
    public RequirementItem(final IOType ioType, final String oreDictName, final int oreDictAmount) {
        super(RequirementTypesMM.REQUIREMENT_ITEM, ioType);
        this.countIOBuffer = 0;
        this.tag = null;
        this.previewDisplayTag = null;
        this.chance = 1.0f;
        this.requirementType = ItemRequirementType.OREDICT;
        this.oreDictName = oreDictName;
        this.oreDictItemAmount = oreDictAmount;
        this.required = ItemStack.field_190927_a;
        this.fuelBurntime = 0;
    }
    
    public RequirementItem(final IOType actionType, final int fuelBurntime) {
        super(RequirementTypesMM.REQUIREMENT_ITEM, actionType);
        this.countIOBuffer = 0;
        this.tag = null;
        this.previewDisplayTag = null;
        this.chance = 1.0f;
        this.requirementType = ItemRequirementType.FUEL;
        this.fuelBurntime = fuelBurntime;
        this.oreDictName = null;
        this.oreDictItemAmount = 0;
        this.required = ItemStack.field_190927_a;
    }
    
    @Override
    public int getSortingWeight() {
        return 50000;
    }
    
    @Override
    public ComponentRequirement<ItemStack, RequirementTypeItem> deepCopy() {
        RequirementItem item = null;
        switch (this.requirementType) {
            case OREDICT: {
                item = new RequirementItem(this.getActionType(), this.oreDictName, this.oreDictItemAmount);
                break;
            }
            case FUEL: {
                item = new RequirementItem(this.getActionType(), this.fuelBurntime);
                break;
            }
            default: {
                item = new RequirementItem(this.getActionType(), this.required.func_77946_l());
                break;
            }
        }
        item.chance = this.chance;
        if (this.tag != null) {
            item.tag = this.tag.func_74737_b();
        }
        if (this.previewDisplayTag != null) {
            item.previewDisplayTag = this.previewDisplayTag.func_74737_b();
        }
        return item;
    }
    
    @Override
    public ComponentRequirement<ItemStack, RequirementTypeItem> deepCopyModified(final List<RecipeModifier> modifiers) {
        RequirementItem item = null;
        switch (this.requirementType) {
            case OREDICT: {
                final int inOreAmt = Math.round(RecipeModifier.applyModifiers(modifiers, this, (float)this.oreDictItemAmount, false));
                item = new RequirementItem(this.getActionType(), this.oreDictName, inOreAmt);
                break;
            }
            case FUEL: {
                final int inFuel = Math.round(RecipeModifier.applyModifiers(modifiers, this, (float)this.fuelBurntime, false));
                item = new RequirementItem(this.getActionType(), inFuel);
                break;
            }
            default: {
                final ItemStack inReq = this.required.func_77946_l();
                final int amt = Math.round(RecipeModifier.applyModifiers(modifiers, this, (float)inReq.func_190916_E(), false));
                inReq.func_190920_e(amt);
                item = new RequirementItem(this.getActionType(), inReq);
                break;
            }
        }
        item.chance = RecipeModifier.applyModifiers(modifiers, this, this.chance, true);
        if (this.tag != null) {
            item.tag = this.tag.func_74737_b();
        }
        if (this.previewDisplayTag != null) {
            item.previewDisplayTag = this.previewDisplayTag.func_74737_b();
        }
        return item;
    }
    
    @Override
    public JEIComponent<ItemStack> provideJEIComponent() {
        return new JEIComponentItem(this);
    }
    
    @Override
    public void startRequirementCheck(final ResultChance contextChance, final RecipeCraftingContext context) {
        switch (this.requirementType) {
            case ITEMSTACKS: {
                this.countIOBuffer = this.required.func_190916_E();
                break;
            }
            case OREDICT: {
                this.countIOBuffer = this.oreDictItemAmount;
                break;
            }
            case FUEL: {
                this.countIOBuffer = this.fuelBurntime;
                break;
            }
        }
        this.countIOBuffer = Math.round(RecipeModifier.applyModifiers(context, this, (float)this.countIOBuffer, false));
    }
    
    @Override
    public void endRequirementCheck() {
        this.countIOBuffer = 0;
    }
    
    @Override
    public void setChance(final float chance) {
        this.chance = chance;
    }
    
    @Nonnull
    @Override
    public String getMissingComponentErrorMessage(final IOType ioType) {
        final ResourceLocation compKey = ((ComponentRequirement<T, RequirementTypeItem>)this).getRequirementType().getRegistryName();
        return String.format("component.missing.%s.%s.%s", compKey.func_110624_b(), compKey.func_110623_a(), ioType.name().toLowerCase());
    }
    
    @Override
    public boolean isValidComponent(final ProcessingComponent<?> component, final RecipeCraftingContext ctx) {
        final MachineComponent<?> cmp = component.getComponent();
        return cmp.getComponentType().equals(ComponentTypesMM.COMPONENT_ITEM) && cmp instanceof MachineComponent.ItemBus && cmp.getIOType() == this.getActionType();
    }
    
    @Nonnull
    @Override
    public CraftCheck canStartCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final List<ComponentOutputRestrictor> restrictions) {
        IOInventory handler = (IOInventory)component.getProvidedComponent();
        switch (this.getActionType()) {
            case INPUT: {
                switch (this.requirementType) {
                    case ITEMSTACKS: {
                        final ItemStack inReq = this.required.func_77946_l();
                        final int amt = Math.round(RecipeModifier.applyModifiers(context, this, (float)inReq.func_190916_E(), false));
                        inReq.func_190920_e(amt);
                        if (ItemUtils.consumeFromInventory((IItemHandlerModifiable)handler, inReq, true, this.tag)) {
                            return CraftCheck.success();
                        }
                        break;
                    }
                    case OREDICT: {
                        final int inOreAmt = Math.round(RecipeModifier.applyModifiers(context, this, (float)this.oreDictItemAmount, false));
                        if (ItemUtils.consumeFromInventoryOreDict((IItemHandlerModifiable)handler, this.oreDictName, inOreAmt, true, this.tag)) {
                            return CraftCheck.success();
                        }
                        break;
                    }
                    case FUEL: {
                        final int inFuel = Math.round(RecipeModifier.applyModifiers(context, this, (float)this.fuelBurntime, false));
                        if (ItemUtils.consumeFromInventoryFuel((IItemHandlerModifiable)handler, inFuel, true, this.tag) <= 0) {
                            return CraftCheck.success();
                        }
                        break;
                    }
                }
                return CraftCheck.failure("craftcheck.failure.item.input");
            }
            case OUTPUT: {
                handler = CopyHandlerHelper.copyInventory(handler);
                for (final ComponentOutputRestrictor restrictor : restrictions) {
                    if (restrictor instanceof ComponentOutputRestrictor.RestrictionInventory) {
                        final ComponentOutputRestrictor.RestrictionInventory inv = (ComponentOutputRestrictor.RestrictionInventory)restrictor;
                        if (!inv.exactComponent.equals(component)) {
                            continue;
                        }
                        ItemUtils.tryPlaceItemInInventory(inv.inserted.func_77946_l(), (IItemHandlerModifiable)handler, false);
                    }
                }
                ItemStack stack = ItemStack.field_190927_a;
                if (this.oreDictName != null) {
                    for (final ItemStack oreInstance : OreDictionary.getOres(this.oreDictName)) {
                        if (!oreInstance.func_190926_b()) {
                            stack = ItemUtils.copyStackWithSize(oreInstance, this.countIOBuffer);
                            if (!stack.func_190926_b()) {
                                break;
                            }
                            continue;
                        }
                    }
                    if (this.countIOBuffer > 0 && stack.func_190926_b()) {
                        throw new IllegalArgumentException("Unknown ItemStack: Cannot find an item in oredict '" + this.oreDictName + "'!");
                    }
                }
                else {
                    stack = ItemUtils.copyStackWithSize(this.required, this.countIOBuffer);
                }
                if (this.tag != null) {
                    stack.func_77982_d(this.tag.func_74737_b());
                }
                final int inserted = ItemUtils.tryPlaceItemInInventory(stack.func_77946_l(), (IItemHandlerModifiable)handler, true);
                if (inserted > 0) {
                    context.addRestriction(new ComponentOutputRestrictor.RestrictionInventory(ItemUtils.copyStackWithSize(stack, inserted), component));
                }
                this.countIOBuffer -= inserted;
                if (this.countIOBuffer <= 0) {
                    return CraftCheck.success();
                }
                return CraftCheck.failure("craftcheck.failure.item.output.space");
            }
            default: {
                return CraftCheck.skipComponent();
            }
        }
    }
    
    @Override
    public boolean startCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        final IOInventory handler = (IOInventory)component.getProvidedComponent();
        final float productionChance = RecipeModifier.applyModifiers(context, this, this.chance, true);
        Label_0325: {
            switch (this.getActionType()) {
                case INPUT: {
                    switch (this.requirementType) {
                        case ITEMSTACKS: {
                            final ItemStack stackRequired = this.required.func_77946_l();
                            final int amt = Math.round(RecipeModifier.applyModifiers(context, this, (float)stackRequired.func_190916_E(), false));
                            stackRequired.func_190920_e(amt);
                            final boolean can = ItemUtils.consumeFromInventory((IItemHandlerModifiable)handler, stackRequired, true, this.tag);
                            if (chance.canProduce(productionChance)) {
                                return can;
                            }
                            return can && ItemUtils.consumeFromInventory((IItemHandlerModifiable)handler, stackRequired, false, this.tag);
                        }
                        case OREDICT: {
                            final int requiredOredict = Math.round(RecipeModifier.applyModifiers(context, this, (float)this.oreDictItemAmount, false));
                            final boolean can = ItemUtils.consumeFromInventoryOreDict((IItemHandlerModifiable)handler, this.oreDictName, requiredOredict, true, this.tag);
                            if (chance.canProduce(productionChance)) {
                                return can;
                            }
                            return can && ItemUtils.consumeFromInventoryOreDict((IItemHandlerModifiable)handler, this.oreDictName, requiredOredict, false, this.tag);
                        }
                        case FUEL: {
                            final int requiredBurnTime = Math.round(RecipeModifier.applyModifiers(context, this, (float)this.fuelBurntime, false));
                            final boolean can = ItemUtils.consumeFromInventoryFuel((IItemHandlerModifiable)handler, requiredBurnTime, true, this.tag) <= 0;
                            if (chance.canProduce(productionChance)) {
                                return can;
                            }
                            return can && ItemUtils.consumeFromInventoryFuel((IItemHandlerModifiable)handler, requiredBurnTime, false, this.tag) <= 0;
                        }
                        default: {
                            break Label_0325;
                        }
                    }
                    break;
                }
            }
        }
        return false;
    }
    
    @Nonnull
    @Override
    public CraftCheck finishCrafting(final ProcessingComponent<?> component, final RecipeCraftingContext context, final ResultChance chance) {
        if (this.fuelBurntime > 0 && this.oreDictName == null && this.required.func_190926_b()) {
            throw new IllegalStateException("Invalid item output!");
        }
        final IOInventory handler = (IOInventory)component.getProvidedComponent();
        switch (this.getActionType()) {
            case OUTPUT: {
                ItemStack stack;
                if (this.oreDictName != null) {
                    stack = (ItemStack)Iterables.getFirst((Iterable)OreDictionary.getOres(this.oreDictName), (Object)ItemStack.field_190927_a);
                    stack = ItemUtils.copyStackWithSize(stack, this.countIOBuffer);
                }
                else {
                    stack = ItemUtils.copyStackWithSize(this.required, this.countIOBuffer);
                }
                if (stack.func_190926_b()) {
                    return CraftCheck.success();
                }
                if (this.tag != null) {
                    stack.func_77982_d(this.tag);
                }
                final int inserted = ItemUtils.tryPlaceItemInInventory(stack.func_77946_l(), (IItemHandlerModifiable)handler, true);
                if (inserted > 0 && chance.canProduce(RecipeModifier.applyModifiers(context, this, this.chance, true))) {
                    return CraftCheck.success();
                }
                if (inserted <= 0) {
                    return CraftCheck.failure("craftcheck.failure.item.output.space");
                }
                final int actual = ItemUtils.tryPlaceItemInInventory(stack.func_77946_l(), (IItemHandlerModifiable)handler, false);
                this.countIOBuffer -= actual;
                if (this.countIOBuffer <= 0) {
                    return CraftCheck.success();
                }
                return CraftCheck.partialSuccess();
            }
            default: {
                return CraftCheck.skipComponent();
            }
        }
    }
    
    public enum ItemRequirementType
    {
        ITEMSTACKS, 
        OREDICT, 
        FUEL;
    }
}
