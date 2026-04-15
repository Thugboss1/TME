// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.Maps;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.backend.IMetaProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.DefaultStateMapper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.registry.IRegistry;
import java.io.IOException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.HashSet;
import java.io.PrintWriter;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import com.rwtema.extrautils2.utils.LogHelper;
import java.io.File;
import java.util.Comparator;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.Iterator;
import java.util.Map;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUItemBlock;
import com.rwtema.extrautils2.backend.XUItem;
import com.rwtema.extrautils2.textures.ConnectedTexturesHelper;
import net.minecraftforge.client.event.TextureStitchEvent;
import com.rwtema.extrautils2.backend.IXUItem;
import org.apache.commons.lang3.Validate;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.ArrayList;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.function.Supplier;
import java.util.function.Function;
import com.rwtema.extrautils2.textures.TextureComponent;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Textures
{
    public static final HashMap<String, TextureAtlasSprite> textureNames;
    public static final HashMap<TextureAtlasSprite, List<TextureComponent>> simpleCompositeTextureCache;
    public static final Function<TextureAtlasSprite, List<TextureComponent>> simpleCompostiteFunction;
    private static final HashMap<String, Supplier<TextureAtlasSprite>> texCreators;
    public static HashBiMap<String, TextureAtlasSprite> sprites;
    public static BiMap<TextureAtlasSprite, String> spritesInverse;
    public static TextureAtlasSprite MISSING_SPRITE;
    ArrayList<ModelResourceLocation> modelLocations;
    
    public Textures() {
        this.modelLocations = null;
    }
    
    public static ModelResourceLocation getModelResourceLocation(final Item item) {
        return new ModelResourceLocation((ResourceLocation)Validate.notNull(Item.field_150901_e.func_177774_c((Object)item)), "inventory");
    }
    
    public static ModelResourceLocation getModelResourceLocation(final Item item, final int metadata, final IXUItem xuItem) {
        if (metadata == 32767) {
            return getModelResourceLocation(item);
        }
        return new ModelResourceLocation(Item.field_150901_e.func_177774_c((Object)item) + "_" + xuItem.getModelSubName(metadata), "inventory");
    }
    
    public static void register(final String... textures) {
        for (final String texture : textures) {
            if (texture != null) {
                Textures.textureNames.put(texture, null);
            }
        }
    }
    
    public static ResourceLocation completeTextureResourceLocation(final ResourceLocation location) {
        return new ResourceLocation(location.func_110624_b(), String.format("%s/%s%s", "textures", location.func_110623_a(), ".png"));
    }
    
    public static TextureAtlasSprite getSprite(final String textureName) {
        final TextureAtlasSprite sprite = (TextureAtlasSprite)Textures.sprites.get((Object)textureName);
        return (sprite != null) ? sprite : Textures.MISSING_SPRITE;
    }
    
    public static void registerSupplier(final String s, final Supplier<TextureAtlasSprite> creator) {
        Textures.texCreators.put(s, creator);
    }
    
    @SubscribeEvent
    public void loadTextures(final TextureStitchEvent.Pre event) {
        ConnectedTexturesHelper.init();
        Textures.MISSING_SPRITE = event.getMap().func_174944_f();
        Textures.simpleCompositeTextureCache.clear();
        for (final IXUItem item : XUItem.items) {
            item.clearCaches();
            item.registerTextures();
        }
        for (final XUItemBlock itemBlock : XUItemBlock.itemBlocks) {
            itemBlock.clearCaches();
            itemBlock.registerTextures();
        }
        for (final XUBlock block : XUBlock.blocks) {
            block.clearCaches();
            block.registerTextures();
        }
        Textures.texCreators.forEach((s, t) -> {
            final TextureAtlasSprite textureAtlasSprite = Textures.textureNames.put(s, t.get());
            return;
        });
        Textures.sprites = (HashBiMap<String, TextureAtlasSprite>)HashBiMap.create();
        Textures.spritesInverse = (BiMap<TextureAtlasSprite, String>)Textures.sprites.inverse();
        final TextureMap map = event.getMap();
        Textures.sprites.put((Object)"[Missing]", (Object)Textures.MISSING_SPRITE);
        for (final Map.Entry<String, TextureAtlasSprite> entry : Textures.textureNames.entrySet()) {
            final String texture = entry.getKey();
            final String name = (texture.indexOf(58) == -1) ? ("extrautils2:" + texture) : texture;
            final TextureAtlasSprite value = entry.getValue();
            if (value != null) {
                map.setTextureEntry(value);
                Textures.sprites.put((Object)texture, (Object)value);
            }
            else {
                Textures.sprites.put((Object)texture, (Object)map.func_174942_a(new ResourceLocation(name)));
            }
        }
        for (final IXUItem item2 : XUItem.items) {
            item2.postTextureRegister();
        }
        for (final XUItemBlock itemBlock2 : XUItemBlock.itemBlocks) {
            itemBlock2.postTextureRegister();
        }
        for (final XUBlock block2 : XUBlock.blocks) {
            block2.postTextureRegister();
        }
    }
    
    @SubscribeEvent
    public void registerModels(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> modelRegistry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        final IBakedModel missingModel = event.getModelManager().func_174951_a();
        if (ExtraUtils2.deobf_folder) {
            this.modelLocations = new ArrayList<ModelResourceLocation>();
        }
        Item item = null;
        for (final IXUItem xuItems : XUItem.items) {
            item = (Item)xuItems;
            final int maxMetadata = xuItems.getMaxMetadata();
            if (maxMetadata == 0) {
                ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)ItemMesher.INSTANCE);
                final ModelResourceLocation modelResourceLocation = getModelResourceLocation(item);
                ModelLoader.setCustomModelResourceLocation(item, 0, modelResourceLocation);
                if (xuItems.allowOverride() && !this.checkMissingModelLocation(modelRegistry, missingModel, modelResourceLocation)) {
                    continue;
                }
                modelRegistry.func_82595_a((Object)modelResourceLocation, (Object)xuItems.createModel(0));
            }
            else {
                ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)ItemMesher.INSTANCE);
                final ModelResourceLocation genericLocation = getModelResourceLocation(item);
                if (!xuItems.allowOverride() || this.checkMissingModelLocation(modelRegistry, missingModel, genericLocation)) {
                    modelRegistry.func_82595_a((Object)genericLocation, (Object)xuItems.createModel(0));
                }
                for (int i = 0; i <= maxMetadata; ++i) {
                    ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new ItemMesherItem(xuItems));
                    final ModelResourceLocation modelResourceLocation2 = getModelResourceLocation(item, i, xuItems);
                    ModelLoader.setCustomModelResourceLocation(item, i, modelResourceLocation2);
                    if (!xuItems.allowOverride() || this.checkMissingModelLocation(modelRegistry, missingModel, modelResourceLocation2)) {
                        modelRegistry.func_82595_a((Object)modelResourceLocation2, (Object)xuItems.createModel(i));
                    }
                }
            }
        }
        for (final XUItemBlock item2 : XUItemBlock.itemBlocks) {
            ModelLoader.setCustomMeshDefinition((Item)item2, (ItemMeshDefinition)ItemMesher.INSTANCE);
            final ModelResourceLocation location = getModelResourceLocation((Item)item2);
            ModelLoader.setCustomStateMapper((Block)item2.field_150939_a, (IStateMapper)new StateMapperBase() {
                @Nonnull
                protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
                    return location;
                }
            });
            if (item2.field_150939_a.allowOverride() && !this.checkMissingModelLocation(modelRegistry, missingModel, location)) {
                continue;
            }
            modelRegistry.func_82595_a((Object)location, (Object)item2.field_150939_a.createItemBlockPassThruModel(item2));
        }
        for (final XUBlock block : XUBlock.blocks) {
            event.getModelManager().func_174954_c().func_178121_a((Block)block, (IStateMapper)this.createStateMapper());
            for (final Map.Entry<IBlockState, ModelResourceLocation> entry : this.createStateMapper().func_178130_a((Block)block).entrySet()) {
                final ModelResourceLocation location2 = entry.getValue();
                if (block.allowOverride() && !this.checkMissingModelLocation(modelRegistry, missingModel, location2)) {
                    continue;
                }
                final PassthruModelBlock passthruModelBlock = block.createPassthruModel(entry.getKey(), location2);
                modelRegistry.func_82595_a((Object)location2, (Object)passthruModelBlock);
            }
        }
        if (ExtraUtils2.deobf_folder) {
            this.modelLocations.sort(Comparator.comparing((Function<? super ModelResourceLocation, ? extends Comparable>)ModelResourceLocation::toString));
            final File file = new File(new File(new File("."), "debug_text"), "debug_model_locations.txt");
            if (file.getParentFile() != null && file.getParentFile().mkdirs()) {
                LogHelper.fine("Making Debug Text Directory", new Object[0]);
            }
            try (final PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
                out.println("# Extra Utilities uses a built-in model system. However if you create json models for the following, they will be used instead.");
                out.println();
                out.println("## Blocks");
                final HashSet<XUItemBlock> notedItemBlocks = new HashSet<XUItemBlock>(XUItemBlock.itemBlocks);
                notedItemBlocks.removeIf(item -> !item.field_150939_a.allowOverride());
                for (final XUBlock block2 : XUBlock.blocks) {
                    if (block2.allowOverride()) {
                        final ResourceLocation nameForObject = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block2);
                        out.println("# " + new ItemStack((Block)block2).func_82833_r());
                        out.println("blockstates/" + nameForObject.func_110623_a() + ".json");
                        out.println("variants={");
                        for (final String s : this.createStateMapper().func_178130_a((Block)block2).values().stream().map((Function<? super Object, ?>)ModelResourceLocation::func_177518_c).sorted().collect((Collector<? super Object, ?, List<Object>>)Collectors.toList())) {
                            out.println("\t" + s);
                        }
                        out.println("}");
                        out.println("");
                        final Item itemFromBlock = Item.func_150898_a((Block)block2);
                        if (itemFromBlock instanceof XUItemBlock) {
                            out.println("extrautils2/models/item/" + nameForObject.func_110623_a() + ".json");
                            notedItemBlocks.remove(itemFromBlock);
                        }
                        out.println("");
                    }
                }
                if (!notedItemBlocks.isEmpty()) {
                    out.println();
                    out.println("## Additional Item Blocks");
                    for (final XUItemBlock item3 : notedItemBlocks) {
                        if (item3.field_150939_a.allowOverride()) {
                            final ResourceLocation nameForObject = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)item3.field_150939_a);
                            out.println("# " + new ItemStack((Block)item3.field_150939_a).func_82833_r());
                            out.println("models/item/" + nameForObject.func_110623_a() + ".json");
                            out.println("");
                        }
                    }
                }
                out.println();
                out.println("## Items");
                for (final IXUItem xuItems2 : XUItem.items) {
                    if (!xuItems2.allowOverride()) {
                        continue;
                    }
                    final Item item4 = (Item)xuItems2;
                    final int maxMetadata2 = xuItems2.getMaxMetadata();
                    if (maxMetadata2 == 0) {
                        final ModelResourceLocation modelResourceLocation3 = getModelResourceLocation(item4);
                        out.println("# " + new ItemStack(item4).func_82833_r());
                        out.println("models/item/" + modelResourceLocation3.func_110623_a() + ".json");
                        out.println("");
                    }
                    else {
                        for (int j = 0; j <= maxMetadata2; ++j) {
                            final ModelResourceLocation modelResourceLocation4 = getModelResourceLocation(item4, j, xuItems2);
                            out.println("# " + new ItemStack(item4, 1, j).func_82833_r());
                            out.println("models/item/" + modelResourceLocation4.func_110623_a() + ".json");
                            out.println("");
                        }
                    }
                }
            }
            catch (final IOException err) {
                err.printStackTrace();
            }
        }
    }
    
    @Nonnull
    private DefaultStateMapper createStateMapper() {
        return new DefaultStateMapper() {
            @Nonnull
            public String func_178131_a(final Map<IProperty<?>, Comparable<?>> values) {
                final StringBuilder stringbuilder = new StringBuilder();
                for (final Map.Entry<IProperty<?>, Comparable<?>> entry : values.entrySet()) {
                    final IProperty<?> iproperty = entry.getKey();
                    if (iproperty instanceof IMetaProperty) {
                        continue;
                    }
                    if (stringbuilder.length() != 0) {
                        stringbuilder.append(",");
                    }
                    stringbuilder.append(iproperty.func_177701_a());
                    stringbuilder.append("=");
                    stringbuilder.append(this.subGetPropName(iproperty, entry.getValue()));
                }
                if (stringbuilder.length() == 0) {
                    stringbuilder.append("normal");
                }
                return stringbuilder.toString();
            }
            
            private <T extends Comparable<T>> String subGetPropName(final IProperty<T> property, final Comparable<?> value) {
                return property.func_177702_a((Comparable)value);
            }
        };
    }
    
    public boolean checkMissingModelLocation(final IRegistry<ModelResourceLocation, IBakedModel> modelRegistry, final IBakedModel missingModel, final ModelResourceLocation modelResourceLocation) {
        if (ExtraUtils2.deobf_folder && !this.modelLocations.contains(modelResourceLocation)) {
            this.modelLocations.add(modelResourceLocation);
        }
        return this.isMissingModel((IBakedModel)modelRegistry.func_82594_a((Object)modelResourceLocation), missingModel);
    }
    
    public boolean isMissingModel(final IBakedModel model, final IBakedModel missingModel) {
        return model == null || model == missingModel || missingModel.equals(model) || (model instanceof PassthruModelBlock || model instanceof PassthruModelItem || model instanceof PassthruModelItemBlock) || "net.minecraftforge.client.model.FancyMissingModel$BakedModel".equals(model.getClass().getName());
    }
    
    static {
        textureNames = Maps.newHashMap();
        simpleCompositeTextureCache = new HashMap<TextureAtlasSprite, List<TextureComponent>>();
        simpleCompostiteFunction = (textureAtlasSprite -> ImmutableList.of((Object)new TextureComponent(textureAtlasSprite, 0, 0, 16, 16)));
        texCreators = new HashMap<String, Supplier<TextureAtlasSprite>>();
        MinecraftForge.EVENT_BUS.register((Object)new Textures());
    }
    
    public static class XUStateMapper extends DefaultStateMapper
    {
        static final XUStateMapper INSTANCE;
        
        @Nonnull
        public String func_178131_a(final Map<IProperty<?>, Comparable<?>> values) {
            final HashMap<IProperty<?>, Comparable<?>> map = new HashMap<IProperty<?>, Comparable<?>>(values);
            final Iterator<Map.Entry<IProperty<?>, Comparable<?>>> iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<IProperty<?>, Comparable<?>> entry = iterator.next();
                final IProperty<?> key = entry.getKey();
                if (key instanceof IMetaProperty && !((IMetaProperty)key).isVisible()) {
                    iterator.remove();
                }
            }
            return super.func_178131_a((Map)map);
        }
        
        static {
            INSTANCE = new XUStateMapper();
        }
    }
    
    public static class ItemMesher implements ItemMeshDefinition
    {
        public static final ItemMesher INSTANCE;
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            return Textures.getModelResourceLocation(stack.func_77973_b());
        }
        
        static {
            INSTANCE = new ItemMesher();
        }
    }
    
    public static class ItemMesherItem implements ItemMeshDefinition
    {
        final IXUItem item;
        
        public ItemMesherItem(final IXUItem item) {
            this.item = item;
        }
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            int meta = stack.func_77952_i();
            if (meta < 0) {
                meta = 0;
            }
            else if (meta > this.item.getMaxMetadata()) {
                meta = this.item.getMaxMetadata();
            }
            return Textures.getModelResourceLocation(stack.func_77973_b(), meta, this.item);
        }
    }
}
