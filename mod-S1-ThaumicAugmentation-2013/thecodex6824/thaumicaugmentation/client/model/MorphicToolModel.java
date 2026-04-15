// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraftforge.client.ItemModelMesherForge;
import org.apache.logging.log4j.Level;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.HashSet;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraftforge.client.model.IModel;

public class MorphicToolModel implements IModel
{
    protected static final List<ResourceLocation> DEPS;
    
    public Collection<ResourceLocation> getDependencies() {
        return MorphicToolModel.DEPS;
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IModel base = ModelLoaderRegistry.getModelOrLogError((ResourceLocation)MorphicToolModel.DEPS.get(0), "Could not get base item model");
        final IBakedModel baseBaked = base.bake(base.getDefaultState(), DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
        return (IBakedModel)new BakedModel(baseBaked);
    }
    
    static {
        DEPS = (List)ImmutableList.of((Object)new ResourceLocation("thaumcraft", "item/enchanted_placeholder"));
    }
    
    public static class Loader implements ICustomModelLoader
    {
        public boolean accepts(final ResourceLocation loc) {
            return loc.func_110624_b().equals("ta_special") && loc.func_110623_a().equals("morphic_tool");
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            return (IModel)new MorphicToolModel();
        }
        
        public void func_110549_a(final IResourceManager resourceManager) {
        }
    }
    
    public static class BakedModel implements IBakedModel
    {
        protected static final HashSet<ResourceLocation> WARNED_ITEMS;
        protected IBakedModel wrappedFallback;
        protected ItemOverrideList handler;
        
        protected BakedModel(final IBakedModel wrappedModel) {
            this.wrappedFallback = wrappedModel;
            this.handler = new ItemOverrideList(ImmutableList.of()) {
                public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                    IBakedModel model = null;
                    ItemStack disp = ItemStack.field_190927_a;
                    final IMorphicTool tool = (IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
                    if (tool != null) {
                        disp = tool.getDisplayStack();
                        if (disp.func_190926_b()) {
                            disp = tool.getFunctionalStack();
                        }
                        if (!disp.func_190926_b()) {
                            model = Minecraft.func_71410_x().func_175599_af().func_184393_a(disp, world, entity);
                        }
                    }
                    if (model == null) {
                        model = BakedModel.this.wrappedFallback.func_188617_f().handleItemState(BakedModel.this.wrappedFallback, stack, world, entity);
                        disp = stack;
                    }
                    try {
                        for (int i = 0; i < 10; ++i) {
                            final IBakedModel next = model.func_188617_f().handleItemState(model, disp, world, entity);
                            if (next == model) {
                                return model;
                            }
                            model = next;
                        }
                    }
                    catch (final Exception ex) {
                        if (BakedModel.WARNED_ITEMS.add(stack.func_77973_b().getRegistryName())) {
                            ThaumicAugmentation.getLogger().debug("Model for item {} threw an exception", (Object)stack.func_77973_b().getRegistryName());
                            ThaumicAugmentation.getLogger().catching(Level.DEBUG, (Throwable)ex);
                        }
                        return model;
                    }
                    if (BakedModel.WARNED_ITEMS.add(stack.func_77973_b().getRegistryName())) {
                        ThaumicAugmentation.getLogger().debug("Model for item {} was too recursive, this might be a bug", (Object)stack.func_77973_b().getRegistryName());
                    }
                    return model;
                }
                
                @Nullable
                public ResourceLocation func_188021_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                    ItemStack disp = ItemStack.field_190927_a;
                    final IMorphicTool tool = (IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
                    if (tool != null) {
                        disp = tool.getDisplayStack();
                        if (disp.func_190926_b()) {
                            disp = tool.getFunctionalStack();
                        }
                    }
                    final ItemModelMesher m = Minecraft.func_71410_x().func_175599_af().func_175037_a();
                    if (!disp.func_190926_b()) {
                        ResourceLocation r = m.func_178089_a(disp).func_188617_f().func_188021_a(disp, world, entity);
                        if (r == null) {
                            r = (ResourceLocation)((ItemModelMesherForge)m).getLocation(disp);
                        }
                        return r;
                    }
                    ResourceLocation r = BakedModel.this.wrappedFallback.func_188617_f().func_188021_a(stack, world, entity);
                    if (r == null) {
                        r = (ResourceLocation)((ItemModelMesherForge)m).getLocation(disp);
                    }
                    return r;
                }
            };
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return Collections.emptyList();
        }
        
        public ItemOverrideList func_188617_f() {
            return this.handler;
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.wrappedFallback.func_177554_e();
        }
        
        public boolean func_177555_b() {
            return this.wrappedFallback.func_177555_b();
        }
        
        public boolean func_188618_c() {
            return this.wrappedFallback.func_188618_c();
        }
        
        public boolean func_177556_c() {
            return this.wrappedFallback.func_177556_c();
        }
        
        public ItemCameraTransforms func_177552_f() {
            return this.wrappedFallback.func_177552_f();
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, this.wrappedFallback.handlePerspective(cameraTransformType).getValue());
        }
        
        static {
            WARNED_ITEMS = new HashSet<ResourceLocation>();
        }
    }
}
