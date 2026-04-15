// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import forestry.core.blocks.BlockBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelChest;
import forestry.core.tiles.TileNaturalistChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderNaturalistChest extends TileEntitySpecialRenderer<TileNaturalistChest>
{
    private final ModelChest chestModel;
    private final ResourceLocation texture;
    
    public RenderNaturalistChest(final String textureName) {
        this.chestModel = new ModelChest();
        this.texture = new ForestryResource("textures/blocks/" + textureName + ".png");
    }
    
    public void render(final TileNaturalistChest chest, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (chest != null) {
            final World worldObj = chest.getWorldObj();
            if (worldObj.func_175667_e(chest.func_174877_v())) {
                final IBlockState blockState = worldObj.func_180495_p(chest.func_174877_v());
                if (blockState.func_177230_c() instanceof BlockBase) {
                    final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
                    this.render(facing, chest.prevLidAngle, chest.lidAngle, x, y, z, partialTicks);
                    return;
                }
            }
        }
        this.render(EnumFacing.SOUTH, 0.0f, 0.0f, x, y, z, 0.0f);
    }
    
    public void render(final EnumFacing orientation, final float prevLidAngle, final float lidAngle, final double x, final double y, final double z, final float partialTick) {
        GlStateManager.func_179094_E();
        this.func_147499_a(this.texture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179109_b((float)x, (float)y + 1.0f, (float)z + 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        int rotation = 0;
        switch (orientation) {
            case EAST: {
                rotation = -90;
                break;
            }
            case NORTH: {
                rotation = 180;
                break;
            }
            case WEST: {
                rotation = 90;
                break;
            }
            default: {
                rotation = 0;
                break;
            }
        }
        GlStateManager.func_179114_b((float)rotation, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        float angle = prevLidAngle + (lidAngle - prevLidAngle) * partialTick;
        angle = 1.0f - angle;
        angle = 1.0f - angle * angle * angle;
        this.chestModel.field_78234_a.field_78795_f = -(angle * 3.1415927f / 2.0f);
        this.chestModel.func_78231_a();
        GlStateManager.func_179121_F();
    }
}
