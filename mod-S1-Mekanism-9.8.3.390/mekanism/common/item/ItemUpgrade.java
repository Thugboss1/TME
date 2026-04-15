// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import javax.annotation.Nonnull;
import mekanism.common.tile.component.TileComponentUpgrade;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.base.IUpgradeTile;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import mekanism.common.util.MekanismUtils;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import mekanism.common.Upgrade;
import mekanism.common.base.IUpgradeItem;

public class ItemUpgrade extends ItemMekanism implements IUpgradeItem
{
    private Upgrade upgrade;
    
    public ItemUpgrade(final Upgrade type) {
        this.upgrade = type;
        this.func_77625_d(type.getMax());
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        if (!Keyboard.isKeyDown(42)) {
            list.add(LangUtils.localize("tooltip.hold") + " " + EnumColor.AQUA + "shift" + EnumColor.GREY + " " + LangUtils.localize("tooltip.forDetails"));
        }
        else {
            list.addAll(MekanismUtils.splitTooltip(this.getUpgradeType(itemstack).getDescription(), itemstack));
        }
    }
    
    @Override
    public Upgrade getUpgradeType(final ItemStack stack) {
        return this.upgrade;
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (player.func_70093_af()) {
            final TileEntity tile = world.func_175625_s(pos);
            final ItemStack stack = player.func_184586_b(hand);
            final Upgrade type = this.getUpgradeType(stack);
            if (tile instanceof IUpgradeTile) {
                final TileComponentUpgrade component = ((IUpgradeTile)tile).getComponent();
                if (component.supports(type) && !world.field_72995_K && component.getUpgrades(type) < type.getMax()) {
                    component.addUpgrade(type);
                    stack.func_190918_g(1);
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
}
