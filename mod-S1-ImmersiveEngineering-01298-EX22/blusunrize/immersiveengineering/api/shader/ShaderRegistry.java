// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import blusunrize.immersiveengineering.api.Lib;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import org.apache.commons.lang3.tuple.Triple;
import java.util.Random;
import blusunrize.immersiveengineering.api.ManualHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import blusunrize.lib.manual.ManualPages;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.Item;
import blusunrize.lib.manual.ManualInstance;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.item.EnumRarity;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class ShaderRegistry
{
    public static LinkedHashMap<String, ShaderRegistryEntry> shaderRegistry;
    public static ArrayList<String> chestLootShaders;
    public static HashMap<EnumRarity, Integer> rarityWeightMap;
    public static ArrayList<EnumRarity> sortedRarityMap;
    public static ArrayListMultimap<String, String> receivedShaders;
    public static HashMap<EnumRarity, Integer> totalWeight;
    public static HashMap<String, HashMap<EnumRarity, Integer>> playerTotalWeight;
    public static IngredientStack defaultReplicationCost;
    public static HashMap<ResourceLocation, double[]> defaultLayerBounds;
    public static Set<IShaderRegistryMethod> shaderRegistrationMethods;
    public static ManualInstance.ManualEntry manualEntry;
    public static Item itemShader;
    public static Item itemShaderBag;
    public static List<ItemStack> itemExamples;
    
    public static ShaderCase getShader(final String name, final String shaderType) {
        if (ShaderRegistry.shaderRegistry.containsKey(name)) {
            return ShaderRegistry.shaderRegistry.get(name).getCase(shaderType);
        }
        return null;
    }
    
    public static ShaderRegistryEntry registerShader(final String name, final String overlayType, final EnumRarity rarity, final int colourPrimary, final int colourSecondary, final int colourBackground, final int colourBlade, final String additionalTexture, final int colourAdditional, final boolean loot, final boolean bags) {
        registerShader_Item(name, rarity, colourBackground, colourPrimary, colourSecondary);
        registerShader_Revolver(name, overlayType, rarity, colourBackground, colourPrimary, colourSecondary, colourBlade, additionalTexture, colourAdditional);
        registerShader_Chemthrower(name, overlayType, rarity, colourBackground, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        registerShader_Drill(name, overlayType, rarity, colourBackground, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        registerShader_Railgun(name, overlayType, rarity, colourBackground, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        registerShader_Shield(name, overlayType, rarity, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        registerShader_Minecart(name, overlayType, rarity, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        registerShader_Balloon(name, overlayType, rarity, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        registerShader_Banner(name, overlayType, rarity, colourPrimary, colourSecondary, additionalTexture, colourAdditional);
        for (final IShaderRegistryMethod method : ShaderRegistry.shaderRegistrationMethods) {
            method.apply(name, overlayType, rarity, colourBackground, colourPrimary, colourSecondary, colourBlade, additionalTexture, colourAdditional);
        }
        return ShaderRegistry.shaderRegistry.get(name).setCrateLoot(loot).setBagLoot(bags).setReplicationCost(ShaderRegistry.defaultReplicationCost.copyWithMultipliedSize(10 - ShaderRegistry.rarityWeightMap.get(rarity)));
    }
    
    public static <T extends ShaderCase> T registerShaderCase(final String name, final T shader, final EnumRarity rarity) {
        if (!ShaderRegistry.shaderRegistry.containsKey(name)) {
            ShaderRegistry.shaderRegistry.put(name, new ShaderRegistryEntry(name, rarity, new ShaderCase[] { shader }));
        }
        else {
            ShaderRegistry.shaderRegistry.get(name).addCase(shader);
        }
        return shader;
    }
    
    public static ShaderCaseItem registerShader_Item(final String name, final EnumRarity rarity, final int colour0, final int colour1, final int colour2) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shader_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shader_1"), colour1));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shader_2"), colour2));
        final ShaderCaseItem shader = new ShaderCaseItem(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseRevolver registerShader_Revolver(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final int colour2, final int colourBlade, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:revolvers/shaders/revolver_grip"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:revolvers/shaders/revolver_0"), colour1));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:revolvers/shaders/revolver_0"), colourBlade));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:revolvers/shaders/revolver_1_" + overlayType), colour2));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:revolvers/shaders/revolver_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:revolvers/shaders/revolver_uncoloured"), -1));
        final ShaderCaseRevolver shader = new ShaderCaseRevolver(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseChemthrower registerShader_Chemthrower(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final int colour2, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/chemthrower_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/chemthrower_0"), colour1));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/chemthrower_1_" + overlayType), colour2));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:items/shaders/chemthrower_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/chemthrower_uncoloured"), -1));
        final ShaderCaseChemthrower shader = new ShaderCaseChemthrower(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseDrill registerShader_Drill(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final int colour2, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/drill_diesel_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/drill_diesel_0"), colour1));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/drill_diesel_1_" + overlayType), colour2));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:items/shaders/drill_diesel_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/drill_diesel_uncoloured"), -1));
        list.add(new ShaderCase.ShaderLayer(null, -1));
        final ShaderCaseDrill shader = new ShaderCaseDrill(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseRailgun registerShader_Railgun(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final int colour2, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/railgun_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/railgun_0"), colour1));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/railgun_1_" + overlayType), colour2));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:items/shaders/railgun_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/railgun_uncoloured"), -1));
        final ShaderCaseRailgun shader = new ShaderCaseRailgun(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseShield registerShader_Shield(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/shield_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/shield_1_" + overlayType), colour1));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:items/shaders/shield_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:items/shaders/shield_uncoloured"), -1));
        final ShaderCaseShield shader = new ShaderCaseShield(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseMinecart registerShader_Minecart(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:textures/models/shaders/minecart_0.png"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:textures/models/shaders/minecart_1_" + overlayType + ".png"), colour1));
        if (additionalTexture != null) {
            if (additionalTexture.indexOf(58) >= 0) {
                list.add(new ShaderCase.ShaderLayer(new ResourceLocation(additionalTexture + ".png"), colourAddtional));
            }
            else {
                list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:textures/models/shaders/minecart_" + additionalTexture + ".png"), colourAddtional));
            }
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:textures/models/shaders/minecart_uncoloured.png"), -1));
        final ShaderCaseMinecart shader = new ShaderCaseMinecart(list);
        if (overlayType.equals("1") || overlayType.equals("2") || overlayType.equals("7")) {
            shader.renderSides[1][1] = false;
            shader.renderSides[1][2] = false;
        }
        if (additionalTexture != null) {
            shader.renderSides[2][1] = false;
            shader.renderSides[2][2] = false;
        }
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseBalloon registerShader_Balloon(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:blocks/shaders/balloon_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:blocks/shaders/balloon_1_" + overlayType), colour1));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:blocks/shaders/balloon_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:blocks/shaders/balloon_uncoloured"), -1));
        final ShaderCaseBalloon shader = new ShaderCaseBalloon(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static ShaderCaseBanner registerShader_Banner(final String name, final String overlayType, final EnumRarity rarity, final int colour0, final int colour1, final String additionalTexture, final int colourAddtional) {
        final ArrayList<ShaderCase.ShaderLayer> list = new ArrayList<ShaderCase.ShaderLayer>();
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:blocks/shaders/banner_0"), colour0));
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:blocks/shaders/banner_1_" + overlayType), colour1));
        if (additionalTexture != null) {
            final ResourceLocation rl = (additionalTexture.indexOf(58) >= 0) ? new ResourceLocation(additionalTexture) : new ResourceLocation("immersiveengineering:blocks/shaders/banner_" + additionalTexture);
            list.add(new ShaderCase.ShaderLayer(rl, colourAddtional));
        }
        list.add(new ShaderCase.ShaderLayer(new ResourceLocation("immersiveengineering:blocks/shaders/banner_uncoloured"), -1));
        final ShaderCaseBanner shader = new ShaderCaseBanner(list);
        return registerShaderCase(name, shader, rarity);
    }
    
    public static void addRegistrationMethod(final IShaderRegistryMethod method) {
        ShaderRegistry.shaderRegistrationMethods.add(method);
    }
    
    public static void compileWeight() {
        ShaderRegistry.totalWeight.clear();
        ShaderRegistry.chestLootShaders.clear();
        for (final ShaderRegistryEntry entry : ShaderRegistry.shaderRegistry.values()) {
            if (entry.getIsBagLoot()) {
                final int entryRarityWeight = ShaderRegistry.rarityWeightMap.get(entry.getRarity());
                for (final Map.Entry<EnumRarity, Integer> weightedRarity : ShaderRegistry.rarityWeightMap.entrySet()) {
                    if (entry.getIsInLowerBags()) {
                        if (weightedRarity.getValue() < entryRarityWeight) {
                            continue;
                        }
                    }
                    else if (weightedRarity.getValue() != entryRarityWeight) {
                        continue;
                    }
                    final int i = ShaderRegistry.totalWeight.containsKey(weightedRarity.getKey()) ? ShaderRegistry.totalWeight.get(weightedRarity.getKey()) : 0;
                    ShaderRegistry.totalWeight.put(weightedRarity.getKey(), i + entry.getWeight());
                }
            }
            if (entry.getIsCrateLoot()) {
                for (int j = 0; j < entry.getWeight(); ++j) {
                    ShaderRegistry.chestLootShaders.add(entry.getName());
                }
            }
        }
        ShaderRegistry.sortedRarityMap.clear();
        ShaderRegistry.sortedRarityMap.addAll(ShaderRegistry.rarityWeightMap.keySet());
        Collections.sort(ShaderRegistry.sortedRarityMap, new Comparator<EnumRarity>() {
            @Override
            public int compare(final EnumRarity enum0, final EnumRarity enum1) {
                return Integer.compare(ShaderRegistry.rarityWeightMap.get(enum0), ShaderRegistry.rarityWeightMap.get(enum1));
            }
        });
        if (ShaderRegistry.manualEntry != null) {
            ArrayList<ManualPages.PositionedItemStack[]> recipes = new ArrayList<ManualPages.PositionedItemStack[]>();
            final NonNullList<ItemStack> shaderBags = (NonNullList<ItemStack>)NonNullList.func_191197_a(ShaderRegistry.sortedRarityMap.size(), (Object)ItemStack.field_190927_a);
            recipes = new ArrayList<ManualPages.PositionedItemStack[]>();
            for (int j = 0; j < ShaderRegistry.sortedRarityMap.size(); ++j) {
                final EnumRarity outputRarity = ShaderRegistry.sortedRarityMap.get(j);
                shaderBags.set(j, (Object)new ItemStack(ShaderRegistry.itemShaderBag));
                ((ItemStack)shaderBags.get(j)).func_77982_d(new NBTTagCompound());
                ((ItemStack)shaderBags.get(j)).func_77978_p().func_74778_a("rarity", outputRarity.toString());
                final ArrayList<EnumRarity> upperRarities = getHigherRarities(outputRarity);
                if (!upperRarities.isEmpty()) {
                    final ArrayList<ItemStack> inputList = new ArrayList<ItemStack>();
                    for (final EnumRarity r : upperRarities) {
                        final ItemStack bag = new ItemStack(ShaderRegistry.itemShaderBag);
                        bag.func_77982_d(new NBTTagCompound());
                        bag.func_77978_p().func_74778_a("rarity", r.toString());
                        inputList.add(bag);
                    }
                    final ItemStack s0 = new ItemStack(ShaderRegistry.itemShaderBag, 2);
                    s0.func_77982_d(new NBTTagCompound());
                    s0.func_77978_p().func_74778_a("rarity", outputRarity.toString());
                    if (!inputList.isEmpty()) {
                        recipes.add(new ManualPages.PositionedItemStack[] { new ManualPages.PositionedItemStack(inputList, 33, 0), new ManualPages.PositionedItemStack(s0, 69, 0) });
                    }
                }
            }
            ShaderRegistry.manualEntry.getPages()[2] = new ManualPages.ItemDisplay(ManualHelper.getManual(), "shader2", shaderBags);
            ShaderRegistry.manualEntry.getPages()[3] = new ManualPages.CraftingMulti(ManualHelper.getManual(), "shader3", (Object[])recipes.toArray(new ManualPages.PositionedItemStack[recipes.size()][3]));
        }
    }
    
    public static void recalculatePlayerTotalWeight(final String player) {
        if (!ShaderRegistry.playerTotalWeight.containsKey(player)) {
            ShaderRegistry.playerTotalWeight.put(player, new HashMap<EnumRarity, Integer>());
        }
        else {
            ShaderRegistry.playerTotalWeight.get(player).clear();
        }
        final List<String> received = ShaderRegistry.receivedShaders.get((Object)player);
        for (final ShaderRegistryEntry entry : ShaderRegistry.shaderRegistry.values()) {
            if (entry.getIsBagLoot()) {
                final int entryRarityWeight = ShaderRegistry.rarityWeightMap.get(entry.getRarity());
                for (final Map.Entry<EnumRarity, Integer> weightedRarity : ShaderRegistry.rarityWeightMap.entrySet()) {
                    if (entry.getIsInLowerBags()) {
                        if (weightedRarity.getValue() < entryRarityWeight) {
                            continue;
                        }
                    }
                    else if (weightedRarity.getValue() != entryRarityWeight) {
                        continue;
                    }
                    final int weight = (int)(ShaderRegistry.playerTotalWeight.get(player).containsKey(weightedRarity.getKey()) ? ShaderRegistry.playerTotalWeight.get(player).get(weightedRarity.getKey()) : 0);
                    int value = entry.getWeight();
                    if (received.contains(entry.getName())) {
                        value = 1;
                    }
                    ShaderRegistry.playerTotalWeight.get(player).put(weightedRarity.getKey(), weight + value);
                }
            }
        }
    }
    
    public static String getRandomShader(final String player, final Random rand, final EnumRarity minRarity, final boolean addToReceived) {
        int total = 0;
        if (!ShaderRegistry.playerTotalWeight.containsKey(player)) {
            ShaderRegistry.playerTotalWeight.put(player, ShaderRegistry.totalWeight);
        }
        total = (int)ShaderRegistry.playerTotalWeight.get(player).get(minRarity);
        String shader = null;
        final int minWeight = ShaderRegistry.rarityWeightMap.get(minRarity);
        int weight = (total < 1) ? total : rand.nextInt(total);
        for (final ShaderRegistryEntry entry : ShaderRegistry.shaderRegistry.values()) {
            if (entry.getIsBagLoot()) {
                final int entryRarityWeight = ShaderRegistry.rarityWeightMap.get(entry.getRarity());
                if (entry.getIsInLowerBags()) {
                    if (minWeight < entryRarityWeight) {
                        continue;
                    }
                }
                else if (minWeight != entryRarityWeight) {
                    continue;
                }
                int value = entry.getWeight();
                if (ShaderRegistry.receivedShaders.get((Object)player).contains(entry.getName())) {
                    value = 1;
                }
                weight -= value;
                if (weight <= 0) {
                    shader = entry.getName();
                    break;
                }
                continue;
            }
        }
        if (addToReceived) {
            if (!ShaderRegistry.receivedShaders.get((Object)player).contains(shader)) {
                ShaderRegistry.receivedShaders.put((Object)player, (Object)shader);
            }
            recalculatePlayerTotalWeight(player);
        }
        return shader;
    }
    
    public static EnumRarity getLowerRarity(final EnumRarity rarity) {
        final int idx = ShaderRegistry.sortedRarityMap.indexOf(rarity);
        final int weight = ShaderRegistry.rarityWeightMap.get(rarity);
        for (int next = idx + 1; next < ShaderRegistry.sortedRarityMap.size(); ++next) {
            if (ShaderRegistry.rarityWeightMap.get(ShaderRegistry.sortedRarityMap.get(next)) > weight) {
                return ShaderRegistry.sortedRarityMap.get(next);
            }
        }
        return null;
    }
    
    public static ArrayList<EnumRarity> getAllLowerRarities(final EnumRarity rarity) {
        final ArrayList<EnumRarity> list = new ArrayList<EnumRarity>();
        final int idx = ShaderRegistry.sortedRarityMap.indexOf(rarity);
        final int weight = ShaderRegistry.rarityWeightMap.get(rarity);
        for (int next = idx + 1; next < ShaderRegistry.sortedRarityMap.size(); ++next) {
            if (ShaderRegistry.rarityWeightMap.get(ShaderRegistry.sortedRarityMap.get(next)) > weight) {
                list.add(ShaderRegistry.sortedRarityMap.get(next));
            }
        }
        return list;
    }
    
    public static ArrayList<EnumRarity> getHigherRarities(final EnumRarity rarity) {
        final ArrayList<EnumRarity> list = new ArrayList<EnumRarity>();
        final int idx = ShaderRegistry.sortedRarityMap.indexOf(rarity);
        if (idx <= 0) {
            return list;
        }
        int next = idx - 1;
        final int weight = ShaderRegistry.rarityWeightMap.get(rarity);
        int lowerWeight = -1;
        while (next >= 0) {
            final EnumRarity r = ShaderRegistry.sortedRarityMap.get(next);
            final int rWeight = ShaderRegistry.rarityWeightMap.get(r);
            if (rWeight < weight && (lowerWeight == -1 || rWeight >= lowerWeight)) {
                list.add(r);
                lowerWeight = rWeight;
            }
            --next;
        }
        return list;
    }
    
    public static ArrayList<EnumRarity> getAllHigherRarities(final EnumRarity rarity) {
        final ArrayList<EnumRarity> list = new ArrayList<EnumRarity>();
        final int idx = ShaderRegistry.sortedRarityMap.indexOf(rarity);
        if (idx <= 0) {
            return list;
        }
        int next = idx - 1;
        final int weight = ShaderRegistry.rarityWeightMap.get(rarity);
        while (next >= 0) {
            final EnumRarity r = ShaderRegistry.sortedRarityMap.get(next);
            final int rWeight = ShaderRegistry.rarityWeightMap.get(r);
            if (rWeight < weight) {
                list.add(r);
            }
            --next;
        }
        return list;
    }
    
    public static Triple<ItemStack, ShaderRegistryEntry, ShaderCase> getStoredShaderAndCase(final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)itemStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (wrapper != null) {
                return getStoredShaderAndCase(wrapper);
            }
        }
        return null;
    }
    
    public static Triple<ItemStack, ShaderRegistryEntry, ShaderCase> getStoredShaderAndCase(final CapabilityShader.ShaderWrapper wrapper) {
        final ItemStack shader = wrapper.getShaderItem();
        if (!shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
            final IShaderItem iShaderItem = (IShaderItem)shader.func_77973_b();
            final ShaderRegistryEntry registryEntry = ShaderRegistry.shaderRegistry.get(iShaderItem.getShaderName(shader));
            if (registryEntry != null) {
                return (Triple<ItemStack, ShaderRegistryEntry, ShaderCase>)Triple.of((Object)shader, (Object)registryEntry, (Object)registryEntry.getCase(wrapper.getShaderType()));
            }
        }
        return null;
    }
    
    static {
        ShaderRegistry.shaderRegistry = new LinkedHashMap<String, ShaderRegistryEntry>();
        ShaderRegistry.chestLootShaders = new ArrayList<String>();
        (ShaderRegistry.rarityWeightMap = new HashMap<EnumRarity, Integer>()).put(EnumRarity.COMMON, 9);
        ShaderRegistry.rarityWeightMap.put(EnumRarity.UNCOMMON, 7);
        ShaderRegistry.rarityWeightMap.put(EnumRarity.RARE, 5);
        ShaderRegistry.rarityWeightMap.put(EnumRarity.EPIC, 3);
        ShaderRegistry.rarityWeightMap.put(Lib.RARITY_Masterwork, 1);
        ShaderRegistry.sortedRarityMap = new ArrayList<EnumRarity>();
        ShaderRegistry.receivedShaders = (ArrayListMultimap<String, String>)ArrayListMultimap.create();
        ShaderRegistry.totalWeight = new HashMap<EnumRarity, Integer>();
        ShaderRegistry.playerTotalWeight = new HashMap<String, HashMap<EnumRarity, Integer>>();
        ShaderRegistry.defaultReplicationCost = new IngredientStack("dustSilver");
        ShaderRegistry.defaultLayerBounds = new HashMap<ResourceLocation, double[]>();
        ShaderRegistry.shaderRegistrationMethods = new HashSet<IShaderRegistryMethod>();
        ShaderRegistry.itemExamples = new ArrayList<ItemStack>();
    }
    
    public static class ShaderRegistryEntry
    {
        public String name;
        public HashMap<String, ShaderCase> cases;
        public EnumRarity rarity;
        public int weight;
        public boolean isCrateLoot;
        public boolean isBagLoot;
        public boolean isInLowerBags;
        public String info_set;
        public String info_reference;
        public String info_details;
        public IngredientStack replicationCost;
        public IShaderEffectFunction effectFunction;
        private static final IShaderEffectFunction DEFAULT_EFFECT;
        
        public ShaderRegistryEntry(final String name, final EnumRarity rarity, final List<ShaderCase> cases) {
            this.cases = new HashMap<String, ShaderCase>();
            this.isInLowerBags = true;
            this.name = name;
            this.rarity = rarity;
            this.weight = ShaderRegistry.rarityWeightMap.get(rarity);
            for (final ShaderCase sCase : cases) {
                this.cases.put(sCase.getShaderType(), sCase);
            }
        }
        
        public ShaderRegistryEntry(final String name, final EnumRarity rarity, final ShaderCase... cases) {
            this(name, rarity, Arrays.asList(cases));
        }
        
        public ShaderRegistryEntry addCase(final String type, final ShaderCase sCase) {
            this.cases.put(type, sCase);
            return this;
        }
        
        public ShaderRegistryEntry addCase(final ShaderCase sCase) {
            return this.addCase(sCase.getShaderType(), sCase);
        }
        
        public ShaderCase getCase(final String type) {
            return this.cases.get(type);
        }
        
        public List<ShaderCase> getCases() {
            return new ArrayList<ShaderCase>(this.cases.values());
        }
        
        public String getName() {
            return this.name;
        }
        
        public EnumRarity getRarity() {
            return this.rarity;
        }
        
        public ShaderRegistryEntry setWeight(final int weight) {
            this.weight = weight;
            return this;
        }
        
        public int getWeight() {
            return this.weight;
        }
        
        public ShaderRegistryEntry setCrateLoot(final boolean b) {
            this.isCrateLoot = b;
            return this;
        }
        
        public boolean getIsCrateLoot() {
            return this.isCrateLoot;
        }
        
        public ShaderRegistryEntry setBagLoot(final boolean b) {
            this.isBagLoot = b;
            return this;
        }
        
        public boolean getIsBagLoot() {
            return this.isBagLoot;
        }
        
        public ShaderRegistryEntry setInLowerBags(final boolean b) {
            this.isInLowerBags = b;
            return this;
        }
        
        public boolean getIsInLowerBags() {
            return this.isInLowerBags;
        }
        
        public ShaderRegistryEntry setInfo(@Nullable final String set, @Nullable final String reference, @Nullable final String details) {
            this.info_set = set;
            this.info_reference = reference;
            this.info_details = details;
            return this;
        }
        
        public ShaderRegistryEntry setReplicationCost(@Nonnull final IngredientStack replicationCost) {
            this.replicationCost = replicationCost;
            return this;
        }
        
        public ShaderRegistryEntry setEffectFunction(@Nonnull final IShaderEffectFunction effectFunction) {
            this.effectFunction = effectFunction;
            return this;
        }
        
        @Nonnull
        public IShaderEffectFunction getEffectFunction() {
            if (this.effectFunction != null) {
                return this.effectFunction;
            }
            return ShaderRegistryEntry.DEFAULT_EFFECT;
        }
        
        static {
            DEFAULT_EFFECT = ((world, shader, item, shaderType, pos, dir, scale) -> {});
        }
    }
    
    public interface IShaderRegistryMethod<T extends ShaderCase>
    {
        T apply(final String p0, final String p1, final EnumRarity p2, final int p3, final int p4, final int p5, final int p6, final String p7, final int p8);
    }
}
