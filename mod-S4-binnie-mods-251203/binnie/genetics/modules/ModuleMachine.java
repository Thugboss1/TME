// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.modules;

import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
import binnie.genetics.item.GeneticsItems;
import binnie.core.Mods;
import binnie.genetics.machine.acclimatiser.Acclimatiser;
import binnie.core.util.RecipeUtil;
import binnie.genetics.machine.incubator.Incubator;
import binnie.genetics.machine.AdvGeneticMachine;
import binnie.genetics.machine.LaboratoryMachine;
import binnie.genetics.CreativeTabGenetics;
import binnie.core.machines.IMachineType;
import binnie.core.AbstractMod;
import binnie.genetics.machine.GeneticMachine;
import binnie.genetics.Genetics;
import binnie.core.machines.MachineGroup;
import binnie.core.machines.inventory.ValidatorSprite;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "genetics.machines", containerID = "genetics", name = "Machines", unlocalizedDescription = "genetics.module.machines")
public class ModuleMachine extends BlankModule
{
    private static ValidatorSprite spriteSequencer;
    private static ValidatorSprite spriteSerum;
    private static ValidatorSprite spriteEnzyme;
    private static ValidatorSprite spriteDye;
    private static ValidatorSprite spriteBacteria;
    private static ValidatorSprite spriteNugget;
    private static MachineGroup packageGenetic;
    private static MachineGroup packageAdvGenetic;
    private static MachineGroup packageLabMachine;
    
    public static ValidatorSprite getSpriteSequencer() {
        return ModuleMachine.spriteSequencer;
    }
    
    public static ValidatorSprite getSpriteSerum() {
        return ModuleMachine.spriteSerum;
    }
    
    public static ValidatorSprite getSpriteEnzyme() {
        return ModuleMachine.spriteEnzyme;
    }
    
    public static ValidatorSprite getSpriteDye() {
        return ModuleMachine.spriteDye;
    }
    
    public static ValidatorSprite getSpriteBacteria() {
        return ModuleMachine.spriteBacteria;
    }
    
    public static ValidatorSprite getSpriteNugget() {
        return ModuleMachine.spriteNugget;
    }
    
    public static MachineGroup getPackageGenetic() {
        return ModuleMachine.packageGenetic;
    }
    
    public static MachineGroup getPackageAdvGenetic() {
        return ModuleMachine.packageAdvGenetic;
    }
    
    public static MachineGroup getPackageLabMachine() {
        return ModuleMachine.packageLabMachine;
    }
    
    public ModuleMachine() {
        super("genetics", "genetics.core");
    }
    
    public void preInit() {
        (ModuleMachine.packageGenetic = new MachineGroup(Genetics.instance, "machine", "machine", GeneticMachine.values())).setCreativeTab(CreativeTabGenetics.INSTANCE);
        (ModuleMachine.packageLabMachine = new MachineGroup(Genetics.instance, "machine.lab_machine", "lab_machine", LaboratoryMachine.values())).setCreativeTab(CreativeTabGenetics.INSTANCE);
        (ModuleMachine.packageAdvGenetic = new MachineGroup(Genetics.instance, "machine.adv_machine", "adv_machine", AdvGeneticMachine.values())).setCreativeTab(CreativeTabGenetics.INSTANCE);
        ModuleMachine.spriteSequencer = new ValidatorSprite(Genetics.instance, "validator/sequencer.0", "validator/sequencer.1");
        ModuleMachine.spriteSerum = new ValidatorSprite(Genetics.instance, "validator/serum.0", "validator/serum.1");
        ModuleMachine.spriteEnzyme = new ValidatorSprite(Genetics.instance, "validator/enzyme.0", "validator/enzyme.1");
        ModuleMachine.spriteDye = new ValidatorSprite(Genetics.instance, "validator/dye.0", "validator/dye.1");
        ModuleMachine.spriteNugget = new ValidatorSprite(Genetics.instance, "validator/nugget.0", "validator/nugget.1");
        ModuleMachine.spriteBacteria = new ValidatorSprite(Genetics.instance, "validator/bacteria.0", "validator/bacteria.1");
    }
    
