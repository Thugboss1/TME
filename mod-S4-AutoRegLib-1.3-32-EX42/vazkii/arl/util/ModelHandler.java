// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import net.minecraft.item.ItemStack;
import java.util.Objects;
import net.minecraft.util.IStringSerializable;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.arl.interf.IModBlock;
import net.minecraft.client.renderer.ItemMeshDefinition;
import vazkii.arl.interf.IExtraVariantHolder;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.ItemBlock;
import vazkii.arl.interf.IBlockColorProvider;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import vazkii.arl.interf.IItemColorProvider;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import vazkii.arl.interf.IVariantHolder;
import vazkii.arl.item.ItemMod;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.HashMap;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "autoreglib")
public final class ModelHandler
{
    public static final HashMap<String, ModelResourceLocation> resourceLocations;
    
    @SubscribeEvent
    public static void onRegister(final ModelRegistryEvent event) {
        for (final IVariantHolder holder : ItemMod.variantHolders) {
            registerModels(holder);
        }
    }
    
    @SubscribeEvent
    public static void onItemColorRegister(final ColorHandlerEvent.Item event) {
        for (final IVariantHolder holder : ItemMod.variantHolders) {
            if (holder instanceof IItemColorProvider) {
                Item item;
                if (holder instanceof Block) {
                    item = Item.func_150898_a((Block)holder);
                }
                else {
                    if (!(holder instanceof Item)) {
                        continue;
                    }
                    item = (Item)holder;
                }
                if (item == Items.field_190931_a) {
                    continue;
                }
                event.getItemColors().func_186730_a(((IItemColorProvider)holder).getItemColor(), new Item[] { item });
            }
        }
    }
    
    @SubscribeEvent
    public static void onBlockColorRegister(final ColorHandlerEvent.Block event) {
        for (final IVariantHolder holder : ItemMod.variantHolders) {
            if (holder instanceof IBlockColorProvider) {
                Block block;
                if (holder instanceof ItemBlock) {
                    block = ((ItemBlock)holder).func_179223_d();
                }
                else {
                    if (!(holder instanceof Block)) {
                        continue;
                    }
                    block = (Block)holder;
                }
                event.getBlockColors().func_186722_a(((IBlockColorProvider)block).getBlockColor(), new Block[] { block });
            }
        }
    }
    
    public static void registerModels(final IVariantHolder holder) {
        if (holder instanceof Item) {
            final String unique = holder.getUniqueModel();
            final String prefix = holder.getPrefix();
            final Item i = (Item)holder;
            final ItemMeshDefinition def = holder.getCustomMeshDefinition();
            if (def != null) {
                ModelLoader.setCustomMeshDefinition((Item)holder, def);
            }
            else {
                registerModels(i, prefix, holder.getVariants(), unique, false);
            }
            if (holder instanceof IExtraVariantHolder) {
                final IExtraVariantHolder extra = (IExtraVariantHolder)holder;
                registerModels(i, prefix, extra.getExtraVariants(), unique, true);
            }
        }
        else if (holder instanceof Block) {
            registerBlock((Block)holder);
        }
    }
    
    public static void registerBlock(final Block block) {
        final IModBlock quarkBlock = (IModBlock)block;
        final IStateMapper mapper = quarkBlock.getStateMapper();
        final IProperty[] ignored = quarkBlock.getIgnoredProperties();
        if (mapper != null || (ignored != null && ignored.length > 0)) {
            if (mapper != null) {
                ModelLoader.setCustomStateMapper(block, mapper);
            }
            else {
                ModelLoader.setCustomStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(ignored).func_178441_a());
            }
        }
    }
    
    public static void registerModels(final Item item, final String prefix, final String[] variants, final String uniqueVariant, final boolean extra) {
        if (item instanceof ItemBlock && ((ItemBlock)item).func_179223_d() instanceof IModBlock) {
            final IModBlock modBlock = (IModBlock)((ItemBlock)item).func_179223_d();
            if (modBlock.useBlockstateForItem()) {
                final Class clazz = modBlock.getVariantEnum();
                if (clazz != null) {
                    final IProperty variantProp = modBlock.getVariantProp();
                    boolean variantIgnored = false;
                    final IStateMapper mapper = modBlock.getStateMapper();
                    final IProperty[] ignored = modBlock.getIgnoredProperties();
                    if (mapper == null && ignored != null && ignored.length > 0) {
                        for (final IProperty p : ignored) {
                            if (p == variantProp) {
                                variantIgnored = true;
                                break;
                            }
                        }
                    }
                    if (!variantIgnored) {
                        registerVariantsDefaulted(item, (Block)modBlock, (Class<Enum>)clazz, variantProp.func_177701_a());
                        return;
                    }
                }
            }
        }
        for (int i = 0; i < variants.length; ++i) {
            String var = variants[i];
            if (!extra && uniqueVariant != null) {
                var = uniqueVariant;
            }
            final String name = prefix + var;
            final ModelResourceLocation loc = new ModelResourceLocation(name, "inventory");
            if (!extra) {
                ModelLoader.setCustomModelResourceLocation(item, i, loc);
                ModelHandler.resourceLocations.put(getKey(item, i), loc);
            }
            else {
                ModelBakery.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)loc });
                ModelHandler.resourceLocations.put(variants[i], loc);
            }
        }
    }
    
    private static <T extends Enum<T> & IStringSerializable> void registerVariantsDefaulted(final Item item, final Block b, final Class<T> enumclazz, final String variantHeader) {
        final String baseName = Objects.requireNonNull(b.getRegistryName()).toString();
        for (final T e : enumclazz.getEnumConstants()) {
            final String variantName = variantHeader + "=" + e.func_176610_l();
            final ModelResourceLocation loc = new ModelResourceLocation(baseName, variantName);
            final int i = e.ordinal();
            ModelLoader.setCustomModelResourceLocation(item, i, loc);
            ModelHandler.resourceLocations.put(getKey(item, i), loc);
        }
    }
    
    public static ModelResourceLocation getModelLocation(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            return null;
        }
        return getModelLocation(stack.func_77973_b(), stack.func_77952_i());
    }
    
    public static ModelResourceLocation getModelLocation(final Item item, final int meta) {
        final String key = getKey(item, meta);
        if (ModelHandler.resourceLocations.containsKey(key)) {
            return ModelHandler.resourceLocations.get(key);
        }
        return null;
    }
    
    private static String getKey(final Item item, final int meta) {
        return "i_" + item.getRegistryName() + "@" + meta;
    }
    
    static {
        resourceLocations = new HashMap<String, ModelResourceLocation>();
    }
}
