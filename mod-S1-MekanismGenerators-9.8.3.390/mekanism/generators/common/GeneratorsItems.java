// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common;

import mekanism.common.util.MekanismUtils;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import mekanism.common.item.ItemMekanism;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import mekanism.generators.common.item.ItemHohlraum;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("mekanismgenerators")
public class GeneratorsItems
{
    public static final Item SolarPanel;
    public static final ItemHohlraum Hohlraum;
    public static final Item TurbineBlade;
    
    public static void registerItems(final IForgeRegistry<Item> registry) {
        registry.register((IForgeRegistryEntry)init(GeneratorsItems.SolarPanel, "SolarPanel"));
        registry.register((IForgeRegistryEntry)init((Item)GeneratorsItems.Hohlraum, "Hohlraum"));
        registry.register((IForgeRegistryEntry)init(GeneratorsItems.TurbineBlade, "TurbineBlade"));
    }
    
    public static Item init(final Item item, final String name) {
        return (Item)item.func_77655_b(name).setRegistryName(new ResourceLocation("mekanismgenerators", name));
    }
    
    static {
        SolarPanel = (Item)new ItemMekanism();
        Hohlraum = new ItemHohlraum();
        TurbineBlade = (Item)new ItemMekanism() {
            public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
                return MekanismUtils.getTileEntitySafe(world, pos) instanceof TileEntityTurbineRotor;
            }
        };
    }
}
