// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.common.model.IModelState;
import blusunrize.immersiveengineering.client.models.IESmartObjModel;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.List;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.base.Function;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.common.items.ItemIEBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import blusunrize.immersiveengineering.client.models.smart.FeedthroughModel;
import blusunrize.immersiveengineering.client.models.ModelConveyor;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.client.models.ModelCoresample;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Map;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.HashMap;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ImmersiveModelRegistry
{
    public static ImmersiveModelRegistry instance;
    private static final ImmutableMap<String, String> flipData;
    private HashMap<ModelResourceLocation, ItemModelReplacement> itemModelReplacements;
    
    public ImmersiveModelRegistry() {
        this.itemModelReplacements = new HashMap<ModelResourceLocation, ItemModelReplacement>();
    }
    
    @SubscribeEvent
    public void onModelBakeEvent(final ModelBakeEvent event) {
        for (final Map.Entry<ModelResourceLocation, ItemModelReplacement> entry : this.itemModelReplacements.entrySet()) {
            final IBakedModel object = (IBakedModel)event.getModelRegistry().func_82594_a((Object)entry.getKey());
            if (object != null) {
                try {
                    event.getModelRegistry().func_82595_a((Object)entry.getKey(), (Object)entry.getValue().createBakedModel(object));
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
        ModelResourceLocation mLoc = new ModelResourceLocation(new ResourceLocation("immersiveengineering", IEContent.itemCoresample.itemName), "inventory");
        event.getModelRegistry().func_82595_a((Object)mLoc, (Object)new ModelCoresample());
        final ConveyorHandler.IConveyorBelt belt = ConveyorHandler.getConveyor(new ResourceLocation("immersiveengineering", "conveyor"), null);
        final ModelConveyor modelConveyor = new ModelConveyor(belt);
        mLoc = new ModelResourceLocation(new ResourceLocation("immersiveengineering", "conveyor"), "normal");
        event.getModelRegistry().func_82595_a((Object)mLoc, (Object)modelConveyor);
        mLoc = new ModelResourceLocation(new ResourceLocation("immersiveengineering", "conveyor"), "inventory");
        event.getModelRegistry().func_82595_a((Object)mLoc, (Object)modelConveyor);
        mLoc = new ModelResourceLocation(new ResourceLocation("immersiveengineering", "connector"), "inventory,type=feedthrough");
        event.getModelRegistry().func_82595_a((Object)mLoc, (Object)new FeedthroughModel());
    }
    
    public void registerCustomItemModel(final ItemStack stack, final ItemModelReplacement replacement) {
        if (stack.func_77973_b() instanceof ItemIEBase) {
            ResourceLocation loc;
            if (((ItemIEBase)stack.func_77973_b()).getSubNames() != null && ((ItemIEBase)stack.func_77973_b()).getSubNames().length > 0) {
                loc = new ResourceLocation("immersiveengineering", ((ItemIEBase)stack.func_77973_b()).itemName + "/" + ((ItemIEBase)stack.func_77973_b()).getSubNames()[stack.func_77960_j()]);
            }
            else {
                loc = new ResourceLocation("immersiveengineering", ((ItemIEBase)stack.func_77973_b()).itemName);
            }
            this.itemModelReplacements.put(new ModelResourceLocation(loc, "inventory"), replacement);
        }
    }
    
    static {
        ImmersiveModelRegistry.instance = new ImmersiveModelRegistry();
        flipData = ImmutableMap.of((Object)"flip-v", (Object)String.valueOf(true));
    }
    
    public abstract static class ItemModelReplacement
    {
        public abstract IBakedModel createBakedModel(final IBakedModel p0);
    }
    
    public static class ItemModelReplacement_OBJ extends ItemModelReplacement
    {
        String objPath;
        HashMap<ItemCameraTransforms.TransformType, Matrix4> transformationMap;
        boolean dynamic;
        
        public ItemModelReplacement_OBJ(final String path, final boolean dynamic) {
            this.transformationMap = new HashMap<ItemCameraTransforms.TransformType, Matrix4>();
            this.objPath = path;
            this.dynamic = dynamic;
            for (final ItemCameraTransforms.TransformType t : ItemCameraTransforms.TransformType.values()) {
                this.transformationMap.put(t, new Matrix4());
            }
        }
        
        public ItemModelReplacement_OBJ setTransformations(final ItemCameraTransforms.TransformType type, final Matrix4 matrix) {
            this.transformationMap.put(type, matrix);
            return this;
        }
        
        @Override
        public IBakedModel createBakedModel(final IBakedModel existingModel) {
            try {
                final Function<ResourceLocation, TextureAtlasSprite> textureGetter = (Function<ResourceLocation, TextureAtlasSprite>)new Function<ResourceLocation, TextureAtlasSprite>() {
                    public TextureAtlasSprite apply(final ResourceLocation location) {
                        return Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString());
                    }
                };
                final ResourceLocation modelLocation = new ResourceLocation(this.objPath);
                OBJModel objModel = (OBJModel)OBJLoader.INSTANCE.loadModel(modelLocation);
                objModel = (OBJModel)objModel.process(ImmersiveModelRegistry.flipData);
                final ImmutableMap.Builder<String, TextureAtlasSprite> builder = (ImmutableMap.Builder<String, TextureAtlasSprite>)ImmutableMap.builder();
                builder.put((Object)ModelLoader.White.LOCATION.toString(), (Object)ModelLoader.White.INSTANCE);
                final TextureAtlasSprite missing = (TextureAtlasSprite)textureGetter.apply((Object)new ResourceLocation("missingno"));
                for (final String s : objModel.getMatLib().getMaterialNames()) {
                    if (objModel.getMatLib().getMaterial(s).getTexture().getTextureLocation().func_110623_a().startsWith("#")) {
                        IELogger.error("OBJLoader: Unresolved texture '{}' for obj model '{}'", objModel.getMatLib().getMaterial(s).getTexture().getTextureLocation().func_110623_a(), modelLocation);
                        builder.put((Object)s, (Object)missing);
                    }
                    else {
                        builder.put((Object)s, textureGetter.apply((Object)objModel.getMatLib().getMaterial(s).getTexture().getTextureLocation()));
                    }
                }
                return (IBakedModel)new IESmartObjModel(existingModel, objModel, (IModelState)new OBJModel.OBJState((List)Lists.newArrayList((Object[])new String[] { "OBJModel.Group.All.Key" }), true), DefaultVertexFormats.field_176599_b, (ImmutableMap<String, TextureAtlasSprite>)builder.build(), this.transformationMap, this.dynamic);
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
