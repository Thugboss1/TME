// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila.provider;

import WayofTime.bloodmagic.item.sigil.ItemSigilDivination;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ConfigHandler;
import WayofTime.bloodmagic.tile.TileAltar;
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

public class DataProviderBloodAltar implements IWailaDataProvider
{
    public static final IWailaDataProvider INSTANCE;
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("bloodmagic.bloodAltar")) {
            return currenttip;
        }
        if (accessor.getNBTData().func_74764_b("altar")) {
            final NBTTagCompound altarData = accessor.getNBTData().func_74775_l("altar");
            currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.seer.currentAltarTier", altarData.func_74762_e("tier")));
            currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.seer.currentAltarCapacity", altarData.func_74762_e("capacity")));
            currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.seer.currentEssence", altarData.func_74762_e("stored")));
            if (altarData.func_74764_b("charge")) {
                currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.seer.currentAltarProgress.percent", altarData.func_74762_e("progress") + "%"));
                currenttip.add(TextHelper.localizeEffect("tooltip.bloodmagic.sigil.seer.currentCharge", altarData.func_74762_e("charge")));
            }
        }
        return currenttip;
    }
    
    @Nonnull
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        final TileAltar altar = (TileAltar)te;
        boolean hasSigil = false;
        boolean hasSeer = false;
        switch (ConfigHandler.compat.wailaAltarDisplayMode) {
            case ALWAYS: {
                hasSeer = (hasSigil = true);
                break;
            }
            case SIGIL_HELD: {
                hasSeer = holdingSeerSigil((EntityPlayer)player);
                hasSigil = (hasSeer || holdingDivinationSigil((EntityPlayer)player));
                break;
            }
            case SIGIL_CONTAINED: {
                hasSeer = hasStack(new ItemStack(RegistrarBloodMagicItems.SIGIL_SEER), (EntityPlayer)player);
                hasSigil = (hasSeer || hasStack(new ItemStack(RegistrarBloodMagicItems.SIGIL_DIVINATION), (EntityPlayer)player));
                break;
            }
        }
        if (!hasSeer && !hasSigil) {
            return tag;
        }
        final NBTTagCompound altarData = new NBTTagCompound();
        altarData.func_74768_a("tier", altar.getTier().toInt());
        altarData.func_74768_a("capacity", altar.getCapacity());
        altarData.func_74768_a("stored", altar.getCurrentBlood());
        if (hasSeer) {
            altarData.func_74768_a("progress", (int)(altar.getProgress() / (double)altar.getLiquidRequired() * 100.0 / altar.func_70301_a(0).func_190916_E()));
            altarData.func_74768_a("charge", altar.getTotalCharge());
        }
        tag.func_74782_a("altar", (NBTBase)altarData);
        return tag;
    }
    
    public static boolean hasStack(final ItemStack stack, final EntityPlayer player) {
        for (final ItemStack inventoryStack : player.field_71071_by.field_70462_a) {
            if (inventoryStack != null && inventoryStack.func_77969_a(stack)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean holdingSeerSigil(final EntityPlayer player) {
        return player.func_184614_ca().func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER || player.func_184592_cb().func_77973_b() == RegistrarBloodMagicItems.SIGIL_SEER;
    }
    
    private static boolean holdingDivinationSigil(final EntityPlayer player) {
        return player.func_184614_ca().func_77973_b() instanceof ItemSigilDivination || (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() instanceof ItemSigilDivination);
    }
    
    static {
        INSTANCE = (IWailaDataProvider)new DataProviderBloodAltar();
    }
}
