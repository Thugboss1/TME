// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierSmelting extends Modifier
{
    public ModifierSmelting() {
        super("smelting", Constants.Modifiers.SMELTING_COUNTER.length, EnumModifierType.CORE);
    }
    
    @Override
    public void onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState state, final BlockPos pos, final EntityPlayer player, final int level) {
        final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, pos, state, player);
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY) {
            return;
        }
        final ItemStack blockStack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        final ItemStack resultStack = FurnaceRecipes.func_77602_a().func_151395_a(blockStack);
        world.func_175698_g(pos);
        if (!resultStack.func_190926_b()) {
            final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
            final boolean hasFortune = modifiable.hasModifier("fortunate");
            if (level > 0 && hasFortune) {
                final int i = ModifierSmelting.random.nextInt(EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemStack) + 2) - 1;
                final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                drops.add((Object)ItemHandlerHelper.copyStackWithSize(resultStack, resultStack.func_190916_E() * (i + 1)));
                BloodArsenalUtils.dropStacks(drops, world, pos);
                modifiable.incrementModifierTracker(itemStack, this);
            }
            else if (level == 0 && !(resultStack.func_77973_b() instanceof ItemBlock)) {
                state.func_177230_c().func_176226_b(world, pos, state, 0);
            }
            else {
                Block.func_180635_a(world, pos, resultStack);
                modifiable.incrementModifierTracker(itemStack, this);
            }
        }
        else {
            state.func_177230_c().func_176226_b(world, pos, state, 0);
        }
    }
}
