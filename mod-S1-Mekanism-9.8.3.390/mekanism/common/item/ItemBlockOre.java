// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.client.settings.GameSettings;
import mekanism.api.EnumColor;
import mekanism.client.MekKeyHandler;
import mekanism.client.MekanismKeyHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockOre extends ItemBlock
{
    public Block metaBlock;
    
    public ItemBlockOre(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        if (!MekKeyHandler.getIsKeyPressed(MekanismKeyHandler.sneakKey)) {
            list.add("Hold " + EnumColor.AQUA + GameSettings.func_74298_c(MekanismKeyHandler.sneakKey.func_151463_i()) + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails") + ".");
        }
        else {
            list.addAll(MekanismUtils.splitTooltip(LangUtils.localize("tooltip." + this.func_77667_c(itemstack).replace("tile.OreBlock.", "")), itemstack));
        }
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack itemstack) {
        String name = null;
        switch (itemstack.func_77952_i()) {
            case 0: {
                name = "OsmiumOre";
                break;
            }
            case 1: {
                name = "CopperOre";
                break;
            }
            case 2: {
                name = "TinOre";
                break;
            }
            default: {
                name = "Unknown";
                break;
            }
        }
        return this.func_77658_a() + "." + name;
    }
}
