// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import forestry.api.mail.ITradeStationInfo;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.mail.IStamps;
import net.minecraft.init.Items;
import java.util.Iterator;
import forestry.api.mail.ILetter;
import forestry.mail.items.EnumStampDefinition;
import forestry.api.mail.EnumPostage;
import forestry.core.utils.Translator;
import forestry.api.mail.PostManager;
import forestry.api.mail.IPostalState;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.mail.EnumTradeStationState;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.nbt.NBTBase;
import forestry.core.utils.PlayerUtil;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.mail.EnumAddressee;
import forestry.mail.inventory.InventoryTradeStation;
import forestry.core.inventory.InventoryAdapter;
import forestry.api.mail.IMailAddress;
import com.mojang.authlib.GameProfile;
import forestry.core.inventory.IInventoryAdapter;
import forestry.api.mail.ITradeStation;
import net.minecraft.world.storage.WorldSavedData;

public class TradeStation extends WorldSavedData implements ITradeStation, IInventoryAdapter
{
    public static final String SAVE_NAME = "TradePO_";
    public static final short SLOT_TRADEGOOD = 0;
    public static final short SLOT_TRADEGOOD_COUNT = 1;
    public static final short SLOT_EXCHANGE_1 = 1;
    public static final short SLOT_EXCHANGE_COUNT = 4;
    public static final short SLOT_LETTERS_1 = 5;
    public static final short SLOT_LETTERS_COUNT = 6;
    public static final short SLOT_STAMPS_1 = 11;
    public static final short SLOT_STAMPS_COUNT = 4;
    public static final short SLOT_RECEIVE_BUFFER = 15;
    public static final short SLOT_RECEIVE_BUFFER_COUNT = 15;
    public static final short SLOT_SEND_BUFFER = 30;
    public static final short SLOT_SEND_BUFFER_COUNT = 10;
    public static final int SLOT_SIZE = 40;
    private GameProfile owner;
    private IMailAddress address;
    private boolean isVirtual;
    private boolean isInvalid;
    private final InventoryAdapter inventory;
    
    public TradeStation(final GameProfile owner, final IMailAddress address) {
        super("TradePO_" + address);
        this.isVirtual = false;
        this.isInvalid = false;
        this.inventory = new InventoryTradeStation();
        if (address.getType() != EnumAddressee.TRADER) {
            throw new IllegalArgumentException("TradeStation address must be a trader");
        }
        this.owner = owner;
        this.address = address;
    }
    
    public TradeStation(final String savename) {
        super(savename);
        this.isVirtual = false;
        this.isInvalid = false;
        this.inventory = new InventoryTradeStation();
    }
    
    public IMailAddress getAddress() {
        return this.address;
    }
    
