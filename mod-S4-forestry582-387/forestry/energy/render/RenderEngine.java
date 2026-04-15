// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import forestry.core.tiles.TemperatureState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import forestry.core.blocks.BlockBase;
import net.minecraft.client.model.ModelBase;
import forestry.core.render.ForestryResource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelRenderer;
import forestry.core.tiles.TileEngine;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderEngine extends TileEntitySpecialRenderer<TileEngine>
{
    private final ModelRenderer boiler;
    private final ModelRenderer trunk;
    private final ModelRenderer piston;
    private final ModelRenderer extension;
    private ResourceLocation[] textures;
    private static final float[] angleMap;
    
    public RenderEngine(final String baseTexture) {
        final ModelBase model = new EngineModelBase();
        (this.boiler = new ModelRenderer(model, 0, 0)).func_78789_a(-8.0f, -8.0f, -8.0f, 16, 6, 16);
        this.boiler.field_78800_c = 8.0f;
        this.boiler.field_78797_d = 8.0f;
        this.boiler.field_78798_e = 8.0f;
        (this.trunk = new ModelRenderer(model, 0, 0)).func_78789_a(-4.0f, -4.0f, -4.0f, 8, 12, 8);
        this.trunk.field_78800_c = 8.0f;
        this.trunk.field_78797_d = 8.0f;
        this.trunk.field_78798_e = 8.0f;
        (this.piston = new ModelRenderer(model, 0, 0)).func_78789_a(-6.0f, -2.0f, -6.0f, 12, 4, 12);
        this.piston.field_78800_c = 8.0f;
        this.piston.field_78797_d = 8.0f;
        this.piston.field_78798_e = 8.0f;
        (this.extension = new ModelRenderer(model, 0, 0)).func_78789_a(-5.0f, -3.0f, -5.0f, 10, 2, 10);
        this.extension.field_78800_c = 8.0f;
        this.extension.field_78797_d = 8.0f;
        this.extension.field_78798_e = 8.0f;
        this.textures = new ResourceLocation[] { new ForestryResource(baseTexture + "base.png"), new ForestryResource(baseTexture + "piston.png"), new ForestryResource(baseTexture + "extension.png"), new ForestryResource("textures/blocks/engine_trunk_highest.png"), new ForestryResource("textures/blocks/engine_trunk_higher.png"), new ForestryResource("textures/blocks/engine_trunk_high.png"), new ForestryResource("textures/blocks/engine_trunk_medium.png"), new ForestryResource("textures/blocks/engine_trunk_low.png") };
    }
    
    public void render(final TileEngine engine, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (engine != null) {
            final World worldObj = engine.getWorldObj();
            if (worldObj.func_175667_e(engine.func_174877_v())) {
                final IBlockState blockState = worldObj.func_180495_p(engine.func_174877_v());
                if (blockState.func_177230_c() instanceof BlockBase) {
                    final EnumFacing facing = (EnumFacing)blockState.func_177229_b((IProperty)BlockBase.FACING);
                    this.render(engine.getTemperatureState(), engine.progress, facing, x, y, z);
                    return;
                }
            }
        }
        this.render(TemperatureState.COOL, 0.25f, EnumFacing.UP, x, y, z);
    }
    
    private void render(final TemperatureState state, final float progress, final EnumFacing orientation, final double x, final double y, final double z) {
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        float step;
        if (progress > 0.5) {
            step = 5.99f - (progress - 0.5f) * 2.0f * 5.99f;
        }
        else {
            step = progress * 2.0f * 5.99f;
        }
        final float tfactor = step / 16.0f;
        final float[] angle = { 0.0f, 0.0f, 0.0f };
        final float[] translate = { (float)orientation.func_82601_c(), (float)orientation.func_96559_d(), (float)orientation.func_82599_e() };
        switch (orientation) {
            case EAST:
            case WEST:
            case DOWN: {
                angle[2] = RenderEngine.angleMap[orientation.ordinal()];
                break;
            }
            default: {
                angle[0] = RenderEngine.angleMap[orientation.ordinal()];
                break;
            }
        }
        this.boiler.field_78795_f = angle[0];
        this.boiler.field_78796_g = angle[1];
        this.boiler.field_78808_h = angle[2];
        this.trunk.field_78795_f = angle[0];
        this.trunk.field_78796_g = angle[1];
        this.trunk.field_78808_h = angle[2];
        this.piston.field_78795_f = angle[0];
        this.piston.field_78796_g = angle[1];
        this.piston.field_78808_h = angle[2];
        this.extension.field_78795_f = angle[0];
        this.extension.field_78796_g = angle[1];
        this.extension.field_78808_h = angle[2];
        final float factor = 0.0625f;
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.textures[Textures.BASE.ordinal()]);
        this.boiler.func_78785_a(factor);
        textureManager.func_110577_a(this.textures[Textures.PISTON.ordinal()]);
        GlStateManager.func_179109_b(translate[0] * tfactor, translate[1] * tfactor, translate[2] * tfactor);
        this.piston.func_78785_a(factor);
        GlStateManager.func_179109_b(-translate[0] * tfactor, -translate[1] * tfactor, -translate[2] * tfactor);
        ResourceLocation texture = null;
        switch (state) {
            case OVERHEATING: {
                texture = this.textures[Textures.TRUNK_HIGHEST.ordinal()];
                break;
            }
            case RUNNING_HOT: {
                texture = this.textures[Textures.TRUNK_HIGHER.ordinal()];
                break;
            }
            case OPERATING_TEMPERATURE: {
                texture = this.textures[Textures.TRUNK_HIGH.ordinal()];
                break;
            }
            case WARMED_UP: {
                texture = this.textures[Textures.TRUNK_MEDIUM.ordinal()];
                break;
            }
            default: {
                texture = this.textures[Textures.TRUNK_LOW.ordinal()];
                break;
            }
        }
        textureManager.func_110577_a(texture);
        this.trunk.func_78785_a(factor);
        textureManager.func_110577_a(this.textures[Textures.EXTENSION.ordinal()]);
        final float chamberf = 0.125f;
        if (step > 0.0f) {
            for (int i = 0; i <= step + 2.0f; i += 2) {
                this.extension.func_78785_a(factor);
                GlStateManager.func_179109_b(translate[0] * chamberf, translate[1] * chamberf, translate[2] * chamberf);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        (angleMap = new float[6])[EnumFacing.EAST.ordinal()] = -1.5707964f;
        RenderEngine.angleMap[EnumFacing.WEST.ordinal()] = 1.5707964f;
        RenderEngine.angleMap[EnumFacing.UP.ordinal()] = 0.0f;
        RenderEngine.angleMap[EnumFacing.DOWN.ordinal()] = 3.1415927f;
        RenderEngine.angleMap[EnumFacing.SOUTH.ordinal()] = 1.5707964f;
        RenderEngine.angleMap[EnumFacing.NORTH.ordinal()] = -1.5707964f;
    }
    
    private enum Textures
    {
        BASE, 
        PISTON, 
        EXTENSION, 
        TRUNK_HIGHEST, 
        TRUNK_HIGHER, 
        TRUNK_HIGH, 
        TRUNK_MEDIUM, 
        TRUNK_LOW;
    }
    
    private static class EngineModelBase extends ModelBase
    {
    }
}
