// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.events;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.tconstruct.library.tinkering.TinkersItem;
import slimeknights.tconstruct.library.materials.Material;
import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.eventhandler.Event;

public abstract class TinkerEvent extends Event
{
    public static class OnItemBuilding extends TinkerEvent
    {
        public NBTTagCompound tag;
        public final ImmutableList<Material> materials;
        public final TinkersItem tool;
        
        public OnItemBuilding(final NBTTagCompound tag, final ImmutableList<Material> materials, final TinkersItem tool) {
            this.tag = tag;
            this.materials = materials;
            this.tool = tool;
        }
        
        public static OnItemBuilding fireEvent(final NBTTagCompound tag, final ImmutableList<Material> materials, final TinkersItem tool) {
            final OnItemBuilding event = new OnItemBuilding(tag, materials, tool);
            MinecraftForge.EVENT_BUS.post((Event)event);
            return event;
        }
    }
    
    @Cancelable
    public static class OnToolPartReplacement extends TinkerEvent
    {
        public NonNullList<ItemStack> replacementParts;
        public ItemStack toolStack;
        
        public OnToolPartReplacement(final NonNullList<ItemStack> replacementParts, final ItemStack toolStack) {
            this.replacementParts = replacementParts;
            this.toolStack = toolStack.func_77946_l();
        }
        
        public static boolean fireEvent(final NonNullList<ItemStack> replacementParts, final ItemStack toolStack) {
            return !MinecraftForge.EVENT_BUS.post((Event)new OnToolPartReplacement(replacementParts, toolStack));
        }
    }
}
