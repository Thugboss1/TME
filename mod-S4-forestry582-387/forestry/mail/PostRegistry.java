// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import java.util.HashMap;
import forestry.api.mail.PostManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import forestry.api.mail.ILetter;
import forestry.api.mail.IPostOffice;
import java.io.File;
import forestry.core.utils.Log;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketPOBoxInfoResponse;
import forestry.core.utils.PlayerUtil;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraft.world.World;
import java.util.EnumMap;
import forestry.api.mail.IPostalCarrier;
import forestry.api.mail.EnumAddressee;
import forestry.api.mail.ITradeStation;
import forestry.api.mail.IMailAddress;
import java.util.Map;
import javax.annotation.Nullable;
import forestry.api.mail.IPostRegistry;

public class PostRegistry implements IPostRegistry
{
    @Nullable
    public static PostOffice cachedPostOffice;
    public static final Map<IMailAddress, POBox> cachedPOBoxes;
    public static final Map<IMailAddress, ITradeStation> cachedTradeStations;
    private final Map<EnumAddressee, IPostalCarrier> carriers;
    
    public PostRegistry() {
        this.carriers = new EnumMap<EnumAddressee, IPostalCarrier>(EnumAddressee.class);
    }
    
    @Override
    public boolean isValidPOBox(final World world, final IMailAddress address) {
        return address.getType() == EnumAddressee.PLAYER && address.getName().matches("^[a-zA-Z0-9]+$");
    }
    
    @Nullable
    public static POBox getPOBox(final World world, final IMailAddress address) {
        if (PostRegistry.cachedPOBoxes.containsKey(address)) {
            return PostRegistry.cachedPOBoxes.get(address);
        }
        final POBox pobox = (POBox)world.func_72943_a((Class)POBox.class, "POBox_" + address);
        if (pobox != null) {
            PostRegistry.cachedPOBoxes.put(address, pobox);
        }
        return pobox;
    }
    
    public static POBox getOrCreatePOBox(final World world, final IMailAddress address) {
        POBox pobox = getPOBox(world, address);
        if (pobox == null) {
            pobox = new POBox(address);
            world.func_72823_a("POBox_" + address, (WorldSavedData)pobox);
            pobox.func_70296_d();
            PostRegistry.cachedPOBoxes.put(address, pobox);
            final EntityPlayer player = PlayerUtil.getPlayer(world, address.getPlayerProfile());
            if (player != null) {
                NetworkUtil.sendToPlayer(new PacketPOBoxInfoResponse(pobox.getPOBoxInfo()), player);
            }
        }
        return pobox;
    }
    
    @Override
    public boolean isValidTradeAddress(final World world, final IMailAddress address) {
        return address.getType() == EnumAddressee.TRADER && address.getName().matches("^[a-zA-Z0-9]+$");
    }
    
    @Override
    public boolean isAvailableTradeAddress(final World world, final IMailAddress address) {
        return this.getTradeStation(world, address) == null;
    }
    
    @Override
    public TradeStation getTradeStation(final World world, final IMailAddress address) {
        if (PostRegistry.cachedTradeStations.containsKey(address)) {
            return PostRegistry.cachedTradeStations.get(address);
        }
        final TradeStation trade = (TradeStation)world.func_72943_a((Class)TradeStation.class, "TradePO_" + address);
        if (trade != null && trade.isValid()) {
            PostRegistry.cachedTradeStations.put(address, trade);
            this.getPostOffice(world).registerTradeStation(trade);
            return trade;
        }
        return null;
    }
    
    @Override
    public TradeStation getOrCreateTradeStation(final World world, final GameProfile owner, final IMailAddress address) {
        TradeStation trade = this.getTradeStation(world, address);
        if (trade == null) {
            trade = new TradeStation(owner, address);
            world.func_72823_a("TradePO_" + address, (WorldSavedData)trade);
            trade.func_70296_d();
            PostRegistry.cachedTradeStations.put(address, trade);
            this.getPostOffice(world).registerTradeStation(trade);
        }
        return trade;
    }
    
    @Override
    public void deleteTradeStation(final World world, final IMailAddress address) {
        final TradeStation trade = this.getTradeStation(world, address);
        if (trade == null) {
            return;
        }
        trade.invalidate();
        PostRegistry.cachedTradeStations.remove(address);
        this.getPostOffice(world).deregisterTradeStation(trade);
        final File file = world.func_72860_G().func_75758_b(trade.field_76190_i);
        final boolean delete = file.delete();
        if (!delete) {
            Log.error("Failed to delete trade station file. {}", file);
        }
    }
    
    @Override
    public IPostOffice getPostOffice(final World world) {
        if (PostRegistry.cachedPostOffice != null) {
            return PostRegistry.cachedPostOffice;
        }
        PostOffice office = (PostOffice)world.func_72943_a((Class)PostOffice.class, "ForestryMail");
        if (office == null) {
            office = new PostOffice();
            world.func_72823_a("ForestryMail", (WorldSavedData)office);
        }
        office.setWorld(world);
        return PostRegistry.cachedPostOffice = office;
    }
    
    @Override
    public IMailAddress getMailAddress(final GameProfile gameProfile) {
        return new MailAddress(gameProfile);
    }
    
    @Override
    public IMailAddress getMailAddress(final String traderName) {
        return new MailAddress(traderName);
    }
    
    @Override
    public Map<EnumAddressee, IPostalCarrier> getRegisteredCarriers() {
        return this.carriers;
    }
    
    @Override
    public void registerCarrier(final IPostalCarrier carrier) {
        this.carriers.put(carrier.getType(), carrier);
    }
    
    @Override
    public IPostalCarrier getCarrier(final EnumAddressee type) {
        return this.carriers.get(type);
    }
    
    @Override
    public ILetter createLetter(final IMailAddress sender, final IMailAddress recipient) {
        return new Letter(sender, recipient);
    }
    
    @Override
    public ItemStack createLetterStack(final ILetter letter) {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        letter.writeToNBT(nbttagcompound);
        final ItemStack letterStack = LetterProperties.createStampedLetterStack(letter);
        letterStack.func_77982_d(nbttagcompound);
        return letterStack;
    }
    
    @Nullable
    @Override
    public ILetter getLetter(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return null;
        }
        if (!PostManager.postRegistry.isLetter(itemstack)) {
            return null;
        }
        if (itemstack.func_77978_p() == null) {
            return null;
        }
        return new Letter(itemstack.func_77978_p());
    }
    
    @Override
    public boolean isLetter(final ItemStack itemstack) {
        return itemstack.func_77973_b() == ModuleMail.getItems().letters;
    }
    
    static {
        cachedPOBoxes = new HashMap<IMailAddress, POBox>();
        cachedTradeStations = new HashMap<IMailAddress, ITradeStation>();
    }
}
