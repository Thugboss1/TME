// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.utils;

import com.google.common.collect.Maps;
import c4.conarm.lib.client.DynamicTextureHelper;
import net.minecraft.client.resources.IResourceManager;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.client.CustomTextureCreator;
import gnu.trove.map.hash.TIntObjectHashMap;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import slimeknights.tconstruct.library.client.model.format.AmmoPosition;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.io.IOException;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import slimeknights.tconstruct.library.client.model.ToolModel;
import slimeknights.tconstruct.library.client.model.ModifierModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import slimeknights.tconstruct.library.client.model.ModifierModelLoader;
import org.apache.commons.io.FilenameUtils;
import slimeknights.tconstruct.library.client.model.format.ToolModelOverride;
import slimeknights.tconstruct.library.client.model.MaterialModel;
import slimeknights.tconstruct.library.client.model.MaterialModelLoader;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import c4.conarm.ConstructsArmory;
import slimeknights.tconstruct.library.client.model.ModelHelper;
import net.minecraftforge.client.model.IModel;
import javax.annotation.Nonnull;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.client.model.ICustomModelLoader;

public class ArmorModelLoader implements ICustomModelLoader
{
    public static String EXTENSION;
    private static final Map<ResourceLocation, ArmorCore> modelItemMap;
    
    public static void addPartMapping(final ResourceLocation resourceLocation, final ArmorCore armor) {
        ArmorModelLoader.modelItemMap.put(resourceLocation, armor);
    }
    
    public boolean accepts(@Nonnull final ResourceLocation modelLocation) {
        return modelLocation.func_110623_a().endsWith(ArmorModelLoader.EXTENSION);
    }
    