    public void doInit() {
        Incubator.addRecipes();
        final RecipeUtil recipeUtil = new RecipeUtil("genetics");
        Acclimatiser.setupRecipes();
        final Object[] standardCircuit = { Mods.Forestry.stack("chipsets", 1, 1) };
        final Object[] advCircuit = { GeneticsItems.IntegratedCircuit.get(1) };
        final String ironGear = OreDictionary.getOres("gearIron").isEmpty() ? "ingotIron" : "gearIron";
        final String goldGear = OreDictionary.getOres("gearGold").isEmpty() ? "ingotIron" : "gearGold";
        final String diamondGear = OreDictionary.getOres("gearDiamond").isEmpty() ? "ingotIron" : "gearDiamond";
        for (final Object circuit : standardCircuit) {
            recipeUtil.addRecipe("incubator", LaboratoryMachine.Incubator.get(1), "gFg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'F', Blocks.field_150460_al, 'c', circuit, 'g', Blocks.field_150410_aZ, 'P', "gearBronze", 'a', ironGear);
            final Item alyzer = Mods.Forestry.item("portable_alyzer");
            recipeUtil.addRecipe("analyzer", LaboratoryMachine.Analyser.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', alyzer, 'c', circuit, 'g', Blocks.field_150410_aZ, 'P', "gearBronze", 'a', GeneticsItems.DNADye.get(1));
            recipeUtil.addRecipe("genepool", LaboratoryMachine.Genepool.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', "gearBronze", 'c', circuit, 'g', Blocks.field_150410_aZ, 'P', "gearBronze", 'a', Blocks.field_150359_w);
            recipeUtil.addRecipe("acclimatizer", LaboratoryMachine.Acclimatiser.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', Items.field_151129_at, 'c', circuit, 'g', Blocks.field_150410_aZ, 'P', "gearBronze", 'a', Items.field_151131_as);
        }
        for (final Object circuit : advCircuit) {
            recipeUtil.addRecipe("isolator", GeneticMachine.Isolator.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', goldGear, 'c', circuit, 'g', Items.field_151074_bl, 'P', "gearBronze", 'a', GeneticsItems.Enzyme.get(1));
            recipeUtil.addRecipe("polymeriser", GeneticMachine.Polymeriser.get(1), "gBg", "cCc", "gPg", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', ironGear, 'c', circuit, 'g', Items.field_151074_bl, 'P', "gearBronze");
            recipeUtil.addRecipe("sequencer", GeneticMachine.Sequencer.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', "gearBronze", 'c', circuit, 'g', Items.field_151074_bl, 'P', "gearBronze", 'a', GeneticsItems.FluorescentDye.get(1));
            recipeUtil.addRecipe("inoculator", GeneticMachine.Inoculator.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.LaboratoryCasing.get(1), 'B', diamondGear, 'c', circuit, 'g', Items.field_151074_bl, 'P', "gearBronze", 'a', Items.field_151166_bC);
        }
        recipeUtil.addRecipe("splicer", AdvGeneticMachine.Splicer.get(1), "gBg", "cCc", "aPa", 'C', GeneticsItems.IntegratedCasing.get(1), 'B', diamondGear, 'c', GeneticsItems.IntegratedCPU.get(1), 'g', Items.field_151074_bl, 'P', "gearBronze", 'a', Items.field_151072_bj);
        recipeUtil.addRecipe("lab_machine", LaboratoryMachine.LabMachine.get(1), "igi", "gCg", "igi", 'C', GeneticsItems.LaboratoryCasing.get(1), 'i', "ingotIron", 'g', Blocks.field_150410_aZ);
    }
}
