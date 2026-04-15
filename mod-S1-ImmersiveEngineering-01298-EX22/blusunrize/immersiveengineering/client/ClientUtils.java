// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.client.models.SmartLightingQuad;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.HashSet;
import java.util.function.Function;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import java.util.Set;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraftforge.common.property.IExtendedBlockState;
import javax.vecmath.Quat4d;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.gui.GuiScreen;
import blusunrize.immersiveengineering.common.util.IEFluid;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockChest;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.items.ItemRailgun;
import blusunrize.immersiveengineering.common.items.ItemChemthrower;
import blusunrize.immersiveengineering.common.items.ItemDrill;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBiped;
import java.util.Iterator;
import net.minecraft.client.model.ModelBox;
import java.util.ArrayList;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.ISound;
import blusunrize.immersiveengineering.common.util.sound.IETileSound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.Timer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import java.util.Optional;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import net.minecraft.util.math.AxisAlignedBB;

public class ClientUtils
{
    public static final AxisAlignedBB standardBlockAABB;
    static HashMap<String, ResourceLocation> resourceMap;
    public static TextureAtlasSprite[] destroyBlockIcons;
    static int[] chatColours;
    private static final Vector3f fadingOffset;
    private static float[] alphaFirst2Fading;
    private static float[] alphaNoFading;
    private static final float[][] quadCoords;
    private static final Vector3f side1;
    private static final Vector3f side2;
    private static final Vector3f normal;
    private static final int[][] neighbourBrightness;
    private static final float[][] normalizationFactors;
    private static Optional<Boolean> lightmapState;
    
    public static void tessellateConnection(final ImmersiveNetHandler.Connection connection, final IImmersiveConnectable start, final IImmersiveConnectable end, final TextureAtlasSprite sprite) {
        if (connection == null || start == null || end == null) {
            return;
        }
        final int col = connection.cableType.getColour(connection);
        final double r = connection.cableType.getRenderDiameter() / 2.0;
        final int[] rgba = { col >> 16 & 0xFF, col >> 8 & 0xFF, col & 0xFF, 255 };
        tessellateConnection(connection, start, end, rgba, r, sprite);
    }
    
