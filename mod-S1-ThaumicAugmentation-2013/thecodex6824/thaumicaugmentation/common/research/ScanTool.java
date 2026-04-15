// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.research;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.research.IScanThing;

public class ScanTool implements IScanThing
{
    protected String research;
    protected String type;
    protected int min;
    
    public ScanTool(final String researchKey, final String toolType, final int minLevel) {
        this.research = researchKey;
        this.type = toolType;
        this.min = minLevel;
    }
    
    public boolean checkThing(final EntityPlayer player, final Object thing) {
        if (thing instanceof EntityItem) {
            final ItemStack stack = ((EntityItem)thing).func_92059_d();
            return stack.func_77973_b().getHarvestLevel(stack, this.type, player, Blocks.field_150348_b.func_176223_P()) >= this.min;
        }
        if (thing instanceof ItemStack) {
            final ItemStack stack = (ItemStack)thing;
            return stack.func_77973_b().getHarvestLevel(stack, this.type, player, Blocks.field_150348_b.func_176223_P()) >= this.min;
        }
        if (thing instanceof Item) {
            final Item item = (Item)thing;
            return item.getHarvestLevel(new ItemStack(item), this.type, player, Blocks.field_150348_b.func_176223_P()) >= this.min;
        }
        return false;
    }
    
    public String getResearchKey(final EntityPlayer player, final Object thing) {
        return this.research;
    }
    
    public void onSuccess(final EntityPlayer player, final Object object) {
    }
}
