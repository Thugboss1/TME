// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.GLAllocation;
import java.util.Arrays;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.EnumMap;
import mekanism.client.render.transmitter.RenderMechanicalPipe;
import mekanism.client.render.transmitter.RenderLogisticalTransporter;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import mekanism.client.render.tileentity.RenderFluidTank;
import mekanism.api.infuse.InfuseType;
import mekanism.api.infuse.InfuseRegistry;
import mekanism.api.gas.GasRegistry;
import mekanism.client.render.obj.TransmitterModel;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraftforge.fml.client.FMLClientHandler;
import mekanism.api.EnumColor;
import javax.annotation.Nonnull;
import mekanism.common.tier.BaseTier;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import mekanism.common.base.IMetaItem;
import net.minecraft.item.Item;
import mekanism.common.base.ISideConfiguration;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.client.render.tileentity.RenderConfigurableMachine;
import mekanism.api.transmitters.TransmissionType;
import java.util.Map;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class MekanismRenderer
{
    public static final GlowInfo NO_GLOW;
    public static TextureAtlasSprite energyIcon;
    public static TextureAtlasSprite heatIcon;
    public static TextureAtlasSprite laserIcon;
    public static TextureAtlasSprite whiteIcon;
    public static Map<TransmissionType, TextureAtlasSprite> overlays;
    private static RenderConfigurableMachine machineRenderer;
    public static TextureAtlasSprite missingIcon;
    private static TextureMap texMap;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new MekanismRenderer());
    }
    
    public static <S extends TileEntity & ISideConfiguration> RenderConfigurableMachine<S> machineRenderer() {
        return MekanismRenderer.machineRenderer;
    }
    
    public static void registerItemRender(final String domain, final Item item) {
        if (item instanceof IMetaItem) {
            final IMetaItem metaItem = (IMetaItem)item;
            for (int i = 0; i < metaItem.getVariants(); ++i) {
                if (metaItem.getTexture(i) != null) {
                    final ModelResourceLocation loc = new ModelResourceLocation(new ResourceLocation(domain, metaItem.getTexture(i)), "inventory");
                    ModelLoader.setCustomModelResourceLocation(item, i, loc);
                    ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation(domain, metaItem.getTexture(i)) });
                }
            }
            return;
        }
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
    
    public static void initFluidTextures(final TextureMap map) {
        MekanismRenderer.missingIcon = map.func_174944_f();
        MekanismRenderer.texMap = map;
    }
    
    public static TextureAtlasSprite getBaseFluidTexture(final Fluid fluid, final FluidType type) {
        if (fluid == null || type == null) {
            return MekanismRenderer.missingIcon;
        }
        ResourceLocation spriteLocation;
        if (type == FluidType.STILL) {
            spriteLocation = fluid.getStill();
        }
        else {
            spriteLocation = fluid.getFlowing();
        }
        return getTextureAtlasSprite(spriteLocation);
    }
    
    public static TextureAtlasSprite getFluidTexture(final FluidStack fluidStack, final FluidType type) {
        if (fluidStack == null || type == null) {
            return MekanismRenderer.missingIcon;
        }
        final Fluid fluid = fluidStack.getFluid();
        ResourceLocation spriteLocation;
        if (type == FluidType.STILL) {
            spriteLocation = fluid.getStill(fluidStack);
        }
        else {
            spriteLocation = fluid.getFlowing(fluidStack);
        }
        return getTextureAtlasSprite(spriteLocation);
    }
    
    public static TextureAtlasSprite getTextureAtlasSprite(final ResourceLocation spriteLocation) {
        final TextureAtlasSprite sprite = MekanismRenderer.texMap.getTextureExtry(spriteLocation.toString());
        return (sprite != null) ? sprite : MekanismRenderer.missingIcon;
    }
    
    public static RenderState pauseRenderer(final Tessellator tess) {
        RenderState state = null;
        if (isDrawing(tess)) {
            state = new RenderState(tess.func_178180_c().func_178973_g(), tess.func_178180_c().func_178979_i());
            tess.func_78381_a();
        }
        return state;
    }
    
    public static void resumeRenderer(final Tessellator tess, final RenderState renderState) {
        if (renderState != null) {
            tess.func_178180_c().func_181668_a(renderState.prevMode, renderState.prevFormat);
        }
    }
    
    public static boolean isDrawing(final Tessellator tess) {
        return tess.func_178180_c().field_179010_r;
    }
    
    public static boolean isDrawing(final BufferBuilder buffer) {
        return buffer.field_179010_r;
    }
    
    public static BakedQuad iconTransform(final BakedQuad quad, final TextureAtlasSprite sprite) {
        final int[] vertices = new int[quad.func_178209_a().length];
        System.arraycopy(quad.func_178209_a(), 0, vertices, 0, vertices.length);
        for (int i = 0; i < 4; ++i) {
            final int j = quad.getFormat().func_181719_f() * i;
            final int uvIndex = quad.getFormat().func_177344_b(0) / 4;
            if (j + uvIndex + 1 < vertices.length) {
                vertices[j + uvIndex] = Float.floatToRawIntBits(sprite.func_94214_a((double)quad.func_187508_a().func_188537_a(Float.intBitsToFloat(vertices[j + uvIndex]))));
                vertices[j + uvIndex + 1] = Float.floatToRawIntBits(sprite.func_94207_b((double)quad.func_187508_a().func_188536_b(Float.intBitsToFloat(vertices[j + uvIndex + 1]))));
            }
        }
        return new BakedQuad(vertices, quad.func_178211_c(), quad.func_178210_d(), sprite, quad.shouldApplyDiffuseLighting(), quad.getFormat());
    }
    
    public static BakedQuad rotate(final BakedQuad quad, final int amount) {
        final int[] vertices = new int[quad.func_178209_a().length];
        System.arraycopy(quad.func_178209_a(), 0, vertices, 0, vertices.length);
        for (int i = 0; i < 4; ++i) {
            final int nextIndex = (i + amount) % 4;
            final int quadSize = quad.getFormat().func_181719_f();
            final int uvIndex = quad.getFormat().func_177344_b(0) / 4;
            if (i + uvIndex + 1 < vertices.length) {
                vertices[quadSize * i + uvIndex] = quad.func_178209_a()[quadSize * nextIndex + uvIndex];
                vertices[quadSize * i + uvIndex + 1] = quad.func_178209_a()[quadSize * nextIndex + uvIndex + 1];
            }
        }
        return new BakedQuad(vertices, quad.func_178211_c(), quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
    }
    
    public static void prepFlowing(final Model3D model, final FluidStack fluid) {
        final TextureAtlasSprite still = getFluidTexture(fluid, FluidType.STILL);
        final TextureAtlasSprite flowing = getFluidTexture(fluid, FluidType.FLOWING);
        model.setTextures(still, still, flowing, flowing, flowing, flowing);
    }
    
    public static void renderObject(final Model3D object) {
        if (object == null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)object.minX, (float)object.minY, (float)object.minZ);
        RenderResizableCuboid.INSTANCE.renderCube(object);
        GlStateManager.func_179121_F();
    }
    
    public static void bindTexture(final ResourceLocation texture) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(texture);
    }
    
    public static void resetColor() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private static float getRed(final int color) {
        return (color >> 16 & 0xFF) / 255.0f;
    }
    
    private static float getGreen(final int color) {
        return (color >> 8 & 0xFF) / 255.0f;
    }
    
    private static float getBlue(final int color) {
        return (color & 0xFF) / 255.0f;
    }
    
    public static void color(final int color) {
        GlStateManager.func_179131_c(getRed(color), getGreen(color), getBlue(color), (color >> 24 & 0xFF) / 255.0f);
    }
    
    public static void color(@Nullable final FluidStack fluid, final float fluidScale) {
        if (fluid != null) {
            final int color = fluid.getFluid().getColor(fluid);
            if (fluid.getFluid().isGaseous(fluid)) {
                GlStateManager.func_179131_c(getRed(color), getGreen(color), getBlue(color), Math.min(1.0f, fluidScale + 0.2f));
            }
            else {
                color(color);
            }
        }
    }
    
    public static void color(@Nullable final FluidStack fluid) {
        if (fluid != null && fluid.getFluid() != null) {
            color(fluid.getFluid().getColor(fluid));
        }
    }
    
    public static void color(@Nullable final Fluid fluid) {
        if (fluid != null) {
            color(fluid.getColor());
        }
    }
    
    public static void color(@Nullable final GasStack gasStack) {
        if (gasStack != null) {
            color(gasStack.getGas());
        }
    }
    
    public static void color(@Nullable final Gas gas) {
        if (gas != null) {
            final int color = gas.getTint();
            GlStateManager.func_179124_c(getRed(color), getGreen(color), getBlue(color));
        }
    }
    
    public static void color(@Nonnull final BaseTier tier) {
        color(tier.getColor());
    }
    
    public static void color(@Nullable final EnumColor color) {
        color(color, 1.0f);
    }
    
    public static void color(@Nullable final EnumColor color, final float alpha) {
        color(color, alpha, 1.0f);
    }
    
    public static void color(@Nullable final EnumColor color, final float alpha, final float multiplier) {
        if (color != null) {
            GlStateManager.func_179131_c(color.getColor(0) * multiplier, color.getColor(1) * multiplier, color.getColor(2) * multiplier, alpha);
        }
    }
    
    public static int getColorARGB(final EnumColor color, float alpha) {
        if (alpha < 0.0f) {
            alpha = 0.0f;
        }
        else if (alpha > 1.0f) {
            alpha = 1.0f;
        }
        int argb = (int)(255.0f * alpha) << 24;
        argb |= color.rgbCode[0] << 16;
        argb |= color.rgbCode[1] << 8;
        argb |= color.rgbCode[2];
        return argb;
    }
    
    @Nonnull
    public static GlowInfo enableGlow() {
        return enableGlow(15);
    }
    
    @Nonnull
    public static GlowInfo enableGlow(final int glow) {
        if (!FMLClientHandler.instance().hasOptifine() && glow > 0) {
            final GlowInfo info = new GlowInfo(OpenGlHelper.lastBrightnessX, OpenGlHelper.lastBrightnessY, true);
            final float glowStrength = glow / 15.0f * 240.0f;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, Math.min(glowStrength + info.lightmapLastX, 240.0f), Math.min(glowStrength + info.lightmapLastY, 240.0f));
            return info;
        }
        return MekanismRenderer.NO_GLOW;
    }
    
    @Nonnull
    public static GlowInfo enableGlow(@Nullable final FluidStack fluid) {
        return (fluid == null) ? MekanismRenderer.NO_GLOW : enableGlow(fluid.getFluid().getLuminosity(fluid));
    }
    
    @Nonnull
    public static GlowInfo enableGlow(@Nullable final Fluid fluid) {
        return (fluid == null) ? MekanismRenderer.NO_GLOW : enableGlow(fluid.getLuminosity());
    }
    
    public static void disableGlow(@Nonnull final GlowInfo info) {
        if (info.glowEnabled) {
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, info.lightmapLastX, info.lightmapLastY);
        }
    }
    
    public static float getPartialTick() {
        return Minecraft.func_71410_x().func_184121_ak();
    }
    
    public static void rotate(final EnumFacing facing, final float north, final float south, final float west, final float east) {
        switch (facing) {
            case NORTH: {
                GlStateManager.func_179114_b(north, 0.0f, 1.0f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(south, 0.0f, 1.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(west, 0.0f, 1.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(east, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
    }
    
    @SubscribeEvent
    public void onStitch(final TextureStitchEvent.Pre event) {
        for (final TransmissionType type : TransmissionType.values()) {
            MekanismRenderer.overlays.put(type, event.getMap().func_174942_a(new ResourceLocation("mekanism", "blocks/overlay/" + type.getTransmission() + "Overlay")));
        }
        MekanismRenderer.whiteIcon = event.getMap().func_174942_a(new ResourceLocation("mekanism", "blocks/overlay/overlay_white"));
        MekanismRenderer.energyIcon = event.getMap().func_174942_a(new ResourceLocation("mekanism", "blocks/liquid/LiquidEnergy"));
        MekanismRenderer.heatIcon = event.getMap().func_174942_a(new ResourceLocation("mekanism", "blocks/liquid/LiquidHeat"));
        MekanismRenderer.laserIcon = event.getMap().func_174942_a(new ResourceLocation("mekanism", "blocks/Laser"));
        event.getMap().func_174942_a(new ResourceLocation("mekanism", "blocks/liquid/LiquidHeavyWater"));
        TransmitterModel.registerIcons(event.getMap());
        for (final Gas gas : GasRegistry.getRegisteredGasses()) {
            gas.registerIcon(event.getMap());
        }
        for (final InfuseType type2 : InfuseRegistry.getInfuseMap().values()) {
            type2.setIcon(event.getMap().func_174942_a(type2.iconResource));
        }
        FluidRenderer.resetDisplayInts();
        RenderFluidTank.resetDisplayInts();
    }
    
    @SubscribeEvent
    public void onStitch(final TextureStitchEvent.Post event) {
        initFluidTextures(event.getMap());
        RenderLogisticalTransporter.onStitch(event.getMap());
        RenderMechanicalPipe.onStitch();
        for (final Gas gas : GasRegistry.getRegisteredGasses()) {
            gas.updateIcon(event.getMap());
        }
    }
    
    static {
        NO_GLOW = new GlowInfo(0.0f, 0.0f, false);
        MekanismRenderer.overlays = new EnumMap<TransmissionType, TextureAtlasSprite>(TransmissionType.class);
        MekanismRenderer.machineRenderer = new RenderConfigurableMachine();
        MekanismRenderer.texMap = null;
    }
    
    public enum FluidType
    {
        STILL, 
        FLOWING;
    }
    
    public static class Model3D
    {
        public double posX;
        public double posY;
        public double posZ;
        public double minX;
        public double minY;
        public double minZ;
        public double maxX;
        public double maxY;
        public double maxZ;
        public double textureStartX;
        public double textureStartY;
        public double textureStartZ;
        public double textureSizeX;
        public double textureSizeY;
        public double textureSizeZ;
        public double textureOffsetX;
        public double textureOffsetY;
        public double textureOffsetZ;
        public int[] textureFlips;
        public TextureAtlasSprite[] textures;
        public boolean[] renderSides;
        public Block baseBlock;
        
        public Model3D() {
            this.textureStartX = 0.0;
            this.textureStartY = 0.0;
            this.textureStartZ = 0.0;
            this.textureSizeX = 16.0;
            this.textureSizeY = 16.0;
            this.textureSizeZ = 16.0;
            this.textureOffsetX = 0.0;
            this.textureOffsetY = 0.0;
            this.textureOffsetZ = 0.0;
            this.textureFlips = new int[] { 2, 2, 2, 2, 2, 2 };
            this.textures = new TextureAtlasSprite[6];
            this.renderSides = new boolean[] { true, true, true, true, true, true, false };
            this.baseBlock = (Block)Blocks.field_150354_m;
        }
        
        public final void setBlockBounds(final double xNeg, final double yNeg, final double zNeg, final double xPos, final double yPos, final double zPos) {
            this.minX = xNeg;
            this.minY = yNeg;
            this.minZ = zNeg;
            this.maxX = xPos;
            this.maxY = yPos;
            this.maxZ = zPos;
        }
        
        public double sizeX() {
            return this.maxX - this.minX;
        }
        
        public double sizeY() {
            return this.maxY - this.minY;
        }
        
        public double sizeZ() {
            return this.maxZ - this.minZ;
        }
        
        public void setSideRender(final EnumFacing side, final boolean value) {
            this.renderSides[side.ordinal()] = value;
        }
        
        public boolean shouldSideRender(final EnumFacing side) {
            return this.renderSides[side.ordinal()];
        }
        
        public TextureAtlasSprite getBlockTextureFromSide(final int i) {
            return this.textures[i];
        }
        
        public void setTexture(final TextureAtlasSprite tex) {
            Arrays.fill(this.textures, tex);
        }
        
        public void setTextures(final TextureAtlasSprite down, final TextureAtlasSprite up, final TextureAtlasSprite north, final TextureAtlasSprite south, final TextureAtlasSprite west, final TextureAtlasSprite east) {
            this.textures[0] = down;
            this.textures[1] = up;
            this.textures[2] = north;
            this.textures[3] = south;
            this.textures[4] = west;
            this.textures[5] = east;
        }
    }
    
    public static class DisplayInteger
    {
        public int display;
        
        public static DisplayInteger createAndStart() {
            final DisplayInteger newInteger = new DisplayInteger();
            GlStateManager.func_187423_f(newInteger.display = GLAllocation.func_74526_a(1), 4864);
            return newInteger;
        }
        
        public static void endList() {
            GlStateManager.func_187415_K();
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.display;
            return code;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof DisplayInteger && ((DisplayInteger)obj).display == this.display;
        }
        
        public void render() {
            GlStateManager.func_179148_o(this.display);
        }
    }
    
    public static class RenderState
    {
        private final VertexFormat prevFormat;
        private final int prevMode;
        
        private RenderState(final VertexFormat prevFormat, final int prevMode) {
            this.prevFormat = prevFormat;
            this.prevMode = prevMode;
        }
    }
    
    public static class GlowInfo
    {
        private final boolean glowEnabled;
        private final float lightmapLastX;
        private final float lightmapLastY;
        
        public GlowInfo(final float lightmapLastX, final float lightmapLastY, final boolean glowEnabled) {
            this.lightmapLastX = lightmapLastX;
            this.lightmapLastY = lightmapLastY;
            this.glowEnabled = glowEnabled;
        }
    }
    
    public interface ICustomBlockIcon
    {
        ResourceLocation getIcon(final ItemStack p0, final int p1);
    }
}
