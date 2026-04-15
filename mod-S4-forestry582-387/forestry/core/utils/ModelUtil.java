// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import com.google.common.collect.Maps;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.client.resources.IResource;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import com.google.common.base.Charsets;
import java.io.Reader;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraftforge.client.model.SimpleModelState;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.IResourceManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelUtil
{
    private static final Map<ResourceLocation, ModelBlockDefinition> blockDefinitions;
    
    public static boolean resourceExists(final ResourceLocation location) {
        final IResourceManager resourceManager = Minecraft.func_71410_x().func_110442_L();
        try {
            resourceManager.func_110536_a(location);
            return true;
        }
        catch (final IOException e) {
            return false;
        }
    }
    
    @Nullable
    public static IBakedModel getModel(final ItemStack stack) {
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        if (renderItem == null || renderItem.func_175037_a() == null) {
            return null;
        }
        return renderItem.func_175037_a().func_178089_a(stack);
    }
    
    public static SimpleModelState loadModelState(final ResourceLocation location) {
        return new SimpleModelState(PerspectiveMapWrapper.getTransforms(loadTransformFromJson(location)));
    }
    
    private static ItemCameraTransforms loadTransformFromJson(final ResourceLocation location) {
        try (final Reader reader = getReaderForResource(location)) {
            return ModelBlock.func_178307_a(reader).func_181682_g();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return ItemCameraTransforms.field_178357_a;
        }
    }
    
    private static Reader getReaderForResource(final ResourceLocation location) throws IOException {
        final ResourceLocation file = new ResourceLocation(location.func_110624_b(), location.func_110623_a() + ".json");
        final IResource iresource = Minecraft.func_71410_x().func_110442_L().func_110536_a(file);
        return new BufferedReader(new InputStreamReader(iresource.func_110527_b(), Charsets.UTF_8));
    }
    
    public static ModelBlockDefinition getModelBlockDefinition(final ResourceLocation location) {
        try {
            final ResourceLocation resourcelocation = getBlockstateLocation(location);
            return ModelUtil.blockDefinitions.computeIfAbsent(resourcelocation, k -> loadMultipartMBD(location, resourcelocation));
        }
        catch (final Exception exception) {
            Log.error("Failed to getModelBlockDefinition", exception);
            return new ModelBlockDefinition((List)new ArrayList());
        }
    }
    
    private static ResourceLocation getBlockstateLocation(final ResourceLocation location) {
        return new ResourceLocation(location.func_110624_b(), "blockstates/" + location.func_110623_a() + ".json");
    }
    
    private static ModelBlockDefinition loadMultipartMBD(final ResourceLocation location, final ResourceLocation fileIn) {
        final List<ModelBlockDefinition> list = Lists.newArrayList();
        final Minecraft mc = Minecraft.func_71410_x();
        final IResourceManager manager = mc.func_110442_L();
        try {
            for (final IResource resource : manager.func_135056_b(fileIn)) {
                list.add(loadModelBlockDefinition(location, resource));
            }
        }
        catch (final IOException e) {
            throw new RuntimeException("Encountered an exception when loading model definition of model " + fileIn, e);
        }
        return new ModelBlockDefinition((List)list);
    }
    
    private static ModelBlockDefinition loadModelBlockDefinition(final ResourceLocation location, final IResource resource) {
        InputStream inputStream = null;
        ModelBlockDefinition definition;
        try {
            inputStream = resource.func_110527_b();
            definition = ModelBlockDefinition.parseFromReader((Reader)new InputStreamReader(inputStream, Charsets.UTF_8), location);
        }
        catch (final Exception exception) {
            throw new RuntimeException("Encountered an exception when loading model definition of '" + location + "' from: '" + resource.func_177241_a() + "' in resourcepack: '" + resource.func_177240_d() + "'", exception);
        }
        finally {
            IOUtils.closeQuietly(inputStream);
        }
        return definition;
    }
    
    static {
        blockDefinitions = Maps.newHashMap();
    }
}
