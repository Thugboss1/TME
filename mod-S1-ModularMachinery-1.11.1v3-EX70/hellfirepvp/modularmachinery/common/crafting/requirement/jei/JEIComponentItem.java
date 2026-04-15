// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.requirement.jei;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;
import java.awt.Point;
import java.util.Iterator;
import hellfirepvp.modularmachinery.common.util.FuelItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.util.ItemUtils;
import java.util.List;
import hellfirepvp.modularmachinery.common.crafting.requirement.RequirementItem;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;

public class JEIComponentItem extends ComponentRequirement.JEIComponent<ItemStack>
{
    private final RequirementItem requirement;
    
    public JEIComponentItem(final RequirementItem requirement) {
        this.requirement = requirement;
    }
    
    @Override
    public Class<ItemStack> getJEIRequirementClass() {
        return ItemStack.class;
    }
    
    @Override
    public List<ItemStack> getJEIIORequirements() {
        switch (this.requirement.requirementType) {
            case ITEMSTACKS: {
                final ItemStack stack = ItemUtils.copyStackWithSize(this.requirement.required, this.requirement.required.func_190916_E());
                if (this.requirement.previewDisplayTag != null) {
                    stack.func_77982_d(this.requirement.previewDisplayTag);
                }
                else if (this.requirement.tag != null) {
                    this.requirement.previewDisplayTag = this.requirement.tag.func_74737_b();
                    stack.func_77982_d(this.requirement.previewDisplayTag.func_74737_b());
                }
                return Lists.newArrayList((Object[])new ItemStack[] { stack });
            }
            case OREDICT: {
                final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)OreDictionary.getOres(this.requirement.oreDictName);
                final NonNullList<ItemStack> out = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                for (final ItemStack oreDictIn : stacks) {
                    if (oreDictIn.func_77952_i() == 32767 && !oreDictIn.func_77984_f() && oreDictIn.func_77973_b().func_77640_w() != null) {
                        oreDictIn.func_77973_b().func_150895_a(oreDictIn.func_77973_b().func_77640_w(), (NonNullList)out);
                    }
                    else {
                        out.add((Object)oreDictIn);
                    }
                }
                final NonNullList<ItemStack> stacksOut = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                for (final ItemStack s : out) {
                    final ItemStack copy = s.func_77946_l();
                    copy.func_190920_e(this.requirement.oreDictItemAmount);
                    stacksOut.add((Object)copy);
                }
                return (List<ItemStack>)stacksOut;
            }
            case FUEL: {
                return FuelItemHelper.getFuelItems();
            }
            default: {
                return Lists.newArrayList();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public RecipeLayoutPart<ItemStack> getLayoutPart(final Point offset) {
        return new RecipeLayoutPart.Item(offset);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onJEIHoverTooltip(final int slotIndex, final boolean input, final ItemStack ingredient, final List<String> tooltip) {
        if (this.requirement.requirementType == RequirementItem.ItemRequirementType.FUEL) {
            final int burn = TileEntityFurnace.func_145952_a(ingredient);
            if (burn > 0) {
                tooltip.add(TextFormatting.GRAY.toString() + I18n.func_135052_a("tooltip.machinery.fuel.item", new Object[] { burn }));
            }
            tooltip.add(I18n.func_135052_a("tooltip.machinery.fuel", new Object[0]));
        }
        if (this.requirement.chance < 1.0f && this.requirement.chance >= 0.0f) {
            final String keyNever = input ? "tooltip.machinery.chance.in.never" : "tooltip.machinery.chance.out.never";
            final String keyChance = input ? "tooltip.machinery.chance.in" : "tooltip.machinery.chance.out";
            String chanceStr = String.valueOf(MathHelper.func_76141_d(this.requirement.chance * 100.0f));
            if (this.requirement.chance == 0.0f) {
                tooltip.add(I18n.func_135052_a(keyNever, new Object[0]));
            }
            else {
                if (this.requirement.chance < 0.01f) {
                    chanceStr = "< 1";
                }
                chanceStr += "%";
                tooltip.add(I18n.func_135052_a(keyChance, new Object[] { chanceStr }));
            }
        }
    }
}