    public void func_76184_a(final NBTTagCompound nbttagcompound) {
        if (nbttagcompound.func_74764_b("owner")) {
            this.owner = PlayerUtil.readGameProfileFromNBT(nbttagcompound.func_74775_l("owner"));
        }
        if (nbttagcompound.func_74764_b("address")) {
            this.address = new MailAddress(nbttagcompound.func_74775_l("address"));
        }
        this.isVirtual = nbttagcompound.func_74767_n("VRT");
        this.isInvalid = nbttagcompound.func_74767_n("IVL");
        this.inventory.readFromNBT(nbttagcompound);
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbttagcompound) {
        if (this.owner != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            PlayerUtil.writeGameProfile(nbt, this.owner);
            nbttagcompound.func_74782_a("owner", (NBTBase)nbt);
        }
        if (this.address != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            this.address.writeToNBT(nbt);
            nbttagcompound.func_74782_a("address", (NBTBase)nbt);
        }
        nbttagcompound.func_74757_a("VRT", this.isVirtual);
        nbttagcompound.func_74757_a("IVL", this.isInvalid);
        this.inventory.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public boolean isValid() {
        return !this.isInvalid;
    }
    
    public void invalidate() {
        this.isInvalid = true;
    }
    
    public void setVirtual(final boolean isVirtual) {
        this.isVirtual = isVirtual;
        this.func_70296_d();
    }
    
    public boolean isVirtual() {
        return this.isVirtual;
    }
    
    public TradeStationInfo getTradeInfo() {
        final NonNullList<ItemStack> condensedRequired = ItemStackUtil.condenseStacks(InventoryUtil.getStacks((IInventory)this.inventory, 1, 4));
        EnumTradeStationState state = EnumTradeStationState.OK;
        if (!this.isVirtual()) {
            if (!this.hasPaper(2)) {
                state = EnumTradeStationState.INSUFFICIENT_PAPER;
            }
            if (!this.canPayPostage(3)) {
                state = EnumTradeStationState.INSUFFICIENT_STAMPS;
            }
            if (this.countFillableOrders(1, this.inventory.func_70301_a(0)) <= 0) {
                state = EnumTradeStationState.INSUFFICIENT_TRADE_GOOD;
            }
        }
        return new TradeStationInfo(this.address, this.owner, this.inventory.func_70301_a(0), condensedRequired, state);
    }
    
    public IPostalState handleLetter(final World world, final IMailAddress recipient, final ItemStack letterstack, final boolean doLodge) {
        final boolean sendOwnerNotice = doLodge && this.owner != null;
        final ILetter letter = PostManager.postRegistry.getLetter(letterstack);
        if (!this.isVirtual() && !this.hasPaper(sendOwnerNotice ? 2 : 1)) {
            return EnumTradeStationState.INSUFFICIENT_PAPER;
        }
        int ordersToFillCount = ItemStackUtil.containsSets(InventoryUtil.getStacks((IInventory)this.inventory, 1, 4), letter.getAttachments());
        if (ordersToFillCount <= 0) {
            return EnumTradeStationState.INSUFFICIENT_OFFER;
        }
        if (!this.isVirtual()) {
            final int fillable = this.countFillableOrders(ordersToFillCount, this.inventory.func_70301_a(0));
            if (fillable <= 0) {
                return EnumTradeStationState.INSUFFICIENT_TRADE_GOOD;
            }
            if (fillable < ordersToFillCount) {
                ordersToFillCount = fillable;
            }
            final int storable = this.countStorablePayment(ordersToFillCount, InventoryUtil.getStacks((IInventory)this.inventory, 1, 4));
            if (storable <= 0) {
                return EnumTradeStationState.INSUFFICIENT_BUFFER;
            }
            if (storable < ordersToFillCount) {
                ordersToFillCount = storable;
            }
        }
        final ILetter mail = new Letter(this.address, letter.getSender());
        mail.setText(Translator.translateToLocal("for.gui.mail.order.attached"));
        for (int i = 0; i < ordersToFillCount; ++i) {
            mail.addAttachment(this.inventory.func_70301_a(0).func_77946_l());
        }
        mail.addAttachments(this.getSurplusAttachments(ordersToFillCount, letter.getAttachments()));
        final int requiredPostage = mail.requiredPostage();
        if (!this.isVirtual() && !this.canPayPostage(requiredPostage + (sendOwnerNotice ? 1 : 0))) {
            return EnumTradeStationState.INSUFFICIENT_STAMPS;
        }
        final int[] stampCount = this.getPostage(requiredPostage, this.isVirtual());
        for (int j = 0; j < stampCount.length; ++j) {
            final int count = stampCount[j];
            if (count > 0) {
                final EnumPostage postage = EnumPostage.values()[j];
                final EnumStampDefinition stampDefinition = EnumStampDefinition.getFromPostage(postage);
                mail.addStamps(ModuleMail.getItems().stamps.get(stampDefinition, count));
            }
        }
        NBTTagCompound nbttagcompound = new NBTTagCompound();
        mail.writeToNBT(nbttagcompound);
        final ItemStack mailstack = LetterProperties.createStampedLetterStack(mail);
        mailstack.func_77982_d(nbttagcompound);
        final IPostalState responseState = PostManager.postRegistry.getPostOffice(world).lodgeLetter(world, mailstack, doLodge);
        if (!responseState.isOk()) {
            return new ResponseNotMailable(responseState);
        }
        for (int k = 0; k < ordersToFillCount; ++k) {
            for (final ItemStack stack : InventoryUtil.getStacks((IInventory)this.inventory, 1, 4)) {
                if (stack == null) {
                    continue;
                }
                InventoryUtil.tryAddStack((IInventory)this.inventory, stack.func_77946_l(), 15, 15, false);
            }
        }
        this.removePaper();
        this.removeStamps(stampCount);
        this.removeTradegood(ordersToFillCount);
        if (sendOwnerNotice) {
            nbttagcompound = new NBTTagCompound();
            final ILetter confirm = new Letter(this.address, new MailAddress(this.owner));
            String orderFilledMessage;
            if (ordersToFillCount == 1) {
                orderFilledMessage = Translator.translateToLocal("for.gui.mail.order.filled.one");
            }
            else {
                orderFilledMessage = Translator.translateToLocal("for.gui.mail.order.filled.multiple");
                orderFilledMessage = orderFilledMessage.replace("%COUNT", Integer.toString(ordersToFillCount));
            }
            orderFilledMessage = orderFilledMessage.replace("%SENDER", letter.getSender().getName());
            confirm.setText(orderFilledMessage);
            confirm.addStamps(ModuleMail.getItems().stamps.get(EnumStampDefinition.P_1, 1));
            confirm.writeToNBT(nbttagcompound);
            final ItemStack confirmstack = LetterProperties.createStampedLetterStack(confirm);
            confirmstack.func_77982_d(nbttagcompound);
            PostManager.postRegistry.getPostOffice(world).lodgeLetter(world, confirmstack, doLodge);
            this.removePaper();
            this.removeStamps(new int[] { 0, 1 });
        }
        this.func_70296_d();
        return EnumDeliveryState.OK;
    }
    
    private int countFillableOrders(final int max, final ItemStack tradegood) {
        if (tradegood.func_190926_b()) {
            return 0;
        }
        float orderCount = 0.0f;
        for (final ItemStack stack : InventoryUtil.getStacks((IInventory)this.inventory, 30, 10)) {
            if (stack != null && stack.func_77969_a(tradegood) && ItemStack.func_77970_a(stack, tradegood)) {
                orderCount += stack.func_190916_E() / (float)tradegood.func_190916_E();
                if (orderCount >= max) {
                    return max;
                }
                continue;
            }
        }
        return (int)Math.floor(orderCount);
    }
    
    public boolean canReceivePayment() {
        final InventoryAdapter test = this.inventory.copy();
        final NonNullList<ItemStack> payment = InventoryUtil.getStacks((IInventory)this.inventory, 1, 4);
        return InventoryUtil.tryAddStacksCopy((IInventory)test, payment, 15, 15, true);
    }
    
    private int countStorablePayment(final int max, final NonNullList<ItemStack> exchange) {
        final InventoryAdapter test = this.inventory.copy();
        int count = 0;
        for (int i = 0; i < max && InventoryUtil.tryAddStacksCopy((IInventory)test, exchange, 15, 15, true); ++i) {
            ++count;
        }
        return count;
    }
    
    private void removeTradegood(final int filled) {
        for (int j = 0; j < filled; ++j) {
            int toRemove = this.inventory.func_70301_a(0).func_190916_E();
            for (int i = 30; i < 40; ++i) {
                final ItemStack buffer = this.inventory.func_70301_a(i);
                if (!buffer.func_190926_b() && buffer.func_77969_a(this.inventory.func_70301_a(0)) && ItemStack.func_77970_a(buffer, this.inventory.func_70301_a(0))) {
                    final ItemStack decrease = this.inventory.func_70298_a(i, toRemove);
                    toRemove -= decrease.func_190916_E();
                    if (toRemove <= 0) {
                        break;
                    }
                }
            }
        }
    }
    
    private boolean hasPaper(final int amountRequired) {
        int amountFound = 0;
        for (final ItemStack stack : InventoryUtil.getStacks((IInventory)this.inventory, 5, 6)) {
            if (stack != null) {
                amountFound += stack.func_190916_E();
            }
            if (amountFound >= amountRequired) {
                return true;
            }
        }
        return false;
    }
    
    private void removePaper() {
        for (int i = 5; i < 11; ++i) {
            final ItemStack stack = this.inventory.func_70301_a(i);
            if (stack.func_77973_b() == Items.field_151121_aF) {
                this.inventory.func_70298_a(i, 1);
                break;
            }
        }
    }
    
    private boolean canPayPostage(final int postage) {
        int posted = 0;
        for (final ItemStack stamp : InventoryUtil.getStacks((IInventory)this.inventory, 11, 4)) {
            if (stamp == null) {
                continue;
            }
            if (!(stamp.func_77973_b() instanceof IStamps)) {
                continue;
            }
            posted += ((IStamps)stamp.func_77973_b()).getPostage(stamp).getValue() * stamp.func_190916_E();
            if (posted >= postage) {
                return true;
            }
        }
        return false;
    }
    
    private int[] getPostage(final int postageRequired, final boolean virtual) {
        int[] stamps = new int[EnumPostage.values().length];
        int postageRemaining = postageRequired;
        for (int i = EnumPostage.values().length - 1; i > 0 && postageRemaining > 0; --i) {
            final EnumPostage postValue = EnumPostage.values()[i];
            if (postValue.getValue() <= postageRemaining) {
                int num = virtual ? 99 : this.getNumStamps(postValue);
                final int max = (int)Math.floor(postageRemaining / postValue.getValue());
                if (max < num) {
                    num = max;
                }
                stamps[i] = num;
                postageRemaining -= num * postValue.getValue();
            }
        }
        if (postageRemaining > 0) {
            for (int i = 0; i < EnumPostage.values().length; ++i) {
                final EnumPostage postValue = EnumPostage.values()[i];
                if (postValue.getValue() >= postageRequired) {
                    stamps = new int[EnumPostage.values().length];
                    final int num = virtual ? 99 : this.getNumStamps(postValue);
                    if (num > 0) {
                        stamps[i] = 1;
                        return stamps;
                    }
                }
            }
        }
        return stamps;
    }
    
    private int getNumStamps(final EnumPostage postage) {
        int count = 0;
        for (final ItemStack stamp : InventoryUtil.getStacks((IInventory)this.inventory, 11, 4)) {
            if (stamp == null) {
                continue;
            }
            if (!(stamp.func_77973_b() instanceof IStamps)) {
                continue;
            }
            if (((IStamps)stamp.func_77973_b()).getPostage(stamp) != postage) {
                continue;
            }
            count += stamp.func_190916_E();
        }
        return count;
    }
    
    private void removeStamps(final int[] stampCount) {
        for (int i = 1; i < stampCount.length; ++i) {
            if (stampCount[i] > 0) {
                for (int j = 11; j < 15; ++j) {
                    if (stampCount[i] > 0) {
                        final ItemStack stamp = this.inventory.func_70301_a(j);
                        if (!stamp.func_190926_b()) {
                            if (stamp.func_77973_b() instanceof IStamps) {
                                if (((IStamps)stamp.func_77973_b()).getPostage(stamp) == EnumPostage.values()[i]) {
                                    final ItemStack decrease = this.inventory.func_70298_a(j, stampCount[i]);
                                    final int n = i;
                                    stampCount[n] -= decrease.func_190916_E();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private NonNullList<ItemStack> getSurplusAttachments(final int filled, final NonNullList<ItemStack> attachments) {
        final NonNullList<ItemStack> surplus = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final NonNullList<ItemStack> pool = (NonNullList<ItemStack>)NonNullList.func_191197_a(attachments.size(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < attachments.size(); ++i) {
            final ItemStack attachment = (ItemStack)attachments.get(i);
            if (!attachment.func_190926_b()) {
                pool.set(i, (Object)attachment.func_77946_l());
            }
        }
        for (int i = 0; i < filled; ++i) {
            final NonNullList<ItemStack> required = InventoryUtil.getStacks((IInventory)this.inventory, 1, 4);
            final NonNullList<ItemStack> condensedRequired = ItemStackUtil.condenseStacks(required);
            for (final ItemStack req : condensedRequired) {
                for (int j = 0; j < pool.size(); ++j) {
                    final ItemStack pol = (ItemStack)pool.get(j);
                    if (!pol.func_190926_b()) {
                        if (pol.func_77969_a(req)) {
                            if (req.func_190916_E() >= pol.func_190916_E()) {
                                req.func_190918_g(pol.func_190916_E());
                                pool.set(j, (Object)ItemStack.field_190927_a);
                            }
                            else {
                                pol.func_190918_g(req.func_190916_E());
                                req.func_190920_e(0);
                            }
                        }
                    }
                }
            }
        }
        for (final ItemStack stack : pool) {
            if (stack != null) {
                surplus.add((Object)stack);
            }
        }
        return surplus;
    }
    
    public boolean func_191420_l() {
        return this.inventory.func_191420_l();
    }
    
    public void func_70296_d() {
        super.func_76185_a();
        this.inventory.func_70296_d();
    }
    
    public void func_70299_a(final int slot, final ItemStack itemStack) {
        this.func_70296_d();
        this.inventory.func_70299_a(slot, itemStack);
    }
    
    public int func_70302_i_() {
        return this.inventory.func_70302_i_();
    }
    
    public ItemStack func_70301_a(final int var1) {
        return this.inventory.func_70301_a(var1);
    }
    
    public ItemStack func_70298_a(final int var1, final int var2) {
        return this.inventory.func_70298_a(var1, var2);
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.inventory.func_70304_b(index);
    }
    
    public String func_70005_c_() {
        return this.inventory.func_70005_c_();
    }
    
    public int func_70297_j_() {
        return this.inventory.func_70297_j_();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemStack) {
        return this.inventory.func_94041_b(i, itemStack);
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public ITextComponent func_145748_c_() {
        return this.inventory.func_145748_c_();
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.inventory.func_180463_a(side);
    }
    
    public boolean func_180462_a(final int slot, final ItemStack itemStack, final EnumFacing side) {
        return this.inventory.func_180462_a(slot, itemStack, side);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack itemStack, final EnumFacing side) {
        return this.inventory.func_180461_b(slot, itemStack, side);
    }
    
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return this.inventory.canSlotAccept(slotIndex, itemStack);
    }
    
    public boolean isLocked(final int slotIndex) {
        return this.inventory.isLocked(slotIndex);
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
}
