// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila.provider;

import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import WayofTime.bloodmagic.util.helper.TextHelper;
import java.util.List;
import javax.annotation.Nonnull;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.text.TextFormatting;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;

public class DataProviderAlchemyArray implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES).func_151001_c(TextFormatting.WHITE + RegistrarBloodMagicBlocks.ALCHEMY_ARRAY.func_149732_F());
    }
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("bloodmagic.array")) {
            return currenttip;
        }
        if (accessor.getNBTData().func_74764_b("reagent")) {
            currenttip.add(TextHelper.localize("waila.bloodmagic.array.reagent", accessor.getNBTData().func_74779_i("reagent")));
        }
        if (accessor.getNBTData().func_74764_b("catalyst")) {
            currenttip.add(TextHelper.localize("waila.bloodmagic.array.catalyst", accessor.getNBTData().func_74779_i("catalyst")));
        }
        return currenttip;
    }
    
    @Nonnull
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final TileAlchemyArray alchemyArray = (TileAlchemyArray)te;
        if (!alchemyArray.func_70301_a(0).func_190926_b()) {
            tag.func_74778_a("reagent", alchemyArray.func_70301_a(0).func_82833_r());
        }
        if (!alchemyArray.func_70301_a(1).func_190926_b()) {
            tag.func_74778_a("catalyst", alchemyArray.func_70301_a(1).func_82833_r());
        }
        return tag;
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderAlchemyArray();
    }
}
