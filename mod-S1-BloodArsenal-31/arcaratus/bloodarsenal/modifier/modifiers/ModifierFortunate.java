// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.init.Enchantments;
import net.minecraft.block.Block;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierFortunate extends Modifier
{
    public ModifierFortunate() {
        super("fortunate", Constants.Modifiers.FORTUNATE_COUNTER.length, EnumModifierType.CORE);
    }
    
    @Override
    public void onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState state, final BlockPos pos, final EntityPlayer player, final int level) {
        final Block block = state.func_177230_c();
        if (block.getDrops((IBlockAccess)world, pos, state, level + 1).size() > block.getDrops((IBlockAccess)world, pos, state, 0).size()) {
            StasisModifiable.getModifiableFromStack(itemStack).incrementModifierTracker(itemStack, this);
        }
    }
    
    @Override
    public void writeSpecialNBT(final ItemStack itemStack, final ItemStack extra, final int level) {
        BloodArsenalUtils.writeNBTEnchantment(itemStack, Enchantments.field_185308_t, level + 1);
    }
    
    @Override
    public void removeSpecialNBT(final ItemStack itemStack) {
        BloodArsenalUtils.removeNBTEnchantment(itemStack, Enchantments.field_185308_t);
    }
}
