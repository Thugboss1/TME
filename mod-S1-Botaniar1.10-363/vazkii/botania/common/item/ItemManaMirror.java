// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.item.EnumDyeColor;
import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaTooltipDisplay;
import vazkii.botania.api.wand.ICoordBoundItem;
import vazkii.botania.api.mana.IManaItem;

public class ItemManaMirror extends ItemMod implements IManaItem, ICoordBoundItem, IManaTooltipDisplay
{
    private static final String TAG_MANA = "mana";
    private static final String TAG_MANA_BACKLOG = "manaBacklog";
    private static final String TAG_POS_X = "posX";
    private static final String TAG_POS_Y = "posY";
    private static final String TAG_POS_Z = "posZ";
    private static final String TAG_DIM = "dim";
    private static final DummyPool fallbackPool;
    
    public ItemManaMirror() {
        super("manaMirror");
        this.func_77625_d(1);
        this.func_77656_e(1000);
        this.setNoRepair();
    }
    
    public int getDamage(final ItemStack stack) {
        final float mana = (float)this.getMana(stack);
        return 1000 - (int)(mana / 1000000.0f * 1000.0f);
    }
    
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
        if (world.field_72995_K) {
            return;
        }
        final IManaPool pool = this.getManaPool(par1ItemStack);
        if (!(pool instanceof DummyPool)) {
            if (pool == null) {
                this.setMana(par1ItemStack, 0);
            }
            else {
                pool.recieveMana(this.getManaBacklog(par1ItemStack));
                this.setManaBacklog(par1ItemStack, 0);
                this.setMana(par1ItemStack, pool.getCurrentMana());
            }
        }
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        if (player.func_70093_af() && !world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null && tile instanceof IManaPool) {
                this.bindPool(player.func_184586_b(hand), tile);
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.ding, SoundCategory.PLAYERS, 1.0f, 1.0f);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public int getMana(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    public void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", Math.max(0, mana));
    }
    
    public int getManaBacklog(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "manaBacklog", 0);
    }
    
    public void setManaBacklog(final ItemStack stack, final int backlog) {
        ItemNBTHelper.setInt(stack, "manaBacklog", backlog);
    }
    
    @Override
    public int getMaxMana(final ItemStack stack) {
        return 1000000;
    }
    
    @Override
    public void addMana(final ItemStack stack, final int mana) {
        this.setMana(stack, this.getMana(stack) + mana);
        this.setManaBacklog(stack, this.getManaBacklog(stack) + mana);
    }
    
    public void bindPool(final ItemStack stack, final TileEntity pool) {
        ItemNBTHelper.setInt(stack, "posX", (pool == null) ? 0 : pool.func_174877_v().func_177958_n());
        ItemNBTHelper.setInt(stack, "posY", (pool == null) ? -1 : pool.func_174877_v().func_177956_o());
        ItemNBTHelper.setInt(stack, "posZ", (pool == null) ? 0 : pool.func_174877_v().func_177952_p());
        ItemNBTHelper.setInt(stack, "dim", (pool == null) ? 0 : pool.func_145831_w().field_73011_w.getDimension());
    }
    
    public BlockPos getPoolCoords(final ItemStack stack) {
        final int x = ItemNBTHelper.getInt(stack, "posX", 0);
        final int y = ItemNBTHelper.getInt(stack, "posY", -1);
        final int z = ItemNBTHelper.getInt(stack, "posZ", 0);
        return new BlockPos(x, y, z);
    }
    
    public int getDimension(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "dim", 0);
    }
    
    public IManaPool getManaPool(final ItemStack stack) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) {
            return ItemManaMirror.fallbackPool;
        }
        final BlockPos coords = this.getPoolCoords(stack);
        if (coords.func_177956_o() == -1) {
            return null;
        }
        final int dim = this.getDimension(stack);
        World world = null;
        for (final World w : server.field_71305_c) {
            if (w.field_73011_w.getDimension() == dim) {
                world = w;
                break;
            }
        }
        if (world != null) {
            final TileEntity tile = world.func_175625_s(coords);
            if (tile != null && tile instanceof IManaPool) {
                return (IManaPool)tile;
            }
        }
        return null;
    }
    
    @Override
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    @Override
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return false;
    }
    
    @Override
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    @Override
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return true;
    }
    
    @Override
    public boolean isNoExport(final ItemStack stack) {
        return false;
    }
    
    @Override
    public BlockPos getBinding(final ItemStack stack) {
        final IManaPool pool = this.getManaPool(stack);
        return (pool == null || pool instanceof DummyPool) ? null : this.getPoolCoords(stack);
    }
    
    @Override
    public float getManaFractionForDisplay(final ItemStack stack) {
        return this.getMana(stack) / (float)this.getMaxMana(stack);
    }
    
    static {
        fallbackPool = new DummyPool();
    }
    
    private static class DummyPool implements IManaPool
    {
        @Override
        public boolean isFull() {
            return false;
        }
        
        @Override
        public void recieveMana(final int mana) {
        }
        
        @Override
        public boolean canRecieveManaFromBursts() {
            return false;
        }
        
        @Override
        public int getCurrentMana() {
            return 0;
        }
        
        @Override
        public boolean isOutputtingPower() {
            return false;
        }
        
        @Override
        public EnumDyeColor getColor() {
            return EnumDyeColor.WHITE;
        }
        
        @Override
        public void setColor(final EnumDyeColor color) {
        }
    }
}
