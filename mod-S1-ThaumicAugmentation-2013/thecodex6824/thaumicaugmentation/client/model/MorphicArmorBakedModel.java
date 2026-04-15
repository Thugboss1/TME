// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraftforge.client.ItemModelMesherForge;
import org.apache.logging.log4j.Level;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import thecodex6824.thaumicaugmentation.client.renderer.item.MorphicArmorWrappingTEISR;
import thecodex6824.thaumicaugmentation.client.renderer.item.MorphicWrappingTEISR;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import java.util.HashSet;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class MorphicArmorBakedModel implements IBakedModel
{
    protected static final HashSet<ResourceLocation> WARNED_ITEMS;
    protected IBakedModel wrappedFallback;
    protected ModelResourceLocation wrappedLoc;
    protected ItemOverrideList handler;
    
    public MorphicArmorBakedModel(final IBakedModel wrappedModel) {
        this.wrappedFallback = wrappedModel;
        this.handler = new ItemOverrideList(ImmutableList.of()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                IBakedModel model = null;
                ItemStack disp = MorphicArmorHelper.getMorphicArmor(stack);
                if (disp.func_190926_b()) {
                    model = MorphicArmorBakedModel.this.wrappedFallback.func_188617_f().handleItemState(MorphicArmorBakedModel.this.wrappedFallback, stack, world, entity);
                    disp = stack;
                }
                else {
                    if (!(stack.func_77973_b().getTileEntityItemStackRenderer() instanceof MorphicWrappingTEISR)) {
                        stack.func_77973_b().setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new MorphicArmorWrappingTEISR());
                    }
                    model = Minecraft.func_71410_x().func_175599_af().func_184393_a(disp, world, entity);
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
                catch (final Throwable ex) {
                    if (MorphicArmorBakedModel.WARNED_ITEMS.add(stack.func_77973_b().getRegistryName())) {
                        ThaumicAugmentation.getLogger().debug("Model for armor item {} threw an exception", (Object)stack.func_77973_b().getRegistryName());
                        ThaumicAugmentation.getLogger().catching(Level.DEBUG, ex);
                    }
                    return model;
                }
                if (MorphicArmorBakedModel.WARNED_ITEMS.add(stack.func_77973_b().getRegistryName())) {
                    ThaumicAugmentation.getLogger().debug("Model for armor item {} was too recursive, this might be a bug", (Object)stack.func_77973_b().getRegistryName());
                }
                return model;
            }
            
            @Nullable
            public ResourceLocation func_188021_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                final ItemModelMesher m = Minecraft.func_71410_x().func_175599_af().func_175037_a();
                final ItemStack disp = MorphicArmorHelper.getMorphicArmor(stack);
                if (!disp.func_190926_b()) {
                    ResourceLocation r = m.func_178089_a(disp).func_188617_f().func_188021_a(disp, world, entity);
                    if (r == null) {
                        r = (ResourceLocation)MiscModels.getOriginalArmorModel(((ItemModelMesherForge)m).getLocation(disp));
                    }
                    return r;
                }
                ResourceLocation r = MorphicArmorBakedModel.this.wrappedFallback.func_188617_f().func_188021_a(stack, world, entity);
                if (r == null) {
                    r = (ResourceLocation)MiscModels.getOriginalArmorModel(((ItemModelMesherForge)m).getLocation(stack));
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
