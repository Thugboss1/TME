// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.energy.wires.IWireCoil;

public class ItemWireCoil extends ItemIEBase implements IWireCoil
{
    public ItemWireCoil() {
        super("wirecoil", 64, new String[] { "copper", "electrum", "hv", "rope", "structural", "redstone", "insulated_copper", "insulated_electrum" });
    }
    
    @Override
    public WireType getWireType(final ItemStack stack) {
        switch (stack.func_77952_i()) {
            default: {
                return WireType.COPPER;
            }
            case 1: {
                return WireType.ELECTRUM;
            }
            case 2: {
                return WireType.STEEL;
            }
            case 3: {
                return WireType.STRUCTURE_ROPE;
            }
            case 4: {
                return WireType.STRUCTURE_STEEL;
            }
            case 5: {
                return WireType.REDSTONE;
            }
            case 6: {
                return WireType.COPPER_INSULATED;
            }
            case 7: {
                return WireType.ELECTRUM_INSULATED;
            }
        }
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (stack.func_77952_i() == 5) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.coil.redstone", new Object[0]));
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.coil.construction1", new Object[0]));
        }
        else if (stack.func_77952_i() % 6 > 2) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.coil.construction0", new Object[0]));
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.coil.construction1", new Object[0]));
        }
        if (stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("linkingPos")) {
            final int[] link = stack.func_77978_p().func_74759_k("linkingPos");
            if (link != null && link.length > 3) {
                list.add(I18n.func_135052_a("desc.immersiveengineering.info.attachedToDim", new Object[] { link[1], link[2], link[3], link[0] }));
            }
        }
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return ApiUtils.doCoilUse(this, player, world, pos, hand, side, hitX, hitY, hitZ);
    }
}
