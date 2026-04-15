// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.Entity;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.item.IManaDissolvable;

public class ItemBlackLotus extends ItemMod implements IManaDissolvable
{
    private static final int MANA_PER = 8000;
    private static final int MANA_PER_T2 = 100000;
    
    public ItemBlackLotus() {
        super("blackLotus");
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 2; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public boolean func_77636_d(final ItemStack par1ItemStack) {
        return par1ItemStack.func_77952_i() > 0;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @Override
    public void onDissolveTick(final IManaPool pool, final ItemStack stack, final EntityItem item) {
        if (pool.isFull() || pool.getCurrentMana() == 0) {
            return;
        }
        final TileEntity tile = (TileEntity)pool;
        final boolean t2 = stack.func_77952_i() > 0;
        if (!item.field_70170_p.field_72995_K) {
            pool.recieveMana(t2 ? 100000 : 8000);
            stack.func_190918_g(1);
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(item.field_70170_p, tile.func_174877_v());
            PacketHandler.sendToNearby(item.field_70170_p, (Entity)item, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.BLACK_LOTUS_DISSOLVE, item.field_70165_t, tile.func_174877_v().func_177956_o() + 0.5, item.field_70161_v, new int[0]));
        }
        item.func_184185_a(ModSounds.blackLotus, 0.5f, t2 ? 0.1f : 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        list.add(I18n.func_135052_a("botaniamisc.lotusDesc", new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 2, "blackLotus");
    }
}
