// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.resources;

import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraft.client.renderer.ItemMeshDefinition;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import com.jaquadro.minecraft.chameleon.Chameleon;
import net.minecraft.util.NonNullList;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.registry.IRegistry;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.chameleon.resources.register.IUnifiedRegister;
import java.util.HashSet;
import com.jaquadro.minecraft.chameleon.resources.register.IItemModelRegister;
import com.jaquadro.minecraft.chameleon.resources.register.IBlockModelRegister;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelRegistry
{
    private final Set<IBlockModelRegister> blockRegistry;
    private final Set<IItemModelRegister> itemRegistry;
    public final ChamModelLoader loader;
    
    public ModelRegistry() {
        this.blockRegistry = new HashSet<IBlockModelRegister>();
        this.itemRegistry = new HashSet<IItemModelRegister>();
        this.loader = new ChamModelLoader();
    }
    
    public void registerModel(final IBlockModelRegister modelRegister) {
        if (modelRegister != null) {
            this.blockRegistry.add(modelRegister);
        }
    }
    
    public void registerModel(final IItemModelRegister modelRegister) {
        if (modelRegister != null) {
            this.itemRegistry.add(modelRegister);
            this.registerItemVariants(modelRegister.getItem());
        }
    }
    
    public void registerModel(final IUnifiedRegister modelRegister) {
        if (modelRegister != null) {
            this.blockRegistry.add(modelRegister);
            this.itemRegistry.add(modelRegister);
            this.registerItemVariants(modelRegister.getItem());
            this.registerTextureResources(modelRegister.getTextureResources());
        }
    }
    
    public void registerItemVariants(final Block block) {
        if (block != null && Block.field_149771_c.func_148757_b((Object)block) != Block.func_149682_b(Blocks.field_150350_a)) {
            final Item item = Item.func_150898_a(block);
            this.registerItemVariants(item);
        }
    }
    
    public void registerItemVariants(final Item item) {
        if (item != null && item.getRegistryName() != null) {
            this.registerItemMapping(item);
            if (item instanceof IItemVariantProvider) {
                this.registerItemVariants(item, (IItemVariantProvider)item);
            }
            else if (item instanceof IItemMeshMapper) {
                this.registerItemVariants(item, (IItemMeshMapper)item);
            }
        }
    }
    
    public void registerItemVariants(final Item item, final IItemVariantProvider provider) {
        if (item != null && provider != null && item.getRegistryName() != null) {
            final List<ResourceLocation> variants = ((IItemVariantProvider)item).getItemVariants();
            ModelBakery.registerItemVariants(item, (ResourceLocation[])variants.toArray(new ResourceLocation[variants.size()]));
        }
    }
    
    public void registerItemVariants(final Item item, final IItemMeshMapper mapper) {
        if (item != null && mapper != null && item.getRegistryName() != null) {
            final List<ResourceLocation> variants = new ArrayList<ResourceLocation>();
            for (final Pair<ItemStack, ModelResourceLocation> pair : mapper.getMeshMappings()) {
                variants.add((ResourceLocation)pair.getValue());
            }
            ModelBakery.registerItemVariants(item, (ResourceLocation[])variants.toArray(new ResourceLocation[variants.size()]));
        }
    }
    
    public void loadModels(final IRegistry<ModelResourceLocation, IBakedModel> modelIRegistry) {
        final int defaultBlockId = Block.func_149682_b(Blocks.field_150350_a);
        for (final IBlockModelRegister register : this.blockRegistry) {
            for (final IBlockState state : register.getBlockStates()) {
                if (Block.field_149771_c.func_148757_b((Object)state.func_177230_c()) != defaultBlockId) {
                    final ModelResourceLocation location = getResourceLocation(state);
                    modelIRegistry.func_82595_a((Object)location, (Object)register.getModel(state, (IBakedModel)modelIRegistry.func_82594_a((Object)location)));
                }
            }
        }
        for (final IItemModelRegister register2 : this.itemRegistry) {
            final Item item = register2.getItem();
            if (item.getRegistryName() != null) {
                for (final ItemStack stack : register2.getItemVariants()) {
                    final ModelResourceLocation location2 = getResourceLocation(stack);
                    modelIRegistry.func_82595_a((Object)location2, (Object)register2.getModel(stack, (IBakedModel)modelIRegistry.func_82594_a((Object)location2)));
                }
                this.registerItemMapping(item, register2);
            }
        }
    }
    
    private void registerItemMapping(final Item item) {
        this.registerItemMapping(item, null);
    }
    
    private void registerItemMapping(final Item item, final IItemModelRegister register) {
        if (item instanceof IItemMeshResolver) {
            ModelLoader.setCustomMeshDefinition(item, ((IItemMeshResolver)item).getMeshResolver());
        }
        else if (register != null) {
            for (final ItemStack stack : register.getItemVariants()) {
                ModelLoader.setCustomModelResourceLocation(item, stack.func_77960_j(), getResourceLocation(stack));
            }
        }
        else if (item instanceof IItemMeshMapper) {
            for (final Pair<ItemStack, ModelResourceLocation> pair : ((IItemMeshMapper)item).getMeshMappings()) {
                ModelLoader.setCustomModelResourceLocation(item, ((ItemStack)pair.getKey()).func_77960_j(), (ModelResourceLocation)pair.getValue());
            }
        }
        else {
            final NonNullList<ItemStack> variants = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            item.func_150895_a(item.func_77640_w(), (NonNullList)variants);
            for (final ItemStack stack2 : variants) {
                ModelLoader.setCustomModelResourceLocation(item, stack2.func_77960_j(), getResourceLocation(stack2));
            }
        }
    }
    
    private void registerTextureResources(final List<ResourceLocation> resources) {
        for (final ResourceLocation resource : resources) {
            Chameleon.instance.iconRegistry.registerIcon(resource);
        }
    }
    
    private static ModelResourceLocation getResourceLocation(final IBlockState state) {
        final ResourceLocation loc = state.func_177230_c().getRegistryName();
        final StringBuilder builder = new StringBuilder();
        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
            builder.append(entry.getKey().func_177701_a()).append('=').append(entry.getValue().toString()).append(',');
        }
        if (builder.length() > 0) {
            builder.deleteCharAt(builder.length() - 1);
        }
        return new ModelResourceLocation(loc, builder.toString());
    }
    
    private static ModelResourceLocation getResourceLocation(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (item instanceof ItemMeshDefinition) {
            return ((ItemMeshDefinition)item).func_178113_a(stack);
        }
        if (item instanceof IItemMeshResolver) {
            final ItemMeshDefinition resolver = ((IItemMeshResolver)item).getMeshResolver();
            if (resolver != null) {
                return resolver.func_178113_a(stack);
            }
        }
        if (item instanceof IItemMeshMapper) {
            for (final Pair<ItemStack, ModelResourceLocation> pair : ((IItemMeshMapper)item).getMeshMappings()) {
                if (ItemStack.func_179545_c(stack, (ItemStack)pair.getKey())) {
                    return (ModelResourceLocation)pair.getValue();
                }
            }
        }
        final Block block = Block.func_149634_a(item);
        if (block != Blocks.field_150350_a) {
            return new ModelResourceLocation(block.getRegistryName(), "inventory");
        }
        return new ModelResourceLocation(item.getRegistryName(), "inventory");
    }
    
    public class ChamModelLoader implements ICustomModelLoader
    {
        public boolean accepts(final ResourceLocation modelLocation) {
            return modelLocation.func_110623_a().contains("#");
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            return null;
        }
        
        public void func_110549_a(final IResourceManager resourceManager) {
        }
    }
}
