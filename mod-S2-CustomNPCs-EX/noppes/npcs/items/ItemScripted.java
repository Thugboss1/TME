// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import java.util.HashMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.wrapper.ItemScriptedWrapper;
import net.minecraft.item.ItemStack;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.CustomItems;
import java.util.Map;
import noppes.npcs.util.IPermission;
import net.minecraft.item.Item;

public class ItemScripted extends Item implements IPermission
{
    public static Map<Integer, String> Resources;
    
    public ItemScripted() {
        this.field_77777_bU = 1;
        this.func_77637_a((CreativeTabs)CustomItems.tab);
        this.func_77627_a(true);
    }
    
    public Item func_77655_b(final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return this;
    }
    
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.ScriptItemDataGet || e == EnumPacketServer.ScriptItemDataSave;
    }
    
    public static ItemScriptedWrapper GetWrapper(final ItemStack stack) {
        return (ItemScriptedWrapper)NpcAPI.Instance().getIItemStack(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        final IItemStack istack = NpcAPI.Instance().getIItemStack(stack);
        if (istack instanceof ItemScriptedWrapper) {
            return ((ItemScriptedWrapper)istack).durabilityShow;
        }
        return super.showDurabilityBar(stack);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final IItemStack istack = NpcAPI.Instance().getIItemStack(stack);
        if (istack instanceof ItemScriptedWrapper) {
            return 1.0 - ((ItemScriptedWrapper)istack).durabilityValue;
        }
        return super.getDurabilityForDisplay(stack);
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        final IItemStack istack = NpcAPI.Instance().getIItemStack(stack);
        if (!(istack instanceof ItemScriptedWrapper)) {
            return super.getRGBDurabilityForDisplay(stack);
        }
        final int color = ((ItemScriptedWrapper)istack).durabilityColor;
        if (color >= 0) {
            return color;
        }
        return MathHelper.func_181758_c(Math.max(0.0f, (float)(1.0 - this.getDurabilityForDisplay(stack))) / 3.0f, 1.0f, 1.0f);
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        final IItemStack istack = NpcAPI.Instance().getIItemStack(stack);
        if (istack instanceof ItemScriptedWrapper) {
            return ((ItemScriptedWrapper)istack).getMaxStackSize();
        }
        return super.getItemStackLimit(stack);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        return true;
    }
    
    static {
        ItemScripted.Resources = new HashMap<Integer, String>();
    }
}
