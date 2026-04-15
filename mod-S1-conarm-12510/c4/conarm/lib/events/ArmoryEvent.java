// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.events;

import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.tinkering.TinkersArmor;
import slimeknights.tconstruct.library.materials.Material;
import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.eventhandler.Event;

public abstract class ArmoryEvent extends Event
{
    public static class OnItemBuilding extends ArmoryEvent
    {
        public NBTTagCompound tag;
        public final ImmutableList<Material> materials;
        public final TinkersArmor armor;
        
        public OnItemBuilding(final NBTTagCompound tag, final ImmutableList<Material> materials, final TinkersArmor armor) {
            this.tag = tag;
            this.materials = materials;
            this.armor = armor;
        }
        
        public static OnItemBuilding fireEvent(final NBTTagCompound tag, final ImmutableList<Material> materials, final TinkersArmor armor) {
            final OnItemBuilding event = new OnItemBuilding(tag, materials, armor);
            MinecraftForge.EVENT_BUS.post((Event)event);
            return event;
        }
    }
    
    public static class OnRepair extends ArmoryEvent
    {
        public final int amount;
        public final ItemStack itemStack;
        public final ArmorCore armor;
        
        public OnRepair(final ItemStack itemStack, final int amount) {
            this.itemStack = itemStack;
            this.armor = (ArmorCore)itemStack.func_77973_b();
            this.amount = amount;
        }
        
        public static boolean fireEvent(final ItemStack itemStack, final int amount) {
            final OnRepair event = new OnRepair(itemStack, amount);
            return !MinecraftForge.EVENT_BUS.post((Event)event);
        }
    }
}
