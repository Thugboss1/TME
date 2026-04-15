// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.verdantartifice.thaumicwonders.common.misc.OreHelper;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileOreDiviner;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.common.lib.utils.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketOreDivinerSearch implements IMessage
{
    protected BlockPos origin;
    protected ItemStack searchStack;
    
    public PacketOreDivinerSearch() {
        this.origin = null;
        this.searchStack = null;
    }
    
    public PacketOreDivinerSearch(final BlockPos origin, final ItemStack searchStack) {
        this.origin = origin;
        this.searchStack = searchStack;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.origin = BlockPos.func_177969_a(buf.readLong());
        this.searchStack = new ItemStack(Utils.readNBTTagCompoundFromBuffer(buf));
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.origin.func_177986_g());
        Utils.writeNBTTagCompoundToBuffer(buf, this.searchStack.func_77955_b(new NBTTagCompound()));
    }
    
    public static class Handler implements IMessageHandler<PacketOreDivinerSearch, IMessage>
    {
        public IMessage onMessage(final PacketOreDivinerSearch message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketOreDivinerSearch message, final MessageContext ctx) {
            final World world = (World)FMLClientHandler.instance().getClient().field_71441_e;
            final EntityPlayer entityPlayer = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            if (message.origin != null && message.searchStack != null) {
                final TileEntity tile = world.func_175625_s(message.origin);
                if (tile != null && tile instanceof TileOreDiviner && OreHelper.isOreBlock(message.searchStack)) {
                    final BlockPos target = this.search(world, message.origin, message.searchStack, 20);
                    if (target == null) {
                        entityPlayer.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + I18n.func_135052_a("event.ore_diviner.not_found", new Object[0])), true);
                    }
                    else {
                        final BlockPos delta = target.func_177973_b((Vec3i)message.origin);
                        final EnumFacing facing = EnumFacing.func_176737_a((float)delta.func_177958_n(), (float)delta.func_177956_o(), (float)delta.func_177952_p());
                        entityPlayer.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + I18n.func_135052_a("event.ore_diviner.found." + facing.func_176610_l(), new Object[0])), true);
                    }
                    ((TileOreDiviner)tile).setTarget(target);
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Nullable
        private BlockPos search(final World world, final BlockPos origin, final ItemStack searchStack, final int maxRange) {
            BlockPos target = null;
            for (int dist = 1; dist <= maxRange; ++dist) {
                target = this.searchShell(world, origin, searchStack, dist);
                if (target != null) {
                    break;
                }
            }
            return target;
        }
        
        @SideOnly(Side.CLIENT)
        @Nullable
        private BlockPos searchShell(final World world, final BlockPos origin, final ItemStack searchStack, final int distance) {
            final Set<BlockPos> posSet = this.generateShell(origin, distance);
            for (final BlockPos pos : posSet) {
                final ItemStack posStack = this.getStackAtPos(world, pos);
                if (posStack != null && OreHelper.isOreMatch(posStack, searchStack)) {
                    return pos;
                }
            }
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private Set<BlockPos> generateShell(final BlockPos origin, final int radius) {
            final Set<BlockPos> posSet = new HashSet<BlockPos>();
            this.generateXPlanes(origin, radius, posSet);
            this.generateYPlanes(origin, radius, posSet);
            this.generateZPlanes(origin, radius, posSet);
            return posSet;
        }
        
        @SideOnly(Side.CLIENT)
        private void generateXPlanes(final BlockPos origin, final int radius, final Set<BlockPos> posSet) {
            for (int yy = -radius; yy <= radius; ++yy) {
                for (int zz = -radius; zz <= radius; ++zz) {
                    posSet.add(origin.func_177982_a(radius, yy, zz));
                    posSet.add(origin.func_177982_a(-radius, yy, zz));
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        private void generateYPlanes(final BlockPos origin, final int radius, final Set<BlockPos> posSet) {
            for (int xx = -radius; xx <= radius; ++xx) {
                for (int zz = -radius; zz <= radius; ++zz) {
                    posSet.add(origin.func_177982_a(xx, radius, zz));
                    posSet.add(origin.func_177982_a(xx, -radius, zz));
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        private void generateZPlanes(final BlockPos origin, final int radius, final Set<BlockPos> posSet) {
            for (int xx = -radius; xx <= radius; ++xx) {
                for (int yy = -radius; yy <= radius; ++yy) {
                    posSet.add(origin.func_177982_a(xx, yy, radius));
                    posSet.add(origin.func_177982_a(xx, yy, -radius));
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Nonnull
        private ItemStack getStackAtPos(final World world, final BlockPos pos) {
            ItemStack stack = ItemStack.field_190927_a;
            final IBlockState state = world.func_180495_p(pos);
            if (state.func_177230_c() != Blocks.field_150350_a && state.func_177230_c() != Blocks.field_150357_h) {
                final Item item = Item.func_150898_a(state.func_177230_c());
                stack = new ItemStack(item, 1, item.func_77614_k() ? state.func_177230_c().func_176201_c(state) : 0);
            }
            return stack;
        }
    }
}
