// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.items.IItemHandler;
import vazkii.botania.common.item.rod.ItemExchangeRod;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.IInventory;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import vazkii.botania.api.item.IBlockProvider;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemEnderHand extends ItemMod implements IManaUsingItem, IBlockProvider
{
    private static final int COST_PROVIDE = 5;
    private static final int COST_SELF = 250;
    private static final int COST_OTHER = 5000;
    
    public ItemEnderHand() {
        super("enderHand");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (ManaItemHandler.requestManaExact(stack, player, 250, false)) {
            if (!player.field_70170_p.field_72995_K) {
                player.func_71007_a((IInventory)player.func_71005_bN());
            }
            ManaItemHandler.requestManaExact(stack, player, 250, true);
            player.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (ConfigHandler.enderPickpocketEnabled && entity instanceof EntityPlayer && ManaItemHandler.requestManaExact(stack, player, 5000, false)) {
            if (!player.field_70170_p.field_72995_K) {
                player.func_71007_a((IInventory)((EntityPlayer)entity).func_71005_bN());
            }
            ManaItemHandler.requestManaExact(stack, player, 5000, true);
            player.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean provideBlock(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        if (requestor != null && requestor.func_77973_b() == this) {
            return false;
        }
        final ItemStack istack = ItemExchangeRod.removeFromInventory(player, (IItemHandler)new InvWrapper((IInventory)player.func_71005_bN()), stack, block, meta, false);
        if (!istack.func_190926_b()) {
            final boolean mana = ManaItemHandler.requestManaExact(stack, player, 5, false);
            if (mana) {
                if (doit) {
                    ManaItemHandler.requestManaExact(stack, player, 5, true);
                    ItemExchangeRod.removeFromInventory(player, (IItemHandler)new InvWrapper((IInventory)player.func_71005_bN()), stack, block, meta, true);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getBlockCount(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta) {
        if (requestor != null && requestor.func_77973_b() == this) {
            return 0;
        }
        return ItemExchangeRod.getInventoryItemCount(player, (IItemHandler)new InvWrapper((IInventory)player.func_71005_bN()), stack, block, meta);
    }
}