    public static void tessellateConnection(final ImmersiveNetHandler.Connection connection, final IImmersiveConnectable start, final IImmersiveConnectable end, final int[] rgba, final double radius, final TextureAtlasSprite sprite) {
        if (connection == null || start == null || end == null || connection.end == null || connection.start == null) {
            return;
        }
        Vec3d startOffset = start.getConnectionOffset(connection);
        Vec3d endOffset = end.getConnectionOffset(connection);
        if (startOffset == null) {
            startOffset = new Vec3d(0.5, 0.5, 0.5);
        }
        if (endOffset == null) {
            endOffset = new Vec3d(0.5, 0.5, 0.5);
        }
        final double dx = connection.end.func_177958_n() + endOffset.field_72450_a - (connection.start.func_177958_n() + startOffset.field_72450_a);
        final double dy = connection.end.func_177956_o() + endOffset.field_72448_b - (connection.start.func_177956_o() + startOffset.field_72448_b);
        final double dz = connection.end.func_177952_p() + endOffset.field_72449_c - (connection.start.func_177952_p() + startOffset.field_72449_c);
        final double dw = Math.sqrt(dx * dx + dz * dz);
        final double d = Math.sqrt(dx * dx + dy * dy + dz * dz);
        final World world = ((TileEntity)start).func_145831_w();
        final Tessellator tes = tes();
        final double rmodx = dz / dw;
        final double rmodz = dx / dw;
        final Vec3d[] vertex = connection.getSubVertices(world);
        final Vec3d initPos = new Vec3d(startOffset.field_72450_a, startOffset.field_72448_b, startOffset.field_72449_c);
        final double uMin = sprite.func_94209_e();
        final double uMax = sprite.func_94212_f();
        final double vMin = sprite.func_94206_g();
        final double vMax = sprite.func_94210_h();
        final double uD = uMax - uMin;
        final boolean vertical = connection.end.func_177958_n() == connection.start.func_177958_n() && connection.end.func_177952_p() == connection.start.func_177952_p();
        final boolean b = (dx < 0.0 && dz <= 0.0) || (dz < 0.0 && dx <= 0.0) || (dz < 0.0 && dx > 0.0);
        final BufferBuilder worldrenderer = tes.func_178180_c();
        if (vertical) {
            worldrenderer.func_178969_c(initPos.field_72450_a, initPos.field_72448_b, initPos.field_72449_c);
            worldrenderer.func_181662_b(0.0 - radius, 0.0, 0.0).func_187315_a(uMin, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx - radius, dy, dz).func_187315_a(uMax, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx + radius, dy, dz).func_187315_a(uMax, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0 + radius, 0.0, 0.0).func_187315_a(uMin, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx - radius, dy, dz).func_187315_a(uMax, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0 - radius, 0.0, 0.0).func_187315_a(uMin, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0 + radius, 0.0, 0.0).func_187315_a(uMin, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx + radius, dy, dz).func_187315_a(uMax, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0, 0.0, 0.0 - radius).func_187315_a(uMin, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx, dy, dz - radius).func_187315_a(uMax, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx, dy, dz + radius).func_187315_a(uMax, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0, 0.0, 0.0 + radius).func_187315_a(uMin, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx, dy, dz - radius).func_187315_a(uMax, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0, 0.0, 0.0 - radius).func_187315_a(uMin, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(0.0, 0.0, 0.0 + radius).func_187315_a(uMin, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_181662_b(dx, dy, dz + radius).func_187315_a(uMax, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
            worldrenderer.func_178969_c(0.0, 0.0, 0.0);
        }
        else {
            double u0 = uMin;
            double u2 = uMin;
            int i = b ? (vertex.length - 1) : 0;
            while (true) {
                if (b) {
                    if (i < 0) {
                        break;
                    }
                }
                else if (i >= vertex.length) {
                    break;
                }
                final Vec3d v0 = (i > 0) ? vertex[i - 1].func_178786_a((double)connection.start.func_177958_n(), (double)connection.start.func_177956_o(), (double)connection.start.func_177952_p()) : initPos;
                final Vec3d v2 = vertex[i].func_178786_a((double)connection.start.func_177958_n(), (double)connection.start.func_177956_o(), (double)connection.start.func_177952_p());
                u0 = u2;
                u2 = u0 + v0.func_72438_d(v2) / d * uD;
                if ((dx < 0.0 && dz <= 0.0) || (dz < 0.0 && dx <= 0.0) || (dz < 0.0 && dx > 0.0)) {
                    u2 = uMin;
                    u0 = uMax;
                }
                worldrenderer.func_181662_b(v0.field_72450_a, v0.field_72448_b + radius, v0.field_72449_c).func_187315_a(u0, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a, v2.field_72448_b + radius, v2.field_72449_c).func_187315_a(u2, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a, v2.field_72448_b - radius, v2.field_72449_c).func_187315_a(u2, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a, v0.field_72448_b - radius, v0.field_72449_c).func_187315_a(u0, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a, v2.field_72448_b + radius, v2.field_72449_c).func_187315_a(u2, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a, v0.field_72448_b + radius, v0.field_72449_c).func_187315_a(u0, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a, v0.field_72448_b - radius, v0.field_72449_c).func_187315_a(u0, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a, v2.field_72448_b - radius, v2.field_72449_c).func_187315_a(u2, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a - radius * rmodx, v0.field_72448_b, v0.field_72449_c + radius * rmodz).func_187315_a(u0, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a - radius * rmodx, v2.field_72448_b, v2.field_72449_c + radius * rmodz).func_187315_a(u2, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a + radius * rmodx, v2.field_72448_b, v2.field_72449_c - radius * rmodz).func_187315_a(u2, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a + radius * rmodx, v0.field_72448_b, v0.field_72449_c - radius * rmodz).func_187315_a(u0, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a - radius * rmodx, v2.field_72448_b, v2.field_72449_c + radius * rmodz).func_187315_a(u2, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a - radius * rmodx, v0.field_72448_b, v0.field_72449_c + radius * rmodz).func_187315_a(u0, vMax).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v0.field_72450_a + radius * rmodx, v0.field_72448_b, v0.field_72449_c - radius * rmodz).func_187315_a(u0, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                worldrenderer.func_181662_b(v2.field_72450_a + radius * rmodx, v2.field_72448_b, v2.field_72449_c - radius * rmodz).func_187315_a(u2, vMin).func_181669_b(rgba[0], rgba[1], rgba[2], rgba[3]).func_181675_d();
                i += (b ? -1 : 1);
            }
        }
    }
    
    public static Tessellator tes() {
        return Tessellator.func_178181_a();
    }
    
    public static Minecraft mc() {
        return Minecraft.func_71410_x();
    }
    
    public static void bindTexture(final String path) {
        mc().func_110434_K().func_110577_a(getResource(path));
    }
    
    public static void bindAtlas() {
        mc().func_110434_K().func_110577_a(TextureMap.field_110575_b);
    }
    
    public static ResourceLocation getResource(final String path) {
        final ResourceLocation rl = ClientUtils.resourceMap.containsKey(path) ? ClientUtils.resourceMap.get(path) : new ResourceLocation(path);
        if (!ClientUtils.resourceMap.containsKey(path)) {
            ClientUtils.resourceMap.put(path, rl);
        }
        return rl;
    }
    
    public static TextureAtlasSprite getSprite(final ResourceLocation rl) {
        return mc().func_147117_R().func_110572_b(rl.toString());
    }
    
    public static FontRenderer font() {
        return mc().field_71466_p;
    }
    
    public static Timer timer() {
        return mc().field_71428_T;
    }
    
    public static String fomatTimestamp(long timestamp, final TimestampFormat format) {
        String s = "";
        for (final TimestampFormat core : TimestampFormat.coreValues) {
            if (format.containsFormat(core) && timestamp >= core.getTickCut()) {
                s += I18n.func_135052_a("desc.immersiveengineering.info." + core.getLocalKey(), new Object[] { Long.toString(timestamp / core.getTickCut()) });
                timestamp %= core.getTickCut();
            }
        }
        if (s.isEmpty()) {
            for (int i = TimestampFormat.coreValues.length - 1; i >= 0; --i) {
                if (format.containsFormat(TimestampFormat.coreValues[i])) {
                    s = I18n.func_135052_a("desc.immersiveengineering.info." + TimestampFormat.coreValues[i].getLocalKey(), new Object[] { 0 });
                    break;
                }
            }
        }
        return s;
    }
    
    public static int getFormattingColour(final TextFormatting color) {
        return (color.ordinal() < 16) ? ClientUtils.chatColours[color.ordinal()] : 0;
    }
    
    public static int getDarkenedTextColour(final int colour) {
        final int r = (colour >> 16 & 0xFF) / 4;
        final int g = (colour >> 8 & 0xFF) / 4;
        final int b = (colour & 0xFF) / 4;
        return r << 16 | g << 8 | b;
    }
    
    public static IETileSound generatePositionedIESound(final SoundEvent soundEvent, final float volume, final float pitch, final boolean repeat, final int delay, final BlockPos pos) {
        final IETileSound sound = new IETileSound(soundEvent, volume, pitch, repeat, delay, pos, ISound.AttenuationType.LINEAR, SoundCategory.BLOCKS);
        mc().func_147118_V().func_147682_a((ISound)sound);
        return sound;
    }
    
    public static ModelRenderer[] copyModelRenderers(final ModelBase model, final ModelRenderer... oldRenderers) {
        final ModelRenderer[] newRenderers = new ModelRenderer[oldRenderers.length];
        for (int i = 0; i < newRenderers.length; ++i) {
            if (oldRenderers[i] != null) {
                newRenderers[i] = new ModelRenderer(model, oldRenderers[i].field_78802_n);
                final int toX = oldRenderers[i].field_78803_o;
                final int toY = oldRenderers[i].field_78813_p;
                newRenderers[i].func_78784_a(toX, toY);
                newRenderers[i].field_78809_i = oldRenderers[i].field_78809_i;
                final ArrayList<ModelBox> newCubes = new ArrayList<ModelBox>();
                for (final ModelBox cube : oldRenderers[i].field_78804_l) {
                    newCubes.add(new ModelBox(newRenderers[i], toX, toY, cube.field_78252_a, cube.field_78250_b, cube.field_78251_c, (int)(cube.field_78248_d - cube.field_78252_a), (int)(cube.field_78249_e - cube.field_78250_b), (int)(cube.field_78246_f - cube.field_78251_c), 0.0f));
                }
                newRenderers[i].field_78804_l = newCubes;
                newRenderers[i].func_78793_a(oldRenderers[i].field_78800_c, oldRenderers[i].field_78797_d, oldRenderers[i].field_78798_e);
                newRenderers[i].field_78795_f = oldRenderers[i].field_78795_f;
                newRenderers[i].field_78796_g = oldRenderers[i].field_78796_g;
                newRenderers[i].field_78808_h = oldRenderers[i].field_78808_h;
                newRenderers[i].field_82906_o = oldRenderers[i].field_82906_o;
                newRenderers[i].field_82908_p = oldRenderers[i].field_82908_p;
                newRenderers[i].field_82907_q = oldRenderers[i].field_82907_q;
            }
        }
        return newRenderers;
    }
    
    public static void handleBipedRotations(final ModelBiped model, final Entity entity) {
        if (!Config.IEConfig.fancyItemHolding) {
            return;
        }
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            for (final EnumHand hand : EnumHand.values()) {
                final ItemStack heldItem = player.func_184586_b(hand);
                if (!heldItem.func_190926_b()) {
                    final boolean right = hand == EnumHand.MAIN_HAND == (player.func_184591_cq() == EnumHandSide.RIGHT);
                    if (heldItem.func_77973_b() instanceof ItemRevolver) {
                        if (right) {
                            model.field_178723_h.field_78795_f = -1.39626f + model.field_78116_c.field_78795_f;
                            model.field_178723_h.field_78796_g = -0.08726f + model.field_78116_c.field_78796_g;
                        }
                        else {
                            model.field_178724_i.field_78795_f = -1.39626f + model.field_78116_c.field_78795_f;
                            model.field_178724_i.field_78796_g = 0.08726f + model.field_78116_c.field_78796_g;
                        }
                    }
                    else if (heldItem.func_77973_b() instanceof ItemDrill || heldItem.func_77973_b() instanceof ItemChemthrower) {
                        if (right) {
                            model.field_178724_i.field_78795_f = -0.87266f;
                            model.field_178724_i.field_78796_g = 0.5236f;
                        }
                        else {
                            model.field_178723_h.field_78795_f = -0.87266f;
                            model.field_178723_h.field_78796_g = -0.5236f;
                        }
                    }
                    else if (heldItem.func_77973_b() instanceof ItemRailgun) {
                        if (right) {
                            model.field_178723_h.field_78795_f = -0.87266f;
                        }
                        else {
                            model.field_178724_i.field_78795_f = -0.87266f;
                        }
                    }
                }
            }
        }
    }
    
    public static void drawBlockDamageTexture(final Tessellator tessellatorIn, final BufferBuilder worldRendererIn, final Entity entityIn, final float partialTicks, final World world, final Collection<BlockPos> blocks) {
        final double d0 = entityIn.field_70142_S + (entityIn.field_70165_t - entityIn.field_70142_S) * partialTicks;
        final double d2 = entityIn.field_70137_T + (entityIn.field_70163_u - entityIn.field_70137_T) * partialTicks;
        final double d3 = entityIn.field_70136_U + (entityIn.field_70161_v - entityIn.field_70136_U) * partialTicks;
        final TextureManager renderEngine = Minecraft.func_71410_x().field_71446_o;
        final int progress = (int)(Minecraft.func_71410_x().field_71442_b.field_78770_f * 10.0f) - 1;
        if (progress < 0) {
            return;
        }
        renderEngine.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179120_a(774, 768, 1, 0);
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.func_179136_a(-3.0f, -3.0f);
        GlStateManager.func_179088_q();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179141_d();
        GlStateManager.func_179094_E();
        worldRendererIn.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRendererIn.func_178969_c(-d0, -d2, -d3);
        for (final BlockPos blockpos : blocks) {
            final double d4 = blockpos.func_177958_n() - d0;
            final double d5 = blockpos.func_177956_o() - d2;
            final double d6 = blockpos.func_177952_p() - d3;
            final Block block = world.func_180495_p(blockpos).func_177230_c();
            final TileEntity te = world.func_175625_s(blockpos);
            boolean hasBreak = block instanceof BlockChest || block instanceof BlockEnderChest || block instanceof BlockSign || block instanceof BlockSkull;
            if (!hasBreak) {
                hasBreak = (te != null && te.canRenderBreaking());
            }
            if (!hasBreak) {
                final IBlockState iblockstate = world.func_180495_p(blockpos);
                if (iblockstate.func_185904_a() == Material.field_151579_a) {
                    continue;
                }
                final TextureAtlasSprite textureatlassprite = ClientUtils.destroyBlockIcons[progress];
                final BlockRendererDispatcher blockrendererdispatcher = Minecraft.func_71410_x().func_175602_ab();
                blockrendererdispatcher.func_175020_a(iblockstate, blockpos, textureatlassprite, (IBlockAccess)world);
            }
        }
        tessellatorIn.func_78381_a();
        worldRendererIn.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179118_c();
        GlStateManager.func_179136_a(0.0f, 0.0f);
        GlStateManager.func_179113_r();
        GlStateManager.func_179141_d();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    public static void drawColouredRect(final int x, final int y, final int w, final int h, final int colour) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        worldrenderer.func_181662_b((double)x, (double)(y + h), 0.0).func_181669_b(colour >> 16 & 0xFF, colour >> 8 & 0xFF, colour & 0xFF, colour >> 24 & 0xFF).func_181675_d();
        worldrenderer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_181669_b(colour >> 16 & 0xFF, colour >> 8 & 0xFF, colour & 0xFF, colour >> 24 & 0xFF).func_181675_d();
        worldrenderer.func_181662_b((double)(x + w), (double)y, 0.0).func_181669_b(colour >> 16 & 0xFF, colour >> 8 & 0xFF, colour & 0xFF, colour >> 24 & 0xFF).func_181675_d();
        worldrenderer.func_181662_b((double)x, (double)y, 0.0).func_181669_b(colour >> 16 & 0xFF, colour >> 8 & 0xFF, colour & 0xFF, colour >> 24 & 0xFF).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawGradientRect(final int x0, final int y0, final int x1, final int y1, final int colour0, final int colour1) {
        final float f = (colour0 >> 24 & 0xFF) / 255.0f;
        final float f2 = (colour0 >> 16 & 0xFF) / 255.0f;
        final float f3 = (colour0 >> 8 & 0xFF) / 255.0f;
        final float f4 = (colour0 & 0xFF) / 255.0f;
        final float f5 = (colour1 >> 24 & 0xFF) / 255.0f;
        final float f6 = (colour1 >> 16 & 0xFF) / 255.0f;
        final float f7 = (colour1 >> 8 & 0xFF) / 255.0f;
        final float f8 = (colour1 & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        worldrenderer.func_181662_b((double)x1, (double)y0, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        worldrenderer.func_181662_b((double)x0, (double)y0, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        worldrenderer.func_181662_b((double)x0, (double)y1, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        worldrenderer.func_181662_b((double)x1, (double)y1, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawTexturedRect(final float x, final float y, final float w, final float h, final double... uv) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b((double)x, (double)(y + h), 0.0).func_187315_a(uv[0], uv[3]).func_181675_d();
        worldrenderer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a(uv[1], uv[3]).func_181675_d();
        worldrenderer.func_181662_b((double)(x + w), (double)y, 0.0).func_187315_a(uv[1], uv[2]).func_181675_d();
        worldrenderer.func_181662_b((double)x, (double)y, 0.0).func_187315_a(uv[0], uv[2]).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawTexturedRect(final int x, final int y, final int w, final int h, final float picSize, final int... uv) {
        final double[] d_uv = { uv[0] / picSize, uv[1] / picSize, uv[2] / picSize, uv[3] / picSize };
        drawTexturedRect((float)x, (float)y, (float)w, (float)h, d_uv);
    }
    
    public static void drawRepeatedFluidSprite(final FluidStack fluid, final float x, final float y, final float w, final float h) {
        bindTexture(TextureMap.field_110575_b.toString());
        final TextureAtlasSprite sprite = mc().func_147117_R().func_110572_b(fluid.getFluid().getStill(fluid).toString());
        if (sprite != null) {
            final int col = fluid.getFluid().getColor(fluid);
            GlStateManager.func_179131_c((col >> 16 & 0xFF) / 255.0f, (col >> 8 & 0xFF) / 255.0f, (col & 0xFF) / 255.0f, 1.0f);
            final int iW = sprite.func_94211_a();
            final int iH = sprite.func_94216_b();
            if (iW > 0 && iH > 0) {
                drawRepeatedSprite(x, y, w, h, iW, iH, sprite.func_94209_e(), sprite.func_94212_f(), sprite.func_94206_g(), sprite.func_94210_h());
            }
        }
    }
    
    public static void drawRepeatedSprite(final float x, final float y, final float w, final float h, final int iconWidth, final int iconHeight, final float uMin, final float uMax, final float vMin, final float vMax) {
        final int iterMaxW = (int)(w / iconWidth);
        final int iterMaxH = (int)(h / iconHeight);
        final float leftoverW = w % iconWidth;
        final float leftoverH = h % iconHeight;
        final float leftoverWf = leftoverW / iconWidth;
        final float leftoverHf = leftoverH / iconHeight;
        final float iconUDif = uMax - uMin;
        final float iconVDif = vMax - vMin;
        for (int ww = 0; ww < iterMaxW; ++ww) {
            for (int hh = 0; hh < iterMaxH; ++hh) {
                drawTexturedRect(x + ww * iconWidth, y + hh * iconHeight, (float)iconWidth, (float)iconHeight, uMin, uMax, vMin, vMax);
            }
            drawTexturedRect(x + ww * iconWidth, y + iterMaxH * iconHeight, (float)iconWidth, leftoverH, uMin, uMax, vMin, vMin + iconVDif * leftoverHf);
        }
        if (leftoverW > 0.0f) {
            for (int hh2 = 0; hh2 < iterMaxH; ++hh2) {
                drawTexturedRect(x + iterMaxW * iconWidth, y + hh2 * iconHeight, leftoverW, (float)iconHeight, uMin, uMin + iconUDif * leftoverWf, vMin, vMax);
            }
            drawTexturedRect(x + iterMaxW * iconWidth, y + iterMaxH * iconHeight, leftoverW, leftoverH, uMin, uMin + iconUDif * leftoverWf, vMin, vMin + iconVDif * leftoverHf);
        }
    }
    
    public static void drawSlot(final int x, final int y, final int w, final int h) {
        drawSlot(x, y, w, h, 255);
    }
    
    public static void drawSlot(final int x, final int y, final int w, final int h, final int alpha) {
        drawColouredRect(x + 8 - w / 2, y + 8 - h / 2 - 1, w, 1, (alpha << 24) + 3618615);
        drawColouredRect(x + 8 - w / 2 - 1, y + 8 - h / 2 - 1, 1, h + 1, (alpha << 24) + 3618615);
        drawColouredRect(x + 8 - w / 2, y + 8 - h / 2, w, h, (alpha << 24) + 9145227);
        drawColouredRect(x + 8 - w / 2, y + 8 + h / 2, w + 1, 1, (alpha << 24) + 16777215);
        drawColouredRect(x + 8 + w / 2, y + 8 - h / 2, 1, h, (alpha << 24) + 16777215);
    }
    
    public static void drawDarkSlot(final int x, final int y, final int w, final int h) {
        drawColouredRect(x + 8 - w / 2, y + 8 - h / 2 - 1, w, 1, 1998725666);
        drawColouredRect(x + 8 - w / 2 - 1, y + 8 - h / 2 - 1, 1, h + 1, 1998725666);
        drawColouredRect(x + 8 - w / 2, y + 8 - h / 2, w, h, 1997607185);
        drawColouredRect(x + 8 - w / 2, y + 8 + h / 2, w + 1, 1, 2006555033);
        drawColouredRect(x + 8 + w / 2, y + 8 - h / 2, 1, h, 2006555033);
    }
    
    public static void renderToolTip(final ItemStack stack, final int x, final int y) {
        final List list = stack.func_82840_a((EntityPlayer)mc().field_71439_g, (ITooltipFlag)(mc().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
        for (int k = 0; k < list.size(); ++k) {
            if (k == 0) {
                list.set(k, stack.func_77953_t().field_77937_e + list.get(k));
            }
            else {
                list.set(k, TextFormatting.GRAY + list.get(k));
            }
        }
        final FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
        drawHoveringText(list, x, y, (font == null) ? font() : font);
    }
    
    public static void drawHoveringText(final List<String> list, final int x, final int y, final FontRenderer font) {
        drawHoveringText(list, x, y, font, -1, -1);
    }
    
    public static void drawHoveringText(final List<String> list, final int x, final int y, final FontRenderer font, final int xSize, final int ySize) {
        if (!list.isEmpty()) {
            final boolean uni = font().func_82883_a();
            font().func_78264_a(false);
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            int k = 0;
            for (final String s : list) {
                final int l = font.func_78256_a(s);
                if (l > k) {
                    k = l;
                }
            }
            int j2 = x + 12;
            int k2 = y - 12;
            int i1 = 8;
            boolean shift = false;
            if (xSize > 0 && j2 + k > xSize) {
                j2 -= 28 + k;
                shift = true;
            }
            if (ySize > 0 && k2 + i1 + 6 > ySize) {
                k2 = ySize - i1 - 6;
                shift = true;
            }
            if (!shift && mc().field_71462_r != null) {
                if (j2 + k > mc().field_71462_r.field_146294_l) {
                    j2 -= 28 + k;
                }
                if (k2 + i1 + 6 > mc().field_71462_r.field_146295_m) {
                    k2 = mc().field_71462_r.field_146295_m - i1 - 6;
                }
            }
            if (list.size() > 1) {
                i1 += 2 + (list.size() - 1) * 10;
            }
            GlStateManager.func_179109_b(0.0f, 0.0f, 300.0f);
            final int j3 = -267386864;
            drawGradientRect(j2 - 3, k2 - 4, j2 + k + 3, k2 - 3, j3, j3);
            drawGradientRect(j2 - 3, k2 + i1 + 3, j2 + k + 3, k2 + i1 + 4, j3, j3);
            drawGradientRect(j2 - 3, k2 - 3, j2 + k + 3, k2 + i1 + 3, j3, j3);
            drawGradientRect(j2 - 4, k2 - 3, j2 - 3, k2 + i1 + 3, j3, j3);
            drawGradientRect(j2 + k + 3, k2 - 3, j2 + k + 4, k2 + i1 + 3, j3, j3);
            final int k3 = 1347420415;
            final int l2 = (k3 & 0xFEFEFE) >> 1 | (k3 & 0xFF000000);
            drawGradientRect(j2 - 3, k2 - 3 + 1, j2 - 3 + 1, k2 + i1 + 3 - 1, k3, l2);
            drawGradientRect(j2 + k + 2, k2 - 3 + 1, j2 + k + 3, k2 + i1 + 3 - 1, k3, l2);
            drawGradientRect(j2 - 3, k2 - 3, j2 + k + 3, k2 - 3 + 1, k3, k3);
            drawGradientRect(j2 - 3, k2 + i1 + 2, j2 + k + 3, k2 + i1 + 3, l2, l2);
            GlStateManager.func_179109_b(0.0f, 0.0f, -300.0f);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                final String s2 = list.get(i2);
                font.func_175063_a(s2, (float)j2, (float)k2, -1);
                if (i2 == 0) {
                    k2 += 2;
                }
                k2 += 10;
            }
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
            GlStateManager.func_179091_B();
            font().func_78264_a(uni);
        }
    }
    
    public static void handleGuiTank(final IFluidTank tank, final int x, final int y, final int w, final int h, final int oX, final int oY, final int oW, final int oH, final int mX, final int mY, final String originalTexture, final ArrayList<String> tooltip) {
        handleGuiTank(tank.getFluid(), tank.getCapacity(), x, y, w, h, oX, oY, oW, oH, mX, mY, originalTexture, tooltip);
    }
    
    public static void handleGuiTank(final FluidStack fluid, final int capacity, final int x, final int y, final int w, final int h, final int oX, final int oY, final int oW, final int oH, final int mX, final int mY, final String originalTexture, final ArrayList<String> tooltip) {
        if (tooltip == null) {
            if (fluid != null && fluid.getFluid() != null) {
                final int fluidHeight = (int)(h * (fluid.amount / (float)capacity));
                drawRepeatedFluidSprite(fluid, (float)x, (float)(y + h - fluidHeight), (float)w, (float)fluidHeight);
                bindTexture(originalTexture);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
            final int xOff = (w - oW) / 2;
            final int yOff = (h - oH) / 2;
            drawTexturedRect(x + xOff, y + yOff, oW, oH, 256.0f, oX, oX + oW, oY, oY + oH);
        }
        else if (mX >= x && mX < x + w && mY >= y && mY < y + h) {
            addFluidTooltip(fluid, tooltip, capacity);
        }
    }
    
    public static void addFluidTooltip(final FluidStack fluid, final List<String> tooltip, final int tankCapacity) {
        if (fluid != null && fluid.getFluid() != null) {
            tooltip.add(fluid.getFluid().getRarity(fluid).field_77937_e + fluid.getLocalizedName());
        }
        else {
            tooltip.add(I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]));
        }
        if (fluid != null && fluid.getFluid() instanceof IEFluid) {
            ((IEFluid)fluid.getFluid()).addTooltipInfo(fluid, null, tooltip);
        }
        if (mc().field_71474_y.field_82882_x && fluid != null) {
            if (!GuiScreen.func_146272_n()) {
                tooltip.add(I18n.func_135052_a("desc.immersiveengineering.info.holdShiftForInfo", new Object[0]));
            }
            else {
                tooltip.add(TextFormatting.DARK_GRAY + "Fluid Registry: " + FluidRegistry.getFluidName(fluid));
                tooltip.add(TextFormatting.DARK_GRAY + "Density: " + fluid.getFluid().getDensity(fluid));
                tooltip.add(TextFormatting.DARK_GRAY + "Temperature: " + fluid.getFluid().getTemperature(fluid));
                tooltip.add(TextFormatting.DARK_GRAY + "Viscosity: " + fluid.getFluid().getViscosity(fluid));
                tooltip.add(TextFormatting.DARK_GRAY + "NBT Data: " + fluid.tag);
            }
        }
        if (tankCapacity > 0) {
            tooltip.add(TextFormatting.GRAY.toString() + ((fluid != null) ? fluid.amount : 0) + "/" + tankCapacity + "mB");
        }
        else {
            tooltip.add(TextFormatting.GRAY.toString() + ((fluid != null) ? fluid.amount : 0) + "mB");
        }
    }
    
    public static Quat4d degreeToQuaterion(double x, double y, double z) {
        x = Math.toRadians(x);
        y = Math.toRadians(y);
        z = Math.toRadians(z);
        final Quat4d qYaw = new Quat4d(0.0, Math.sin(y / 2.0), 0.0, Math.cos(y / 2.0));
        final Quat4d qPitch = new Quat4d(Math.sin(x / 2.0), 0.0, 0.0, Math.cos(x / 2.0));
        final Quat4d qRoll = new Quat4d(0.0, 0.0, Math.sin(z / 2.0), Math.cos(z / 2.0));
        final Quat4d quat = qYaw;
        quat.mul(qRoll);
        quat.mul(qPitch);
        return quat;
    }
    
    public static List<BakedQuad>[] convertConnectionFromBlockstate(final IExtendedBlockState s, final TextureAtlasSprite t) {
        final List<BakedQuad>[] ret = { new ArrayList(), new ArrayList() };
        final Set<ImmersiveNetHandler.Connection> conns = (Set<ImmersiveNetHandler.Connection>)s.getValue((IUnlistedProperty)IEProperties.CONNECTIONS);
        if (conns == null) {
            return ret;
        }
        final Vector3f dir = new Vector3f();
        final Vector3f cross = new Vector3f();
        final Vector3f up = new Vector3f(0.0f, 1.0f, 0.0f);
        BlockPos pos = null;
        for (final ImmersiveNetHandler.Connection conn : conns) {
            if (pos == null) {
                pos = conn.start;
            }
            final Vec3d[] f = conn.catenaryVertices;
            if (f != null) {
                if (f.length < 1) {
                    continue;
                }
                final int color = conn.cableType.getColour(conn);
                final float[] rgb = { (color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f, (color >> 24 & 0xFF) / 255.0f };
                if (rgb[3] == 0.0f) {
                    rgb[3] = 1.0f;
                }
                final float radius = (float)(conn.cableType.getRenderDiameter() / 2.0);
                final List<Integer> crossings = new ArrayList<Integer>();
                for (int i = 1; i < f.length; ++i) {
                    if (crossesChunkBoundary(f[i], f[i - 1], conn.start)) {
                        crossings.add(i);
                    }
                }
                int index = crossings.size() / 2;
                final boolean greater = conn.start.compareTo((Vec3i)conn.end) > 0;
                if (crossings.size() % 2 == 0 && greater) {
                    --index;
                }
                for (int max = (crossings.size() > 0) ? (crossings.get(index) + (greater ? 1 : 2)) : (greater ? (f.length + 1) : 0), j = 1; j < max && j < f.length; ++j) {
                    final boolean fading = j == max - 1;
                    final List<BakedQuad> curr = ret[fading];
                    final int k = j - 1;
                    final Vector3f here = new Vector3f((float)f[j].field_72450_a, (float)f[j].field_72448_b, (float)f[j].field_72449_c);
                    final Vector3f there = new Vector3f((float)f[k].field_72450_a, (float)f[k].field_72448_b, (float)f[k].field_72449_c);
                    if (fading) {
                        Vector3f.add(here, ClientUtils.fadingOffset, here);
                        Vector3f.add(there, ClientUtils.fadingOffset, there);
                    }
                    final boolean vertical = here.x == there.x && here.z == there.z;
                    if (!vertical) {
                        Vector3f.sub(here, there, dir);
                        Vector3f.cross(up, dir, cross);
                        cross.scale(radius / cross.length());
                    }
                    else {
                        cross.set(radius, 0.0f, 0.0f);
                    }
                    Vector3f[] vertices = { Vector3f.add(here, cross, (Vector3f)null), Vector3f.sub(here, cross, (Vector3f)null), Vector3f.sub(there, cross, (Vector3f)null), Vector3f.add(there, cross, (Vector3f)null) };
                    curr.add(createSmartLightingBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.DOWN, t, rgb, false, fading ? ClientUtils.alphaFirst2Fading : ClientUtils.alphaNoFading, pos));
                    curr.add(createSmartLightingBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.UP, t, rgb, true, fading ? ClientUtils.alphaFirst2Fading : ClientUtils.alphaNoFading, pos));
                    if (!vertical) {
                        Vector3f.cross(cross, dir, cross);
                        cross.scale(radius / cross.length());
                    }
                    else {
                        cross.set(0.0f, 0.0f, radius);
                    }
                    vertices = new Vector3f[] { Vector3f.add(here, cross, (Vector3f)null), Vector3f.sub(here, cross, (Vector3f)null), Vector3f.sub(there, cross, (Vector3f)null), Vector3f.add(there, cross, (Vector3f)null) };
                    curr.add(createSmartLightingBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.WEST, t, rgb, false, fading ? ClientUtils.alphaFirst2Fading : ClientUtils.alphaNoFading, pos));
                    curr.add(createSmartLightingBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.EAST, t, rgb, true, fading ? ClientUtils.alphaFirst2Fading : ClientUtils.alphaNoFading, pos));
                }
            }
        }
        return ret;
    }
    
    private static void storeVertexData(final int[] faceData, final int storeIndex, final Vector3f position, final TextureAtlasSprite t, final int u, final int v, final int color) {
        final int i = storeIndex * 7;
        faceData[i] = Float.floatToRawIntBits(position.x);
        faceData[i + 1] = Float.floatToRawIntBits(position.y);
        faceData[i + 2] = Float.floatToRawIntBits(position.z);
        faceData[i + 3] = invertRgb(color);
        faceData[i + 4] = Float.floatToRawIntBits(t.func_94214_a((double)u));
        faceData[i + 5] = Float.floatToRawIntBits(t.func_94207_b((double)v));
    }
    
    public static Vector3f[] applyMatrixToVertices(final Matrix4 matrix, final Vector3f... vertices) {
        if (matrix == null) {
            return vertices;
        }
        final Vector3f[] ret = new Vector3f[vertices.length];
        for (int i = 0; i < ret.length; ++i) {
            ret[i] = matrix.apply(vertices[i]);
        }
        return ret;
    }
    
    public static Set<BakedQuad> createBakedBox(final Vector3f from, final Vector3f to, final Matrix4 matrix, final Function<EnumFacing, TextureAtlasSprite> textureGetter, final float[] colour) {
        return createBakedBox(from, to, matrix, EnumFacing.NORTH, textureGetter, colour);
    }
    
    public static Set<BakedQuad> createBakedBox(final Vector3f from, final Vector3f to, final Matrix4 matrix, final EnumFacing facing, final Function<EnumFacing, TextureAtlasSprite> textureGetter, final float[] colour) {
        return createBakedBox(from, to, matrix, facing, vertices -> vertices, textureGetter, colour);
    }
    
    @Nonnull
    public static Set<BakedQuad> createBakedBox(final Vector3f from, final Vector3f to, final Matrix4 matrix, final EnumFacing facing, Function<Vector3f[], Vector3f[]> vertexTransformer, final Function<EnumFacing, TextureAtlasSprite> textureGetter, final float[] colour) {
        final HashSet<BakedQuad> quads = new HashSet<BakedQuad>();
        if (vertexTransformer == null) {
            final Vector3f v;
            vertexTransformer = (Function<Vector3f[], Vector3f[]>)(v -> v);
        }
        Vector3f[] vertices = { new Vector3f(from.x, from.y, from.z), new Vector3f(from.x, from.y, to.z), new Vector3f(to.x, from.y, to.z), new Vector3f(to.x, from.y, from.z) };
        TextureAtlasSprite sprite = textureGetter.apply(EnumFacing.DOWN);
        if (sprite != null) {
            quads.add(createBakedQuad(DefaultVertexFormats.field_176599_b, applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices)), Utils.rotateFacingTowardsDir(EnumFacing.DOWN, facing), sprite, new double[] { from.x * 16.0f, 16.0f - from.z * 16.0f, to.x * 16.0f, 16.0f - to.z * 16.0f }, colour, true));
        }
        final Vector3f[] array = vertices;
        for (int length = array.length, i = 0; i < length; ++i) {
            final Vector3f v = array[i];
            v.setY(to.y);
        }
        sprite = textureGetter.apply(EnumFacing.UP);
        if (sprite != null) {
            quads.add(createBakedQuad(DefaultVertexFormats.field_176599_b, applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices)), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), sprite, new double[] { from.x * 16.0f, from.z * 16.0f, to.x * 16.0f, to.z * 16.0f }, colour, false));
        }
        vertices = new Vector3f[] { new Vector3f(to.x, to.y, from.z), new Vector3f(to.x, from.y, from.z), new Vector3f(from.x, from.y, from.z), new Vector3f(from.x, to.y, from.z) };
        sprite = textureGetter.apply(EnumFacing.NORTH);
        if (sprite != null) {
            quads.add(createBakedQuad(DefaultVertexFormats.field_176599_b, applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices)), Utils.rotateFacingTowardsDir(EnumFacing.NORTH, facing), sprite, new double[] { 16.0f - to.x * 16.0f, 16.0f - to.y * 16.0f, 16.0f - from.x * 16.0f, 16.0f - from.y * 16.0f }, colour, false));
        }
        final Vector3f[] array2 = vertices;
        for (int length2 = array2.length, j = 0; j < length2; ++j) {
            final Vector3f v = array2[j];
            v.setZ(to.z);
        }
        sprite = textureGetter.apply(EnumFacing.SOUTH);
        if (sprite != null) {
            quads.add(createBakedQuad(DefaultVertexFormats.field_176599_b, applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices)), Utils.rotateFacingTowardsDir(EnumFacing.SOUTH, facing), sprite, new double[] { to.x * 16.0f, 16.0f - to.y * 16.0f, from.x * 16.0f, 16.0f - from.y * 16.0f }, colour, true));
        }
        vertices = new Vector3f[] { new Vector3f(from.x, to.y, to.z), new Vector3f(from.x, from.y, to.z), new Vector3f(from.x, from.y, from.z), new Vector3f(from.x, to.y, from.z) };
        sprite = textureGetter.apply(EnumFacing.WEST);
        if (sprite != null) {
            quads.add(createBakedQuad(DefaultVertexFormats.field_176599_b, applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices)), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), sprite, new double[] { to.z * 16.0f, 16.0f - to.y * 16.0f, from.z * 16.0f, 16.0f - from.y * 16.0f }, colour, true));
        }
        final Vector3f[] array3 = vertices;
        for (int length3 = array3.length, k = 0; k < length3; ++k) {
            final Vector3f v = array3[k];
            v.setX(to.x);
        }
        sprite = textureGetter.apply(EnumFacing.EAST);
        if (sprite != null) {
            quads.add(createBakedQuad(DefaultVertexFormats.field_176599_b, applyMatrixToVertices(matrix, (Vector3f[])vertexTransformer.apply(vertices)), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), sprite, new double[] { 16.0f - to.z * 16.0f, 16.0f - to.y * 16.0f, 16.0f - from.z * 16.0f, 16.0f - from.y * 16.0f }, colour, false));
        }
        return quads;
    }
    
    public static BakedQuad createBakedQuad(final VertexFormat format, final Vector3f[] vertices, final EnumFacing facing, final TextureAtlasSprite sprite, final float[] colour, final boolean invert, final float[] alpha) {
        return createBakedQuad(format, vertices, facing, sprite, new double[] { 0.0, 0.0, 16.0, 16.0 }, colour, invert, alpha);
    }
    
    public static BakedQuad createSmartLightingBakedQuad(final VertexFormat format, final Vector3f[] vertices, final EnumFacing facing, final TextureAtlasSprite sprite, final float[] colour, final boolean invert, final float[] alpha, final BlockPos base) {
        return createBakedQuad(format, vertices, facing, sprite, new double[] { 0.0, 0.0, 16.0, 16.0 }, colour, invert, alpha, true, base);
    }
    
    public static BakedQuad createBakedQuad(final VertexFormat format, final Vector3f[] vertices, final EnumFacing facing, final TextureAtlasSprite sprite, final double[] uvs, final float[] colour, final boolean invert) {
        return createBakedQuad(format, vertices, facing, sprite, uvs, colour, invert, ClientUtils.alphaNoFading);
    }
    
    public static BakedQuad createBakedQuad(final VertexFormat format, final Vector3f[] vertices, final EnumFacing facing, final TextureAtlasSprite sprite, final double[] uvs, final float[] colour, final boolean invert, final float[] alpha) {
        return createBakedQuad(format, vertices, facing, sprite, uvs, colour, invert, alpha, false, null);
    }
    
    public static BakedQuad createBakedQuad(final VertexFormat format, final Vector3f[] vertices, final EnumFacing facing, final TextureAtlasSprite sprite, final double[] uvs, final float[] colour, final boolean invert, final float[] alpha, final boolean smartLighting, final BlockPos basePos) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
        builder.setQuadOrientation(facing);
        builder.setTexture(sprite);
        final OBJModel.Normal faceNormal = new OBJModel.Normal((float)facing.func_176730_m().func_177958_n(), (float)facing.func_176730_m().func_177956_o(), (float)facing.func_176730_m().func_177952_p());
        int vId = invert ? 3 : 0;
        int u = (vId > 1) ? 2 : 0;
        putVertexData(format, builder, vertices[vId], faceNormal, uvs[u], uvs[1], sprite, colour, alpha[vId]);
        vId = (invert ? 2 : 1);
        u = ((vId > 1) ? 2 : 0);
        putVertexData(format, builder, vertices[vId], faceNormal, uvs[u], uvs[3], sprite, colour, alpha[vId]);
        vId = (invert ? 1 : 2);
        u = ((vId > 1) ? 2 : 0);
        putVertexData(format, builder, vertices[vId], faceNormal, uvs[u], uvs[3], sprite, colour, alpha[vId]);
        vId = (invert ? 0 : 3);
        u = ((vId > 1) ? 2 : 0);
        putVertexData(format, builder, vertices[vId], faceNormal, uvs[u], uvs[1], sprite, colour, alpha[vId]);
        final BakedQuad tmp = (BakedQuad)builder.build();
        return smartLighting ? new SmartLightingQuad(tmp.func_178209_a(), -1, facing, sprite, format, basePos) : tmp;
    }
    
    public static void putVertexData(final VertexFormat format, final UnpackedBakedQuad.Builder builder, final Vector3f pos, final OBJModel.Normal faceNormal, final double u, final double v, TextureAtlasSprite sprite, final float[] colour, final float alpha) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            switch (format.func_177348_c(e).func_177375_c()) {
                case POSITION: {
                    builder.put(e, new float[] { pos.getX(), pos.getY(), pos.getZ(), 0.0f });
                    break;
                }
                case COLOR: {
                    final float d = 1.0f;
                    builder.put(e, new float[] { d * colour[0], d * colour[1], d * colour[2], 1.0f * colour[3] * alpha });
                    break;
                }
                case UV: {
                    if (sprite == null) {
                        sprite = Minecraft.func_71410_x().func_147117_R().func_174944_f();
                    }
                    builder.put(e, new float[] { sprite.func_94214_a(u), sprite.func_94207_b(v), 0.0f, 1.0f });
                    break;
                }
                case NORMAL: {
                    builder.put(e, new float[] { faceNormal.x, faceNormal.y, faceNormal.z, 0.0f });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    public static boolean crossesChunkBoundary(final Vec3d start, final Vec3d end, final BlockPos offset) {
        return crossesChunkBorderSingleDim(start.field_72450_a, end.field_72450_a, offset.func_177958_n()) || crossesChunkBorderSingleDim(start.field_72448_b, end.field_72448_b, offset.func_177956_o()) || crossesChunkBorderSingleDim(start.field_72449_c, end.field_72449_c, offset.func_177952_p());
    }
    
    private static boolean crossesChunkBorderSingleDim(final double a, final double b, final int offset) {
        return (int)Math.floor(a + offset) >> 4 != (int)Math.floor(b + offset) >> 4;
    }
    
    public static void renderQuads(final Collection<BakedQuad> quads, final float brightness, final float red, final float green, final float blue) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder BufferBuilder = tessellator.func_178180_c();
        for (final BakedQuad bakedquad : quads) {
            BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            BufferBuilder.func_178981_a(bakedquad.func_178209_a());
            if (bakedquad.func_178212_b()) {
                BufferBuilder.func_178990_f(red * brightness, green * brightness, blue * brightness);
            }
            else {
                BufferBuilder.func_178990_f(brightness, brightness, brightness);
            }
            final Vec3i vec3i = bakedquad.func_178210_d().func_176730_m();
            BufferBuilder.func_178975_e((float)vec3i.func_177958_n(), (float)vec3i.func_177956_o(), (float)vec3i.func_177952_p());
            tessellator.func_78381_a();
        }
    }
    
    public static ResourceLocation getSideTexture(@Nonnull final ItemStack stack, final EnumFacing side) {
        final IBakedModel model = mc().func_175599_af().func_184393_a(stack, (World)null, (EntityLivingBase)null);
        List<BakedQuad> quads = model.func_188616_a((IBlockState)null, side, 0L);
        if (quads == null || quads.isEmpty()) {
            quads = model.func_188616_a((IBlockState)null, (EnumFacing)null, 0L);
        }
        if (quads == null || quads.isEmpty()) {
            return null;
        }
        return new ResourceLocation(quads.get(0).func_187508_a().func_94215_i());
    }
    
    public static ResourceLocation getSideTexture(@Nonnull final IBlockState state, final EnumFacing side) {
        final IBakedModel model = mc().func_175602_ab().func_184389_a(state);
        List<BakedQuad> quads = model.func_188616_a(state, side, 0L);
        if (quads == null || quads.isEmpty()) {
            quads = model.func_188616_a(state, (EnumFacing)null, 0L);
        }
        if (quads == null || quads.isEmpty()) {
            return null;
        }
        return new ResourceLocation(quads.get(0).func_187508_a().func_94215_i());
    }
    
    private static int invertRgb(final int in) {
        int ret = in & 0xFF00;
        ret += (in >> 16 & 0xFF);
        ret += (in & 0xFF) << 16;
        return ret;
    }
    
    public static int pulseRGBAlpha(final int rgb, final int tickrate, final float min, final float max) {
        float f_alpha = mc().field_71439_g.field_70173_aa % (tickrate * 2) / (float)tickrate;
        if (f_alpha > 1.0f) {
            f_alpha = 2.0f - f_alpha;
        }
        return changeRGBAlpha(rgb, MathHelper.func_76131_a(f_alpha, min, max));
    }
    
    public static int changeRGBAlpha(final int rgb, final float alpha) {
        return (rgb & 0xFFFFFF) | (int)(alpha * 255.0f) << 24;
    }
    
    public static void renderBox(final BufferBuilder wr, final double x0, final double y0, final double z0, final double x1, final double y1, final double z1) {
        wr.func_181662_b(x0, y0, z1).func_181675_d();
        wr.func_181662_b(x1, y0, z1).func_181675_d();
        wr.func_181662_b(x1, y1, z1).func_181675_d();
        wr.func_181662_b(x0, y1, z1).func_181675_d();
        wr.func_181662_b(x0, y1, z0).func_181675_d();
        wr.func_181662_b(x1, y1, z0).func_181675_d();
        wr.func_181662_b(x1, y0, z0).func_181675_d();
        wr.func_181662_b(x0, y0, z0).func_181675_d();
        wr.func_181662_b(x0, y0, z0).func_181675_d();
        wr.func_181662_b(x1, y0, z0).func_181675_d();
        wr.func_181662_b(x1, y0, z1).func_181675_d();
        wr.func_181662_b(x0, y0, z1).func_181675_d();
        wr.func_181662_b(x0, y1, z1).func_181675_d();
        wr.func_181662_b(x1, y1, z1).func_181675_d();
        wr.func_181662_b(x1, y1, z0).func_181675_d();
        wr.func_181662_b(x0, y1, z0).func_181675_d();
        wr.func_181662_b(x0, y0, z0).func_181675_d();
        wr.func_181662_b(x0, y0, z1).func_181675_d();
        wr.func_181662_b(x0, y1, z1).func_181675_d();
        wr.func_181662_b(x0, y1, z0).func_181675_d();
        wr.func_181662_b(x1, y1, z0).func_181675_d();
        wr.func_181662_b(x1, y1, z1).func_181675_d();
        wr.func_181662_b(x1, y0, z1).func_181675_d();
        wr.func_181662_b(x1, y0, z0).func_181675_d();
    }
    
    public static void renderTexturedBox(final BufferBuilder wr, final double x0, final double y0, final double z0, final double x1, final double y1, final double z1, final TextureAtlasSprite tex, final boolean yForV) {
        final float minU = tex.func_94214_a(x0 * 16.0);
        final float maxU = tex.func_94214_a(x1 * 16.0);
        final float minV = tex.func_94207_b((yForV ? y1 : z0) * 16.0);
        final float maxV = tex.func_94207_b((yForV ? y0 : z1) * 16.0);
        renderTexturedBox(wr, x0, y0, z0, x1, y1, z1, minU, minV, maxU, maxV);
    }
    
    public static void renderTexturedBox(final BufferBuilder wr, final double x0, final double y0, final double z0, final double x1, final double y1, final double z1, final double u0, final double v0, final double u1, final double v1) {
        wr.func_181662_b(x0, y0, z1).func_187315_a(u0, v0).func_181675_d();
        wr.func_181662_b(x1, y0, z1).func_187315_a(u1, v0).func_181675_d();
        wr.func_181662_b(x1, y1, z1).func_187315_a(u1, v1).func_181675_d();
        wr.func_181662_b(x0, y1, z1).func_187315_a(u0, v1).func_181675_d();
        wr.func_181662_b(x0, y1, z0).func_187315_a(u0, v0).func_181675_d();
        wr.func_181662_b(x1, y1, z0).func_187315_a(u1, v0).func_181675_d();
        wr.func_181662_b(x1, y0, z0).func_187315_a(u1, v1).func_181675_d();
        wr.func_181662_b(x0, y0, z0).func_187315_a(u0, v1).func_181675_d();
        wr.func_181662_b(x0, y0, z0).func_187315_a(u0, v0).func_181675_d();
        wr.func_181662_b(x1, y0, z0).func_187315_a(u1, v0).func_181675_d();
        wr.func_181662_b(x1, y0, z1).func_187315_a(u1, v1).func_181675_d();
        wr.func_181662_b(x0, y0, z1).func_187315_a(u0, v1).func_181675_d();
        wr.func_181662_b(x0, y1, z1).func_187315_a(u0, v0).func_181675_d();
        wr.func_181662_b(x1, y1, z1).func_187315_a(u1, v0).func_181675_d();
        wr.func_181662_b(x1, y1, z0).func_187315_a(u1, v1).func_181675_d();
        wr.func_181662_b(x0, y1, z0).func_187315_a(u0, v1).func_181675_d();
        wr.func_181662_b(x0, y0, z0).func_187315_a(u0, v0).func_181675_d();
        wr.func_181662_b(x0, y0, z1).func_187315_a(u1, v0).func_181675_d();
        wr.func_181662_b(x0, y1, z1).func_187315_a(u1, v1).func_181675_d();
        wr.func_181662_b(x0, y1, z0).func_187315_a(u0, v1).func_181675_d();
        wr.func_181662_b(x1, y1, z0).func_187315_a(u0, v0).func_181675_d();
        wr.func_181662_b(x1, y1, z1).func_187315_a(u1, v0).func_181675_d();
        wr.func_181662_b(x1, y0, z1).func_187315_a(u1, v1).func_181675_d();
        wr.func_181662_b(x1, y0, z0).func_187315_a(u0, v1).func_181675_d();
    }
    
    public static int intFromRgb(final float[] rgb) {
        int ret = (int)(255.0f * rgb[0]);
        ret = (ret << 8) + (int)(255.0f * rgb[1]);
        ret = (ret << 8) + (int)(255.0f * rgb[2]);
        return ret;
    }
    
    public static void renderModelTESRFancy(final List<BakedQuad> quads, final BufferBuilder renderer, final World world, final BlockPos pos, final boolean useCached) {
        if (Config.IEConfig.disableFancyTESR) {
            renderModelTESRFast(quads, renderer, world, pos);
        }
        else {
            if (!useCached) {
                for (final EnumFacing f : EnumFacing.field_82609_l) {
                    final int val = world.func_175626_b(pos.func_177972_a(f), 0);
                    ClientUtils.neighbourBrightness[0][f.func_176745_a()] = (val >> 16 & 0xFF);
                    ClientUtils.neighbourBrightness[1][f.func_176745_a()] = (val & 0xFF);
                }
                for (int type = 0; type < 2; ++type) {
                    for (int i = 0; i < 8; ++i) {
                        float sSquared = 0.0f;
                        if ((i & 0x1) != 0x0) {
                            sSquared += scaledSquared(ClientUtils.neighbourBrightness[type][5], 255.0f);
                        }
                        else {
                            sSquared += scaledSquared(ClientUtils.neighbourBrightness[type][4], 255.0f);
                        }
                        if ((i & 0x2) != 0x0) {
                            sSquared += scaledSquared(ClientUtils.neighbourBrightness[type][1], 255.0f);
                        }
                        else {
                            sSquared += scaledSquared(ClientUtils.neighbourBrightness[type][0], 255.0f);
                        }
                        if ((i & 0x4) != 0x0) {
                            sSquared += scaledSquared(ClientUtils.neighbourBrightness[type][3], 255.0f);
                        }
                        else {
                            sSquared += scaledSquared(ClientUtils.neighbourBrightness[type][2], 255.0f);
                        }
                        ClientUtils.normalizationFactors[type][i] = (float)Math.sqrt(sSquared);
                    }
                }
            }
            final int localBrightness = world.func_175626_b(pos, 0);
            for (final BakedQuad quad : quads) {
                final int[] vData = quad.func_178209_a();
                final VertexFormat format = quad.getFormat();
                final int size = format.func_181719_f();
                final int uv = format.func_177344_b(0) / 4;
                for (int j = 0; j < 4; ++j) {
                    ClientUtils.quadCoords[j][0] = Float.intBitsToFloat(vData[size * j]);
                    ClientUtils.quadCoords[j][1] = Float.intBitsToFloat(vData[size * j + 1]);
                    ClientUtils.quadCoords[j][2] = Float.intBitsToFloat(vData[size * j + 2]);
                }
                ClientUtils.side1.x = ClientUtils.quadCoords[1][0] - ClientUtils.quadCoords[3][0];
                ClientUtils.side1.y = ClientUtils.quadCoords[1][1] - ClientUtils.quadCoords[3][1];
                ClientUtils.side1.z = ClientUtils.quadCoords[1][2] - ClientUtils.quadCoords[3][2];
                ClientUtils.side2.x = ClientUtils.quadCoords[2][0] - ClientUtils.quadCoords[0][0];
                ClientUtils.side2.y = ClientUtils.quadCoords[2][1] - ClientUtils.quadCoords[0][1];
                ClientUtils.side2.z = ClientUtils.quadCoords[2][2] - ClientUtils.quadCoords[0][2];
                Vector3f.cross(ClientUtils.side1, ClientUtils.side2, ClientUtils.normal);
                ClientUtils.normal.normalise();
                final int l1 = getLightValue(ClientUtils.neighbourBrightness[0], ClientUtils.normalizationFactors[0], localBrightness >> 16 & 0xFF);
                final int l2 = getLightValue(ClientUtils.neighbourBrightness[1], ClientUtils.normalizationFactors[1], localBrightness & 0xFF);
                for (int k = 0; k < 4; ++k) {
                    renderer.func_181662_b((double)ClientUtils.quadCoords[k][0], (double)ClientUtils.quadCoords[k][1], (double)ClientUtils.quadCoords[k][2]).func_181669_b(255, 255, 255, 255).func_187315_a((double)Float.intBitsToFloat(vData[size * k + uv]), (double)Float.intBitsToFloat(vData[size * k + uv + 1])).func_187314_a(l1, l2).func_181675_d();
                }
            }
        }
    }
    
    private static int getLightValue(final int[] neighbourBrightness, final float[] normalizationFactors, final int localBrightness) {
        byte type = 0;
        float sideBrightness;
        if (ClientUtils.normal.x > 0.0f) {
            sideBrightness = ClientUtils.normal.x * neighbourBrightness[5];
            type |= 0x1;
        }
        else {
            sideBrightness = -ClientUtils.normal.x * neighbourBrightness[4];
        }
        if (ClientUtils.normal.y > 0.0f) {
            sideBrightness += ClientUtils.normal.y * neighbourBrightness[1];
            type |= 0x2;
        }
        else {
            sideBrightness += -ClientUtils.normal.y * neighbourBrightness[0];
        }
        if (ClientUtils.normal.z > 0.0f) {
            sideBrightness += ClientUtils.normal.z * neighbourBrightness[3];
            type |= 0x4;
        }
        else {
            sideBrightness += -ClientUtils.normal.z * neighbourBrightness[2];
        }
        return (int)((localBrightness + sideBrightness / normalizationFactors[type]) / 2.0f);
    }
    
    private static float scaledSquared(final int val, final float scale) {
        return val / scale * (val / scale);
    }
    
    public static void renderModelTESRFast(final List<BakedQuad> quads, final BufferBuilder renderer, final World world, final BlockPos pos) {
        final int brightness = world.func_175626_b(pos, 0);
        final int l1 = brightness >> 16 & 0xFFFF;
        final int l2 = brightness & 0xFFFF;
        for (final BakedQuad quad : quads) {
            final int[] vData = quad.func_178209_a();
            final VertexFormat format = quad.getFormat();
            final int size = format.func_181719_f();
            final int uv = format.func_177344_b(0) / 4;
            for (int i = 0; i < 4; ++i) {
                renderer.func_181662_b((double)Float.intBitsToFloat(vData[size * i]), (double)Float.intBitsToFloat(vData[size * i + 1]), (double)Float.intBitsToFloat(vData[size * i + 2])).func_181669_b(255, 255, 255, 255).func_187315_a((double)Float.intBitsToFloat(vData[size * i + uv]), (double)Float.intBitsToFloat(vData[size * i + uv + 1])).func_187314_a(l1, l2).func_181675_d();
            }
        }
    }
    
    public static void setLightmapDisabled(final boolean disabled) {
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        if (disabled) {
            GlStateManager.func_179090_x();
        }
        else {
            GlStateManager.func_179098_w();
        }
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    public static void toggleLightmap(final boolean pre, final boolean disabled) {
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        if (pre) {
            ClientUtils.lightmapState = Optional.of(GL11.glIsEnabled(3553));
            if (disabled) {
                GlStateManager.func_179090_x();
            }
            else {
                GlStateManager.func_179098_w();
            }
        }
        else if (ClientUtils.lightmapState.isPresent()) {
            if (ClientUtils.lightmapState.get()) {
                GlStateManager.func_179098_w();
            }
            else {
                GlStateManager.func_179090_x();
            }
            ClientUtils.lightmapState = Optional.empty();
        }
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    static {
        standardBlockAABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        ClientUtils.resourceMap = new HashMap<String, ResourceLocation>();
        ClientUtils.destroyBlockIcons = new TextureAtlasSprite[10];
        ClientUtils.chatColours = new int[] { 0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925, 5636095, 16733525, 16733695, 16777045, 16777215 };
        fadingOffset = new Vector3f(1.0E-4f, 1.0E-4f, 1.0E-4f);
        ClientUtils.alphaFirst2Fading = new float[] { 0.0f, 0.0f, 1.0f, 1.0f };
        ClientUtils.alphaNoFading = new float[] { 1.0f, 1.0f, 1.0f, 1.0f };
        quadCoords = new float[4][3];
        side1 = new Vector3f();
        side2 = new Vector3f();
        normal = new Vector3f();
        neighbourBrightness = new int[2][6];
        normalizationFactors = new float[2][8];
    }
    
    public enum TimestampFormat
    {
        D, 
        H, 
        M, 
        S, 
        MS, 
        HMS, 
        HM, 
        DHMS, 
        DHM, 
        DH;
        
        static TimestampFormat[] coreValues;
        
        public boolean containsFormat(final TimestampFormat format) {
            return this.toString().contains(format.toString());
        }
        
        public long getTickCut() {
            return (this == TimestampFormat.D) ? 1728000L : ((this == TimestampFormat.H) ? 72000L : ((this == TimestampFormat.M) ? 1200L : ((this == TimestampFormat.S) ? 20L : 1L)));
        }
        
        public String getLocalKey() {
            return (this == TimestampFormat.D) ? "day" : ((this == TimestampFormat.H) ? "hour" : ((this == TimestampFormat.M) ? "minute" : ((this == TimestampFormat.S) ? "second" : "")));
        }
        
        static {
            TimestampFormat.coreValues = new TimestampFormat[] { TimestampFormat.D, TimestampFormat.H, TimestampFormat.M, TimestampFormat.S };
        }
    }
}
