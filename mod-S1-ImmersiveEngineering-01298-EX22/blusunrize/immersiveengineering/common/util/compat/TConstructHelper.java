// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.blocks.BlockIEFluid;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.client.MaterialRenderInfo;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import blusunrize.immersiveengineering.common.util.IEPotions;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.tools.TinkerTraits;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import net.minecraftforge.fluids.FluidRegistry;
import blusunrize.immersiveengineering.common.IERecipes;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.api.tool.ToolboxHandler;
import slimeknights.tconstruct.library.tinkering.TinkersItem;
import slimeknights.tconstruct.library.materials.BowStringMaterialStats;
import blusunrize.immersiveengineering.common.util.IELogger;
import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.BowMaterialStats;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.materials.Material;

public class TConstructHelper extends IECompatModule
{
    public static final Material treatedWood;
    public static final Material constantan;
    public static final Material hemp;
    public static final AbstractTrait thermalInversion;
    public static Fluid fluidUranium;
    public static Block blockMoltenUranium;
    public static Fluid fluidConstantan;
    public static Block blockMoltenConstantan;
    
    @Override
    public void preInit() {
        sendAlloyForMelting(new FluidStack(TConstructHelper.fluidConstantan, 2), "copper", 1, "nickel", 1);
        FMLInterModComms.sendMessage("tconstruct", "blacklistMelting", new ItemStack((Item)IEContent.itemBullet, 1, 32767));
        FMLInterModComms.sendMessage("tconstruct", "blacklistMelting", new ItemStack((Item)IEContent.itemDrillhead, 1, 32767));
        TinkerRegistry.addMaterialStats(TConstructHelper.treatedWood, (IMaterialStats)new HeadMaterialStats(25, 2.0f, 2.0f, 0), new IMaterialStats[] { (IMaterialStats)new HandleMaterialStats(1.0f, 35), (IMaterialStats)new ExtraMaterialStats(20) });
        TinkerRegistry.addMaterialStats(TConstructHelper.treatedWood, (IMaterialStats)new BowMaterialStats(1.0f, 1.125f, 0.0f), new IMaterialStats[] { (IMaterialStats)new ArrowShaftMaterialStats(1.2f, 0) });
        try {
            TinkerRegistry.integrate(TConstructHelper.treatedWood, "plankTreatedWood").preInit();
        }
        catch (final Exception e) {
            IELogger.logger.error("[TCon] Material 'treatedWood' has already been registered");
        }
        TinkerRegistry.addMaterialStats(TConstructHelper.hemp, (IMaterialStats)new BowStringMaterialStats(1.0f));
        TinkerRegistry.integrate(TConstructHelper.hemp).preInit();
        TinkerRegistry.addMaterialStats(TConstructHelper.constantan, (IMaterialStats)new HeadMaterialStats(25, 4.7f, 4.0f, 2), new IMaterialStats[] { (IMaterialStats)new HandleMaterialStats(0.8f, 60), (IMaterialStats)new ExtraMaterialStats(60) });
        TinkerRegistry.addMaterialStats(TConstructHelper.constantan, (IMaterialStats)new BowMaterialStats(0.55f, 1.5f, 5.0f));
        try {
            TinkerRegistry.integrate(TConstructHelper.constantan, TConstructHelper.fluidConstantan, "Constantan").toolforge().preInit();
        }
        catch (final Exception e) {
            IELogger.logger.error("[TCon] Material 'constantan' has already been registered");
        }
        ToolboxHandler.addToolType(s -> s.func_77973_b() instanceof TinkersItem);
    }
    
    @Override
    public void registerRecipes() {
        if (ApiUtils.isExistingOreName("ingotAlubrass")) {
            IERecipes.addOreDictArcAlloyingRecipe("ingotAlubrass", 4, "Copper", 100, 512, "dustAluminum", "dustAluminum", "dustAluminum");
        }
        IERecipes.addOreDictArcAlloyingRecipe("ingotManyullyn", 1, "Cobalt", 200, 512, "ingotArdite");
        IERecipes.addOreDictArcAlloyingRecipe("ingotManyullyn", 1, "Ardite", 200, 512, "ingotCobalt");
        final Fluid fluidClay = FluidRegistry.getFluid("clay");
        if (fluidClay != null) {
            MixerRecipe.addRecipe(new FluidStack(IEContent.fluidConcrete, 500), new FluidStack(fluidClay, 500), new Object[] { "sand", "sand", "gravel" }, 3200);
        }
    }
    
