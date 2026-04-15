// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import java.util.Map;
import java.util.Iterator;
import forestry.api.mail.IStamps;
import net.minecraft.util.NonNullList;
import forestry.api.mail.IPostalCarrier;
import forestry.api.mail.ILetter;
import forestry.api.mail.IPostalState;
import forestry.mail.items.EnumStampDefinition;
import net.minecraft.item.ItemStack;
import java.io.File;
import forestry.api.mail.PostManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import forestry.api.mail.EnumPostage;
import forestry.api.mail.ITradeStation;
import forestry.api.mail.IMailAddress;
import java.util.LinkedHashMap;
import forestry.api.mail.IPostOffice;
import net.minecraft.world.storage.WorldSavedData;

public class PostOffice extends WorldSavedData implements IPostOffice
{
    public static final String SAVE_NAME = "ForestryMail";
    private final int[] collectedPostage;
    private LinkedHashMap<IMailAddress, ITradeStation> activeTradeStations;
    
    public PostOffice() {
        super("ForestryMail");
        this.collectedPostage = new int[EnumPostage.values().length];
        this.activeTradeStations = new LinkedHashMap<IMailAddress, ITradeStation>();
    }
    
    public PostOffice(final String s) {
        super(s);
        this.collectedPostage = new int[EnumPostage.values().length];
        this.activeTradeStations = new LinkedHashMap<IMailAddress, ITradeStation>();
    }
    
    public void setWorld(final World world) {
        this.refreshActiveTradeStations(world);
    }
    
    public void func_76184_a(final NBTTagCompound nbttagcompound) {
        for (int i = 0; i < this.collectedPostage.length; ++i) {
            if (nbttagcompound.func_74764_b("CPS" + i)) {
                this.collectedPostage[i] = nbttagcompound.func_74762_e("CPS" + i);
            }
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbttagcompound) {
        for (int i = 0; i < this.collectedPostage.length; ++i) {
            nbttagcompound.func_74768_a("CPS" + i, this.collectedPostage[i]);
        }
        return nbttagcompound;
    }
    
    public LinkedHashMap<IMailAddress, ITradeStation> getActiveTradeStations(final World world) {
        return this.activeTradeStations;
    }
    
    private void refreshActiveTradeStations(final World world) {
        this.activeTradeStations = new LinkedHashMap<IMailAddress, ITradeStation>();
        final File worldSave = world.func_72860_G().func_75758_b("dummy");
        final File file = worldSave.getParentFile();
        if (!file.exists() || !file.isDirectory()) {
            return;
        }
        final String[] list = file.list();
        if (list == null) {
            return;
        }
        for (final String str : list) {
            if (str.startsWith("TradePO_")) {
                if (str.endsWith(".dat")) {
                    final MailAddress address = new MailAddress(str.replace("TradePO_", "").replace(".dat", ""));
                    final ITradeStation trade = PostManager.postRegistry.getTradeStation(world, address);
                    if (trade != null) {
                        this.registerTradeStation(trade);
                    }
                }
            }
        }
    }
    
    public void registerTradeStation(final ITradeStation trade) {
        if (!this.activeTradeStations.containsKey(trade.getAddress())) {
            this.activeTradeStations.put(trade.getAddress(), trade);
        }
    }
    
    public void deregisterTradeStation(final ITradeStation trade) {
        this.activeTradeStations.remove(trade.getAddress());
    }
    
    public ItemStack getAnyStamp(final int max) {
        return this.getAnyStamp(EnumPostage.values(), max);
    }
    
    public ItemStack getAnyStamp(final EnumPostage postage, final int max) {
        return this.getAnyStamp(new EnumPostage[] { postage }, max);
    }
    
    public ItemStack getAnyStamp(final EnumPostage[] postages, final int max) {
        for (final EnumPostage postage : postages) {
            final int collected = Math.min(max, this.collectedPostage[postage.ordinal()]);
            final int[] collectedPostage = this.collectedPostage;
            final int ordinal = postage.ordinal();
            collectedPostage[ordinal] -= collected;
            if (collected > 0) {
                final EnumStampDefinition stampDefinition = EnumStampDefinition.getFromPostage(postage);
                return ModuleMail.getItems().stamps.get(stampDefinition, collected);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public IPostalState lodgeLetter(final World world, final ItemStack itemstack, final boolean doLodge) {
        final ILetter letter = PostManager.postRegistry.getLetter(itemstack);
        if (letter == null) {
            return EnumDeliveryState.NOT_MAILABLE;
        }
        if (letter.isProcessed()) {
            return EnumDeliveryState.ALREADY_MAILED;
        }
        if (!letter.isPostPaid()) {
            return EnumDeliveryState.NOT_POSTPAID;
        }
        if (!letter.isMailable()) {
            return EnumDeliveryState.NOT_MAILABLE;
        }
        IPostalState state = EnumDeliveryState.NOT_MAILABLE;
        final IMailAddress address = letter.getRecipient();
        if (address != null) {
            final IPostalCarrier carrier = PostManager.postRegistry.getCarrier(address.getType());
            if (carrier != null) {
                state = carrier.deliverLetter(world, this, address, itemstack, doLodge);
            }
        }
        if (!state.isOk()) {
            return state;
        }
        this.collectPostage(letter.getPostage());
        this.func_76185_a();
        return EnumDeliveryState.OK;
    }
    
    public void collectPostage(final NonNullList<ItemStack> stamps) {
        for (final ItemStack stamp : stamps) {
            if (stamp == null) {
                continue;
            }
            if (!(stamp.func_77973_b() instanceof IStamps)) {
                continue;
            }
            final EnumPostage postage = ((IStamps)stamp.func_77973_b()).getPostage(stamp);
            final int[] collectedPostage = this.collectedPostage;
            final int ordinal = postage.ordinal();
            collectedPostage[ordinal] += stamp.func_190916_E();
        }
    }
}
