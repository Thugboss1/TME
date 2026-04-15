// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.ItemStackHandler;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.util.ITickable;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TileRewardCollector extends TileBase implements ITickable, IConfigCallback
{
    public UUID owner;
    public int reward;
    public ItemStackHandler inventory;
    
    public TileRewardCollector() {
        this.owner = null;
        this.reward = 0;
        this.inventory = new ItemStackHandler(9);
    }
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        nbt.func_74768_a("reward", this.reward);
        if (!type.save) {
            return;
        }
        nbt.func_74778_a("owner", StringUtils.fromUUID(this.owner));
        nbt.func_74782_a("inventory", (NBTBase)this.inventory.serializeNBT());
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        this.reward = nbt.func_74762_e("reward");
        if (!type.save) {
            return;
        }
        this.owner = (nbt.func_74764_b("owner") ? StringUtils.fromString(nbt.func_74779_i("owner")) : null);
        this.inventory.deserializeNBT(nbt.func_74775_l("inventory"));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? this.inventory : super.getCapability((Capability)capability, facing));
    }
    
    public void func_70296_d() {
        this.sendDirtyUpdate();
    }
    
    private static long longHashCode(final Object... objects) {
        long result = 1L;
        for (final Object element : objects) {
            result = 31L * result + ((element == null) ? 0L : ((element instanceof Number) ? ((Number)element).longValue() : element.hashCode()));
        }
        return result;
    }
    
    public void func_73660_a() {
        if (this.owner == null || this.reward == 0 || this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        final Reward r = ServerQuestFile.INSTANCE.getReward(this.reward);
        if (r == null || !r.quest.canRepeat) {
            return;
        }
        final ServerQuestData data = ServerQuestFile.INSTANCE.getData(this.owner);
        if (data != null) {
            final EntityPlayerMP player = this.field_145850_b.func_73046_m().func_184103_al().func_177451_a(this.owner);
            if (!data.isRewardClaimed(this.owner, r) && r.quest.isComplete(data)) {
                final List<ItemStack> stacks = new ArrayList<ItemStack>();
                if (r.automatedClaimPre((TileEntity)this, stacks, this.field_145850_b.field_73012_v, this.owner, player)) {
                    final ItemStackHandler handler1 = new ItemStackHandler(this.inventory.getSlots());
                    for (int i = 0; i < this.inventory.getSlots(); ++i) {
                        handler1.setStackInSlot(i, this.inventory.getStackInSlot(i));
                    }
                    for (final ItemStack stack : stacks) {
                        if (!ItemHandlerHelper.insertItem((IItemHandler)handler1, stack, false).func_190926_b()) {
                            return;
                        }
                    }
                    for (final ItemStack stack : stacks) {
                        ItemHandlerHelper.insertItem((IItemHandler)this.inventory, stack, false);
                    }
                    r.automatedClaimPost((TileEntity)this, this.owner, player);
                    data.setRewardClaimed(this.owner, r);
                }
            }
        }
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
    }
    
    public void onRightClick(final EntityPlayerMP player) {
        if (!this.owner.equals(player.func_110124_au())) {
            return;
        }
        final ConfigGroup group0 = ConfigGroup.newGroup("tile");
        group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.reward_collector.name", new Object[0]));
        final ConfigGroup config = group0.getGroup("ftbquests.reward_collector");
        config.add("reward", (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, this.reward, o -> {
            final boolean b;
            if (o instanceof Reward && ((Reward)o).quest.canRepeat) {
                if (((Reward)o).automatedClaimPre((TileEntity)this, new ArrayList<ItemStack>(), this.field_145850_b.field_73012_v, this.owner, player)) {
                    return b;
                }
            }
            return b;
        }) {
            @Override
            public void setObject(final int v) {
                TileRewardCollector.this.reward = v;
            }
        }, (ConfigValue)ConfigNull.INSTANCE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.reward", new Object[0]));
        FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
    }
}
