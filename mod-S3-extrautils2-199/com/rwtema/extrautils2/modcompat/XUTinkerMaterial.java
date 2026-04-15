// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.modcompat;

import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.Streams;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Set;
import slimeknights.tconstruct.library.client.MaterialRenderInfo;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.fluids.TexturePlasma;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.utils.Lang;
import java.util.ArrayList;
import org.apache.commons.lang3.tuple.Pair;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;
import javax.annotation.Nonnull;
import slimeknights.tconstruct.library.materials.Material;

public abstract class XUTinkerMaterial
{
    @Nonnull
    public final Material material;
    @Nullable
    public final Fluid fluid;
    @Nonnull
    public final String name;
    public final int color;
    @Nullable
    public final String oreDicSuffix;
    @Nullable
    public final Supplier<ItemStack> representativeStack;
    private List<IMaterialStats> stats;
    private List<ITrait> allTraits;
    private List<Pair<ITrait, String>> traits;
    
    public XUTinkerMaterial(@Nonnull final String name, final int color, @Nullable final String oreDicSuffix, @Nullable final Supplier<ItemStack> representativeStack, final boolean addFluid) {
        this.stats = new ArrayList<IMaterialStats>();
        this.allTraits = new ArrayList<ITrait>();
        this.traits = new ArrayList<Pair<ITrait, String>>();
        this.name = name;
        this.color = color;
        this.oreDicSuffix = oreDicSuffix;
        this.representativeStack = representativeStack;
        this.material = new Material(name, color);
        Lang.translate(String.format("material.%s.name", this.material.getIdentifier()), name);
        Lang.translate(String.format("material.%s.prefix", this.material.getIdentifier()), name);
        if (addFluid) {
            final ResourceLocation still = new ResourceLocation("extrautils2", name);
            ExtraUtils2.proxy.run(new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    Textures.registerSupplier(name, new Supplier<TextureAtlasSprite>() {
                        @Override
                        public TextureAtlasSprite get() {
                            final int[] ints = XUTinkerMaterial.this.createPalette();
                            return new TexturePlasma(still.toString(), new ResourceLocation("extrautils2", "molten_fluid_base"), ints);
                        }
                    });
                }
            });
            (this.fluid = new Fluid(name, still, still)).setTemperature(1000);
            Lang.translate(this.fluid.getUnlocalizedName(), name);
        }
        else {
            this.fluid = null;
        }
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                XUTinkerMaterial.this.material.setRenderInfo(XUTinkerMaterial.this.createRenderInfo());
            }
        });
        this.addStats(this.stats);
        this.addTraits();
    }
    
    public abstract void addTraits();
    
    public void addTrait(final ITrait trait) {
        this.addTrait(trait, null);
    }
    
    public void addTraitToAllParts(final ITrait trait) {
        this.allTraits.add(trait);
    }
    
    public void addTrait(final ITrait trait, @Nullable final String dependency) {
        this.traits.add((Pair<ITrait, String>)Pair.of((Object)trait, (Object)dependency));
    }
    
    protected int[] createPalette() {
        return new int[] { ColorHelper.multShade(this.color, 0.8f), this.color };
    }
    
    public abstract void addStats(final List<IMaterialStats> p0);
    
    @SideOnly(Side.CLIENT)
    public final MaterialRenderInfo createRenderInfo() {
        return (MaterialRenderInfo)new MRISupplier(this.name, this);
    }
    
    @SideOnly(Side.CLIENT)
    public abstract TextureAtlasSprite createTexture(final ResourceLocation p0, final String p1);
    
    public List<IMaterialStats> getStats() {
        return this.stats;
    }
    
    public Set<ITrait> getTraits() {
        return Streams.concat(new Stream[] { this.traits.stream().map((Function<? super Object, ?>)Pair::getLeft), this.allTraits.stream() }).collect(Collectors.toSet());
    }
    
    public void registerTraits() {
        for (final Pair<ITrait, String> trait : this.traits) {
            this.registerTrait((String)trait.getRight(), (ITrait)trait.getLeft());
        }
        for (final String s : this.traits.stream().map((Function<? super Object, ?>)Pair::getRight).collect((Collector<? super Object, ?, Set<? super Object>>)Collectors.toSet())) {
            for (final ITrait trait2 : this.allTraits) {
                this.registerTrait(s, trait2);
            }
        }
    }
    
    private void registerTrait(final String s, ITrait trait) {
        final ITrait existingTrait = TinkerRegistry.getTrait(trait.getIdentifier());
        if (existingTrait != null) {
            trait = existingTrait;
        }
        this.material.addTrait(trait, s);
    }
}
