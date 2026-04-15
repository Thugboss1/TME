// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;

public class PluginPrimalCore extends PluginTEBase
{
    public static final String MOD_ID = "primal";
    public static final String MOD_NAME = "Primal Core";
    
    public PluginPrimalCore() {
        super("primal", "Primal Core");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack plankIronwood = this.getItemStack("planks", 1, 0);
        final ItemStack plankYew = this.getItemStack("planks", 1, 1);
        final ItemStack plankLacquer = this.getItemStack("planks", 1, 2);
        final ItemStack plankCorphyry = this.getItemStack("planks", 1, 3);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_ironwood"), plankIronwood);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_yew"), plankYew);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_lacquer"), plankLacquer);
        SawmillManager.addBoatRecipe(this.getItemStack("boat_corypha"), plankCorphyry);
        SawmillManager.addDoorRecipe(this.getItemStack("door_ironwood"), plankIronwood);
        SawmillManager.addDoorRecipe(this.getItemStack("door_yew"), plankYew);
        SawmillManager.addDoorRecipe(this.getItemStack("door_corypha"), plankCorphyry);
        SawmillManager.addFenceRecipe(this.getItemStack("fence", 1, 0), plankIronwood);
        SawmillManager.addFenceRecipe(this.getItemStack("fence", 1, 1), plankYew);
        SawmillManager.addFenceRecipe(this.getItemStack("fence", 1, 2), plankLacquer);
        SawmillManager.addFenceRecipe(this.getItemStack("fence", 1, 3), plankCorphyry);
        SawmillManager.addFenceGateRecipe(this.getItemStack("gate_ironwood"), plankIronwood);
        SawmillManager.addFenceGateRecipe(this.getItemStack("gate_yew"), plankYew);
        SawmillManager.addFenceGateRecipe(this.getItemStack("gate_corypha"), plankCorphyry);
        SawmillManager.addLogRecipe(new ItemStack(Blocks.field_150364_r, 1, 0), new ItemStack(Blocks.field_150344_f, 1, 0));
        SawmillManager.addLogRecipe(new ItemStack(Blocks.field_150364_r, 1, 1), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addLogRecipe(new ItemStack(Blocks.field_150364_r, 1, 2), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addLogRecipe(new ItemStack(Blocks.field_150364_r, 1, 3), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addLogRecipe(new ItemStack(Blocks.field_150363_s, 1, 0), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addLogRecipe(new ItemStack(Blocks.field_150363_s, 1, 1), new ItemStack(Blocks.field_150344_f, 1, 5));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 0), new ItemStack(Blocks.field_150344_f, 1, 0));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 1), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 2), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 3), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 4), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 5), new ItemStack(Blocks.field_150344_f, 1, 5));
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 6), plankIronwood);
        SawmillManager.addLogRecipe(this.getItemStack("logs_stripped", 1, 7), plankYew);
        SawmillManager.addStairsRecipe(this.getItemStack("stairs_ironwood"), plankIronwood);
        SawmillManager.addStairsRecipe(this.getItemStack("stairs_lacquer"), plankLacquer);
        SawmillManager.addStairsRecipe(this.getItemStack("stairs_corypha"), plankCorphyry);
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 0), new ItemStack(Blocks.field_150344_f, 1, 0));
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 1), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 2), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 3), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 4), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 5), new ItemStack(Blocks.field_150344_f, 1, 5));
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 6), plankIronwood);
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 7), plankYew);
        SawmillManager.addWorkbenchRecipe(this.getItemStack("worktable_shelf", 1, 9), plankCorphyry);
    }
}
