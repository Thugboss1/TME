// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.modcompat;

import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import java.util.Iterator;
import slimeknights.tconstruct.library.TinkerRegistry;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.fluids.FluidRegistry;
import slimeknights.tconstruct.TConstruct;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.datastructures.IntPair;
import java.util.Map;
import com.rwtema.extrautils2.items.ItemIngredients;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import slimeknights.tconstruct.library.materials.BowMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.traits.ITrait;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import com.rwtema.extrautils2.blocks.BlockDecorativeSolidWood;
import java.util.List;

public class TinkersIntegration
{
    static List<XUTinkerMaterial> xuTinkerMaterials;
    
    public static void createObjects() {
        TinkersIntegration.xuTinkerMaterials = (List<XUTinkerMaterial>)ImmutableList.of((Object)new XUTinkerMaterial("xu_magical_wood", -131160, "blockMagicalWood", BlockDecorativeSolidWood.DecorStates.magical_wood, false) {
            @Override
            public void addTraits() {
                this.addTrait((ITrait)new XUTrait.TraitMagicalModifiers(), null);
                this.addTraitToAllParts((ITrait)new XUTrait.TraitBrittle());
            }
            
            @Override
            public void addStats(final List<IMaterialStats> stats) {
                stats.add((IMaterialStats)new HeadMaterialStats(35, 2.0f, 2.0f, 0));
                stats.add((IMaterialStats)new HandleMaterialStats(1.0f, 25));
                stats.add((IMaterialStats)new ExtraMaterialStats(15));
                stats.add((IMaterialStats)new BowMaterialStats(1.0f, 1.0f, 0.0f));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public TextureAtlasSprite createTexture(final ResourceLocation baseTexture, final String location) {
                return (TextureAtlasSprite)new XUTConTextureMagicWood(baseTexture, location);
            }
        }, (Object)new XUTinkerMaterial("xu_evil_metal", -131160, "EvilMetal", ItemIngredients.Type.EVIL_INFUSED_INGOT, true) {
            @Override
            public void addTraits() {
                this.addTrait((ITrait)new XUTrait.TraitWithering(), "head");
            }
            
            @Override
            public void addStats(final List<IMaterialStats> stats) {
                stats.add((IMaterialStats)new HeadMaterialStats(666, 13.0f, 13.0f, 4));
                stats.add((IMaterialStats)new HandleMaterialStats(1.0f, 0));
                stats.add((IMaterialStats)new ExtraMaterialStats(66));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public TextureAtlasSprite createTexture(final ResourceLocation baseTexture, final String location) {
                return (TextureAtlasSprite)new XUTConTextureBase(baseTexture, location) {
                    @Override
                    protected void preProcess(final int[] datum, final Map<IntPair, Integer> valueOverride, final Map<IntPair, Integer> colorOverride) {
                        final int[] edgeDist = this.getEdgeDist(datum);
                        this.addOverrides(colorOverride, XUTConTextureBase.filter(edgeDist, 2), -16777216);
                        this.addOverrides(valueOverride, XUTConTextureBase.and(new boolean[][] { XUTConTextureBase.invert(XUTConTextureBase.filter(edgeDist, 0)), XUTConTextureBase.invert(XUTConTextureBase.or(new boolean[][] { XUTConTextureBase.filter(edgeDist, 2), XUTConTextureBase.filter(edgeDist, 1) })) }), -16777216);
                        this.addColorPalette(-2039177, -65555);
                    }
                };
            }
            
            @Override
            protected int[] createPalette() {
                return new int[] { -34304, -131160, -65555 };
            }
        }, (Object)new XUTinkerMaterial("xu_enchanted_metal", -4197792, "EnchantedMetal", ItemIngredients.Type.ENCHANTED_INGOT, true) {
            @Override
            public void addTraits() {
                this.addTrait((ITrait)new XUTrait.TraitExperience());
            }
            
            @Override
            public void addStats(final List<IMaterialStats> stats) {
                stats.add((IMaterialStats)new HeadMaterialStats(350, 7.0f, 3.5f, 1));
                stats.add((IMaterialStats)new HandleMaterialStats(1.1f, 20));
                stats.add((IMaterialStats)new ExtraMaterialStats(80));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public TextureAtlasSprite createTexture(final ResourceLocation baseTexture, final String location) {
                return (TextureAtlasSprite)new XUTConTextureBase(baseTexture, location) {
                    @Override
                    protected void preProcess(final int[] datum, final Map<IntPair, Integer> valueOverride, final Map<IntPair, Integer> colorOverride) {
                        final int[] edgeDist = this.getEdgeDist(datum);
                        this.addOverrides(colorOverride, XUTConTextureBase.filter(edgeDist, 1), -13096958);
                        this.addOverrides(colorOverride, XUTConTextureBase.filter(edgeDist, 2), -5053350);
                        this.addOverrides(colorOverride, XUTConTextureBase.filter(edgeDist, 3), -15053786);
                        this.addOverrides(colorOverride, XUTConTextureBase.filter(edgeDist, 4), -5707667);
                        this.addColorPalette(-15053530, -9979298);
                    }
                };
            }
            
            @Override
            protected int[] createPalette() {
                return new int[] { -15053786, -2562982, -9916350, -3539055, -5048473, -655473 };
            }
        }, (Object)new XUTinkerMaterial("xu_demonic_metal", -6079744, "DemonicMetal", ItemIngredients.Type.DEMON_INGOT, true) {
            @Override
            public void addStats(final List<IMaterialStats> stats) {
                stats.add((IMaterialStats)new HeadMaterialStats(80, 0.5f, 11.1f, 1));
                stats.add((IMaterialStats)new HandleMaterialStats(0.25f, 100));
                stats.add((IMaterialStats)new ExtraMaterialStats(20));
                stats.add((IMaterialStats)new BowMaterialStats(0.7f, 1.1f, 4.0f));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public TextureAtlasSprite createTexture(final ResourceLocation baseTexture, final String location) {
                return (TextureAtlasSprite)new XUTConTextureBase(baseTexture, location) {
                    @Override
                    protected void preProcess(final int[] datum, final Map<IntPair, Integer> valueOverride, final Map<IntPair, Integer> colorOverride) {
                        final int[] edgeDist = this.getEdgeDist(datum);
                        final boolean[] edges = XUTConTextureBase.filter(edgeDist, 1);
                        this.addOverrides(colorOverride, edges, 5573376);
                        this.addColorPalette(-22016, -7142400, -4061440, -2619648, -1045760);
                    }
                };
            }
            
            @Override
            public void addTraits() {
                this.addTrait((ITrait)new XUTrait.TraitChatty(), "head");
            }
            
            @Override
            protected int[] createPalette() {
                return new int[] { -12449024, -7142400, -4061440, -34304, -2619648, -1045760, -62720 };
            }
        });
    }
    
    public static void doRegister() {
        final boolean useFluids = TConstruct.pulseManager.isPulseLoaded("TinkerSmeltery");
        for (final XUTinkerMaterial mat : TinkersIntegration.xuTinkerMaterials) {
            if (useFluids && mat.fluid != null) {
                FluidRegistry.registerFluid(mat.fluid);
                if (!FluidRegistry.getBucketFluids().contains(mat.fluid)) {
                    FluidRegistry.addBucketForFluid(mat.fluid);
                }
            }
            if (mat.representativeStack != null) {
                final ItemStack stack = mat.representativeStack.get();
                if (StackHelper.isNonNull(stack)) {
                    mat.material.setRepresentativeItem(stack.func_77946_l());
                }
            }
            TinkerRegistry.addMaterial(mat.material);
            mat.registerTraits();
            for (final IMaterialStats stat : mat.getStats()) {
                TinkerRegistry.addMaterialStats(mat.material, stat);
            }
            if (useFluids && mat.fluid != null) {
                mat.material.setFluid(mat.fluid);
                mat.material.setCastable(true);
            }
            else {
                mat.material.setCraftable(true);
            }
        }
    }
    
    public static void init() {
        for (final XUTinkerMaterial mat : TinkersIntegration.xuTinkerMaterials) {
            if (mat.fluid != null && mat.oreDicSuffix != null) {
                TinkerSmeltery.registerOredictMeltingCasting(mat.fluid, mat.oreDicSuffix);
            }
            else if (mat.oreDicSuffix != null) {
                mat.material.addItem(mat.oreDicSuffix, 1, 144);
            }
            TinkerSmeltery.registerToolpartMeltingCasting(mat.material);
        }
    }
}
