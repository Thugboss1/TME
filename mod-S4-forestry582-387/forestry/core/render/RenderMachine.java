// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraft.tileentity.TileEntity;
import java.awt.Color;
import forestry.core.fluids.Fluids;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import forestry.core.blocks.BlockBase;
import forestry.core.tiles.IRenderableTile;
import net.minecraft.client.model.ModelBase;
import java.util.Locale;
import java.util.EnumMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelRenderer;
import forestry.core.tiles.TileBase;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderMachine extends TileEntitySpecialRenderer<TileBase>
{
    private final ModelRenderer basefront;
    private final ModelRenderer baseback;
    private final ModelRenderer resourceTank;
    private final ModelRenderer productTank;
    private final ResourceLocation textureBase;
    private final ResourceLocation textureResourceTank;
    private final ResourceLocation textureProductTank;
    private final EnumMap<EnumTankLevel, ResourceLocation> texturesTankLevels;
    
    public RenderMachine(final String baseTexture) {
        this.texturesTankLevels = new EnumMap<EnumTankLevel, ResourceLocation>(EnumTankLevel.class);
        final ModelBase model = new RenderModelBase();
        (this.basefront = new ModelRenderer(model, 0, 0)).func_78789_a(-8.0f, -8.0f, -8.0f, 16, 4, 16);
        this.basefront.field_78800_c = 8.0f;
        this.basefront.field_78797_d = 8.0f;
        this.basefront.field_78798_e = 8.0f;
        (this.baseback = new ModelRenderer(model, 0, 0)).func_78789_a(-8.0f, 4.0f, -8.0f, 16, 4, 16);
        this.baseback.field_78800_c = 8.0f;
        this.baseback.field_78797_d = 8.0f;
        this.baseback.field_78798_e = 8.0f;
        (this.resourceTank = new ModelRenderer(model, 0, 0)).func_78789_a(-6.0f, -8.0f, -6.0f, 12, 16, 6);
        this.resourceTank.field_78800_c = 8.0f;
        this.resourceTank.field_78797_d = 8.0f;
        this.resourceTank.field_78798_e = 8.0f;
        (this.productTank = new ModelRenderer(model, 0, 0)).func_78789_a(-6.0f, -8.0f, 0.0f, 12, 16, 6);
        this.productTank.field_78800_c = 8.0f;
        this.productTank.field_78797_d = 8.0f;
        this.productTank.field_78798_e = 8.0f;
        this.textureBase = new ForestryResource(baseTexture + "base.png");
        this.textureProductTank = new ForestryResource(baseTexture + "tank_product_empty.png");
        this.textureResourceTank = new ForestryResource(baseTexture + "tank_resource_empty.png");
        for (final EnumTankLevel tankLevel : EnumTankLevel.values()) {
            if (tankLevel != EnumTankLevel.EMPTY) {
                final String tankLevelString = tankLevel.toString().toLowerCase(Locale.ENGLISH);
                this.texturesTankLevels.put(tankLevel, new ForestryResource("textures/blocks/machine_tank_" + tankLevelString + ".png"));
            }
        }
    }
    
    public void render(final TileBase tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile != null) {
            final IRenderableTile generator = (IRenderableTile)tile;
            final World worldObj = tile.getWorldObj();
            if (worldObj.func_175667_e(tile.func_174877_v())) {
                final IBlockState blockState = worldObj.func_180495_p(tile.func_174877_v());
                if (blockState.func_177230_c() instanceof BlockBase) {
                    final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
                    this.render(generator.getResourceTankInfo(), generator.getProductTankInfo(), facing, x, y, z, destroyStage);
                    return;
                }
            }
        }
        this.render(TankRenderInfo.EMPTY, TankRenderInfo.EMPTY, EnumFacing.SOUTH, x, y, z, -1);
    }
    
    private void render(final TankRenderInfo resourceTankInfo, final TankRenderInfo productTankInfo, final EnumFacing orientation, final double x, final double y, final double z, final int destroyStage) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        final float[] angle = { 0.0f, 0.0f, 0.0f };
        switch (orientation) {
            case EAST: {
                angle[1] = 3.1415927f;
                angle[2] = -1.5707964f;
                break;
            }
            case WEST: {
                angle[2] = 1.5707964f;
                break;
            }
            case UP: {
                break;
            }
            case DOWN: {
                angle[2] = 3.1415927f;
                break;
            }
            case SOUTH: {
                angle[2] = (angle[0] = 1.5707964f);
                break;
            }
            default: {
                angle[0] = -1.5707964f;
                angle[2] = 1.5707964f;
                break;
            }
        }
        this.basefront.field_78795_f = angle[0];
        this.basefront.field_78796_g = angle[1];
        this.basefront.field_78808_h = angle[2];
        this.baseback.field_78795_f = angle[0];
        this.baseback.field_78796_g = angle[1];
        this.baseback.field_78808_h = angle[2];
        this.resourceTank.field_78795_f = angle[0];
        this.resourceTank.field_78796_g = angle[1];
        this.resourceTank.field_78808_h = angle[2];
        this.productTank.field_78795_f = angle[0];
        this.productTank.field_78796_g = angle[1];
        this.productTank.field_78808_h = angle[2];
        final float factor = 0.0625f;
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.textureBase);
        this.basefront.func_78785_a(factor);
        this.baseback.func_78785_a(factor);
        this.renderTank(this.resourceTank, this.textureResourceTank, resourceTankInfo, factor);
        this.renderTank(this.productTank, this.textureProductTank, productTankInfo, factor);
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private void renderTank(final ModelRenderer tankModel, final ResourceLocation textureBase, final TankRenderInfo renderInfo, final float factor) {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(textureBase);
        tankModel.func_78785_a(factor);
        final ResourceLocation textureResourceTankLevel = this.texturesTankLevels.get(renderInfo.getLevel());
        if (textureResourceTankLevel == null) {
            return;
        }
        final Fluids fluidDefinition = Fluids.getFluidDefinition(renderInfo.getFluidStack());
        final Color primaryTankColor = (fluidDefinition == null) ? Color.BLUE : fluidDefinition.getParticleColor();
        final float[] colors = new float[3];
        primaryTankColor.getRGBColorComponents(colors);
        GlStateManager.func_179131_c(colors[0], colors[1], colors[2], 1.0f);
        textureManager.func_110577_a(textureResourceTankLevel);
        tankModel.func_78785_a(factor);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private static class RenderModelBase extends ModelBase
    {
    }
}
