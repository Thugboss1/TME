// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.tconstruct;

import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import arcaratus.bloodarsenal.ConfigHandler;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

public class TraitLiving extends AbstractTraitLeveled
{
    public TraitLiving(final int level) {
        super("living", 14163968, 3, level);
    }
    
    public void onUpdate(final ItemStack tool, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && tool.func_77951_h() && entity instanceof EntityPlayer) {
            final ModifierNBT data = new ModifierNBT(TinkerUtil.getModifierTag(tool, this.name));
            int time = 0;
            int cost = 0;
            switch (data.level) {
                case 1: {
                    time = ConfigHandler.values.bloodInfusedWoodenToolsRepairUpdate;
                    cost = 2 * ConfigHandler.values.bloodInfusedWoodenToolsRepairCost;
                    break;
                }
                case 2: {
                    time = ConfigHandler.values.bloodInfusedIronToolsRepairUpdate;
                    cost = 2 * ConfigHandler.values.bloodInfusedIronToolsRepairCost;
                    break;
                }
            }
            if (world.func_72820_D() % time == 0L && TraitLiving.random.nextBoolean() && NetworkHelper.getSoulNetwork((EntityPlayer)entity).syphonAndDamage((EntityPlayer)entity, SoulTicket.item(tool, world, entity, cost)).isSuccess()) {
                ToolHelper.healTool(tool, 1, (EntityLivingBase)entity);
            }
        }
    }
}
