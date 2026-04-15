// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import forestry.core.blocks.BlockBase;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.item.EntityItem;
import forestry.apiculture.render.ModelAnalyzer;
import forestry.core.tiles.TileAnalyzer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderAnalyzer extends TileEntitySpecialRenderer<TileAnalyzer>
{
    private final ModelAnalyzer model;
    @Nullable
    private EntityItem dummyEntityItem;
    private long lastTick;
    
    public RenderAnalyzer(final String baseTexture) {
        this.model = new ModelAnalyzer(baseTexture);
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
    
    public void render(final TileAnalyzer analyzer, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (analyzer != null) {
            final World worldObj = analyzer.getWorldObj();
            if (worldObj.func_175667_e(analyzer.func_174877_v())) {
                final IBlockState blockState = worldObj.func_180495_p(analyzer.func_174877_v());
                if (blockState.func_177230_c() instanceof BlockBase) {
                    final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
                    this.render(analyzer.getIndividualOnDisplay(), worldObj, facing, x, y, z);
                    return;
                }
            }
        }
        this.render(ItemStack.field_190927_a, null, EnumFacing.WEST, x, y, z);
    }
    
    private void render(final ItemStack itemstack, @Nullable final World world, final EnumFacing orientation, final double x, final double y, final double z) {
        this.model.render(orientation, (float)x, (float)y, (float)z);
        if (itemstack.func_190926_b() || world == null) {
            return;
        }
        final EntityItem dummyItem = this.dummyItem(world);
        final float renderScale = 1.0f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179109_b(0.5f, 0.2f, 0.5f);
        GlStateManager.func_179152_a(renderScale, renderScale, renderScale);
        dummyItem.func_92058_a(itemstack);
        if (world.func_82737_E() != this.lastTick) {
            this.lastTick = world.func_82737_E();
            dummyItem.func_70071_h_();
        }
        final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
        rendermanager.func_188391_a((Entity)dummyItem, 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        GlStateManager.func_179121_F();
    }
}
