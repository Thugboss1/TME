// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import net.minecraft.tileentity.TileEntity;
import java.util.Collections;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import cofh.thermalexpansion.block.storage.BlockStrongbox;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import cofh.core.render.RenderUtils;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.texture.TextureUtils;
import cofh.thermalexpansion.render.model.ModelStrongbox;
import net.minecraft.util.ResourceLocation;
import codechicken.lib.render.particle.IModelParticleProvider;
import codechicken.lib.render.item.IItemRenderer;
import cofh.thermalexpansion.block.storage.TileStrongbox;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderStrongbox extends TileEntitySpecialRenderer<TileStrongbox> implements IItemRenderer, IModelParticleProvider
{
    private static final ResourceLocation[] TEXTURES;
    public static final RenderStrongbox INSTANCE;
    private static ModelStrongbox model;
    
    public static void initialize() {
        RenderStrongbox.TEXTURES[0] = new ResourceLocation("thermalexpansion:textures/blocks/storage/strongbox_0.png");
        RenderStrongbox.TEXTURES[1] = new ResourceLocation("thermalexpansion:textures/blocks/storage/strongbox_1.png");
        RenderStrongbox.TEXTURES[2] = new ResourceLocation("thermalexpansion:textures/blocks/storage/strongbox_2.png");
        RenderStrongbox.TEXTURES[3] = new ResourceLocation("thermalexpansion:textures/blocks/storage/strongbox_3.png");
        RenderStrongbox.TEXTURES[4] = new ResourceLocation("thermalexpansion:textures/blocks/storage/strongbox_4.png");
        RenderStrongbox.TEXTURES[5] = new ResourceLocation("thermalexpansion:textures/blocks/storage/strongbox_c.png");
    }
    
    public void render(final int type, final int access, final int facing, final double x, final double y, final double z) {
        TextureUtils.changeTexture(RenderStrongbox.TEXTURES[type]);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y + 1.0, z + 1.0);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b((float)RenderUtils.facingAngle[facing], 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        GlStateManager.func_179091_B();
        RenderStrongbox.model.render(access);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    public void render(final TileStrongbox tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        RenderStrongbox.model.boxLid.field_78795_f = (float)tile.getRadianLidAngle(partialTicks);
        this.render(tile.isCreative ? 5 : tile.getLevel(), tile.getAccess().ordinal(), tile.getFacing(), x, y, z);
    }
    
    public void renderItem(final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final double offset = 0.0;
        int access = 0;
        if (stack.func_77978_p() != null) {
            access = stack.func_77978_p().func_74771_c("Access");
        }
        RenderStrongbox.model.boxLid.field_78795_f = 0.0f;
        final boolean isCreative = BlockStrongbox.itemBlock.isCreative(stack);
        final int level = isCreative ? 5 : BlockStrongbox.itemBlock.getLevel(stack);
        this.render(level, access, 2, offset, offset, offset);
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return super.func_177554_e();
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public Set<TextureAtlasSprite> getHitEffects(@Nonnull final RayTraceResult traceResult, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileStrongbox) {
            return Collections.singleton(((TileStrongbox)tileEntity).getBreakTexture());
        }
        return Collections.singleton(TextureUtils.getMissingSprite());
    }
    
    public Set<TextureAtlasSprite> getDestroyEffects(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileStrongbox) {
            return Collections.singleton(((TileStrongbox)tileEntity).getBreakTexture());
        }
        return Collections.singleton(TextureUtils.getMissingSprite());
    }
    
    static {
        TEXTURES = new ResourceLocation[6];
        INSTANCE = new RenderStrongbox();
        RenderStrongbox.model = new ModelStrongbox();
    }
}
