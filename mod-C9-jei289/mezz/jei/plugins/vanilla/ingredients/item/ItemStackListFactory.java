// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.item;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.init.Items;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import mezz.jei.util.ErrorUtil;
import mezz.jei.util.Log;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.HashSet;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.startup.StackHelper;
import mezz.jei.api.ISubtypeRegistry;

public final class ItemStackListFactory
{
    private final ISubtypeRegistry subtypeRegistry;
    
    public ItemStackListFactory(final ISubtypeRegistry subtypeRegistry) {
        this.subtypeRegistry = subtypeRegistry;
    }
    
    public List<ItemStack> create(final StackHelper stackHelper) {
        final List<ItemStack> itemList = new ArrayList<ItemStack>();
        final Set<String> itemNameSet = new HashSet<String>();
        for (final CreativeTabs creativeTab : CreativeTabs.field_78032_a) {
            if (creativeTab != CreativeTabs.field_192395_m) {
                final NonNullList<ItemStack> creativeTabItemStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                try {
                    creativeTab.func_78018_a((NonNullList)creativeTabItemStacks);
                }
                catch (final RuntimeException | LinkageError e) {
                    Log.get().error("Creative tab crashed while getting items. Some items from this tab will be missing from the item list. {}", (Object)creativeTab, (Object)e);
                }
                for (final ItemStack itemStack : creativeTabItemStacks) {
                    if (itemStack.func_190926_b()) {
                        Log.get().error("Found an empty itemStack from creative tab: {}", (Object)creativeTab);
                    }
                    else if (itemStack.func_77960_j() == 32767) {
                        final String itemStackInfo = ErrorUtil.getItemStackInfo(itemStack);
                        Log.get().error("Found an itemStack with wildcard metadata from creative tab: {}. {}", (Object)creativeTab, (Object)itemStackInfo);
                    }
                    else {
                        this.addItemStack(stackHelper, itemStack, itemList, itemNameSet);
                    }
                }
            }
        }
        for (final Block block : ForgeRegistries.BLOCKS) {
            this.addBlockAndSubBlocks(stackHelper, block, itemList, itemNameSet);
        }
        for (final Item item : ForgeRegistries.ITEMS) {
            this.addItemAndSubItems(stackHelper, item, itemList, itemNameSet);
        }
        return itemList;
    }
    
    private void addItemAndSubItems(final StackHelper stackHelper, @Nullable final Item item, final List<ItemStack> itemList, final Set<String> itemNameSet) {
        if (item == null || item == Items.field_190931_a) {
            return;
        }
        final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        stackHelper.addSubtypesToList((List<ItemStack>)items, item);
        for (final ItemStack stack : items) {
            this.addItemStack(stackHelper, stack, itemList, itemNameSet);
        }
    }
    
    private void addBlockAndSubBlocks(final StackHelper stackHelper, @Nullable final Block block, final List<ItemStack> itemList, final Set<String> itemNameSet) {
        if (block == null) {
            return;
        }
        final Item item = Item.func_150898_a(block);
        if (item == Items.field_190931_a) {
            return;
        }
        for (final CreativeTabs itemTab : item.getCreativeTabs()) {
            final NonNullList<ItemStack> subBlocks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            try {
                block.func_149666_a(itemTab, (NonNullList)subBlocks);
            }
            catch (final RuntimeException | LinkageError e) {
                final String itemStackInfo = ErrorUtil.getItemStackInfo(new ItemStack(item));
                Log.get().error("Failed to getSubBlocks {}", (Object)itemStackInfo, (Object)e);
            }
            for (final ItemStack subBlock : subBlocks) {
                if (subBlock == null) {
                    Log.get().error("Found null subBlock of {}", (Object)block);
                }
                else if (subBlock.func_190926_b()) {
                    Log.get().error("Found empty subBlock of {}", (Object)block);
                }
                else {
                    this.addItemStack(stackHelper, subBlock, itemList, itemNameSet);
                }
            }
        }
    }
    
    private void addItemStack(final StackHelper stackHelper, final ItemStack stack, final List<ItemStack> itemList, final Set<String> itemNameSet) {
        String itemKey;
        try {
            this.addFallbackSubtypeInterpreter(stack);
            itemKey = stackHelper.getUniqueIdentifierForStack(stack, StackHelper.UidMode.FULL);
        }
        catch (final RuntimeException | LinkageError e) {
            final String stackInfo = ErrorUtil.getItemStackInfo(stack);
            Log.get().error("Couldn't get unique name for itemStack {}", (Object)stackInfo, (Object)e);
            return;
        }
        if (!itemNameSet.contains(itemKey)) {
            itemNameSet.add(itemKey);
            itemList.add(stack);
        }
    }
    
    private void addFallbackSubtypeInterpreter(final ItemStack itemStack) {
        if (!this.subtypeRegistry.hasSubtypeInterpreter(itemStack)) {
            try {
                final String info = FluidSubtypeInterpreter.INSTANCE.apply(itemStack);
                if (!"".equals(info)) {
                    this.subtypeRegistry.registerSubtypeInterpreter(itemStack.func_77973_b(), FluidSubtypeInterpreter.INSTANCE);
                }
            }
            catch (final RuntimeException | LinkageError e) {
                final String itemStackInfo = ErrorUtil.getItemStackInfo(itemStack);
                Log.get().error("Failed to apply FluidSubtypeInterpreter to ItemStack: {}", (Object)itemStackInfo, (Object)e);
            }
        }
    }
    
    private static class FluidSubtypeInterpreter implements ISubtypeRegistry.ISubtypeInterpreter
    {
        public static final FluidSubtypeInterpreter INSTANCE;
        
        @Override
        public String apply(final ItemStack itemStack) {
            if (itemStack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final IFluidHandler capability = (IFluidHandler)itemStack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (capability != null) {
                    final IFluidTankProperties[] tankPropertiesList = capability.getTankProperties();
                    final StringBuilder info = new StringBuilder();
                    for (final IFluidTankProperties tankProperties : tankPropertiesList) {
                        final String contentsName = getContentsName(tankProperties);
                        if (contentsName != null) {
                            info.append(contentsName).append(";");
                        }
                        else {
                            info.append("empty").append(";");
                        }
                    }
                    if (info.length() > 0) {
                        if (itemStack.func_77981_g()) {
                            info.append("m=").append(itemStack.func_77960_j());
                        }
                        return info.toString();
                    }
                }
            }
            return "";
        }
        
        @Nullable
        private static String getContentsName(final IFluidTankProperties fluidTankProperties) {
            final FluidStack contents = fluidTankProperties.getContents();
            if (contents != null) {
                final Fluid fluid = contents.getFluid();
                if (fluid != null) {
                    return fluid.getName();
                }
            }
            return null;
        }
        
        static {
            INSTANCE = new FluidSubtypeInterpreter();
        }
    }
}
