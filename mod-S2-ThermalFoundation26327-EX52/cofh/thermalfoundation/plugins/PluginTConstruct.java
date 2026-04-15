// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.plugins;

import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import net.minecraft.item.EnumRarity;

public class PluginTConstruct extends PluginTFBase
{
    public static final String MOD_ID = "tconstruct";
    public static final String MOD_NAME = "Tinkers' Construct";
    
    public PluginTConstruct() {
        super("tconstruct", "Tinkers' Construct");
    }
    
    @Override
    public void initializeDelegate() {
        addFluid("platinum", 9031400, 1400, EnumRarity.UNCOMMON);
        addFluid("iridium", 13422051, 1400, EnumRarity.UNCOMMON);
        addFluid("invar", 9739673, 1400);
        addFluid("constantan", 13476447, 650);
        addFluid("signalum", 13195298, 1000, EnumRarity.UNCOMMON);
        addFluid("lumium", 15394206, 1000, EnumRarity.UNCOMMON);
        addFluid("enderium", 2782581, 1600, EnumRarity.RARE);
        final ArrayList<FluidStack> alloyList = new ArrayList<FluidStack>();
        alloyList.add(new FluidStack(FluidRegistry.getFluid("invar"), 144));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("iron"), 96));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("nickel"), 48));
        addAlloy(alloyList);
        alloyList.clear();
        alloyList.add(new FluidStack(FluidRegistry.getFluid("constantan"), 144));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("copper"), 72));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("nickel"), 72));
        addAlloy(alloyList);
        alloyList.clear();
        alloyList.add(new FluidStack(FluidRegistry.getFluid("signalum"), 144));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("copper"), 108));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("silver"), 36));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("redstone"), 250));
        addAlloy(alloyList);
        alloyList.clear();
        alloyList.add(new FluidStack(FluidRegistry.getFluid("lumium"), 144));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("tin"), 108));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("silver"), 36));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("glowstone"), 250));
        addAlloy(alloyList);
        alloyList.clear();
        alloyList.add(new FluidStack(FluidRegistry.getFluid("enderium"), 144));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("lead"), 108));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("platinum"), 36));
        alloyList.add(new FluidStack(FluidRegistry.getFluid("ender"), 250));
        addAlloy(alloyList);
        alloyList.clear();
    }
    
    @Override
    public void registerDelegate() {
    }
    
    protected static void addFluid(final String fluidName, final int color, final int temperature, final EnumRarity rarity) {
        final Fluid fluid = new FluidMolten(fluidName).setColor(color).setTemperature(temperature).setRarity(rarity);
        FluidRegistry.registerFluid(fluid);
        FluidRegistry.addBucketForFluid(fluid);
        final NBTTagCompound message = new NBTTagCompound();
        message.func_74778_a("fluid", fluid.getName());
        message.func_74778_a("ore", StringHelper.titleCase(fluidName));
        message.func_74757_a("toolforge", true);
        FMLInterModComms.sendMessage("tconstruct", "integrateSmeltery", message);
    }
    
    protected static void addFluid(final String fluidName, final int color, final int temperature) {
        addFluid(fluidName, color, temperature, EnumRarity.COMMON);
    }
    
    protected static void addAlloy(final List<FluidStack> fluidStacks) {
        final NBTTagList tagList = new NBTTagList();
        for (final FluidStack stack : fluidStacks) {
            tagList.func_74742_a((NBTBase)stack.writeToNBT(new NBTTagCompound()));
        }
        final NBTTagCompound message = new NBTTagCompound();
        message.func_74782_a("alloy", (NBTBase)tagList);
        FMLInterModComms.sendMessage("tconstruct", "alloy", message);
    }
    
    public static class FluidMolten extends Fluid
    {
        public int color;
        
        public FluidMolten(final String fluidName) {
            super(fluidName, new ResourceLocation("tconstruct:blocks/fluids/molten_metal"), new ResourceLocation("tconstruct:blocks/fluids/molten_metal_flow"));
            this.color = 16777215;
        }
        
        public FluidMolten setColor(final int color) {
            this.color = (0xFF000000 | color);
            return this;
        }
        
        public int getColor() {
            return this.color;
        }
    }
}