    @Override
    public void init() {
        TConstructHelper.treatedWood.setCraftable(true);
        TConstructHelper.treatedWood.addItem("stickTreatedWood", 1, 72);
        TConstructHelper.treatedWood.addItem("plankTreatedWood", 1, 144);
        TConstructHelper.treatedWood.addTrait((ITrait)TinkerTraits.ecological, "head");
        TConstructHelper.treatedWood.addTrait((ITrait)TinkerTraits.ecological);
        TConstructHelper.hemp.addItemIngot("fiberHemp");
        TConstructHelper.hemp.setRepresentativeItem(new ItemStack((Item)IEContent.itemMaterial, 1, 4));
        TConstructHelper.constantan.setCastable(true);
        TConstructHelper.constantan.addItem("nuggetConstantan", 1, 16);
        TConstructHelper.constantan.addItem("ingotConstantan", 1, 144);
        TConstructHelper.constantan.addTrait((ITrait)TConstructHelper.thermalInversion);
        ChemthrowerHandler.registerEffect("blueslime", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.sticky, 100, 1));
        ChemthrowerHandler.registerEffect("purpleslime", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.sticky, 100, 2));
    }
    
    @Override
    public void postInit() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPostInit() {
        TConstructHelper.treatedWood.setRenderInfo((MaterialRenderInfo)new MaterialRenderInfo.BlockTexture(new ResourceLocation("immersiveengineering", "blocks/treatedWood_horizontal")));
        TConstructHelper.constantan.setRenderInfo((MaterialRenderInfo)new MaterialRenderInfo.Metal(11427148, 0.1f, 0.2f, 0.0f));
        TConstructHelper.hemp.setRenderInfo(10914680);
    }
    
    public static Fluid sendFluidForMelting(final String ore, final Fluid fluid) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("fluid", fluid.getName());
        tag.func_74778_a("ore", ore);
        tag.func_74757_a("toolforge", true);
        FMLInterModComms.sendMessage("tconstruct", "integrateSmeltery", tag);
        return fluid;
    }
    
    public static void sendAlloyForMelting(final FluidStack output, final Object... input) {
        assert input.length % 2 == 0;
        final FluidStack[] inputStacks = new FluidStack[input.length / 2];
        for (int i = 0; i < inputStacks.length; ++i) {
            if (input[i * 2] instanceof String && input[i * 2 + 1] instanceof Integer) {
                final Fluid f = FluidRegistry.getFluid((String)input[i * 2]);
                if (f != null) {
                    inputStacks[i] = new FluidStack(f, (int)input[i * 2 + 1]);
                }
            }
        }
        final NBTTagList tagList = new NBTTagList();
        tagList.func_74742_a((NBTBase)output.writeToNBT(new NBTTagCompound()));
        for (final FluidStack stack : inputStacks) {
            if (stack != null) {
                tagList.func_74742_a((NBTBase)stack.writeToNBT(new NBTTagCompound()));
            }
        }
        final NBTTagCompound message = new NBTTagCompound();
        message.func_74782_a("alloy", (NBTBase)tagList);
        TinkerRegistry.registerAlloy(output, inputStacks);
    }
    
    static {
        treatedWood = new Material("treatedwood", 6632738);
        constantan = new Material("constantan", 15761770);
        hemp = new Material("hemp", 10914680);
        thermalInversion = new TraitThermalInversion();
        sendFluidForMelting("Uranium", TConstructHelper.fluidUranium = IEContent.setupFluid(new FluidColouredMetal("uranium", 5858642, 600)));
        TConstructHelper.blockMoltenUranium = (Block)new BlockIEFluid("molten_uranium", TConstructHelper.fluidUranium, net.minecraft.block.material.Material.field_151587_i);
        sendFluidForMelting("Constantan", TConstructHelper.fluidConstantan = IEContent.setupFluid(new FluidColouredMetal("constantan", 16221804, 518)));
        TConstructHelper.blockMoltenConstantan = (Block)new BlockIEFluid("molten_constantan", TConstructHelper.fluidConstantan, net.minecraft.block.material.Material.field_151587_i);
    }
    
    public static class FluidColouredMetal extends Fluid
    {
        public static ResourceLocation ICON_MetalStill;
        public static ResourceLocation ICON_MetalFlowing;
        int colour;
        
        public FluidColouredMetal(final String name, final int colour, final int temp) {
            super(name, FluidColouredMetal.ICON_MetalStill, FluidColouredMetal.ICON_MetalFlowing);
            this.colour = colour;
            this.setTemperature(temp);
            this.setDensity(2000);
            this.setViscosity(10000);
        }
        
        public int getColor() {
            return this.colour | 0xFF000000;
        }
        
        static {
            FluidColouredMetal.ICON_MetalStill = new ResourceLocation("tconstruct:blocks/fluids/molten_metal");
            FluidColouredMetal.ICON_MetalFlowing = new ResourceLocation("tconstruct:blocks/fluids/molten_metal_flow");
        }
    }
    
    public static class TraitThermalInversion extends AbstractTrait
    {
        public TraitThermalInversion() {
            super("thermalinversion", 15958634);
        }
        
        public void afterHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damageDealt, final boolean wasCritical, final boolean wasHit) {
            if (target.func_70089_S() && wasHit) {
                final BlockPos pos = player.func_180425_c();
                final Biome biome = player.field_70170_p.getBiomeForCoordsBody(pos);
                final float tempDif = biome.func_180626_a(pos) - 0.5f;
                if (tempDif != 0.0f) {
                    if (tempDif < 0.0f && !target.func_70045_F()) {
                        target.func_70015_d((int)Math.floor(tempDif * 3.0f));
                    }
                    else if (tempDif > 0.0f) {
                        target.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 4, (int)Math.floor(tempDif * 2.0f)));
                    }
                }
            }
        }
    }
}
