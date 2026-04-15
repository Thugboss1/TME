// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.core.util.helpers.ItemHelper;

public class PluginBetweenlands extends PluginTEBase
{
    public static final String MOD_ID = "thebetweenlands";
    public static final String MOD_NAME = "The Betweenlands";
    
    public PluginBetweenlands() {
        super("thebetweenlands", "The Betweenlands");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack gemValonite = ItemHelper.getOre("gemValonite");
        final ItemStack ingotOctine = ItemHelper.getOre("ingotOctine");
        final ItemStack ingotSyrmorite = ItemHelper.getOre("ingotSyrmorite");
        final ItemStack lurkerSkin = this.getItemStack("items_misc", 1, 4);
        int energy = 4000;
        PulverizerManager.addRecipe(energy, this.getItemStack("scabyst_ore"), this.getItemStack("items_misc", 4, 39));
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("aqua_middle_gem"), this.getItemStack("items_crushed", 1, 45));
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("crimson_middle_gem"), this.getItemStack("items_crushed", 1, 28));
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("green_middle_gem"), this.getItemStack("items_crushed", 1, 32));
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_helmet"), gemValonite, 2);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_chestplate"), gemValonite, 4);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_leggings"), gemValonite, 3);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_boots"), gemValonite, 2);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_sword"), gemValonite, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_shovel"), gemValonite, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_axe"), gemValonite, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_pickaxe"), gemValonite, 1);
        PulverizerManager.addRecycleRecipe(energy, this.getItemStack("valonite_shield"), gemValonite, 3);
        energy = 1500;
        SawmillManager.addRecycleRecipe(energy, this.getItemStack("lurker_skin_helmet"), lurkerSkin, 2);
        SawmillManager.addRecycleRecipe(energy, this.getItemStack("lurker_skin_chestplate"), lurkerSkin, 4);
        SawmillManager.addRecycleRecipe(energy, this.getItemStack("lurker_skin_leggings"), lurkerSkin, 3);
        SawmillManager.addRecycleRecipe(energy, this.getItemStack("lurker_skin_boots"), lurkerSkin, 2);
        energy = 4000;
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_helmet"), ingotSyrmorite, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_chestplate"), ingotSyrmorite, 4);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_leggings"), ingotSyrmorite, 3);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_boots"), ingotSyrmorite, 2);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("octine_sword"), ingotOctine, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("octine_shovel"), ingotOctine, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("octine_axe"), ingotOctine, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("octine_pickaxe"), ingotOctine, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("octine_shield"), ingotOctine, 3);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_shield"), ingotSyrmorite, 3);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_shears"), ingotSyrmorite, 1);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_door_item"), ingotSyrmorite, 1, false);
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("syrmorite_hopper"), ingotSyrmorite, 4, false);
    }
}
