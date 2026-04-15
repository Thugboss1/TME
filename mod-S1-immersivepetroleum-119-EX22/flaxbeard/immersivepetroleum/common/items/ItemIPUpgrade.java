// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.items;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.IUpgrade;

public class ItemIPUpgrade extends ItemIPBase implements IUpgrade
{
    public ItemIPUpgrade(final String name) {
        super(name, 1, new String[] { "reinforced_hull", "icebreaker", "tank", "rudders", "paddles" });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77952_i() < this.getSubNames().length) {
            final String[] splitStringOnWidth;
            final String[] flavour = splitStringOnWidth = ImmersiveEngineering.proxy.splitStringOnWidth(I18n.func_135052_a("desc.immersivepetroleum.flavour.upgrades." + this.getSubNames()[stack.func_77952_i()], new Object[0]), 200);
            for (final String s : splitStringOnWidth) {
                tooltip.add(s);
            }
        }
    }
    
    public Set<String> getUpgradeTypes(final ItemStack upgrade) {
        return (Set<String>)ImmutableSet.of((Object)"BOAT");
    }
    
    public boolean canApplyUpgrades(final ItemStack target, final ItemStack upgrade) {
        return true;
    }
    
    public void applyUpgrades(final ItemStack target, final ItemStack upgrade, final NBTTagCompound modifications) {
    }
}
