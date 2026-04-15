// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import java.util.Iterator;
import java.util.UUID;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.teleport.ITeleport;
import WayofTime.bloodmagic.teleport.Teleports;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.teleport.TeleportQueue;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import WayofTime.bloodmagic.util.Utils;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.TeleposeEvent;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.block.BlockTeleposer;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.command.sub.SubCommandTeleposer;
import WayofTime.bloodmagic.item.ItemTelepositionFocus;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;

public class TileTeleposer extends TileInventory implements ITickable
{
    public static final String TELEPOSER_RANGE = "teleposerRange";
    private int previousInput;
    
    public TileTeleposer() {
        super(1, "teleposer");
    }
    
    @Override
    public void deserialize(final NBTTagCompound tagCompound) {
        super.deserialize(tagCompound);
        this.previousInput = tagCompound.func_74762_e("previousInput");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        super.serialize(tagCompound);
        tagCompound.func_74768_a("previousInput", this.previousInput);
        return tagCompound;
    }
    
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K && this.canInitiateTeleport()) {
            final int currentInput = this.func_145831_w().func_175676_y(this.field_174879_c);
            if (this.previousInput == 0 && currentInput != 0) {
                this.initiateTeleport();
            }
            this.previousInput = currentInput;
            if (this.field_145850_b.func_82737_E() % 100L == 0L) {
                final ItemStack focusStack = this.func_70301_a(0);
                if (!focusStack.func_190926_b()) {
                    if (((ItemTelepositionFocus)focusStack.func_77973_b()).getBinding(focusStack) != null) {
                        SubCommandTeleposer.teleposerSet.add(this);
                    }
                    else {
                        SubCommandTeleposer.teleposerSet.remove(this);
                    }
                }
                else {
                    SubCommandTeleposer.teleposerSet.remove(this);
                }
            }
        }
    }
    
    public void initiateTeleport() {
        if (!this.func_145831_w().field_72995_K && this.canInitiateTeleport() && this.func_145838_q() instanceof BlockTeleposer) {
            final ItemStack focusStack = this.func_70301_a(0);
            final ItemTelepositionFocus focus = (ItemTelepositionFocus)focusStack.func_77973_b();
            final Binding binding = focus.getBinding(focusStack);
            if (binding == null) {
                return;
            }
            final BlockPos focusPos = focus.getBlockPos(focusStack);
            final World focusWorld = focus.getWorld(focusStack);
            if (focusWorld == null) {
                return;
            }
            final TileEntity boundTile = focusWorld.func_175625_s(focusPos);
            if (boundTile instanceof TileTeleposer && boundTile != this) {
                final int focusLevel = focusStack.func_77952_i() + 1;
                final int lpToBeDrained = (int)(0.5 * Math.sqrt((this.field_174879_c.func_177958_n() - focusPos.func_177958_n()) * (this.field_174879_c.func_177958_n() - focusPos.func_177958_n()) + (this.field_174879_c.func_177956_o() - focusPos.func_177956_o() + 1) * (this.field_174879_c.func_177956_o() - focusPos.func_177956_o() + 1) + (this.field_174879_c.func_177952_p() - focusPos.func_177952_p()) * (this.field_174879_c.func_177952_p() - focusPos.func_177952_p())));
                if (NetworkHelper.syphonFromContainer(focusStack, SoulTicket.block(this.field_145850_b, this.field_174879_c, lpToBeDrained * (focusLevel * 2 - 1) * (focusLevel * 2 - 1) * (focusLevel * 2 - 1)))) {
                    int blocksTransported = 0;
                    for (int i = -(focusLevel - 1); i <= focusLevel - 1; ++i) {
                        for (int j = 0; j <= focusLevel * 2 - 2; ++j) {
                            for (int k = -(focusLevel - 1); k <= focusLevel - 1; ++k) {
                                final TeleposeEvent event = new TeleposeEvent(this.func_145831_w(), this.field_174879_c.func_177982_a(i, 1 + j, k), focusWorld, focusPos.func_177982_a(i, 1 + j, k));
                                if (!MinecraftForge.EVENT_BUS.post((Event)event) && Utils.swapLocations(event.initalWorld, event.initialBlockPos, event.finalWorld, event.finalBlockPos)) {
                                    ++blocksTransported;
                                }
                            }
                        }
                    }
                    NetworkHelper.syphonFromContainer(focusStack, SoulTicket.item(focusStack, this.field_145850_b, this.field_174879_c, lpToBeDrained * blocksTransported));
                    final AxisAlignedBB originalArea = new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)Math.min(focusWorld.func_72800_K(), this.field_174879_c.func_177956_o() + 2 * focusLevel), (double)(this.field_174879_c.func_177952_p() + 1)).func_72321_a((double)(focusLevel - 1), 0.0, (double)(focusLevel - 1));
                    final List<Entity> originalWorldEntities = this.func_145831_w().func_72872_a((Class)Entity.class, originalArea);
                    final AxisAlignedBB focusArea = new AxisAlignedBB((double)focusPos.func_177958_n(), (double)(focusPos.func_177956_o() + 1), (double)focusPos.func_177952_p(), (double)(focusPos.func_177958_n() + 1), (double)Math.min(focusWorld.func_72800_K(), focusPos.func_177956_o() + 2 * focusLevel), (double)(focusPos.func_177952_p() + 1)).func_72321_a((double)(focusLevel - 1), 0.0, (double)(focusLevel - 1));
                    final List<Entity> focusWorldEntities = focusWorld.func_72872_a((Class)Entity.class, focusArea);
                    final UUID bindingOwnerID = binding.getOwnerId();
                    if (focusWorld.equals(this.func_145831_w())) {
                        if (!originalWorldEntities.isEmpty()) {
                            for (final Entity entity : originalWorldEntities) {
                                TeleportQueue.getInstance().addITeleport(new Teleports.TeleportSameDim(new BlockPos(entity.field_70165_t - this.field_174879_c.func_177958_n() + focusPos.func_177958_n(), entity.field_70163_u - this.field_174879_c.func_177956_o() + focusPos.func_177956_o(), entity.field_70161_v - this.field_174879_c.func_177952_p() + focusPos.func_177952_p()), entity, bindingOwnerID, true));
                            }
                        }
                        if (!focusWorldEntities.isEmpty()) {
                            for (final Entity entity : focusWorldEntities) {
                                TeleportQueue.getInstance().addITeleport(new Teleports.TeleportSameDim(new BlockPos(entity.field_70165_t - focusPos.func_177958_n() + this.field_174879_c.func_177958_n(), entity.field_70163_u - focusPos.func_177956_o() + this.field_174879_c.func_177956_o(), entity.field_70161_v - focusPos.func_177952_p() + this.field_174879_c.func_177952_p()), entity, bindingOwnerID, true));
                            }
                        }
                    }
                    else {
                        if (!originalWorldEntities.isEmpty()) {
                            for (final Entity entity : originalWorldEntities) {
                                TeleportQueue.getInstance().addITeleport(new Teleports.TeleportToDim(new BlockPos(entity.field_70165_t - this.field_174879_c.func_177958_n() + focusPos.func_177958_n(), entity.field_70163_u - this.field_174879_c.func_177956_o() + focusPos.func_177956_o(), entity.field_70161_v - this.field_174879_c.func_177952_p() + focusPos.func_177952_p()), entity, bindingOwnerID, this.func_145831_w(), focusWorld.field_73011_w.getDimension(), true));
                            }
                        }
                        if (!focusWorldEntities.isEmpty()) {
                            for (final Entity entity : focusWorldEntities) {
                                TeleportQueue.getInstance().addITeleport(new Teleports.TeleportToDim(new BlockPos(entity.field_70165_t - focusPos.func_177958_n() + this.field_174879_c.func_177958_n(), entity.field_70163_u - focusPos.func_177956_o() + this.field_174879_c.func_177956_o(), entity.field_70161_v - focusPos.func_177952_p() + this.field_174879_c.func_177952_p()), entity, bindingOwnerID, focusWorld, this.func_145831_w().field_73011_w.getDimension(), true));
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean canInitiateTeleport() {
        final ItemStack focusStack = this.func_70301_a(0);
        return !focusStack.func_190926_b() && focusStack.func_77973_b() instanceof ItemTelepositionFocus && ((ItemTelepositionFocus)focusStack.func_77973_b()).getBinding(focusStack) != null;
    }
}
