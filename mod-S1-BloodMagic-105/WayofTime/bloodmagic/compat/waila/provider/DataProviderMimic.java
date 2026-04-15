// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila.provider;

import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.tile.TileMimic;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;

public class DataProviderMimic implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getNBTData().func_74764_b("mimiced")) {
            final NBTTagCompound mimiced = accessor.getNBTData().func_74775_l("mimiced");
            final Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(mimiced.func_74779_i("id")));
            final int meta = mimiced.func_74762_e("data");
            final ItemStack ret = new ItemStack(item, 1, meta);
            if (mimiced.func_74764_b("nbt")) {
                ret.func_77982_d(mimiced.func_74775_l("nbt"));
            }
            return ret;
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final TileMimic mimic = (TileMimic)te;
        final ItemStack mimiced = mimic.func_70301_a(0);
        if (!mimiced.func_190926_b()) {
            final NBTTagCompound item = new NBTTagCompound();
            item.func_74778_a("id", mimiced.func_77973_b().getRegistryName().toString());
            item.func_74768_a("data", mimiced.func_77960_j());
            final NBTTagCompound shareTag = mimiced.func_77973_b().getNBTShareTag(mimiced);
            if (shareTag != null) {
                item.func_74782_a("nbt", (NBTBase)shareTag);
            }
            tag.func_74782_a("mimiced", (NBTBase)item);
        }
        return tag;
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderMimic();
    }
}
