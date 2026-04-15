// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila.provider;

import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.TextHelper;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class DataProviderRitualController implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("bloodmagic.ritualController")) {
            return currenttip;
        }
        final NBTTagCompound tag = accessor.getNBTData();
        if (tag.func_74767_n("master")) {
            if (tag.func_74764_b("ritual")) {
                currenttip.add(TextHelper.localizeEffect(tag.func_74779_i("ritual"), new Object[0]));
                if (tag.func_74764_b("owner")) {
                    currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", tag.func_74779_i("owner")));
                }
                if (!tag.func_74767_n("active")) {
                    currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.deactivated", new Object[0]));
                }
                if (!tag.func_74767_n("enabled")) {
                    currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.config.disabled", new Object[0]));
                }
            }
        }
        else if (tag.func_74764_b("ritual")) {
            currenttip.add(TextHelper.localizeEffect(tag.func_74779_i("ritual"), new Object[0]));
            if (!tag.func_74767_n("enabled")) {
                currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.config.disabled", new Object[0]));
            }
        }
        return currenttip;
    }
    
    @Nonnull
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (te instanceof TileMasterRitualStone) {
            final TileMasterRitualStone mrs = (TileMasterRitualStone)te;
            tag.func_74757_a("master", true);
            if (mrs.getCurrentRitual() != null) {
                tag.func_74778_a("ritual", mrs.getCurrentRitual().getTranslationKey());
                tag.func_74757_a("active", mrs.isActive());
                if (mrs.getOwner() != null) {
                    tag.func_74778_a("owner", PlayerHelper.getUsernameFromUUID(mrs.getOwner()));
                }
                tag.func_74757_a("enabled", BloodMagic.RITUAL_MANAGER.enabled(BloodMagic.RITUAL_MANAGER.getId(mrs.getCurrentRitual()), false));
            }
        }
        else {
            tag.func_74757_a("master", false);
            final ImperfectRitual ritual = BloodMagic.RITUAL_MANAGER.getImperfectRitual(world.func_180495_p(pos.func_177984_a()));
            if (ritual != null) {
                tag.func_74778_a("ritual", ritual.getTranslationKey());
                tag.func_74757_a("enabled", BloodMagic.RITUAL_MANAGER.enabled(BloodMagic.RITUAL_MANAGER.getId(ritual), false));
            }
        }
        return tag;
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderRitualController();
    }
}
