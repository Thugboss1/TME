// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib;

import com.google.common.collect.Maps;
import c4.conarm.lib.tinkering.TinkersArmor;
import c4.conarm.common.ConstructsRegistry;
import c4.conarm.lib.client.ArmorBuildGuiInfo;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ArmoryRegistryClient
{
    private static final Map<Item, ArmorBuildGuiInfo> armorBuildInfo;
    
    public static void registerArmorBuildInfo() {
        addArmorBuilding(ArmorBuildGuiInfo.default3Part(ConstructsRegistry.helmet));
        addArmorBuilding(ArmorBuildGuiInfo.default3Part(ConstructsRegistry.chestplate));
        addArmorBuilding(ArmorBuildGuiInfo.default3Part(ConstructsRegistry.leggings));
        addArmorBuilding(ArmorBuildGuiInfo.default3Part(ConstructsRegistry.boots));
    }
    
    public static void addArmorBuilding(final ArmorBuildGuiInfo info) {
        ArmoryRegistryClient.armorBuildInfo.put(info.armor.func_77973_b(), info);
    }
    
    public static ArmorBuildGuiInfo getArmorBuildInfoForArmor(final Item armor) {
        return ArmoryRegistryClient.armorBuildInfo.get(armor);
    }
    
    static {
        armorBuildInfo = Maps.newLinkedHashMap();
    }
}
