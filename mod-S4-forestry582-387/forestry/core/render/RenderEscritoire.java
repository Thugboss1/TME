// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import forestry.core.blocks.BlockBase;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.item.EntityItem;
import forestry.core.models.ModelEscritoire;
import net.minecraft.util.ResourceLocation;
import forestry.core.tiles.TileEscritoire;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderEscritoire extends TileEntitySpecialRenderer<TileEscritoire>
{
    private static final ResourceLocation texture;
    private final ModelEscritoire modelEscritoire;
    @Nullable
    private EntityItem dummyEntityItem;
    private long lastTick;
    
    public RenderEscritoire() {
        this.modelEscritoire = new ModelEscritoire();
    }
    
    private EntityItem dummyItem(final World world) {
        if (this.dummyEntityItem == null) {
            this.dummyEntityItem = new EntityItem(world);
        }
        else {
            this.dummyEntityItem.field_70170_p = world;
        }
        return this.dummyEntityItem;
    }
    
    public void render(final TileEscritoire escritoire, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (escritoire != null) {
            final World world = escritoire.getWorldObj();
            if (world.func_175667_e(escritoire.func_174877_v())) {
                final IBlockState blockState = world.func_180495_p(escritoire.func_174877_v());
                if (blockState.func_177230_c() instanceof BlockBase) {
                    final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
                    this.render(escritoire.getIndividualOnDisplay(), world, facing, x, y, z);
                    return;
                }
            }
        }
        this.render(ItemStack.field_190927_a, null, EnumFacing.SOUTH, x, y, z);
    }
    
    private void render(final ItemStack itemstack, @Nullable final World world, final EnumFacing orientation, final double x, final double y, final double z) {
        final float factor = 0.0625f;
        final Minecraft minecraft = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 0.875f, (float)z + 0.5f);
        final float[] angle = { 3.1415927f, 0.0f, 0.0f };
        switch (orientation) {
            case EAST: {
                angle[1] = 1.5707964f;
                break;
            }
            case SOUTH: {
                break;
            }
            case NORTH: {
                angle[1] = 3.1415927f;
                break;
            }
            default: {
                angle[1] = -1.5707964f;
                break;
            }
        }
        final TextureManager textureManager = minecraft.func_110434_K();
        textureManager.func_110577_a(RenderEscritoire.texture);
        this.modelEscritoire.func_78088_a(null, angle[0], angle[1], angle[2], 0.0f, 0.0f, factor);
        GlStateManager.func_179121_F();
        if (!itemstack.func_190926_b() && world != null) {
            final EntityItem dummyItem = this.dummyItem(world);
            final float renderScale = 0.75f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 0.6f, (float)z + 0.5f);
            GlStateManager.func_179152_a(renderScale, renderScale, renderScale);
            dummyItem.func_92058_a(itemstack);
            if (world.func_82737_E() != this.lastTick) {
                this.lastTick = world.func_82737_E();
                dummyItem.func_70071_h_();
            }
            final RenderManager rendermanager = minecraft.func_175598_ae();
            rendermanager.func_188391_a((Entity)dummyItem, 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
            GlStateManager.func_179121_F();
            dummyItem.field_70170_p = null;
        }
    }
    
    static {
        texture = new ForestryResource("textures/blocks/escritoire.png");
    }
}
