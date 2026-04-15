// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.mc1120.data.NBTConverter;
import java.util.Map;
import crafttweaker.api.data.DataMap;
import java.util.HashMap;
import crafttweaker.api.item.IMutableItemStack;
import net.minecraft.nbt.NBTBase;
import crafttweaker.api.data.IData;
import crafttweaker.api.entity.IEntityEquipmentSlot;
import crafttweaker.api.entity.attribute.IEntityAttributeModifier;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemBlock;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.item.IItemStack")
@ZenRegister
public class ExpandItemStack
{
    private static ItemStack getInternal(final IItemStack expanded) {
        return CraftTweakerMC.getItemStack(expanded);
    }
    
    @ZenMethod
    @ZenGetter("isBlock")
    public static boolean isBlock(final IItemStack value) {
        return getInternal(value).func_77973_b() instanceof ItemBlock;
    }
    
    @ZenMethod
    public static void addAttributeModifier(final IItemStack stack, final String attributeName, final IEntityAttributeModifier modifier, final IEntityEquipmentSlot equipmentSlot) {
        getInternal(stack).func_185129_a(attributeName, CraftTweakerMC.getAttributeModifier(modifier), CraftTweakerMC.getEntityEquipmentSlot(equipmentSlot));
    }
    
    @ZenGetter("maxItemUseDuration")
    @ZenMethod
    public static int getMaxItemUseDuration(final IItemStack stack) {
        return getInternal(stack).func_77988_m();
    }
    
    @ZenGetter("capNBT")
    @ZenMethod
    public static IData getCapNBT(final IItemStack stack) {
        return CraftTweakerMC.getIData((NBTBase)CraftTweakerMC.getItemStack(stack).serializeNBT().func_74775_l("ForgeCaps"));
    }
    
    @ZenMethod
    public static IItemStack withCapNBT(final IItemStack stack, final IData capNBT) {
        if (stack instanceof IMutableItemStack) {
            final ItemStack vanillaStack = getInternal(stack);
            final HashMap<String, IData> dataTemp = new HashMap<String, IData>();
            dataTemp.put("ForgeCaps", capNBT);
            final NBTTagCompound nbt = vanillaStack.serializeNBT();
            NBTConverter.updateMap(nbt, new DataMap(dataTemp, true));
            vanillaStack.deserializeNBT(nbt);
            return stack;
        }
        return CraftTweakerMC.getIItemStack(new ItemStack(CraftTweakerMC.getItem(stack.getDefinition()), stack.getAmount(), stack.getMetadata(), (NBTTagCompound)NBTConverter.from(capNBT))).withTag(stack.getTag(), stack.getMatchTagExact());
    }
}