    @Nonnull
    public IModel loadModel(@Nonnull final ResourceLocation modelLocation) {
        try {
            final Map<String, String> textures = ModelHelper.loadTexturesFromJson(modelLocation);
            final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)ModelHelper.loadTransformFromJson(modelLocation);
            final ImmutableList<ToolModelOverride> overrides = (ImmutableList<ToolModelOverride>)ModelHelper.loadToolModelOverridesFromJson(modelLocation);
            final AmmoPosition ammoPosition = ModelHelper.loadAmmoPositionFromJson(modelLocation);
            Float[] rotations = ModelHelper.loadLayerRotations(modelLocation);
            if (rotations.length > 0 && textures.size() != rotations.length) {
                ConstructsArmory.logger.error("Armormodel {} has invalid layerrotation entry: Size should be {} but is {}; Skipping rotations.", (Object)modelLocation, (Object)textures.size(), (Object)rotations.length);
                rotations = new Float[0];
            }
            final ImmutableList.Builder<ResourceLocation> defaultTextureListBuilder = (ImmutableList.Builder<ResourceLocation>)ImmutableList.builder();
            final List<MaterialModel> parts = Lists.newArrayList();
            final List<MaterialModel> brokenParts = Lists.newArrayList();
            final ArmorCore armorCore = ArmorModelLoader.modelItemMap.get(MaterialModelLoader.getReducedPath(modelLocation));
            for (final Map.Entry<String, String> entry : textures.entrySet()) {
                final String name = entry.getKey();
                try {
                    int i;
                    List<MaterialModel> listToAdd;
                    if (name.startsWith("layer")) {
                        i = Integer.valueOf(name.substring(5));
                        listToAdd = parts;
                    }
                    else {
                        if (!name.startsWith("broken")) {
                            ConstructsArmory.logger.warn("Armormodel {} has invalid texture entry {}; Skipping layer.", (Object)modelLocation, (Object)name);
                            continue;
                        }
                        i = Integer.valueOf(name.substring(6));
                        listToAdd = brokenParts;
                    }
                    final ResourceLocation location = new ResourceLocation((String)entry.getValue());
                    final MaterialModel partModel = new MaterialModel(ImmutableList.of((Object)location));
                    while (listToAdd.size() <= i) {
                        listToAdd.add(null);
                    }
                    listToAdd.set(i, partModel);
                    defaultTextureListBuilder.add((Object)location);
                    this.registerCustomTextures(i, location, armorCore);
                }
                catch (final NumberFormatException e) {
                    ConstructsArmory.logger.error("Armormodel {} has invalid texture entry {}; Skipping layer.", (Object)modelLocation, (Object)name);
                }
            }
            for (final ToolModelOverride override : overrides) {
                for (final Map.Entry<String, String> entry2 : override.textures.entrySet()) {
                    final String name2 = entry2.getKey();
                    try {
                        int j;
                        TIntObjectHashMap<MaterialModel> mapToAdd;
                        if (name2.startsWith("layer")) {
                            j = Integer.valueOf(name2.substring(5));
                            mapToAdd = (TIntObjectHashMap<MaterialModel>)override.partModelReplacement;
                        }
                        else {
                            if (!name2.startsWith("broken")) {
                                ConstructsArmory.logger.warn("Armormodel {} has invalid texture override entry {}; Skipping layer.", (Object)modelLocation, (Object)name2);
                                continue;
                            }
                            j = Integer.valueOf(name2.substring(6));
                            mapToAdd = (TIntObjectHashMap<MaterialModel>)override.brokenPartModelReplacement;
                        }
                        final ResourceLocation location2 = new ResourceLocation((String)entry2.getValue());
                        final MaterialModel partModel2 = new MaterialModel(ImmutableList.of((Object)location2));
                        mapToAdd.put(j, (Object)partModel2);
                        this.registerCustomTextures(j, location2, armorCore);
                    }
                    catch (final NumberFormatException e2) {
                        ConstructsArmory.logger.error("Armormodel {} has invalid texture entry {}; Skipping layer.", (Object)modelLocation, (Object)name2);
                    }
                }
            }
            final String toolName = FilenameUtils.getBaseName(modelLocation.func_110623_a());
            ModifierModel modifiers = null;
            try {
                final IModel mods = ModelLoaderRegistry.getModel(ModifierModelLoader.getLocationForToolModifiers(modelLocation.func_110624_b(), toolName));
                if (mods == null || !(mods instanceof ModifierModel)) {
                    ConstructsArmory.logger.trace("Armormodel {} does not have any modifiers associated with it. Be sure that the Armors internal name, the Armormodels filename and the name used inside the Modifier Model Definition match!", (Object)modelLocation);
                }
                else {
                    modifiers = (ModifierModel)mods;
                    for (final ToolModelOverride toolModelOverride : overrides) {
                        if (toolModelOverride.modifierSuffix != null) {
                            final String modifierName = toolName + toolModelOverride.modifierSuffix;
                            final IModel extraModel = ModelLoaderRegistry.getModel(ModifierModelLoader.getLocationForToolModifiers(modelLocation.func_110624_b(), modifierName));
                            if (!(extraModel instanceof ModifierModel)) {
                                continue;
                            }
                            final ModifierModel overriddenModifierModel = new ModifierModel();
                            for (final Map.Entry<String, String> entry3 : modifiers.getModels().entrySet()) {
                                overriddenModifierModel.addModelForModifier((String)entry3.getKey(), (String)entry3.getValue());
                            }
                            for (final Map.Entry<String, String> entry3 : ((ModifierModel)extraModel).getModels().entrySet()) {
                                overriddenModifierModel.addModelForModifier((String)entry3.getKey(), (String)entry3.getValue());
                            }
                            toolModelOverride.overrideModifierModel = overriddenModifierModel;
                        }
                    }
                }
            }
            catch (final Exception e3) {
                ConstructsArmory.logger.error((Object)e3);
                modifiers = null;
            }
            return (IModel)new ToolModel(defaultTextureListBuilder.build(), (List)parts, (List)brokenParts, rotations, modifiers, (ImmutableMap)transforms, (ImmutableList)overrides, ammoPosition);
        }
        catch (final IOException e4) {
            ConstructsArmory.logger.error("Could not load multimodel {}", (Object)modelLocation.toString());
            return ModelLoaderRegistry.getMissingModel();
        }
    }
    
    private void registerCustomTextures(final int i, final ResourceLocation resourceLocation, final ArmorCore armorCore) {
        if (armorCore == null) {
            CustomTextureCreator.registerTexture(resourceLocation);
        }
        else {
            for (final IToolPart part : armorCore.getRequiredComponents().get(i).getPossibleParts()) {
                CustomTextureCreator.registerTextureForPart(resourceLocation, part);
            }
        }
    }
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        DynamicTextureHelper.refreshCache();
    }
    
    static {
        ArmorModelLoader.EXTENSION = ".conarm";
        modelItemMap = Maps.newHashMap();
    }
}
