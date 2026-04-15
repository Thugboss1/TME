// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IAvatarTile;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.Random;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.item.IManaProficiencyArmor;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IAvatarWieldable;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemDiviningRod extends ItemMod implements IManaUsingItem, IAvatarWieldable
{
    private static final ResourceLocation avatarOverlay;
    static final int COST = 3000;
    
    public ItemDiviningRod() {
        super("diviningRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer p, @Nonnull final EnumHand hand) {
        final ItemStack stack = p.func_184586_b(hand);
        if (ManaItemHandler.requestManaExactForTool(stack, p, 3000, true)) {
            if (world.field_72995_K) {
                final int range = IManaProficiencyArmor.Helper.hasProficiency(p, stack) ? 20 : 15;
                final long seedxor = world.field_73012_v.nextLong();
                this.doHighlight(world, new BlockPos((Entity)p), range, seedxor);
                p.func_184609_a(hand);
            }
            else {
                world.func_184148_a((EntityPlayer)null, p.field_70165_t, p.field_70163_u, p.field_70161_v, ModSounds.divinationRod, SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void doHighlight(final World world, final BlockPos pos, final int range, final long seedxor) {
        Botania.proxy.setWispFXDepthTest(false);
        for (final BlockPos pos_ : BlockPos.func_177980_a(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
            final IBlockState state = world.func_180495_p(pos_);
            if (Item.func_150898_a(state.func_177230_c()) == Items.field_190931_a) {
                continue;
            }
            final ItemStack orestack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
            for (final int id : OreDictionary.getOreIDs(orestack)) {
                final String s = OreDictionary.getOreName(id);
                if (s.matches("^ore[A-Z].+")) {
                    final Random rand = new Random((long)s.hashCode() ^ seedxor);
                    Botania.proxy.wispFX(pos_.func_177958_n() + world.field_73012_v.nextFloat(), pos_.func_177956_o() + world.field_73012_v.nextFloat(), pos_.func_177952_p() + world.field_73012_v.nextFloat(), rand.nextFloat(), rand.nextFloat(), rand.nextFloat(), 0.25f, 0.0f, 8.0f);
                    break;
                }
            }
        }
        Botania.proxy.setWispFXDepthTest(true);
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onAvatarUpdate(final IAvatarTile tile, final ItemStack stack) {
        final TileEntity te = (TileEntity)tile;
        final World world = te.func_145831_w();
        if (tile.getCurrentMana() >= 3000 && tile.getElapsedFunctionalTicks() % 200 == 0 && tile.isEnabled()) {
            this.doHighlight(world, te.func_174877_v(), 18, te.func_174877_v().hashCode());
            tile.recieveMana(-3000);
        }
    }
    
    @Override
    public ResourceLocation getOverlayResource(final IAvatarTile tile, final ItemStack stack) {
        return ItemDiviningRod.avatarOverlay;
    }
    
    static {
        avatarOverlay = new ResourceLocation("botania:textures/model/avatar_divining.png");
    }
}
