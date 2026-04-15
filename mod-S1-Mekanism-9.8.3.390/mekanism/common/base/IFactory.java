// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import java.util.Locale;
import mekanism.common.util.LangUtils;
import mekanism.common.util.StackUtils;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Map;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.InfuseStorage;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;
import mekanism.common.recipe.inputs.InfusionInput;
import mekanism.common.recipe.machines.ChanceMachineRecipe;
import mekanism.common.recipe.machines.DoubleMachineRecipe;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mekanism.api.gas.Gas;
import mekanism.common.recipe.machines.AdvancedMachineRecipe;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.recipe.machines.BasicMachineRecipe;
import mekanism.common.recipe.inputs.ItemStackInput;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.IStringSerializable;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IFactory
{
    int getRecipeType(final ItemStack p0);
    
    @Nullable
    RecipeType getRecipeTypeOrNull(final ItemStack p0);
    
    void setRecipeType(final int p0, final ItemStack p1);
    
    public enum MachineFuelType
    {
        BASIC, 
        ADVANCED, 
        DOUBLE, 
        CHANCE;
    }
    
    public enum RecipeType implements IStringSerializable
    {
        SMELTING("Smelting", "smelter", BlockStateMachine.MachineType.ENERGIZED_SMELTER, MachineFuelType.BASIC, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.ENERGIZED_SMELTER), 
        ENRICHING("Enriching", "enrichment", BlockStateMachine.MachineType.ENRICHMENT_CHAMBER, MachineFuelType.BASIC, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.ENRICHMENT_CHAMBER), 
        CRUSHING("Crushing", "crusher", BlockStateMachine.MachineType.CRUSHER, MachineFuelType.BASIC, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.CRUSHER), 
        COMPRESSING("Compressing", "compressor", BlockStateMachine.MachineType.OSMIUM_COMPRESSOR, MachineFuelType.ADVANCED, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.OSMIUM_COMPRESSOR), 
        COMBINING("Combining", "combiner", BlockStateMachine.MachineType.COMBINER, MachineFuelType.DOUBLE, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.COMBINER), 
        PURIFYING("Purifying", "purifier", BlockStateMachine.MachineType.PURIFICATION_CHAMBER, MachineFuelType.ADVANCED, true, (RecipeHandler.Recipe)RecipeHandler.Recipe.PURIFICATION_CHAMBER), 
        INJECTING("Injecting", "injection", BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER, MachineFuelType.ADVANCED, true, (RecipeHandler.Recipe)RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER), 
        INFUSING("Infusing", "metalinfuser", BlockStateMachine.MachineType.METALLURGIC_INFUSER, MachineFuelType.BASIC, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.METALLURGIC_INFUSER), 
        SAWING("Sawing", "sawmill", BlockStateMachine.MachineType.PRECISION_SAWMILL, MachineFuelType.CHANCE, false, (RecipeHandler.Recipe)RecipeHandler.Recipe.PRECISION_SAWMILL);
        
        private String name;
        private SoundEvent sound;
        private BlockStateMachine.MachineType type;
        private MachineFuelType fuelType;
        private boolean fuelSpeed;
        private RecipeHandler.Recipe recipe;
        private TileEntityAdvancedElectricMachine cacheTile;
        
        private RecipeType(final String s, final String s1, final BlockStateMachine.MachineType t, final MachineFuelType ft, final boolean speed, final RecipeHandler.Recipe r) {
            this.name = s;
            this.sound = new SoundEvent(new ResourceLocation("mekanism", "tile.machine." + s1));
            this.type = t;
            this.fuelType = ft;
            this.fuelSpeed = speed;
            this.recipe = r;
        }
        
        public static RecipeType getFromMachine(final Block block, final int meta) {
            RecipeType type = null;
            for (final RecipeType iterType : values()) {
                final ItemStack machineStack = iterType.getStack();
                if (Block.func_149634_a(machineStack.func_77973_b()) == block && machineStack.func_77952_i() == meta) {
                    type = iterType;
                    break;
                }
            }
            return type;
        }
        
        @Nullable
        public static RecipeType getFromMachineType(final BlockStateMachine.MachineType machineType) {
            for (final RecipeType type : values()) {
                if (type.type == machineType) {
                    return type;
                }
            }
            return null;
        }
        
        public BasicMachineRecipe getRecipe(final ItemStackInput input) {
            return RecipeHandler.getRecipe(input, (RecipeHandler.Recipe<ItemStackInput, ?, BasicMachineRecipe>)this.recipe);
        }
        
        public BasicMachineRecipe getRecipe(final ItemStack input) {
            return this.getRecipe(new ItemStackInput(input));
        }
        
        public AdvancedMachineRecipe getRecipe(final AdvancedMachineInput input) {
            return RecipeHandler.getRecipe(input, (RecipeHandler.Recipe<AdvancedMachineInput, ?, AdvancedMachineRecipe>)this.recipe);
        }
        
        public AdvancedMachineRecipe getRecipe(final ItemStack input, final Gas gas) {
            return this.getRecipe(new AdvancedMachineInput(input, gas));
        }
        
        public DoubleMachineRecipe getRecipe(final DoubleMachineInput input) {
            return RecipeHandler.getRecipe(input, (RecipeHandler.Recipe<DoubleMachineInput, ?, DoubleMachineRecipe>)this.recipe);
        }
        
        public DoubleMachineRecipe getRecipe(final ItemStack input, final ItemStack extra) {
            return this.getRecipe(new DoubleMachineInput(input, extra));
        }
        
        public ChanceMachineRecipe getChanceRecipe(final ItemStackInput input) {
            return RecipeHandler.getRecipe(input, (RecipeHandler.Recipe<ItemStackInput, ?, ChanceMachineRecipe>)this.recipe);
        }
        
        public ChanceMachineRecipe getChanceRecipe(final ItemStack input) {
            return this.getChanceRecipe(new ItemStackInput(input));
        }
        
        public MetallurgicInfuserRecipe getRecipe(final InfusionInput input) {
            return RecipeHandler.getMetallurgicInfuserRecipe(input);
        }
        
        public MetallurgicInfuserRecipe getRecipe(final ItemStack input, final InfuseStorage storage) {
            return this.getRecipe(new InfusionInput(storage, input));
        }
        
        @Nullable
        public MachineRecipe getAnyRecipe(final ItemStack slotStack, final ItemStack extraStack, final Gas gasType, final InfuseStorage infuse) {
            if (this.fuelType == MachineFuelType.ADVANCED) {
                return this.getRecipe(slotStack, gasType);
            }
            if (this.fuelType == MachineFuelType.DOUBLE) {
                return this.getRecipe(slotStack, extraStack);
            }
            if (this.fuelType == MachineFuelType.CHANCE) {
                return this.getChanceRecipe(slotStack);
            }
            if (this == RecipeType.INFUSING) {
                if (infuse.getType() != null) {
                    return RecipeHandler.getMetallurgicInfuserRecipe(new InfusionInput(infuse, slotStack));
                }
                for (final Map.Entry<InfusionInput, MetallurgicInfuserRecipe> entry : RecipeHandler.Recipe.METALLURGIC_INFUSER.get().entrySet()) {
                    if (ItemHandlerHelper.canItemStacksStack(entry.getKey().inputStack, slotStack)) {
                        return entry.getValue();
                    }
                }
            }
            return this.getRecipe(slotStack);
        }
        
        public int getSecondaryEnergyPerTick() {
            if (this.fuelType == MachineFuelType.ADVANCED) {
                return this.getTile().BASE_SECONDARY_ENERGY_PER_TICK;
            }
            return 0;
        }
        
        public boolean canReceiveGas(final EnumFacing side, final Gas type) {
            return this.fuelType == MachineFuelType.ADVANCED && this.getTile().canReceiveGas(side, type);
        }
        
        public boolean supportsGas() {
            return this.fuelType == MachineFuelType.ADVANCED;
        }
        
        public boolean isValidGas(final Gas gas) {
            return this.fuelType == MachineFuelType.ADVANCED && this.getTile().isValidGas(gas);
        }
        
        public boolean hasRecipe(final ItemStack itemStack) {
            if (itemStack.func_190926_b()) {
                return false;
            }
            for (final Object obj : this.recipe.get().entrySet()) {
                if (((Map.Entry)obj).getKey() instanceof AdvancedMachineInput) {
                    final Map.Entry entry = (Map.Entry)obj;
                    final ItemStack stack = entry.getKey().itemStack;
                    if (StackUtils.equalsWildcard(stack, itemStack)) {
                        return true;
                    }
                    continue;
                }
            }
            return false;
        }
        
        public boolean hasRecipeForExtra(final ItemStack extraStack) {
            if (extraStack.func_190926_b()) {
                return false;
            }
            for (final Object obj : this.recipe.get().entrySet()) {
                if (((Map.Entry)obj).getKey() instanceof DoubleMachineInput) {
                    final Map.Entry entry = (Map.Entry)obj;
                    final ItemStack stack = entry.getKey().extraStack;
                    if (StackUtils.equalsWildcard(stack, extraStack)) {
                        return true;
                    }
                    continue;
                }
            }
            return false;
        }
        
        public TileEntityAdvancedElectricMachine getTile() {
            if (this.cacheTile == null) {
                final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getStack());
                this.cacheTile = (TileEntityAdvancedElectricMachine)type.create();
            }
            return this.cacheTile;
        }
        
        public double getEnergyUsage() {
            return this.type.getUsage();
        }
        
        public int getMaxSecondaryEnergy() {
            return 200;
        }
        
        public double getEnergyStorage() {
            return this.type.getStorage();
        }
        
        public ItemStack getStack() {
            return this.type.getStack();
        }
        
        public String getTranslationKey() {
            return this.name;
        }
        
        public String getLocalizedName() {
            return LangUtils.localize("gui.factory." + this.name);
        }
        
        public SoundEvent getSound() {
            return this.sound;
        }
        
        public MachineFuelType getFuelType() {
            return this.fuelType;
        }
        
        public boolean fuelEnergyUpgrades() {
            return this.fuelSpeed;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public BlockStateMachine.MachineType getType() {
            return this.type;
        }
    }
}
