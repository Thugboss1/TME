// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import net.bdew.gendustry.forestry.ForestryItems$;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.BlockFluidBase;
import net.bdew.lib.render.FluidModelUtils$;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.block.Block;
import net.bdew.gendustry.fluids.BlockFluid;
import net.bdew.lib.Misc$;
import net.minecraft.util.ResourceLocation;
import scala.collection.mutable.StringBuilder;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Locale;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import net.bdew.lib.config.FluidManager;

public final class Fluids$ extends FluidManager
{
    public static final Fluids$ MODULE$;
    private final ItemStack emptyBucket;
    private final ItemStack emptyCan;
    private final Fluid mutagen;
    private final Fluid dna;
    private final Fluid protein;
    
    static {
        new Fluids$();
    }
    
    public ItemStack emptyBucket() {
        return this.emptyBucket;
    }
    
    public ItemStack emptyCan() {
        return this.emptyCan;
    }
    
    public Fluid registerFluid(final String id, final int luminosity, final int density, final int temperature, final int viscosity, final boolean isGaseous) {
        boolean b;
        if (FluidRegistry.isFluidRegistered(id.toLowerCase(Locale.US))) {
            Gendustry$.MODULE$.logDebug("Fluid %s already registered, using existing (%s)", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { id, FluidRegistry.getFluid(id) }));
            b = false;
        }
        else {
            final String textures = new StringBuilder().append((Object)"fluids/").append((Object)id.toLowerCase(Locale.US)).toString();
            Gendustry$.MODULE$.logDebug("Registering fluid %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { id }));
            final Fluid newFluid = new Fluid(id, new ResourceLocation("gendustry", new StringBuilder().append((Object)textures).append((Object)"/still").toString()), new ResourceLocation("gendustry", new StringBuilder().append((Object)textures).append((Object)"/flowing").toString()));
            newFluid.setUnlocalizedName(new StringBuilder().append((Object)Misc$.MODULE$.getActiveModId()).append((Object)".").append((Object)id).toString().toLowerCase(Locale.US));
            newFluid.setLuminosity(luminosity);
            newFluid.setDensity(density);
            newFluid.setTemperature(temperature);
            newFluid.setViscosity(viscosity);
            newFluid.setGaseous(isGaseous);
            FluidRegistry.registerFluid(newFluid);
            b = true;
        }
        final boolean ownFluid = b;
        final Fluid fluid = FluidRegistry.getFluid(id.toLowerCase(Locale.US));
        if (fluid.getBlock() == null) {
            final BlockFluid block = (BlockFluid)Blocks$.MODULE$.regBlock((Block)new BlockFluid(fluid, ownFluid), Blocks$.MODULE$.regBlock$default$2());
            fluid.setBlock((Block)block);
            if (FMLCommonHandler.instance().getSide().isClient()) {
                FluidModelUtils$.MODULE$.registerFluidModel((BlockFluidBase)block, "gendustry:fluids");
            }
        }
        FluidRegistry.addBucketForFluid(fluid);
        return fluid;
    }
    
    public int registerFluid$default$2() {
        return 0;
    }
    
    public int registerFluid$default$3() {
        return 1000;
    }
    
    public int registerFluid$default$4() {
        return 295;
    }
    
    public int registerFluid$default$5() {
        return 1000;
    }
    
    public boolean registerFluid$default$6() {
        return false;
    }
    
    public Fluid mutagen() {
        return this.mutagen;
    }
    
    public Fluid dna() {
        return this.dna;
    }
    
    public Fluid protein() {
        return this.protein;
    }
    
    private Fluids$() {
        MODULE$ = this;
        this.emptyBucket = new ItemStack(Items.field_151133_ar);
        this.emptyCan = new ItemStack(ForestryItems$.MODULE$.canEmpty());
        this.mutagen = this.registerFluid("Mutagen", this.registerFluid$default$2(), this.registerFluid$default$3(), this.registerFluid$default$4(), this.registerFluid$default$5(), this.registerFluid$default$6());
        this.dna = this.registerFluid("LiquidDNA", this.registerFluid$default$2(), this.registerFluid$default$3(), this.registerFluid$default$4(), this.registerFluid$default$5(), this.registerFluid$default$6());
        this.protein = this.registerFluid("Protein", this.registerFluid$default$2(), this.registerFluid$default$3(), this.registerFluid$default$4(), this.registerFluid$default$5(), this.registerFluid$default$6());
        Gendustry$.MODULE$.logInfo("Fluids loaded", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
}
