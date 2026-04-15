// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import org.lwjgl.opengl.GL11;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import net.minecraft.client.resources.IResource;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import java.awt.Point;
import java.util.Collections;
import java.util.Collection;
import com.google.common.collect.HashMultimap;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.HashSet;
import net.minecraft.entity.EntityLivingBase;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.obj.OBJModel;
import java.util.Arrays;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.World;
import java.util.List;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.ClientUtils;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import java.util.HashMap;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderAutoWorkbench extends TileEntitySpecialRenderer<TileEntityAutoWorkbench>
{
    public static HashMap<BlueprintCraftingRecipe, BlueprintLines> blueprintCache;
    
    public void render(final TileEntityAutoWorkbench te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!te.formed || te.isDummy() || !te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final BlockPos blockPos = te.func_174877_v();
        IBlockState state = this.func_178459_a().func_180495_p(blockPos);
        if (state.func_177230_c() != IEContent.blockMetalMultiblock) {
            return;
        }
        state = state.func_177230_c().func_176221_a(state, (IBlockAccess)this.func_178459_a(), blockPos);
        state = state.func_177226_a((IProperty)IEProperties.DYNAMICRENDER, (Comparable)true);
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        if (te.mirrored) {
            GlStateManager.func_179152_a((te.facing.func_82601_c() == 0) ? -1.0f : 1.0f, 1.0f, (te.facing.func_82599_e() == 0) ? -1.0f : 1.0f);
        }
        final float[][] itemDisplays = new float[te.processQueue.size()][];
        float drill = 0.0f;
        float lift = 0.0f;
        float press = 0.0f;
        float liftPress = 0.0f;
        for (int i = 0; i < itemDisplays.length; ++i) {
            final TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe> process = (TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe>)te.processQueue.get(i);
            if (process != null && process.processTick > 0) {
                if (process.processTick != process.maxTicks) {
                    final float processTimer = process.processTick / (float)process.maxTicks * 180.0f;
                    if (processTimer > 9.0f) {
                        float itemX = -1.0f;
                        float itemY = -0.34375f;
                        float itemZ = -0.9375f;
                        float itemAngle = 90.0f;
                        if (processTimer <= 24.0f) {
                            itemAngle = 67.5f;
                            if (processTimer <= 19.0f) {
                                itemZ += (float)(0.25 + (19.0f - processTimer) / 10.0f * 0.5f);
                                itemY += (float)(0.25 + (19.0f - processTimer) / 10.0f * 0.21875f);
                            }
                            else {
                                itemZ += (24.0f - processTimer) / 5.0f * 0.25f;
                                itemY += (24.0f - processTimer) / 5.0f * 0.25f;
                            }
                        }
                        else if (processTimer <= 40.0f) {
                            itemX += (processTimer - 24.0f) / 16.0f;
                        }
                        else if (processTimer <= 100.0f) {
                            ++itemX;
                            float drillStep = 0.0f;
                            if (processTimer <= 60.0f) {
                                lift = (processTimer - 40.0f) / 20.0f * 0.3125f;
                                drillStep = 4.0f + (60.0f - processTimer) * 4.0f;
                            }
                            else if (processTimer <= 80.0f) {
                                lift = 0.3125f;
                                drillStep = 4.0f;
                            }
                            else {
                                lift = (100.0f - processTimer) / 20.0f * 0.3125f;
                                drillStep = 4.0f + (processTimer - 80.0f) * 4.0f;
                            }
                            if (drillStep > 0.0f) {
                                drill = processTimer % drillStep / drillStep * 360.0f;
                            }
                            itemY += (float)Math.max(0.0, lift - 0.0625);
                        }
                        else if (processTimer <= 116.0f) {
                            ++itemX;
                            itemZ += (processTimer - 100.0f) / 16.0f;
                        }
                        else if (processTimer <= 132.0f) {
                            itemX += 1.0f + (processTimer - 116.0f) / 16.0f;
                            ++itemZ;
                        }
                        else if (processTimer <= 172.0f) {
                            itemX += 2.0f;
                            ++itemZ;
                            if (processTimer <= 142.0f) {
                                press = (processTimer - 132.0f) / 10.0f;
                            }
                            else if (processTimer <= 162.0f) {
                                press = 1.0f;
                            }
                            else {
                                press = (172.0f - processTimer) / 10.0f;
                            }
                            liftPress = press * 0.0625f;
                            itemY += liftPress;
                        }
                        else if (processTimer <= 180.0f) {
                            itemX += 2.0f + (processTimer - 172.0f) / 16.0f;
                            ++itemZ;
                        }
                        itemDisplays[i] = new float[] { processTimer, itemX, itemY, itemZ, itemAngle };
                    }
                }
            }
        }
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        final ItemStack blueprintStack = (ItemStack)te.inventory.get(0);
        if (!blueprintStack.func_190926_b()) {
            renderModelPart(blockRenderer, tessellator, worldRenderer, te.func_145831_w(), state, model, blockPos, "blueprint");
        }
        GlStateManager.func_179109_b(0.0f, lift, 0.0f);
        renderModelPart(blockRenderer, tessellator, worldRenderer, te.func_145831_w(), state, model, blockPos, "lift");
        GlStateManager.func_179109_b(0.0f, -lift, 0.0f);
        final EnumFacing f = te.getFacing();
        float tx = (f == EnumFacing.WEST) ? -0.9375f : ((f == EnumFacing.EAST) ? 0.9375f : 0.0f);
        float tz = (f == EnumFacing.NORTH) ? -0.9375f : ((f == EnumFacing.SOUTH) ? 0.9375f : 0.0f);
        GlStateManager.func_179109_b(tx, 0.0f, tz);
        GlStateManager.func_179114_b(drill, 0.0f, 1.0f, 0.0f);
        renderModelPart(blockRenderer, tessellator, worldRenderer, te.func_145831_w(), state, model, blockPos, "drill");
        GlStateManager.func_179114_b(-drill, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-tx, 0.0f, -tz);
        tx = ((f == EnumFacing.WEST) ? -0.59375f : ((f == EnumFacing.EAST) ? 0.59375f : 0.0f));
        tz = ((f == EnumFacing.NORTH) ? -0.59375f : ((f == EnumFacing.SOUTH) ? 0.59375f : 0.0f));
        GlStateManager.func_179137_b((double)tx, -0.21875, (double)tz);
        GlStateManager.func_179114_b(press * 90.0f, (float)(-f.func_82599_e()), 0.0f, (float)f.func_82601_c());
        renderModelPart(blockRenderer, tessellator, worldRenderer, te.func_145831_w(), state, model, blockPos, "press");
        GlStateManager.func_179114_b(-press * 90.0f, (float)(-f.func_82599_e()), 0.0f, (float)f.func_82601_c());
        GlStateManager.func_179137_b((double)(-tx), 0.21875, (double)(-tz));
        GlStateManager.func_179109_b(0.0f, liftPress, 0.0f);
        renderModelPart(blockRenderer, tessellator, worldRenderer, te.func_145831_w(), state, model, blockPos, "pressLift");
        GlStateManager.func_179109_b(0.0f, -liftPress, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179121_F();
        switch (f) {
            case SOUTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
        for (int j = 0; j < itemDisplays.length; ++j) {
            if (itemDisplays[j] != null) {
                final TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe> process2 = (TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe>)te.processQueue.get(j);
                if (process2 != null) {
                    if (process2 instanceof TileEntityMultiblockMetal.MultiblockProcessInWorld) {
                        final float scale = 0.3125f;
                        final List<ItemStack> dList = ((TileEntityMultiblockMetal.MultiblockProcessInWorld)process2).getDisplayItem();
                        if (!dList.isEmpty()) {
                            if (dList.size() < 2) {
                                GlStateManager.func_179109_b(itemDisplays[j][1], itemDisplays[j][2], itemDisplays[j][3]);
                                GlStateManager.func_179114_b(itemDisplays[j][4], 1.0f, 0.0f, 0.0f);
                                GlStateManager.func_179152_a(scale, scale, 0.5f);
                                ClientUtils.mc().func_175599_af().func_181564_a((ItemStack)dList.get(0), ItemCameraTransforms.TransformType.FIXED);
                                GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 2.0f);
                                GlStateManager.func_179114_b(-itemDisplays[j][4], 1.0f, 0.0f, 0.0f);
                                GlStateManager.func_179109_b(-itemDisplays[j][1], -itemDisplays[j][2], -itemDisplays[j][3]);
                            }
                            else {
                                final int size = dList.size();
                                final int lines = (int)Math.ceil(size / 2.0f);
                                final float spacer = (lines - 1) * 0.234375f;
                                for (int d = 0; d < size; ++d) {
                                    final float oX = ((size > 2) ? -0.3125f : 0.0f) + (lines - d / 2) * 0.0625f + d % 2 * 0.3125f;
                                    final float oZ = -spacer / 2.0f + d / 2 * 0.234375f;
                                    final float oY = 0.0f;
                                    final float localItemX = itemDisplays[j][1] + oX;
                                    float localItemY = itemDisplays[j][2] + oY;
                                    float localItemZ = itemDisplays[j][3] + oZ;
                                    final float subProcess = itemDisplays[j][0] - d / 2 * 4;
                                    float localAngle = itemDisplays[j][4];
                                    if (subProcess <= 24.0f) {
                                        localAngle = 67.5f;
                                        if (subProcess <= 19.0f) {
                                            localItemZ = -0.75f + (19.0f - subProcess) / 10.0f * 0.5f;
                                            localItemY = -0.09375f + (19.0f - subProcess) / 10.0f * 0.21875f;
                                        }
                                        else {
                                            localItemZ = -1.0f + (oZ - (24.0f - subProcess) / 5.0f * oZ);
                                            localItemY = -0.34375f + (24.0f - subProcess) / 5.0f * 0.25f;
                                        }
                                    }
                                    GlStateManager.func_179109_b(localItemX, localItemY, localItemZ);
                                    GlStateManager.func_179114_b(localAngle, 1.0f, 0.0f, 0.0f);
                                    GlStateManager.func_179152_a(scale, scale, 0.5f);
                                    ClientUtils.mc().func_175599_af().func_181564_a((ItemStack)dList.get(d), ItemCameraTransforms.TransformType.FIXED);
                                    GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 2.0f);
                                    GlStateManager.func_179114_b(-localAngle, 1.0f, 0.0f, 0.0f);
                                    GlStateManager.func_179109_b(-localItemX, -localItemY, -localItemZ);
                                }
                            }
                        }
                    }
                }
            }
        }
        final double playerDistanceSq = ClientUtils.mc().field_71439_g.func_174818_b(blockPos);
        if (!Config.IEConfig.disableFancyBlueprints && !blueprintStack.func_190926_b() && playerDistanceSq < 1000.0) {
            final BlueprintCraftingRecipe[] recipes = BlueprintCraftingRecipe.findRecipes(ItemNBTHelper.getString(blueprintStack, "blueprint"));
            final BlueprintCraftingRecipe recipe = (te.selectedRecipe < 0 || te.selectedRecipe >= recipes.length) ? null : recipes[te.selectedRecipe];
            final BlueprintLines blueprint = (recipe == null) ? null : getBlueprintDrawable(recipe, te.func_145831_w());
            if (blueprint != null) {
                final float lineWidth = (playerDistanceSq < 6.0) ? 3.0f : ((playerDistanceSq < 25.0) ? 2.0f : ((playerDistanceSq < 40.0) ? 1.0f : 0.5f));
                GlStateManager.func_179137_b(-0.195, 0.125, 0.97);
                GlStateManager.func_179114_b(-45.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179129_p();
                GlStateManager.func_179090_x();
                GlStateManager.func_179147_l();
                final float scale2 = 0.0375f / (blueprint.textureScale / 16.0f);
                GlStateManager.func_179152_a(scale2, -scale2, scale2);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                blueprint.draw(lineWidth);
                GlStateManager.func_179152_a(1.0f / scale2, -1.0f / scale2, 1.0f / scale2);
                GlStateManager.func_179141_d();
                GlStateManager.func_179098_w();
                GlStateManager.func_179089_o();
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public static void renderModelPart(final BlockRendererDispatcher blockRenderer, final Tessellator tessellator, final BufferBuilder worldRenderer, final World world, IBlockState state, final IBakedModel model, final BlockPos pos, final String... parts) {
        if (state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)Arrays.asList(parts), true));
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - pos.func_177958_n(), -0.5 - pos.func_177956_o(), -0.5 - pos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)world, model, state, pos, worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
    }
    
    public static BlueprintLines getBlueprintDrawable(final BlueprintCraftingRecipe recipe, final World world) {
        if (recipe == null) {
            return null;
        }
        BlueprintLines blueprint = TileRenderAutoWorkbench.blueprintCache.get(recipe);
        if (blueprint == null) {
            blueprint = getBlueprintDrawable(recipe.output, world);
            TileRenderAutoWorkbench.blueprintCache.put(recipe, blueprint);
        }
        return blueprint;
    }
    
    public static BlueprintLines getBlueprintDrawable(final ItemStack stack, final World world) {
        if (stack.func_190926_b()) {
            return null;
        }
        final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
        final ArrayList<BufferedImage> images = new ArrayList<BufferedImage>();
        try {
            final IBakedModel ibakedmodel = ClientUtils.mc().func_175599_af().func_184393_a(stack, world, (EntityLivingBase)player);
            if (ibakedmodel == null || ibakedmodel.func_177556_c()) {
                return new BlueprintLinesEmpty();
            }
            final HashSet<String> textures = new HashSet<String>();
            final Collection<BakedQuad> quads = ibakedmodel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L);
            for (final BakedQuad quad : quads) {
                if (quad != null && quad.func_187508_a() != null) {
                    textures.add(quad.func_187508_a().func_94215_i());
                }
            }
            for (final String s : textures) {
                ResourceLocation rl = new ResourceLocation(s);
                rl = new ResourceLocation(rl.func_110624_b(), String.format("%s/%s%s", "textures", rl.func_110623_a(), ".png"));
                final IResource resource = ClientUtils.mc().func_110442_L().func_110536_a(rl);
                final BufferedImage bufferedImage = TextureUtil.func_177053_a(resource.func_110527_b());
                if (bufferedImage != null) {
                    images.add(bufferedImage);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if (images.isEmpty()) {
            return null;
        }
        final ArrayList<Pair<TexturePoint, TexturePoint>> lines = new ArrayList<Pair<TexturePoint, TexturePoint>>();
        final HashSet testSet = new HashSet();
        final HashMultimap<Integer, TexturePoint> area = (HashMultimap<Integer, TexturePoint>)HashMultimap.create();
        int wMax = 0;
        for (final BufferedImage bufferedImage2 : images) {
            final Set<Pair<TexturePoint, TexturePoint>> temp_lines = new HashSet<Pair<TexturePoint, TexturePoint>>();
            final int w = bufferedImage2.getWidth();
            int h = bufferedImage2.getHeight();
            if (h > w) {
                h = w;
            }
            if (w > wMax) {
                wMax = w;
            }
            for (int hh = 0; hh < h; ++hh) {
                for (int ww = 0; ww < w; ++ww) {
                    final int argb = bufferedImage2.getRGB(ww, hh);
                    final float r = (argb >> 16 & 0xFF) / 255.0f;
                    final float g = (argb >> 8 & 0xFF) / 255.0f;
                    final float b = (argb & 0xFF) / 255.0f;
                    final float intesity = (r + b + g) / 3.0f;
                    final int alpha = argb >> 24 & 0xFF;
                    if (alpha > 0) {
                        boolean added = false;
                        final TexturePoint tp = new TexturePoint(ww, hh, w);
                        if (!testSet.contains(tp)) {
                            for (final Integer key : area.keySet()) {
                                for (final TexturePoint p : area.get((Object)key)) {
                                    final float mod = w / (float)p.scale;
                                    final int pColour = bufferedImage2.getRGB((int)(p.x * mod), (int)(p.y * mod));
                                    final float dR = r - (pColour >> 16 & 0xFF) / 255.0f;
                                    final float dG = g - (pColour >> 8 & 0xFF) / 255.0f;
                                    final float dB = b - (pColour & 0xFF) / 255.0f;
                                    final double delta = Math.sqrt(dR * dR + dG * dG + dB * dB);
                                    if (delta < 0.25) {
                                        area.put((Object)key, (Object)tp);
                                        added = true;
                                        break;
                                    }
                                }
                                if (added) {
                                    break;
                                }
                            }
                            if (!added) {
                                area.put((Object)argb, (Object)tp);
                            }
                            testSet.add(tp);
                        }
                        for (int i = 0; i < 4; ++i) {
                            final int xx = (i == 0) ? -1 : ((i == 1) ? 1 : 0);
                            final int yy = (i == 2) ? -1 : ((i == 3) ? 1 : 0);
                            final int u = ww + xx;
                            final int v = hh + yy;
                            int neighbour = 0;
                            float delta2 = 1.0f;
                            boolean notTransparent = false;
                            if (u >= 0 && u < w && v >= 0 && v < h) {
                                neighbour = bufferedImage2.getRGB(u, v);
                                notTransparent = ((neighbour >> 24 & 0xFF) > 0);
                                if (notTransparent) {
                                    final float neighbourIntesity = ((neighbour >> 16 & 0xFF) + (neighbour >> 8 & 0xFF) + (neighbour & 0xFF)) / 765.0f;
                                    final float intesityDelta = Math.max(0.0f, Math.min(1.0f, Math.abs(intesity - neighbourIntesity)));
                                    final float rDelta = Math.max(0.0f, Math.min(1.0f, Math.abs(r - (neighbour >> 16 & 0xFF) / 255.0f)));
                                    final float gDelta = Math.max(0.0f, Math.min(1.0f, Math.abs(g - (neighbour >> 8 & 0xFF) / 255.0f)));
                                    final float bDelta = Math.max(0.0f, Math.min(1.0f, Math.abs(b - (neighbour & 0xFF) / 255.0f)));
                                    delta2 = Math.max(intesityDelta, Math.max(rDelta, Math.max(gDelta, bDelta)));
                                    delta2 = ((delta2 < 0.25) ? 0.0f : ((delta2 > 0.4) ? 1.0f : delta2));
                                }
                            }
                            if (delta2 > 0.0f) {
                                final Pair<TexturePoint, TexturePoint> l = (Pair<TexturePoint, TexturePoint>)Pair.of((Object)new TexturePoint(ww + ((i == 0) ? 0 : ((i == 1) ? 1 : 0)), hh + ((i == 2) ? 0 : ((i == 3) ? 1 : 0)), w), (Object)new TexturePoint(ww + ((i == 0) ? 0 : ((i == 1) ? 1 : 1)), hh + ((i == 2) ? 0 : ((i == 3) ? 1 : 1)), w));
                                temp_lines.add(l);
                            }
                        }
                    }
                }
            }
            lines.addAll(temp_lines);
        }
        final ArrayList<Integer> lumiSort = new ArrayList<Integer>(area.keySet());
        Collections.sort(lumiSort, (rgb1, rgb2) -> Double.compare(getLuminance(rgb1), getLuminance(rgb2)));
        final HashMultimap<ShadeStyle, Point> complete_areaMap = (HashMultimap<ShadeStyle, Point>)HashMultimap.create();
        int lineNumber = 2;
        int lineStyle = 0;
        for (final Integer j : lumiSort) {
            complete_areaMap.putAll((Object)new ShadeStyle(lineNumber, lineStyle), (Iterable)area.get((Object)j));
            lineStyle = ++lineStyle % 3;
            if (lineStyle == 0) {
                ++lineNumber;
            }
        }
        final Set<Pair<Point, Point>> complete_lines = new HashSet<Pair<Point, Point>>();
        for (final Pair<TexturePoint, TexturePoint> line : lines) {
            final TexturePoint p2 = (TexturePoint)line.getKey();
            final TexturePoint p3 = (TexturePoint)line.getValue();
            complete_lines.add((Pair<Point, Point>)Pair.of((Object)new Point((int)(p2.x / (float)p2.scale * wMax), (int)(p2.y / (float)p2.scale * wMax)), (Object)new Point((int)(p3.x / (float)p3.scale * wMax), (int)(p3.y / (float)p3.scale * wMax))));
        }
        return new BlueprintLines(wMax, complete_lines, complete_areaMap);
    }
    
    private static double getLuminance(final int rgb) {
        return Math.sqrt(0.241 * (rgb >> 16 & 0xFF) + 0.691 * (rgb >> 8 & 0xFF) + 0.068 * (rgb & 0xFF));
    }
    
    static {
        TileRenderAutoWorkbench.blueprintCache = new HashMap<BlueprintCraftingRecipe, BlueprintLines>();
    }
    
    public static class BlueprintLines
    {
        final int textureScale;
        final Set<Pair<Point, Point>> lines;
        final HashMultimap<ShadeStyle, Point> areas;
        
        BlueprintLines(final int textureScale, final Set<Pair<Point, Point>> lines, final HashMultimap<ShadeStyle, Point> areas) {
            this.textureScale = textureScale;
            this.lines = lines;
            this.areas = areas;
        }
        
        public int getTextureScale() {
            return this.textureScale;
        }
        
        public void draw(final float lineWidth) {
            GlStateManager.func_187441_d(lineWidth);
            GlStateManager.func_187447_r(1);
            for (final Pair<Point, Point> line : this.lines) {
                GlStateManager.func_187435_e((float)((Point)line.getKey()).x, (float)((Point)line.getKey()).y, 0.0f);
                GlStateManager.func_187435_e((float)((Point)line.getValue()).x, (float)((Point)line.getValue()).y, 0.0f);
            }
            GlStateManager.func_187437_J();
            if (lineWidth >= 1.0f) {
                GlStateManager.func_187441_d(lineWidth * 0.66f);
                GL11.glPointSize(4.0f);
                GlStateManager.func_187447_r(1);
                for (final ShadeStyle style : this.areas.keySet()) {
                    for (final Point pixel : this.areas.get((Object)style)) {
                        style.drawShading(pixel);
                    }
                }
                GlStateManager.func_187437_J();
            }
        }
    }
    
    public static class BlueprintLinesEmpty extends BlueprintLines
    {
        BlueprintLinesEmpty() {
            super(0, null, null);
        }
        
        @Override
        public void draw(final float lineWidth) {
        }
    }
    
    private static class ShadeStyle
    {
        int stripeAmount;
        int stripeDirection;
        
        ShadeStyle(final int stripeAmount, final int stripeDirection) {
            this.stripeAmount = 1;
            this.stripeDirection = 0;
            this.stripeAmount = stripeAmount;
            this.stripeDirection = stripeDirection;
        }
        
        void drawShading(final Point pixel) {
            float step = 1.0f / this.stripeAmount;
            float offset = step / 2.0f;
            if (this.stripeDirection > 1) {
                final int perSide = this.stripeAmount / 2 + ((this.stripeAmount % 2 == 1) ? 1 : 0);
                step = 1.0f / perSide;
                offset = ((this.stripeAmount % 2 == 1) ? step : (step / 2.0f));
            }
            for (int i = 0; i < this.stripeAmount; ++i) {
                if (this.stripeDirection == 0) {
                    GlStateManager.func_187435_e(pixel.x + offset + step * i, (float)pixel.y, 0.0f);
                    GlStateManager.func_187435_e(pixel.x + offset + step * i, (float)(pixel.y + 1), 0.0f);
                }
                else if (this.stripeDirection == 1) {
                    GlStateManager.func_187435_e((float)pixel.x, pixel.y + offset + step * i, 0.0f);
                    GlStateManager.func_187435_e((float)(pixel.x + 1), pixel.y + offset + step * i, 0.0f);
                }
                else if (this.stripeDirection == 2) {
                    if (i == this.stripeAmount - 1 && this.stripeAmount % 2 == 1) {
                        GlStateManager.func_187435_e((float)pixel.x, (float)(pixel.y + 1), 0.0f);
                        GlStateManager.func_187435_e((float)(pixel.x + 1), (float)pixel.y, 0.0f);
                    }
                    else if (i % 2 == 0) {
                        GlStateManager.func_187435_e((float)pixel.x, pixel.y + offset + step * (i / 2), 0.0f);
                        GlStateManager.func_187435_e(pixel.x + offset + step * (i / 2), (float)pixel.y, 0.0f);
                    }
                    else {
                        GlStateManager.func_187435_e(pixel.x + 1 - offset - step * (i / 2), (float)(pixel.y + 1), 0.0f);
                        GlStateManager.func_187435_e((float)(pixel.x + 1), pixel.y + 1 - offset - step * (i / 2), 0.0f);
                    }
                }
            }
        }
    }
    
    private static class TexturePoint extends Point
    {
        final int scale;
        
        public TexturePoint(final int x, final int y, final int scale) {
            super(x, y);
            this.scale = scale;
        }
        
        @Override
        public int hashCode() {
            return 31 * (31 * this.x + this.y) + this.scale;
        }
    }
}
