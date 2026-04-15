// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.model;

import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.google.common.collect.Lists;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector2f;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collections;
import java.util.LinkedHashSet;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.block.Block;
import flaxbeard.immersivepetroleum.common.blocks.metal.BlockTypes_Dummy;
import flaxbeard.immersivepetroleum.common.IPContent;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.HashMap;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Set;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.client.models.ModelCoresample;

public class ModelCoresampleExtended extends ModelCoresample
{
    private Fluid fluid;
    Set<BakedQuad> bakedQuads;
    static List<BakedQuad> emptyQuads;
    ExcavatorHandler.MineralMix mineral;
    static HashMap<String, ModelCoresample> modelCache;
    private static final String original = "original";
    ItemOverrideList overrideList;
    
    public ModelCoresampleExtended(final ExcavatorHandler.MineralMix mineral, final Fluid fluid) {
        super(mineral);
        this.overrideList = new ItemOverrideList((List)new ArrayList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                String resName = ItemNBTHelper.hasKey(stack, "resType") ? ItemNBTHelper.getString(stack, "resType") : null;
                if (ItemNBTHelper.hasKey(stack, "oil") && resName == null && ItemNBTHelper.getInt(stack, "oil") > 0) {
                    resName = "oil";
                }
                if (ItemNBTHelper.hasKey(stack, "mineral")) {
                    final String name = ItemNBTHelper.getString(stack, "mineral");
                    final String indexName = (resName == null) ? name : (name + "_" + resName);
                    if (name != null && !name.isEmpty()) {
                        Label_0459: {
                            if (!ModelCoresampleExtended.modelCache.containsKey(indexName)) {
                                for (final ExcavatorHandler.MineralMix mix : ExcavatorHandler.mineralList.keySet()) {
                                    if (name.equals(mix.name)) {
                                        if (resName != null) {
                                            for (final PumpjackHandler.ReservoirType type : PumpjackHandler.reservoirList.keySet()) {
                                                if (resName.equals(type.name)) {
                                                    final String[] newOres = new String[mix.ores.length + 1];
                                                    final float[] newChances = new float[mix.chances.length + 1];
                                                    newOres[mix.ores.length] = "obsidian";
                                                    newChances[mix.ores.length] = 0.4f;
                                                    for (int i = 0; i < mix.ores.length; ++i) {
                                                        newOres[i] = mix.ores[i];
                                                        newChances[i] = mix.chances[i];
                                                    }
                                                    final ExcavatorHandler.MineralMix mix2 = new ExcavatorHandler.MineralMix(mix.name, mix.failChance, newOres, newChances);
                                                    mix2.recalculateChances();
                                                    mix2.oreOutput.set(mix2.oreOutput.size() - 1, (Object)new ItemStack((Block)IPContent.blockDummy, 1, BlockTypes_Dummy.OIL_DEPOSIT.getMeta()));
                                                    final Fluid fluid = type.getFluid();
                                                    ModelCoresampleExtended.modelCache.put(indexName, new ModelCoresampleExtended(mix2, fluid));
                                                    break Label_0459;
                                                }
                                            }
                                            ModelCoresampleExtended.modelCache.put(indexName, new ModelCoresample(mix));
                                        }
                                        else {
                                            ModelCoresampleExtended.modelCache.put(indexName, new ModelCoresample(mix));
                                        }
                                    }
                                }
                            }
                        }
                        final IBakedModel model = (IBakedModel)ModelCoresampleExtended.modelCache.get(indexName);
                        if (model != null) {
                            return model;
                        }
                    }
                }
                if (resName != null) {
                    if (!ModelCoresampleExtended.modelCache.containsKey("_" + resName)) {
                        for (final PumpjackHandler.ReservoirType type2 : PumpjackHandler.reservoirList.keySet()) {
                            if (resName.equals(type2.name)) {
                                final ExcavatorHandler.MineralMix mix3 = new ExcavatorHandler.MineralMix(resName, 1.0f, new String[] { "obsidian" }, new float[] { 1.0f });
                                mix3.recalculateChances();
                                mix3.oreOutput.set(0, (Object)new ItemStack((Block)IPContent.blockDummy, 1, BlockTypes_Dummy.OIL_DEPOSIT.getMeta()));
                                final Fluid fluid2 = FluidRegistry.getFluid(type2.fluid);
                                ModelCoresampleExtended.modelCache.put("_" + resName, new ModelCoresampleExtended(mix3, fluid2));
                            }
                        }
                    }
                    final IBakedModel model2 = (IBakedModel)ModelCoresampleExtended.modelCache.get("_" + resName);
                    if (model2 != null) {
                        return model2;
                    }
                }
                return originalModel;
            }
        };
        this.mineral = mineral;
        this.fluid = fluid;
    }
    
    public ModelCoresampleExtended(final ExcavatorHandler.MineralMix mineral) {
        this(mineral, null);
    }
    
    public ModelCoresampleExtended() {
        this(null);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState blockState, @Nullable final EnumFacing side, final long rand) {
        if (this.bakedQuads == null) {
            try {
                this.bakedQuads = Collections.synchronizedSet(new LinkedHashSet<BakedQuad>());
                final float width = 0.25f;
                final float depth = 0.25f;
                final float wOff = (1.0f - width) / 2.0f;
                final float dOff = (1.0f - depth) / 2.0f;
                final float fWidth = 0.24f;
                final float fDepth = 0.24f;
                final float fWOff = (1.0f - fWidth) / 2.0f;
                final float fDOff = (1.0f - fDepth) / 2.0f;
                int pixelLength = 0;
                final HashMap<TextureAtlasSprite, Integer> textureOre = new HashMap<TextureAtlasSprite, Integer>();
                if (this.mineral != null && this.mineral.oreOutput != null) {
                    for (int i = 0; i < this.mineral.oreOutput.size(); ++i) {
                        if (!((ItemStack)this.mineral.oreOutput.get(i)).func_190926_b()) {
                            final int weight = Math.max(2, Math.round(16.0f * this.mineral.recalculatedChances[i]));
                            final Block b = Block.func_149634_a(((ItemStack)this.mineral.oreOutput.get(i)).func_77973_b());
                            final IBlockState state = (b != null) ? b.func_176203_a(((ItemStack)this.mineral.oreOutput.get(i)).func_77960_j()) : Blocks.field_150348_b.func_176223_P();
                            final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
                            if (b == IPContent.blockDummy) {
                                textureOre.put(null, weight);
                            }
                            else if (model != null && model.func_177554_e() != null) {
                                textureOre.put(model.func_177554_e(), weight);
                            }
                            pixelLength += weight;
                        }
                    }
                }
                else {
                    pixelLength = 16;
                }
                final TextureAtlasSprite textureStone = ClientUtils.getSprite(new ResourceLocation("blocks/stone"));
                final Vector2f[] stoneUVs = { new Vector2f(textureStone.func_94214_a((double)(16.0f * wOff)), textureStone.func_94207_b((double)(16.0f * dOff))), new Vector2f(textureStone.func_94214_a((double)(16.0f * wOff)), textureStone.func_94207_b((double)(16.0f * (dOff + depth)))), new Vector2f(textureStone.func_94214_a((double)(16.0f * (wOff + width))), textureStone.func_94207_b((double)(16.0f * (dOff + depth)))), new Vector2f(textureStone.func_94214_a((double)(16.0f * (wOff + width))), textureStone.func_94207_b((double)(16.0f * dOff))) };
                this.putVertexDataSpr(new Vector3f(0.0f, -1.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, 0.0f, dOff), new Vector3f(wOff + width, 0.0f, dOff), new Vector3f(wOff + width, 0.0f, dOff + depth), new Vector3f(wOff, 0.0f, dOff + depth) }, stoneUVs, textureStone);
                this.putVertexDataSpr(new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, 1.0f, dOff), new Vector3f(wOff, 1.0f, dOff + depth), new Vector3f(wOff + width, 1.0f, dOff + depth), new Vector3f(wOff + width, 1.0f, dOff) }, stoneUVs, textureStone);
                if (textureOre.isEmpty()) {
                    final Vector2f[][] uvs = new Vector2f[4][];
                    for (int j = 0; j < 4; ++j) {
                        uvs[j] = new Vector2f[] { new Vector2f(textureStone.func_94214_a((double)(j * 4)), textureStone.func_94207_b(0.0)), new Vector2f(textureStone.func_94214_a((double)(j * 4)), textureStone.func_94207_b(16.0)), new Vector2f(textureStone.func_94214_a((double)((j + 1) * 4)), textureStone.func_94207_b(16.0)), new Vector2f(textureStone.func_94214_a((double)((j + 1) * 4)), textureStone.func_94207_b(0.0)) };
                    }
                    this.putVertexDataSpr(new Vector3f(0.0f, 0.0f, -1.0f), new Vector3f[] { new Vector3f(wOff, 0.0f, dOff), new Vector3f(wOff, 1.0f, dOff), new Vector3f(wOff + width, 1.0f, dOff), new Vector3f(wOff + width, 0.0f, dOff) }, uvs[0], textureStone);
                    this.putVertexDataSpr(new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f[] { new Vector3f(wOff + width, 0.0f, dOff + depth), new Vector3f(wOff + width, 1.0f, dOff + depth), new Vector3f(wOff, 1.0f, dOff + depth), new Vector3f(wOff, 0.0f, dOff + depth) }, uvs[2], textureStone);
                    this.putVertexDataSpr(new Vector3f(-1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, 0.0f, dOff + depth), new Vector3f(wOff, 1.0f, dOff + depth), new Vector3f(wOff, 1.0f, dOff), new Vector3f(wOff, 0.0f, dOff) }, uvs[3], textureStone);
                    this.putVertexDataSpr(new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff + width, 0.0f, dOff), new Vector3f(wOff + width, 1.0f, dOff), new Vector3f(wOff + width, 1.0f, dOff + depth), new Vector3f(wOff + width, 0.0f, dOff + depth) }, uvs[1], textureStone);
                }
                else {
                    float h = 0.0f;
                    for (TextureAtlasSprite sprite : textureOre.keySet()) {
                        final int weight2 = textureOre.get(sprite);
                        final int v = (weight2 > 8) ? (16 - weight2) : 8;
                        if (sprite == null) {
                            TextureAtlasSprite fSprite = null;
                            if (this.fluid != null) {
                                fSprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(this.fluid.getStill().toString());
                            }
                            if (fSprite != null) {
                                final Vector2f[][] uvs2 = new Vector2f[4][];
                                for (int k = 0; k < 4; ++k) {
                                    uvs2[k] = new Vector2f[] { new Vector2f(fSprite.func_94214_a((double)(k * 4)), fSprite.func_94207_b((double)v)), new Vector2f(fSprite.func_94214_a((double)(k * 4)), fSprite.func_94207_b((double)(v + weight2))), new Vector2f(fSprite.func_94214_a((double)((k + 1) * 4)), fSprite.func_94207_b((double)(v + weight2))), new Vector2f(fSprite.func_94214_a((double)((k + 1) * 4)), fSprite.func_94207_b((double)v)) };
                                }
                                final float h2 = weight2 / (float)pixelLength;
                                this.putVertexDataSpr(new Vector3f(0.0f, 0.0f, -1.0f), new Vector3f[] { new Vector3f(fWOff, h, fDOff), new Vector3f(fWOff, h + h2, fDOff), new Vector3f(fWOff + fWidth, h + h2, fDOff), new Vector3f(fWOff + fWidth, h, fDOff) }, uvs2[0], fSprite);
                                this.putVertexDataSpr(new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f[] { new Vector3f(fWOff + fWidth, h, fDOff + fDepth), new Vector3f(fWOff + fWidth, h + h2, fDOff + fDepth), new Vector3f(fWOff, h + h2, fDOff + fDepth), new Vector3f(fWOff, h, fDOff + fDepth) }, uvs2[2], fSprite);
                                this.putVertexDataSpr(new Vector3f(-1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(fWOff, h, fDOff + fDepth), new Vector3f(fWOff, h + h2, fDOff + fDepth), new Vector3f(fWOff, h + h2, fDOff), new Vector3f(fWOff, h, fDOff) }, uvs2[3], fSprite);
                                this.putVertexDataSpr(new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(fWOff + fWidth, h, fDOff), new Vector3f(fWOff + fWidth, h + h2, fDOff), new Vector3f(fWOff + fWidth, h + h2, fDOff + fDepth), new Vector3f(fWOff + fWidth, h, fDOff + fDepth) }, uvs2[1], fSprite);
                            }
                            final IBlockState state2 = IPContent.blockDummy.func_176203_a(BlockTypes_Dummy.OIL_DEPOSIT.getMeta());
                            final IBakedModel model2 = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state2);
                            sprite = model2.func_177554_e();
                        }
                        final Vector2f[][] uvs3 = new Vector2f[4][];
                        for (int l = 0; l < 4; ++l) {
                            uvs3[l] = new Vector2f[] { new Vector2f(sprite.func_94214_a((double)(l * 4)), sprite.func_94207_b((double)v)), new Vector2f(sprite.func_94214_a((double)(l * 4)), sprite.func_94207_b((double)(v + weight2))), new Vector2f(sprite.func_94214_a((double)((l + 1) * 4)), sprite.func_94207_b((double)(v + weight2))), new Vector2f(sprite.func_94214_a((double)((l + 1) * 4)), sprite.func_94207_b((double)v)) };
                        }
                        final float h3 = weight2 / (float)pixelLength;
                        this.putVertexDataSpr(new Vector3f(0.0f, 0.0f, -1.0f), new Vector3f[] { new Vector3f(wOff, h, dOff), new Vector3f(wOff, h + h3, dOff), new Vector3f(wOff + width, h + h3, dOff), new Vector3f(wOff + width, h, dOff) }, uvs3[0], sprite);
                        this.putVertexDataSpr(new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f[] { new Vector3f(wOff + width, h, dOff + depth), new Vector3f(wOff + width, h + h3, dOff + depth), new Vector3f(wOff, h + h3, dOff + depth), new Vector3f(wOff, h, dOff + depth) }, uvs3[2], sprite);
                        this.putVertexDataSpr(new Vector3f(-1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, h, dOff + depth), new Vector3f(wOff, h + h3, dOff + depth), new Vector3f(wOff, h + h3, dOff), new Vector3f(wOff, h, dOff) }, uvs3[3], sprite);
                        this.putVertexDataSpr(new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff + width, h, dOff), new Vector3f(wOff + width, h + h3, dOff), new Vector3f(wOff + width, h + h3, dOff + depth), new Vector3f(wOff + width, h, dOff + depth) }, uvs3[1], sprite);
                        h += h3;
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        if (this.bakedQuads != null && !this.bakedQuads.isEmpty()) {
            final List<BakedQuad> quadList = Collections.synchronizedList((List<BakedQuad>)Lists.newArrayList((Iterable)this.bakedQuads));
            return quadList;
        }
        return ModelCoresampleExtended.emptyQuads;
    }
    
    protected final void putVertexDataSpr(final Vector3f normal, final Vector3f[] vertices, final Vector2f[] uvs, final TextureAtlasSprite sprite) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(DefaultVertexFormats.field_176599_b);
        builder.setQuadOrientation(EnumFacing.func_176737_a(normal.x, normal.y, normal.z));
        builder.setTexture(sprite);
        for (int i = 0; i < vertices.length; ++i) {
            builder.put(0, new float[] { vertices[i].x, vertices[i].y, vertices[i].z, 1.0f });
            final float d = LightUtil.diffuseLight(normal.x, normal.y, normal.z);
            builder.put(1, new float[] { d, d, d, 1.0f });
            builder.put(2, new float[] { uvs[i].x, uvs[i].y, 0.0f, 1.0f });
            builder.put(3, new float[] { normal.x, normal.y, normal.z, 0.0f });
            builder.put(4, new float[0]);
        }
        this.bakedQuads.add((BakedQuad)builder.build());
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    static {
        ModelCoresampleExtended.emptyQuads = Lists.newArrayList();
        ModelCoresampleExtended.modelCache = new HashMap<String, ModelCoresample>();
    }
}
