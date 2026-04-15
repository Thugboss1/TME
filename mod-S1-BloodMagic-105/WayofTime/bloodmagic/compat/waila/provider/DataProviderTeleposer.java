// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila.provider;

import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.item.ItemTelepositionFocus;
import WayofTime.bloodmagic.tile.TileTeleposer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.TextHelper;
import org.apache.commons.lang3.text.WordUtils;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.nbt.NBTUtil;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class DataProviderTeleposer implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("bloodmagic.teleposer")) {
            return currenttip;
        }
        if (accessor.getNBTData().func_74764_b("focus")) {
            final NBTTagCompound focusData = accessor.getNBTData().func_74775_l("focus");
            final BlockPos boundPos = NBTUtil.func_186861_c(focusData.func_74775_l("pos"));
            final int boundDim = focusData.func_74762_e("dim");
            final String dimName = WordUtils.capitalizeFully(DimensionManager.getProviderType(boundDim).func_186065_b().replace("_", " "));
            currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.telepositionFocus.bound", dimName, boundPos.func_177958_n(), boundPos.func_177956_o(), boundPos.func_177952_p()));
        }
        return currenttip;
    }
    
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final TileTeleposer teleposer = (TileTeleposer)te;
        final ItemStack contained = teleposer.func_70301_a(0);
        if (!contained.func_190926_b() && contained.func_77942_o()) {
            final ItemTelepositionFocus focus = (ItemTelepositionFocus)contained.func_77973_b();
            final NBTTagCompound focusData = new NBTTagCompound();
            focusData.func_74782_a("pos", (NBTBase)NBTUtil.func_186859_a(focus.getBlockPos(contained)));
            focusData.func_74768_a("dim", contained.func_77978_p().func_74762_e("dimensionId"));
            tag.func_74782_a("focus", (NBTBase)focusData);
        }
        return tag;
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderTeleposer();
    }
}
